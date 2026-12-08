package in.student.entity;

import java.time.Instant;
import java.util.List;

import in.student.enums.CourseStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "courses")
public class Course {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "course_name" , nullable = false , length = 100)
	private String courseName;
	
	@Column(name  = "course_code" , nullable = false , length = 20 , unique = true)
	private String courseCode;

	@Column(length = 500)
	private String description;
	
	@Column(name = "duration_in_months")
	private Integer durationInMonths;
	
	@Column(nullable = false , precision = 10 , scale = 2)
	private Double fees;
	
	@Column(name = "max_students" , nullable = false)
	private Integer maxStudents;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false , length = 10)
	private CourseStatus status;
	
	@Column(name = "created_at" , nullable = false , updatable = false)
	private Instant createdAt;
	
	@Column(name = "updated_at" , nullable = false)
	private Instant updatedAt;
	
	@OneToMany(fetch = FetchType.LAZY , mappedBy = "course")
	private List<Enrollment> enrollments;
	
	@PrePersist
	protected void onCreate() {
		Instant now = Instant.now();
		createdAt = now;
		updatedAt = now;
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = Instant.now();
	}
}
