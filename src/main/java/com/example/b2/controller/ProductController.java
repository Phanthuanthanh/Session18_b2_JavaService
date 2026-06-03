package com.example.b2.controller;

import com.example.b2.entity.Product;
import com.example.b2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // API Mock-Login phục vụ test nhanh phân quyền
    @PostMapping("/auth/mock-login")
    public ResponseEntity<?> mockLogin(@RequestBody Map<String, String> request) {
        String username = request.get("username"); // Nhập "admin_user" hoặc "staff_user" hoặc "customer_user"
        java.util.Date now = new java.util.Date();
        String token = io.jsonwebtoken.Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(new java.util.Date(now.getTime() + 3600000))
                .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(
                        "chuoi-bi-mat-sieu-cap-vip-pro-quan-tra-sua-b2-2026".getBytes(java.nio.charset.StandardCharsets.UTF_8)
                ))
                .compact();
        return ResponseEntity.ok(Map.of("accessToken", token));
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Xóa sản phẩm thành công!");
    }
}