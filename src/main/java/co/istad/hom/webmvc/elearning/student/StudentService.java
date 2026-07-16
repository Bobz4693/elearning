package co.istad.hom.webmvc.elearning.student;


import co.istad.hom.webmvc.elearning.student.dto.StudentProfileResponse;
import co.istad.hom.webmvc.elearning.student.dto.UpdateStudentProfileRequest;

public interface StudentService {

    StudentProfileResponse me();

    StudentProfileResponse updateProfile(UpdateStudentProfileRequest updateStudentProfileRequest);
}