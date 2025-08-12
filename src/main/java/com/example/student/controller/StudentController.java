package com.example.student.controller;

import com.example.student.model.request.StudentCreateRequest;
import com.example.student.model.request.StudentUpdateRequest;
import com.example.student.model.response.PageResult;
import com.example.student.model.response.StudentVO;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@Tag(name = "学生接口")
@RestController
@RequestMapping(value = "/api/students", produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "分页查询学生列表")
    @GetMapping
    public PageResult<StudentVO> pageStudents(
            @Parameter(description = "页码(从1开始)") @RequestParam(defaultValue = "1") int pageNo,
            @Parameter(description = "每页大小") @RequestParam(defaultValue = "10") int pageSize
    ) {
        return studentService.pageStudents(pageNo, pageSize);
    }

    @Operation(summary = "新增学生")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public Long createStudent(@Valid @RequestBody StudentCreateRequest request) {
        return studentService.createStudent(request);
    }

    @Operation(summary = "编辑学生信息")
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void updateStudent(@PathVariable("id") Long id, @Valid @RequestBody StudentUpdateRequest request) {
        studentService.updateStudent(id, request);
    }
}