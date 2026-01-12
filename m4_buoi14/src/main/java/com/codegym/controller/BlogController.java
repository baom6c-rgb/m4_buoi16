package com.codegym.controller;

import com.codegym.model.Blog;
import com.codegym.service.IBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BlogController {

    @Autowired
    private IBlogService blogService;

    @GetMapping("/")
    public ModelAndView home() {
        return new ModelAndView("index");
    }

    @GetMapping("/blogs")
    public ModelAndView list() {
        ModelAndView mv = new ModelAndView("blog-list");
        mv.addObject("blogs", blogService.findAll());
        return mv;
    }

    @GetMapping("/blogs/{id}")
    public ModelAndView view(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("blog-view");
        mv.addObject("blog", blogService.findById(id));
        return mv;
    }

    @GetMapping("/blogs/create")
    public ModelAndView createPage() {
        return new ModelAndView("blog-create").addObject("blog", new Blog());
    }

    @PostMapping("/blogs/create")
    public String create(@ModelAttribute Blog blog) {
        blogService.save(blog);
        return "redirect:/blogs";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
