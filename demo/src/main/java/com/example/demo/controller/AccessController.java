package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.AccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/api") // Changed from /admin to /api to resolve conflict
public class AccessController {

    @Autowired
    private AccessService accessService;

    @PostMapping("/check-access")
    public String checkAccess(@RequestParam("uid") String uid, RedirectAttributes redirectAttributes) {
        boolean accessGranted = accessService.checkAccess(uid);
        User user = accessService.getUserByCardUid(uid).orElse(null);

        if (accessGranted) {
            redirectAttributes.addFlashAttribute("accessResult", "granted");
        } else {
            redirectAttributes.addFlashAttribute("accessResult", "denied");
        }
        redirectAttributes.addFlashAttribute("lastUid", uid);
        redirectAttributes.addFlashAttribute("user", user);
        return "redirect:/admin/check-access";
    }
}