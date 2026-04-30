package online.fardeenkhan.store;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CourseModule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String moduleName;
    private String keyTopic;
    public CourseModule() {} 

    public CourseModule(String moduleName, String keyTopic) {
        this.moduleName = moduleName;
        this.keyTopic = keyTopic;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    
    public String getKeyTopic() { return keyTopic; }
    public void setKeyTopic(String keyTopic) { this.keyTopic = keyTopic; }
}