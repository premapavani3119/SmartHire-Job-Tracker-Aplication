package com.vcube.JobTrackerApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vcube.JobTrackerApplication.model.Job;
import com.vcube.JobTrackerApplication.service.JobService;

@Controller
@RequestMapping("/admin/jobs")
public class AdminJobController {

    @Autowired
    private JobService jobService;

    // VIEW ALL JOBS
    @GetMapping
    public String viewJobs(Model model) {

        model.addAttribute("jobs", jobService.getAllJobs());

        return "admin/jobs";
    }

    // OPEN ADD JOB FORM
    @GetMapping("/add")
    public String addJobForm(Model model) {

        model.addAttribute("job", new Job());

        return "admin/job-form";
    }

    // SAVE OR UPDATE JOB
    @PostMapping("/save")
    public String saveJob(@ModelAttribute Job job,
                          RedirectAttributes ra) {

        jobService.save(job);

        ra.addFlashAttribute("success",
                "Job saved successfully!");

        return "redirect:/admin/jobs";
    }

    // EDIT JOB
   
    @GetMapping("/edit/{id}")
    public String editJob(@PathVariable Long id, Model model) {

        Object job = jobService.getById(id);

        model.addAttribute("job", job);

        return "admin/job-form";
    }

    // DELETE JOB
    @PostMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id,
                            RedirectAttributes ra) {

        jobService.deleteJob(id);

        ra.addFlashAttribute("success",
                "Job deleted successfully!");

        return "redirect:/admin/jobs";
    }
}