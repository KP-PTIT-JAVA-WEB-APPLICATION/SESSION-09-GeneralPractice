package com.ptit.generalpractice.controller;

import com.ptit.generalpractice.entity.Order;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/order")
@SessionAttributes("order")
public class OrderController {

    @ModelAttribute("order")
    public Order setUpOrder() {
        return new Order();
    }

    @GetMapping("/step1")
    public String showStep1(Model model) {
        return "order/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("order") Order order) {
        return "redirect:/order/step2";
    }

    @GetMapping("/step2")
    public String showStep2(Model model) {
        return "order/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("order") Order order) {
        return "redirect:/order/checkout";
    }

    @GetMapping("/checkout")
    public String showCheckout(@ModelAttribute("order") Order order, Model model) {
        model.addAttribute("order", order);
        return "order/checkout";
    }

    @PostMapping("/checkout")
    public String completeCheckout(@ModelAttribute("order") Order order, SessionStatus sessionStatus) {
        System.out.println("Đã lưu đơn hàng thành công: " + order);

        sessionStatus.setComplete();
        return "redirect:/order/success";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "order/success";
    }
}