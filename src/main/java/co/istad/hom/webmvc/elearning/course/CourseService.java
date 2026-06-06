package co.istad.hom.webmvc.elearning.course;

import co.istad.hom.webmvc.elearning.course.dto.CourseResponse;
import co.istad.hom.webmvc.elearning.course.dto.CreateCourseRequest;
import org.springframework.security.oauth2.jwt.Jwt;

public interface CourseService {

    // Create a new course
    CourseResponse createCourse(CreateCourseRequest createCourseRequest, Jwt jwt);

}