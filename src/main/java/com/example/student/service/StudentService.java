package com.example.student.service;

import com.example.student.model.entity.Student;
import com.example.student.model.dto.StudentCreateRequest;
import com.example.student.model.dto.StudentUpdateRequest;
import com.example.student.model.vo.PageResult;

public interface StudentService {

    PageResult<Student> page(int pageNo, int pageSize);

    Long create(StudentCreateRequest request);

    boolean update(Long id, StudentUpdateRequest request);
}