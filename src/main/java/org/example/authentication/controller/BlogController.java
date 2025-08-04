package org.example.authentication.controller;

import org.example.authentication.dto.BlogRequest;
import org.example.authentication.dto.BlogResponse;
import org.example.authentication.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.example.authentication.config.Jwt;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public BlogResponse create(@RequestBody BlogRequest blogRequest,
                               @AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("preferred_username");
        return blogService.createBlog(blogRequest, username);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public List<BlogResponse> myBlogs(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("preferred_username");
        return blogService.getBlogs(username);
    }

    // Admin access can be added here
}
