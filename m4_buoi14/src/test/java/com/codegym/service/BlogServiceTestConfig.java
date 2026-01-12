package com.codegym.service;

import com.codegym.repository.BlogRepository;
import org.mockito.Mockito;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BlogServiceTestConfig {

    @Bean
    public BlogRepository blogRepository() {
        return Mockito.mock(BlogRepository.class);
    }

    @Bean
    public IBlogService blogService() {
        return new BlogServiceImpl(blogRepository());
    }
}
