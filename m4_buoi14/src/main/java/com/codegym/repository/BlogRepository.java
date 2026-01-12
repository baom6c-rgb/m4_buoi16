package com.codegym.repository;

import com.codegym.model.Blog;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BlogRepository {
    private final Map<Long, Blog> storage = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public BlogRepository() {
        // sample/demo data
        save(new Blog(null, "Welcome to the Blog", "This is the first demo post.", "system"));
        save(new Blog(null, "Spring Security Demo", "This blog shows how to protect create page.", "system"));
    }

    public List<Blog> findAll() {
        var list = new ArrayList<>(storage.values());
        // keep insertion order by id ascending
        list.sort(Comparator.comparingLong(Blog::getId));
        return list;
    }

    public Optional<Blog> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Blog save(Blog blog) {
        if (blog.getId() == null) {
            long id = seq.incrementAndGet();
            blog.setId(id);
        }
        storage.put(blog.getId(), blog);
        return blog;
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }
}
