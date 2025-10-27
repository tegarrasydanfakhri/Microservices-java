package com.tegar.publicapi.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.*;

@RestController
@RequestMapping("/public-api")
public class PublicController {
    private final RestTemplate rest;
    private final String listingBase;
    private final String userBase;
    public PublicController(RestTemplate rest,
                            @Value("${listing.service.url}") String listingBase,
                            @Value("${user.service.url}") String userBase) {
        this.rest = rest;
        this.listingBase = listingBase;
        this.userBase = userBase;
    }

    @GetMapping("/listings")
    public ResponseEntity<Map<String,Object>> listings(@RequestParam(defaultValue = "1") int pageNum,
                                                       @RequestParam(defaultValue = "10") int pageSize,
                                                       @RequestParam(required = false) Long userId) {
        UriComponentsBuilder uri = UriComponentsBuilder.fromHttpUrl(listingBase + "/listings")
                .queryParam("pageNum", pageNum)
                .queryParam("pageSize", pageSize);
        if (userId != null) uri.queryParam("userId", String.valueOf(userId));
        ResponseEntity<Map> resp = rest.getForEntity(uri.toUriString(), Map.class);
        Map<String,Object> result = new HashMap<>();
        result.put("result", true);
        List listings = (List) ((Map) resp.getBody()).get("listings");
        List out = new ArrayList();
        for (Object o : listings) {
            Map l = (Map) o;
            Object uid = l.get("userId");
            if (uid != null) {
                try {
                    ResponseEntity<Map> ur = rest.getForEntity(userBase + "/users/" + String.valueOf(((Number)uid).longValue()), Map.class);
                    Map userMap = (Map) ur.getBody().get("user");
                    l.put("user", userMap);
                } catch (Exception e) {
                    l.put("user", null);
                }
            } else {
                l.put("user", null);
            }
            out.add(l);
        }
        result.put("listings", out);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/users")
    public ResponseEntity<Map> createUser(@RequestBody Map<String,Object> body) {
        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        String name = String.valueOf(body.get("name"));
        String form = "name=" + name;
        HttpEntity<String> ent = new HttpEntity<>(form, h);
        ResponseEntity<Map> resp = rest.postForEntity(userBase + "/users", ent, Map.class);
        Map user = (Map) resp.getBody().get("user");
        return ResponseEntity.ok(Map.of("user", user));
    }

    @PostMapping("/listings")
    public ResponseEntity<Map> createListing(@RequestBody Map<String,Object> body) {
        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        String form = "userId=" + body.get("userId") + "&listingType=" + body.get("listingType") + "&price=" + body.get("price");
        HttpEntity<String> ent = new HttpEntity<>(form, h);
        ResponseEntity<Map> resp = rest.postForEntity(listingBase + "/listings", ent, Map.class);
        Map listing = (Map) resp.getBody().get("listing");
        return ResponseEntity.ok(Map.of("listing", listing));
    }
}
