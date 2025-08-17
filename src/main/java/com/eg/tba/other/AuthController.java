package com.eg.tba.other;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    private JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/authenticate")
    public String authenticate(@RequestBody AuthRequest authRequest) {
        // Validate the user credentials here (username and password)
        if ("user".equals(authRequest.username) && "password".equals(authRequest.password)) {
            return jwtUtil.generateToken(authRequest.username);
        }
        return "Invalid credentials!";
    }
}

class AuthRequest {
    public String username;
    public String password;

    // Getters and setters
}
