package com.restspring.anshu.services;

import java.util.List;

import com.restspring.anshu.entities.Course;


// @Service is not required here because it's just an interface
public interface CourseServices {

    List<Course> getCourses();

    Course getCourse(Long courseId);

    Course addCourse(Course course);

    Course updateCourse(Course course);

    void deleteCourse(Long courseId);
}
