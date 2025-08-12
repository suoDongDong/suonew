package com.example.student.controller;

import com.example.student.model.dto.StudentCreateRequest;
import com.example.student.model.dto.StudentUpdateRequest;
import com.example.student.model.entity.Student;
import com.example.student.model.vo.PageResult;
import com.example.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Student API", description = "学生接口：分页、创建、编辑")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    @Operation(summary = "分页查询学生列表")
    public ResponseEntity<PageResult<Student>> page(
            @Parameter(description = "页码", example = "1") @RequestParam(defaultValue = "1") @Min(1) int pageNo,
            @Parameter(description = "每页大小", example = "10") @RequestParam(defaultValue = "10") @Min(1) int pageSize
    ) {
        return ResponseEntity.ok(studentService.page(pageNo, pageSize));
    }

    @PostMapping
    @Operation(summary = "新增学生")
    public ResponseEntity<Long> create(@Valid @RequestBody StudentCreateRequest request) {
        return ResponseEntity.ok(studentService.create(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "编辑学生信息")
    public ResponseEntity<Boolean> update(
            @Parameter(description = "学生ID", example = "1") @PathVariable("id") Long id,
            @Valid @RequestBody StudentUpdateRequest request
    ) {
        return ResponseEntity.ok(studentService.update(id, request));
    }
}