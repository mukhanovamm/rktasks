package iitu.rktask;

import iitu.rktask.Course;
import iitu.rktask.Student;
import iitu.rktask.StudentProfile;
import iitu.rktask.CourseRepository;
import iitu.rktask.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor  // Эта аннотация создает конструктор с final полями
public class StudentService {

    private final StudentRepository studentRepository;  // Добавьте final
    private final CourseRepository courseRepository;    // Добавьте final

    @Transactional
    public Student saveStudentWithProfile(Student student, StudentProfile profile) {
        student.setProfile(profile);
        return studentRepository.save(student);
    }

    @Transactional
    public Student assignStudentToCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.addCourse(course);
        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.getCourses().clear();
        studentRepository.delete(student);
    }

    public Student getStudentById(Long id) {  // этот метод теперь работает
        Student studentNotFound = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return studentNotFound;
    }
}