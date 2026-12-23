package com.pluralsight.northwind_api.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class MeController {
    // GET /api/me → the username inside the token
    @GetMapping("/api/me")
    @PreAuthorize("isAuthenticated()")
    public String whoAmI(Principal principal) {
        return "Hello, " + principal.getName();
    }
}
