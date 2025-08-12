package com.example.student.model.vo;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "PageResult", description = "分页结果")
public class PageResult<T> {
    @Schema(description = "总条数")
    private long total;

    @ArraySchema(arraySchema = @Schema(description = "数据列表"))
    private List<T> list;

    @Schema(description = "当前页码")
    private int pageNo;

    @Schema(description = "每页大小")
    private int pageSize;
}