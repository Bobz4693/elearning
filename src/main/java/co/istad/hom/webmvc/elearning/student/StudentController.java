package co.istad.hom.webmvc.elearning.student;


import co.istad.hom.webmvc.elearning.student.dto.StudentProfileResponse;
import co.istad.hom.webmvc.elearning.student.dto.UpdateStudentProfileRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // Get student logged in profile
    @GetMapping("/me")
    public StudentProfileResponse me() {
        return studentService.me();
    }

    @PatchMapping
    public StudentProfileResponse updateProfile(@RequestBody UpdateStudentProfileRequest updateStudentProfileRequest) {
        return studentService.updateProfile(updateStudentProfileRequest);
    }

}