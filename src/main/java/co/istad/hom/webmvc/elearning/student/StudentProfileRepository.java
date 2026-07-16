package co.istad.hom.webmvc.elearning.student;

import co.istad.hom.webmvc.elearning.student.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository
        extends JpaRepository<StudentProfile, String> {
}