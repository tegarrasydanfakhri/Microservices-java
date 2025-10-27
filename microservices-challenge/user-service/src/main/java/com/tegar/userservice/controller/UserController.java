package com.tegar.userservice.controller;

import com.tegar.userservice.model.User;
import com.tegar.userservice.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<Map<String,Object>> list(@RequestParam(defaultValue = "1") int pageNum,
                                                   @RequestParam(defaultValue = "10") int pageSize) {
        Page<User> page = service.list(pageNum, pageSize);
        Map<String,Object> r = new HashMap<>();
        r.put("result", true);
        r.put("users", page.getContent());
        return ResponseEntity.ok(r);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> get(@PathVariable Long id) {
        Map<String,Object> r = new HashMap<>();
        return service.find(id).map(u -> {
            r.put("result", true);
            r.put("user", u);
            return ResponseEntity.ok(r);
        }).orElseGet(() -> ResponseEntity.status(404).body(Map.of("result", false)));
    }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Map<String,Object>> create(@RequestParam String name) {
        User u = service.create(name);
        Map<String,Object> r = new HashMap<>();
        r.put("result", true);
        r.put("user", u);
        return ResponseEntity.ok(r);
    }
}
