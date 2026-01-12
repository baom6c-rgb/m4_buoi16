package com.codegym.controller;

import com.codegym.model.Blog;
import com.codegym.service.IBlogService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class BlogControllerTest {

    @Mock
    private IBlogService blogService;

    @InjectMocks
    private BlogController blogController;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(blogController)
                .build();
    }

    @Test
    void blogListTest() throws Exception {
        Blog blog = new Blog();
        blog.setId(1L);
        blog.setTitle("Spring MVC");
        blog.setContent("Test");

        when(blogService.findAll()).thenReturn(List.of(blog));

        mockMvc.perform(get("/blogs"))
                .andExpect(status().isOk())
                .andExpect(view().name("blog-list"))
                .andExpect(model().attribute("blogs", hasSize(1)));
    }
}
