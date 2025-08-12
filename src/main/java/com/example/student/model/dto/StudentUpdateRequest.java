package com.example.student.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(name = "StudentUpdateRequest", description = "更新学生请求")
public class StudentUpdateRequest {

    @Size(max = 100)
    @Schema(description = "名字", example = "李四")
    private String name;

    @Schema(description = "性别", example = "2")
    private Integer sex;

    @Schema(description = "出生日期", example = "2006-09-01 08:00:00")
    private LocalDateTime birthday;

    @Size(max = 255)
    @Schema(description = "简介", example = "高二学生")
    private String description;

    @Size(max = 64)
    @Schema(description = "更新者", example = "editor")
    private String updater;
}