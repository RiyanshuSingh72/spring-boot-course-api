package com.restspring.anshu.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restspring.anshu.entities.Course;

//@Repository is not mandatory for JpaRepository, Spring detects it automatically

public interface CourseDao extends JpaRepository<Course, Long> {

}