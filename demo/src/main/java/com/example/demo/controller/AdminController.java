package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.AccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AccessService accessService;

    @GetMapping("/check-access")
    public String checkAccessPage(Model model) {
        // Add an empty user to the model to avoid null checks in the template
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", null);
        }
        return "check-access";
    }

    @PostMapping("/check-access")
    public String handleCheckAccess(@RequestParam String uid, Model model) {
        User user = accessService.getUserByCardUid(uid).orElse(null);
        model.addAttribute("lastUid", uid);
        if (user != null && user.getCard() != null && user.getCard().isActive()) {
            model.addAttribute("accessResult", "granted");
            model.addAttribute("user", user);
        } else {
            model.addAttribute("accessResult", "denied");
            model.addAttribute("user", null);
        }
        return "check-access";
    }

    @GetMapping("/users")
    public String viewAllUsers(Model model) {
        model.addAttribute("users", accessService.getAllUsers());
        return "users";
    }

    @GetMapping("/logs")
    public String viewAccessLogs(@RequestParam(required = false) String query, Model model) {
        model.addAttribute("logs", accessService.searchLogs(query));
        model.addAttribute("query", query);
        return "logs";
    }

    @GetMapping("/add-card")
    public String assignNewCardForm(Model model) {
        model.addAttribute("users", accessService.getAllUsers());
        return "add-card";
    }

    @PostMapping("/add-card")
    public String assignNewCard(@RequestParam String username, @RequestParam String cardUid,
                                @RequestParam(name = "active", required = false, defaultValue = "false") boolean active,
                                RedirectAttributes redirectAttributes) {
        try {
            accessService.assignNewCard(username, cardUid, active);
            redirectAttributes.addFlashAttribute("successMessage", "Card assigned successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable Long id, Model model) {
        User user = accessService.getUserById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));
        model.addAttribute("user", user);
        return "edit-user";
    }

    @PostMapping("/users/update/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute User user, RedirectAttributes redirectAttributes) {
        User existingUser = accessService.getUserById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid user Id:" + id));
        
        existingUser.setName(user.getName());
        existingUser.setUsername(user.getUsername());
        existingUser.setDepartment(user.getDepartment());
        existingUser.setRoles(user.getRoles());

        accessService.updateUser(existingUser);
        redirectAttributes.addFlashAttribute("successMessage", "User updated successfully!");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        accessService.deleteUser(id);
        redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully!");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/card/toggle/{userId}")
    public String toggleCardStatus(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        accessService.toggleCardStatus(userId);
        redirectAttributes.addFlashAttribute("successMessage", "Card status updated successfully!");
        return "redirect:/admin/users";
    }
}