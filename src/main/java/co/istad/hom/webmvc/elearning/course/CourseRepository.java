package co.istad.hom.webmvc.elearning.course;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    boolean existsBySlug(String slug);

    // use named query
    List<Course> allCourses();
    Course byId(Integer id);
}