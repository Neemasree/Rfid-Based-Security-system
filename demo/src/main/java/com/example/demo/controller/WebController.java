package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WebController {

    @Autowired
    private AccessService accessService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegistration(User user) { // Spring automatically binds form fields
        accessService.registerNewUser(user);
        return "redirect:/login?registration_success";
    }

    @GetMapping("/profile")
    public String showProfilePage(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Cannot find user with username " + username));
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@ModelAttribute User userForm, RedirectAttributes redirectAttributes) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User existingUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Cannot find user with username " + username));

        // Update all the fields from the form
        existingUser.setName(userForm.getName());
        existingUser.setAge(userForm.getAge());
        existingUser.setBloodGroup(userForm.getBloodGroup());
        existingUser.setSchool(userForm.getSchool());
        existingUser.setPhoneNumber(userForm.getPhoneNumber());
        existingUser.setDob(userForm.getDob());
        existingUser.setRollNo(userForm.getRollNo());
        existingUser.setParentsName(userForm.getParentsName());
        existingUser.setAddress(userForm.getAddress());
        existingUser.setParentNumber(userForm.getParentNumber());
        existingUser.setBatch(userForm.getBatch());

        userRepository.save(existingUser);

        redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
        return "redirect:/profile";
    }

    // This endpoint is now for admins, so it's moved to AdminController
    // and the page is moved to /admin/check-access
    /*
    @GetMapping("/check-access")
    public String checkAccessPage() {
        return "check-access";
    }
    */
}