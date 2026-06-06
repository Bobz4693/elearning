package co.istad.hom.webmvc.elearning.course;

import co.istad.hom.webmvc.elearning.course.Course;
import co.istad.hom.webmvc.elearning.course.dto.CourseResponse;
import co.istad.hom.webmvc.elearning.course.dto.CreateCourseRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course mapCreateCourseRequestToCourse(CreateCourseRequest createCourseRequest);

    CourseResponse mapCourseToCourseResponse(Course course);

}