package ra.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.Course;

public interface ICourseRepository extends JpaRepository<Course,Long> {
}
