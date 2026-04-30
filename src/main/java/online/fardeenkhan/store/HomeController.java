package online.fardeenkhan.store;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    private final CourseModuleRepository courseModuleRepository;

    @Autowired
    public HomeController(CourseModuleRepository courseModuleRepository) {
        this.courseModuleRepository = courseModuleRepository;
    }

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${app.random_value_seed}")
    private int randSeed;

    @RequestMapping("/")
    public String index(Model model)
    {
        System.out.println("My Application Name is "+applicationName);
        System.out.println("Value of RandSeed is "+randSeed);
        model.addAttribute("applicationName", applicationName);
        model.addAttribute("randSeed", randSeed);
        model.addAttribute("welcomeMessage","Welcome to the Dynamic IT Department Portal");
        return "index.html";
    }

    @RequestMapping("/about")
    public String showAbout(Model model)
    {
        List<String> researchAreas = Arrays.asList("Artificial Intelligence and Machine Learning", "Cybersecurity and Data Privacy", "Cloud Computing and DevOps");
        model.addAttribute("departmentName","Information Technology Department");
        model.addAttribute("description","The IT department is responsible for managing and maintaining the organization's technology infrastructure, including hardware, software, networks, and data. They provide technical support to employees, ensure cybersecurity measures are in place, and implement new technologies to improve efficiency and productivity.");
        model.addAttribute("researchAreas", researchAreas);
        System.out.println("Someone visited the about page");
        return "about.html";
    }

    @RequestMapping("/courses")
    public String showCourses(Model model)
    {
        List<CourseModule> courseModules = courseModuleRepository.findAll();
        // List<String> javaTopics = Arrays.asList(
        //     "Memory management and Garbage Collection", 
        //     "Static variables and methods", 
        //     "Practical applications of Interfaces"
        // );
        // List<String> pythonTopics = Arrays.asList(
        //     "Python data structures and algorithms", 
        //     "Python libraries for data science", 
        //     "Python web development with Django"
        // );
        // model.addAttribute("courseName", "Advanced Java Masterclass");
        // model.addAttribute("javaTopics", javaTopics);
        // model.addAttribute("courseName2", "Python for Data Science");
        // model.addAttribute("pythonTopics", pythonTopics);
        model.addAttribute("courseName", "IT Department Course Modules");
        model.addAttribute("courses",courseModules);
        System.out.println("Someone visited the courses page");
        return "courses.html";
    }

    @RequestMapping("/addCourse")
    public String showCourseForm(Model model)
    {
        model.addAttribute("newCourse", new CourseModule());
        return "addCourse";
    }

    @PostMapping("/addCourse")
    public String addCourse(@ModelAttribute("newCourse") CourseModule courseModule)
    {
        courseModuleRepository.save(courseModule);
        return "redirect:/courses";
    }

    @PostMapping("/deleteCourse/{courseId}")
    public String deleteCourse(@PathVariable("courseId") Long courseId)
    {
        courseModuleRepository.deleteById(courseId);
        return "redirect:/courses";
    }

    @RequestMapping("/editCourse/{courseId}")
    public String showEditCourseForm(@PathVariable("courseId") Long courseId, Model model)
    {
        CourseModule courseModule = courseModuleRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Invalid course Id: " + courseId));
        model.addAttribute("courseToEdit", courseModule);
        return "editCourse";
    }

    @PostMapping("/editCourse/{courseId}")
    public String editCourse(@PathVariable("courseId") Long courseId, @ModelAttribute("course") CourseModule courseModule)
    {
        courseModule.setId(courseId);
        courseModuleRepository.save(courseModule);
        return "redirect:/courses";
    }
}
