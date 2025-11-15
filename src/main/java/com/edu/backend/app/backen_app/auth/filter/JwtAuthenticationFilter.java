package com.edu.backend.app.backen_app.auth.filter;

import java.io.IOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.edu.backend.app.backen_app.models.entities.Usuario;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
  private AuthenticationManager authenticationManager;

  public JwtAuthenticationFilter(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;

  }
  @Override
  public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
    Usuario usuario = null;
    String password = null;
    String username = null;
    try {
      usuario = new ObjectMapper().readValue(request.getInputStream(), Usuario.class);
      username = usuario.getUsername();// depende de como esta la entidad
      password = usuario.getPassword();

    } catch (StreamReadException e) {
      e.printStackTrace();

    } catch (DatabindException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }
    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password);
    return authenticationManager.authenticate(authToken);
  }

  @Override
  protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
      Authentication authResult) throws IOException, ServletException 
      {
       String userName=((org.springframework.security.core.userdetails.User)authResult.getPrincipal()).getUsername();
    String originalInput = "algun_token_con_alguna_frase_secreta," + userName;
    String token = Base64.getEncoder().encodeToString(originalInput.getBytes());

    response.addHeader("Authorization", "Bearer " + token);

    Map<String, Object> body = new HashMap<>();
    body.put("token", token);
    body.put("message", String.format("Hola %s, has iniciado sesion con exito!", userName));
    body.put("username", userName);
    response.getWriter().write(new ObjectMapper().writeValueAsString(body));
    response.setStatus(200);
    response.setContentType("application/json");
  }

  @Override
  protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, 
      AuthenticationException faild) throws IOException, ServletException{
        Map<String, Object> body = new HashMap<>();
        body.put("message", "Error de autenticacion: username o password incorrectos!");
        body.put("error", faild.getMessage());
        
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setStatus(401);
        response.setContentType("application/json");
      }

}
