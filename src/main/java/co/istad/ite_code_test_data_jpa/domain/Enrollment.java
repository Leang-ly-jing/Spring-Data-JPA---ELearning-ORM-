package co.istad.ite_code_test_data_jpa.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "enrollments")
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String paymentMethod;
    @Column(nullable = false)
    private Boolean paymentStatus;
    @Column(nullable = false)
    private LocalDateTime enrolledAt;
    @Column(nullable = false)
    private LocalDateTime paymentAt;

    @ManyToOne
    private Course course;

    @ManyToOne
    private StudentProfile student;
}