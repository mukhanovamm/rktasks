package iitu.rktask;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "student_profiles")
@Data
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;

    private String phone;

    private LocalDate birthDate;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    @JsonBackReference
    @ToString.Exclude
    private Student student;
}