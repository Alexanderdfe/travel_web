package org.example.travel.demos.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * @Date 1/8/2026  4:49 PM
 * @Version 1.0
 */

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;       // 景点名称
    private String description; // 简介
    private Double price;       // 价格
    private String imageUrl;    // 图片链接
}
