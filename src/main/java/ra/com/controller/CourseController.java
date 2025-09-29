package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.com.dto.CourseDto;
import ra.com.model.Course;
import ra.com.service.CourseService;

@RestController
@RequestMapping("/admin/course")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<Page<Course>> findAll(@RequestParam(name = "page", defaultValue = "0")int page,
                                                @RequestParam(name = "size", defaultValue = "3")int size){
        return new ResponseEntity<>(courseService.findAll(PageRequest.of(page,size)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Course> save(@RequestBody CourseDto courseDto){
        return new ResponseEntity<>(courseService.save(courseDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable long id,@RequestBody CourseDto courseDto){
        return courseService.update(courseDto,id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        return courseService.delete(id);
    }
}
