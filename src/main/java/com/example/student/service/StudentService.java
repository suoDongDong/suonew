package com.example.student.service;

import com.example.student.model.request.StudentCreateRequest;
import com.example.student.model.request.StudentUpdateRequest;
import com.example.student.model.response.PageResult;
import com.example.student.model.response.StudentVO;

public interface StudentService {

    PageResult<StudentVO> pageStudents(int pageNo, int pageSize);

    Long createStudent(StudentCreateRequest request);

    void updateStudent(Long id, StudentUpdateRequest request);
}