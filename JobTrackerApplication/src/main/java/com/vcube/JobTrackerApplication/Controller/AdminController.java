package com.vcube.JobTrackerApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vcube.JobTrackerApplication.model.JobApplication;
import com.vcube.JobTrackerApplication.model.Users;
import com.vcube.JobTrackerApplication.service.ApplicationService;
import com.vcube.JobTrackerApplication.service.JobService;
import com.vcube.JobTrackerApplication.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    // ================= DASHBOARD =================

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("totalUsers",
                userService.countAllUsers());

        model.addAttribute("totalJobs",
                jobService.countAllJobs());

        model.addAttribute("totalApplications",
                applicationService.countAllApplications());

        model.addAttribute("pendingCount", 0);
        model.addAttribute("interviewCount", 0);
        model.addAttribute("offerCount", 0);
        model.addAttribute("rejectedCount", 0);

        model.addAttribute("recentApplications",
                applicationService.getAllApplications()
                        .stream()
                        .limit(5)
                        .toList());

        return "admindashboard";
    }

    // ================= APPLICATIONS =================

    @GetMapping("/applications")
    public String listApplications(Model model) {

        List<JobApplication> applications =
                applicationService.getAllApplications();

        model.addAttribute("applications", applications);

        model.addAttribute("statuses",
                applicationService.getAllStatuses());

        model.addAttribute("totalCount",
                applicationService.countAllApplications());

        return "admin/admin-applications";
    }

    @GetMapping("/applications/{id}")
    public String viewDetail(@PathVariable Long id,
                             Model model) {

        JobApplication application = applicationService.getById(id);

        System.out.println("================================");
        System.out.println("Application Id : " + application.getId());

        if (application.getUser() == null) {
            System.out.println("User is NULL");
        } else {
            System.out.println("User Id : " + application.getUser().getId());
            System.out.println("Username : " + application.getUser().getUsername());
            System.out.println("Email : " + application.getUser().getEmail());
        }

        if (application.getJob() == null) {
            System.out.println("Job is NULL");
        } else {
            System.out.println("Job Id : " + application.getJob().getId());
            System.out.println("Job Title : " + application.getJob().getTitle());
            System.out.println("Company : " + application.getJob().getCompany());
        }

        if (application.getStatus() == null) {
            System.out.println("Status is NULL");
        } else {
            System.out.println("Status : " + application.getStatus().getName());
        }

        System.out.println("================================");

        model.addAttribute("application", application);

        model.addAttribute("statuses",
                applicationService.getAllStatuses());

        return "admin/detail";
    }

    @PostMapping("/applications/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam Long statusId,
                               RedirectAttributes ra) {

        applicationService.updateStatus(id, statusId);

        ra.addFlashAttribute("successMessage",
                "Status updated successfully!");

        return "redirect:/admin/applications/" + id;
    }

    @PostMapping("/applications/{id}/delete")
    public String deleteApplication(@PathVariable Long id,
                                    RedirectAttributes ra) {

        applicationService.deleteApplication(id);

        ra.addFlashAttribute("successMessage",
                "Application deleted successfully!");

        return "redirect:/admin/applications";
    }

    // ================= USERS =================

    @GetMapping("/users")
    public String manageUsers(Model model) {

        model.addAttribute("users",
                userService.getAllUsers());

        return "admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String editUser(@PathVariable Long id,
                           Model model) {

        Users user = userService.getUserById(id);

        if (user == null) {
            return "redirect:/admin/users";
        }

        model.addAttribute("user", user);

        return "admin/edit-user";
    }

    @PostMapping("/users/update")
    public String updateUser(@ModelAttribute Users user,
                             RedirectAttributes ra) {

        userService.saveUser(user);

        ra.addFlashAttribute("successMessage",
                "User updated successfully!");

        return "redirect:/admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                             RedirectAttributes ra) {

        userService.deleteUser(id);

        ra.addFlashAttribute("successMessage",
                "User deleted successfully!");

        return "redirect:/admin/users";
    }
} 	