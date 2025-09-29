package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ra.com.dto.CourseDto;
import ra.com.model.Course;
import ra.com.repository.ICourseRepository;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private ICourseRepository iCourseRepository;

    //tim id
    Course findById(long id){
        return iCourseRepository.findById(id).orElse(null);
    }

    //dto -> entity
    Course convertToCourse(CourseDto courseDto){
        return Course
                .builder()
                .courseName(courseDto.getCourseName())
                .description(courseDto.getDescription())
                .duration(courseDto.getDuration())
                .build();
    }

    //Get
    public Page<Course> findAll(Pageable pageable){
        return iCourseRepository.findAll(pageable);
    }

    //Post
    public Course save(CourseDto courseDto){
        return iCourseRepository.save(convertToCourse(courseDto));
    }

    //Put

    public ResponseEntity<?> update(CourseDto courseDto, long id){
        Course course = findById(id);
        if(course!= null){
            course.setId(id);
            course.setCourseName(courseDto.getCourseName());
            course.setDescription(courseDto.getDescription());
            course.setDuration(courseDto.getDuration());
            return new ResponseEntity<>(iCourseRepository.save(course), HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //Delete
    public ResponseEntity<?> delete(long id){
        Course course = findById(id);
        if(course!= null){
            iCourseRepository.delete(course);
            return new ResponseEntity<>(HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
