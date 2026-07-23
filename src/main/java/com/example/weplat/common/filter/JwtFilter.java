package com.example.weplat.common.filter;

import com.example.weplat.common.enums.ErrorCode;
import com.example.weplat.common.enums.UserRole;
import com.example.weplat.common.exception.CustomException;
import com.example.weplat.common.jwt.JwtAuthenticationToken;
import com.example.weplat.common.responses.AuthUser;
import com.example.weplat.common.responses.CommonResponse;
import com.example.weplat.common.utils.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        // 토큰이 없는 경우 처리
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 토큰이 유효하지 않은 경우
        String jwt = authorizationHeader.substring(7);

        if (!jwtUtil.validateToken(jwt)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "유효하지 않은 토큰입니다.");
            return;
        }

        // refresh 토큰으로 접근하는 경우
        if (jwtUtil.isRefreshToken(jwt)) {
            handleCustomException(response, new CustomException(ErrorCode.INVALID_TOKEN));
            return;
        }

        // 토큰 저장
        Long userId = jwtUtil.extractId(jwt);
        String email = jwtUtil.extractEmail(jwt);
        String roleString = jwtUtil.extractRole(jwt);
        UserRole userRole = UserRole.from(roleString);

        AuthUser authUser = new AuthUser(userId, email, userRole);
        JwtAuthenticationToken authenticationToken = new JwtAuthenticationToken(authUser);
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        filterChain.doFilter(request, response);
    }

    // Filter 내부에서 발생하는 CustomException 처리
    private void handleCustomException(HttpServletResponse response, CustomException e) throws IOException {

        response.setStatus(e.getErrorCode().getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        CommonResponse commonResponse = CommonResponse.exception(e.getErrorCode().getMessage());
        writeErrorResponse(response, commonResponse);
    }

    private void writeErrorResponse(HttpServletResponse response, CommonResponse body) throws IOException {

        String json = objectMapper.writeValueAsString(body);

        try (PrintWriter writer = response.getWriter()) {
            writer.write(json);
            writer.flush();
        }
    }
}
