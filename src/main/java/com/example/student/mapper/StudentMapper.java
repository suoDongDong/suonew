package com.example.student.mapper;

import com.example.student.model.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> selectPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    long countAll();

    int insert(Student student);

    int updateById(Student student);
}