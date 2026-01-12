package com.codegym.service;

import com.codegym.model.Blog;
import com.codegym.repository.BlogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = BlogServiceTestConfig.class)
public class BlogServiceTest {

    @Autowired
    private IBlogService blogService;

    @Autowired
    private BlogRepository blogRepository;

    @Test
    void findAllTest() {
        List<Blog> blogs = List.of(
                new Blog(1L, "Spring MVC", "Content 1"),
                new Blog(2L, "JUnit Test", "Content 2")
        );

        when(blogRepository.findAll()).thenReturn(blogs);

        Iterable<Blog> result = blogService.findAll();

        verify(blogRepository).findAll();
        assertEquals(2, ((List<?>) result).size());
    }

    @Test
    void findAllPagingTest() {
        Pageable pageable = PageRequest.of(0, 5);
        Page<Blog> page = new PageImpl<>(
                List.of(new Blog(1L, "Paging", "Test")),
                pageable,
                1
        );

        when(blogRepository.findAll(pageable)).thenReturn(page);

        Page<Blog> result = blogService.findAll(pageable);

        verify(blogRepository).findAll(pageable);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void searchTest() {
        List<Blog> blogs = List.of(
                new Blog(1L, "Spring Security", "Test search")
        );

        when(blogRepository.findByTitleContaining("Spring"))
                .thenReturn(blogs);

        List<Blog> result = blogService.search("Spring");

        verify(blogRepository).findByTitleContaining("Spring");
        assertEquals(1, result.size());
    }
}
