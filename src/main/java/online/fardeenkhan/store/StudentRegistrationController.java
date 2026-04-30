package online.fardeenkhan.store;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import java.util.List;

@Controller
public class StudentRegistrationController {
    
    private final StudentRegistrationRepository repository;

    public StudentRegistrationController(StudentRegistrationRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("studentRegistration", new StudentRegistration());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("studentRegistration") StudentRegistration studentRegistration, BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }
        repository.save(studentRegistration);
        return "redirect:/register?success";
    }

    
    @GetMapping("/admin/registrations")
    public String viewRegistrations(Model model) {
        
        List<StudentRegistration> allStudents = repository.findAll();
        
        
        model.addAttribute("registrations", allStudents);
        
        return "admin-registrations"; 
    }
}
