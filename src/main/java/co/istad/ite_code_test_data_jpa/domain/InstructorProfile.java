package co.istad.ite_code_test_data_jpa.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "instructor_profiles")
@Getter
@Setter
@NoArgsConstructor
public class InstructorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false)
    private String biography;
    @Column(nullable = false)
    private String facebookLink;
    @Column(nullable = false)
    private String githubLink;
    @Column(nullable = false)
    private String jobTitle;
    @Column(nullable = false)
    private String phoneNumber;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;
}
