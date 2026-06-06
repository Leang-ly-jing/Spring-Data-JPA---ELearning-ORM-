package co.istad.ite_code_test_data_jpa.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "student_profiles")
@Getter
@Setter
@NoArgsConstructor
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    @Column(nullable = false)
    private String biography;
    @Column(nullable = false)
    private String facebook_link;
    @Column(nullable = false)
    private String github_link;
    @Column(nullable = false)
    private String major;
    @Column(nullable = false)
    private String phone_number;
    @Column(nullable = false)
    private String university;
    @OneToMany
    private List<Enrollment> enrollments;
}
