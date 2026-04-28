package com.project.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.portal.model.Discussion;
import com.project.portal.model.Issue;
import com.project.portal.model.User;
import com.project.portal.repository.DiscussionRepository;
import com.project.portal.repository.IssueRepository;
import com.project.portal.repository.UserRepository;

import java.util.Optional;

@Controller
@SessionAttributes({"name", "role"})
public class PortalController {

    @Autowired
    private IssueRepository repo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private DiscussionRepository discussionRepo;

    // ---------------- HOME / LOGIN ----------------
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage(Model model,
                           @RequestParam(required = false) String success) {

        if (success != null) {
            model.addAttribute("success", "Registration Successful! Please login.");
        }

        return "index";
    }

    // ---------------- REGISTER ----------------
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String confirmPassword,
                               @RequestParam(required = false, defaultValue = "Citizen") String role,
                               @RequestParam(required = false) String phone,
                               @RequestParam(required = false) String address,
                               @RequestParam(required = false) String ward,
                               @RequestParam(required = false) String politicalParty,
                               @RequestParam(required = false) String department,
                               @RequestParam(required = false) String dob,
                               Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match!");
            return "register";
        }

        if (userRepo.existsByEmail(email)) {
            model.addAttribute("error", "Email already registered!");
            return "register";
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        user.setPhone(phone);
        user.setAddress(address);
        user.setWard(ward);
        user.setPoliticalParty(politicalParty);
        user.setDepartment(department);
        user.setDob(dob);

        userRepo.save(user);

        return "redirect:/?success=true";
    }

    // ---------------- LOGIN PROCESS ----------------
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        @RequestParam String role,
                        Model model) {

        Optional<User> userOpt = userRepo.findByEmail(email);

        if (userOpt.isPresent() &&
            userOpt.get().getPassword().equals(password)) {
            
            if (userOpt.get().getRole() != null && !userOpt.get().getRole().equalsIgnoreCase(role)) {
                model.addAttribute("error", "Role mismatch! Please select your correct role.");
                return "index";
            }

            model.addAttribute("name", userOpt.get().getName());
            model.addAttribute("role", role);

            return "redirect:/dashboard";
        }

        model.addAttribute("error", "Invalid email or password!");
        return "index";
    }

    // ---------------- DASHBOARD ----------------
    @GetMapping("/dashboard")
    public String dashboardPage(Model model) {

        long totalIssues = repo.count();

        long resolved = repo.findAll().stream()
                .filter(i -> i.getStatus().equalsIgnoreCase("Resolved"))
                .count();

        long updates = 0;       // later we connect DB
        long discussions = discussionRepo.count();

        model.addAttribute("totalIssues", totalIssues);
        model.addAttribute("resolved", resolved);
        model.addAttribute("updates", updates);
        model.addAttribute("discussions", discussions);
        
        model.addAttribute("issues", repo.findAll());

        return "dashboard";
    }

    @PostMapping("/dashboard")
    public String dashboardPost(Model model) {
        return dashboardPage(model);
    }

    // ---------------- LOGOUT ----------------
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }

    // ---------------- ISSUES ----------------
    @GetMapping("/issues")
    public String issuesPage(Model model) {

        model.addAttribute("issues", repo.findAll());

        return "issues";
    }

    // ---------------- ADD ISSUE PAGE ----------------
    @GetMapping("/add-issue")
    public String addIssuePage() {
        return "add-issue";
    }

    // ---------------- SAVE ISSUE ----------------
    @PostMapping("/save-issue")
    public String saveIssue(@RequestParam(required = false) Long id,
                            @RequestParam String title,
                            @RequestParam String description,
                            @RequestParam String status) {

        Issue issue;
        if (id != null) {
            issue = repo.findById(id).orElse(new Issue());
        } else {
            issue = new Issue();
        }
        
        issue.setTitle(title);
        issue.setDescription(description);
        issue.setStatus(status);

        repo.save(issue);

        return "redirect:/issues";
    }

    // ---------------- UPDATES ----------------
    @GetMapping("/updates")
    public String updatesPage() {
        return "updates";
    }

    // ---------------- DISCUSSIONS ----------------
    @GetMapping("/discussions")
    public String discussionsPage(Model model) {
        model.addAttribute("discussions", discussionRepo.findAllByOrderByCreatedAtDesc());
        return "discussions";
    }

    @PostMapping("/save-discussion")
    public String saveDiscussion(@RequestParam String topic,
                                 @RequestParam String content,
                                 @RequestParam String author,
                                 @RequestParam String role) {
        
        Discussion discussion = new Discussion();
        discussion.setTopic(topic);
        discussion.setContent(content);
        discussion.setAuthor(author);
        discussion.setRole(role);
        
        discussionRepo.save(discussion);
        
        return "redirect:/discussions";
    }
}