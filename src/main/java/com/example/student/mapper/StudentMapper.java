package com.example.student.mapper;

import com.example.student.model.entity.StudentDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<StudentDO> selectPage(@Param("offset") int offset, @Param("limit") int limit);

    long countAll();

    int insert(StudentDO entity);

    int updateById(StudentDO entity);
}