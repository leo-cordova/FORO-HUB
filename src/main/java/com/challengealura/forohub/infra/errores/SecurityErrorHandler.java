package com.challengealura.forohub.infra.errores;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SecurityErrorHandler implements AuthenticationEntryPoint {


    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {
        var mensajeEspecifico = (String) request.getAttribute("error");
        var motivoFinal = (mensajeEspecifico != null) ? mensajeEspecifico : authException.getMessage();

        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        var jsonError = String.format("{\"error\": \"Acceso denegado\", \"motivo\": \"%s\"}", motivoFinal.replaceAll("\"", "\\\\\""));
        response.getWriter().write(jsonError);

    }
}
