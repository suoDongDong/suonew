package com.example.student.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Schema(description = "编辑学生请求")
public class StudentUpdateRequest {

    @Schema(description = "名字")
    @NotBlank
    @Size(max = 100)
    private String name;

    @Schema(description = "性别(0/1)")
    @NotNull
    @Min(0)
    @Max(9)
    private Integer sex;

    @Schema(description = "出生日期")
    @NotNull
    private LocalDateTime birthday;

    @Schema(description = "简介")
    @NotBlank
    @Size(max = 255)
    private String description;

    @Schema(description = "更新者")
    @Size(max = 64)
    private String updater;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public LocalDateTime getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDateTime birthday) {
        this.birthday = birthday;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUpdater() {
        return updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
    }
}