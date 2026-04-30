package online.fardeenkhan.store;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseSeeder {
    
    @Bean
    public CommandLineRunner seedDatabase(CourseModuleRepository courseModuleRepository) {
        return args -> {
            // Check if the database is already seeded
            if (courseModuleRepository.count() == 0) {
                // Seed the database with initial course modules
                CourseModule module1 = new CourseModule("Introduction to Java", "Learn the basics of Java programming");
                CourseModule module2 = new CourseModule("Advanced Java", "Dive deep into Java concepts");
                CourseModule module3 = new CourseModule("Spring Boot", "Build web applications with Spring Boot");

                courseModuleRepository.save(module1);
                courseModuleRepository.save(module2);
                courseModuleRepository.save(module3);

                System.out.println("Database seeded with initial course modules.");
            } else {
                System.out.println("Database already contains course modules. Skipping seeding.");
            }
        };
    }
}

