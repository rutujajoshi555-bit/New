package com.resort.controller;

import com.resort.model.Room;
import com.resort.model.FarmingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    // Show Admin Login Page
    @GetMapping("/login")
    public String showAdminLogin() {
        return "admin-login";
    }

    // Handle Admin Login
    @PostMapping("/login")
    public String handleAdminLogin(String username, String password) {

        // Simple hardcoded login (for learning purpose)
        if (username.equals("admin") && password.equals("admin123")) {
            return "redirect:/admin/dashboard";
        }

        return "admin-login";
    }

    // Show Admin Dashboard
    @GetMapping("/dashboard")
    public String showDashboard() {
        return "admin-dashboard";
    }

    // Show Add Room Page
    @GetMapping("/add-room")
    public String showAddRoomForm(Model model) {
        model.addAttribute("room", new Room());
        return "add-room";
    }

    // Save Room Details
    @PostMapping("/add-room")
    public String saveRoom(@ModelAttribute("room") Room room) {

        // Later you can save room to database
        System.out.println("Room Name: " + room.getRoomName());
        System.out.println("Price: " + room.getPrice());

        return "redirect:/admin/dashboard";
    }

    // Show Farming Services Page
    @GetMapping("/services")
    public String showServices(Model model) {
        model.addAttribute("service", new FarmingService());
        return "services";
    }
}
