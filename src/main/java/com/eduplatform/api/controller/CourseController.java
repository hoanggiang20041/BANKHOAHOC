package com.eduplatform.api.controller;

import com.eduplatform.api.model.Course;
import com.eduplatform.api.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable String id) {
        return courseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable String id, @RequestBody Course courseDetails) {
        return courseRepository.findById(id).map(course -> {
            course.setTitle(courseDetails.getTitle());
            course.setInstructor(courseDetails.getInstructor());
            course.setThumbnail(courseDetails.getThumbnail());
            course.setCategory(courseDetails.getCategory());
            course.setRating(courseDetails.getRating());
            course.setReviews(courseDetails.getReviews());
            course.setPrice(courseDetails.getPrice());
            course.setOriginalPrice(courseDetails.getOriginalPrice());
            course.setProgress(courseDetails.getProgress());
            course.setTotalLessons(courseDetails.getTotalLessons());
            course.setCompletedLessons(courseDetails.getCompletedLessons());
            Course updatedCourse = courseRepository.save(course);
            return ResponseEntity.ok(updatedCourse);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
