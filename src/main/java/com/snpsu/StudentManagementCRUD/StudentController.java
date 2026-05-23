package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    private final StudentService service;
    // class is being used to use methods
    public StudentController(StudentService service){
        this.service=service;
    }
    // All the HTML files are shown by string methods
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("students",service.getAll());
        // All students are objects
        model.addAttribute("student",new Student());
        return "index"; // We should have a file called index.html
    }

    // To save student to DB
    @PostMapping("/save")
    public String save(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/"; // Display to homepage only
    }

    // To edit student data in DB
    @GetMapping("/edit/{id}")
    // @PathVariable to modify something in spring, we shd use
    public String editStudent(@PathVariable Long id, Model model){
        Student student= service.getById(id);
        model.addAttribute("student",student);
        return "edit"; // This will open the edit.html file
    }

    // To update the edited data
    @PostMapping("/update")
    public String update(@ModelAttribute Student student){
        service.save(student);
        return "redirect:/"; // After updating, go to homepage
    }

    // To delete the edited data
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model){
        service.delete(id);
        return "redirect:/"; // After deleting, go to homepage
    }
}
