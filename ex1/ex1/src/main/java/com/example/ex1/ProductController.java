package com.example.ex1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {

        private String id;
        private String name;
        private double price;

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    /*
     * PHẦN 1 - PHÂN TÍCH LOGIC
     *
     * Lỗi của chương trình cũ nằm ở:
     *
     * return products.toString();
     *
     * products là List<Product>.
     * Khi gọi toString(), Java chỉ chuyển danh sách thành chuỗi text thông thường,
     * không phải JSON hợp lệ.
     *
     * Vì class Product không override phương thức toString(),
     * kết quả trả về sẽ có dạng:
     *
     * [ProductController$Product@123abc, ProductController$Product@456def]
     *
     * Client frontend/mobile không thể parse dữ liệu này thành JSON.
     *
     * Trong Spring Boot với @RestController,
     * chỉ cần trả về trực tiếp object hoặc List object,
     * Spring sẽ tự động dùng Jackson để convert sang JSON.
     */

    /*
     * PHẦN 2 - THỰC THI
     *
     * Sửa phương thức:
     * - Endpoint chuẩn RESTful: /api/v1/products/hot
     * - Trả về List<Product> trực tiếp
     * - Spring Boot tự động chuyển sang JSON
     */

    @GetMapping("/hot")
    public List<Product> getHotProducts() {

        List<Product> products = new ArrayList<>();

        products.add(new Product(
                "HP001",
                "Áo thun 'Code is Life'",
                199000
        ));

        products.add(new Product(
                "HP002",
                "Móc khóa 'Bug Free'",
                99000
        ));

        return products;
    }
}