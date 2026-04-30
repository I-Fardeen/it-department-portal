package online.fardeenkhan.store;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;



@Entity
public class StudentRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "College name is required")
    @Size(max = 100, message = "College name must not exceed 100 characters")
    private String collegeName;

    @NotBlank(message = "Course is required")
    @Size(max = 100, message = "Course name must not exceed 100 characters")
    private String course;

    @NotBlank(message = "Branch is required")
    @Size(max = 100, message = "Branch name must not exceed 100 characters")
    private String branch;

    @NotBlank(message = "Academic year is required")
    @Size(max = 50, message = "Academic year must not exceed 50 characters")
    private String academicYear;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @Pattern(regexp = "^[0-9+\\-() ]*$", message = "Phone number can only contain digits, spaces, and symbols like +, -, (, )")
    @NotBlank(message = "Phone number is required")
    @Size(max = 20, message = "Phone number must not exceed 20 characters")
    private String phoneNo;

    @NotBlank(message = "Selected event is required")
    @Size(max = 100, message = "Selected event must not exceed 100 characters")
    private String selectedEvent;


    public StudentRegistration() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    public String getSelectedEvent() { return selectedEvent; }
    public void setSelectedEvent(String selectedEvent) { this.selectedEvent = selectedEvent; }
}