package org.example.travel.demos.config;

import org.example.travel.demos.entity.Tour;
import org.example.travel.demos.repository.TourRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * @Date 1/8/2026  4:57 PM
 * @Version 1.0
 */

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(TourRepository repository) {
        return args -> {
            repository.save(new Tour(null, "马尔代夫梦幻游", "享受阳光、沙滩和清澈的海水，五天四夜全包。", 12999.00, "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?auto=format&fit=crop&w=400&q=80"));
            repository.save(new Tour(null, "日本京都古韵之旅", "体验樱花、茶道与古老的寺庙文化。", 8888.00, "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?auto=format&fit=crop&w=400&q=80"));
            repository.save(new Tour(null, "瑞士阿尔卑斯滑雪", "世界顶级滑雪场，体验速度与激情。", 15500.00, "https://images.unsplash.com/photo-1551009175-8a68da93d5f9?auto=format&fit=crop&w=400&q=80"));
        };
    }
}
