package com.example.student.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(name = "StudentCreateRequest", description = "创建学生请求")
public class StudentCreateRequest {

    @NotBlank
    @Size(max = 100)
    @Schema(description = "名字", example = "张三")
    private String name;

    @NotNull
    @Schema(description = "性别", example = "1")
    private Integer sex;

    @NotNull
    @Schema(description = "出生日期", example = "2005-09-01 08:00:00")
    private LocalDateTime birthday;

    @NotBlank
    @Size(max = 255)
    @Schema(description = "简介", example = "高一学生")
    private String description;

    @Size(max = 64)
    @Schema(description = "创建者", example = "admin")
    private String creator;

    @Schema(description = "租户编号", example = "0", defaultValue = "0")
    private Long tenantId;
}