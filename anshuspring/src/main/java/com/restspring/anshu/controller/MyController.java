package com.restspring.anshu.controller;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.restspring.anshu.entities.Course;
import com.restspring.anshu.services.CourseServices;


// @RestController is used to create RESTful web services
@RestController
@RequestMapping("/api")
public class MyController {

   
    @Autowired
    private CourseServices courseService;

    // @GetMapping is used to handle GET requests
    @GetMapping("/courses/all")
    public List<Course> getCourses() {
        return this.courseService.getCourses();
    }

    @GetMapping("/courses/{courseId}")
    public Course getCourse(@PathVariable String courseId) {
        return this.courseService.getCourse(Long.parseLong(courseId));
    }

   
    @PostMapping("/courses/add")
    public Course addCourse(@RequestBody Course course) {
        return this.courseService.addCourse(course);
    }

   
    @PutMapping("/courses")
    public Course updateCourse(@RequestBody Course course) {
        return this.courseService.updateCourse(course);
    }

   
    @DeleteMapping("/courses/{courseId}")
    public String deleteCourse(@PathVariable String courseId) {
        this.courseService.deleteCourse(Long.parseLong(courseId));
        return "Course deleted successfully";
    }
}
