package com.example.it211_session19_bai1;

import io.jsonwebtoken.Claims;

public class JwtDemoApplication {
    public static void main(String[] args) {
        TokenService tokenService = new TokenService();
        String token = tokenService.generateAccessToken("alice");
        System.out.println("JWT:");
        System.out.println(token);
        System.out.println();
        System.out.println("Token hợp lệ: " + tokenService.validateToken(token));
        Claims claims = tokenService.getClaims(token);
        System.out.println("Username: " + claims.getSubject());
        System.out.println("Issued At: " + claims.getIssuedAt());
        System.out.println("Expiration: " + claims.getExpiration());
    }
}