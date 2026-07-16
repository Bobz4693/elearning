package co.istad.hom.webmvc.elearning;

import co.istad.hom.webmvc.elearning.course.Course;
import co.istad.hom.webmvc.elearning.course.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;

@EnableConfigurationProperties
@SpringBootApplication
@EnableJpaAuditing
public class ELearningApplication implements CommandLineRunner {
    public static void main(String[] args) {

            SpringApplication.run(ELearningApplication.class, args);
        }

        private CourseRepository courseRepository;

        @Autowired
        public void setCourseRepository(CourseRepository courseRepository) {
            this.courseRepository = courseRepository;
        }

        @Override
        public void run(String... args) throws Exception {
            List<Course> courses = courseRepository.allCourses();
            Course course = courseRepository.byId(2);

            courses.forEach(course1 -> IO.println(course1.getTitle()));

            //courses.forEach(course -> IO.print(course.getTitle()));
        }

    }