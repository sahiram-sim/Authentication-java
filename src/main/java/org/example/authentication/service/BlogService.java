package org.example.authentication.service;

import org.example.authentication.dto.BlogRequest;
import org.example.authentication.dto.BlogResponse;
import org.example.authentication.model.Blog;
import org.example.authentication.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public BlogResponse createBlog(BlogRequest request, String author) {
        Blog blog = new Blog();
        blog.setTitle((request.getTitle()).toString());
        blog.setContent((request.getContent()).toString());
        blog.setAuthor(author);

        Blog saved = blogRepository.save(blog);

        BlogResponse response = new BlogResponse();
        response.setId(saved.getId());
        response.setTitle(saved.getTitle());
        response.setContent(saved.getContent());
        response.setAuthor(saved.getAuthor());
        response.setCreatedAt(saved.getCreatedAt());

        return response;
    }

    public List<BlogResponse> getBlogs(String author) {
        return blogRepository.findByAuthor(author).stream().map(blog -> {
            BlogResponse response = new BlogResponse();
            response.setId(blog.getId());
            response.setTitle(blog.getTitle());
            response.setContent(blog.getContent());
            response.setAuthor(blog.getAuthor());
            response.setCreatedAt(blog.getCreatedAt());
            return response;
        }).collect(Collectors.toList());
    }
}
