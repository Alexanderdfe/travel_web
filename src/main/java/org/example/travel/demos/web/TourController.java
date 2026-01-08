package org.example.travel.demos.web;


import org.example.travel.demos.entity.Tour;
import org.example.travel.demos.repository.TourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * @Date 1/8/2026  4:52 PM
 * @Version 1.0
 */

@Controller
public class TourController {

    @Autowired
    private TourRepository tourRepository;

    // 1. 首页：展示列表
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tours", tourRepository.findAll());
        return "index";
    }

    // 2. 详情页：展示单个景点
    @GetMapping("/tour/{id}")
    public String viewTour(@PathVariable Long id, Model model) {
        Tour tour = tourRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid tour Id:" + id));
        model.addAttribute("tour", tour);
        return "detail";
    }

    // 3. 处理预订 (模拟) -> 跳转到成功页
    @PostMapping("/book")
    public String bookTour(Long tourId) {
        // 这里可以添加保存订单到数据库的逻辑
        System.out.println("预订了景点ID: " + tourId);
        return "success";
    }
}
