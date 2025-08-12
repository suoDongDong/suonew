package com.example.student.service.impl;

import com.example.student.mapper.StudentMapper;
import com.example.student.model.dto.StudentCreateRequest;
import com.example.student.model.dto.StudentUpdateRequest;
import com.example.student.model.entity.Student;
import com.example.student.model.vo.PageResult;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    @Override
    public PageResult<Student> page(int pageNo, int pageSize) {
        int safePageNo = Math.max(pageNo, 1);
        int safePageSize = Math.max(pageSize, 1);
        int offset = (safePageNo - 1) * safePageSize;
        long total = studentMapper.countAll();
        List<Student> list = total > 0 ? studentMapper.selectPage(offset, safePageSize) : List.of();
        return new PageResult<>(total, list, safePageNo, safePageSize);
    }

    @Override
    public Long create(StudentCreateRequest request) {
        Student entity = new Student();
        entity.setName(request.getName());
        entity.setSex(request.getSex());
        entity.setBirthday(request.getBirthday());
        entity.setDescription(request.getDescription());
        entity.setCreator(StringUtils.hasText(request.getCreator()) ? request.getCreator() : "");
        entity.setTenantId(request.getTenantId() == null ? 0L : request.getTenantId());
        studentMapper.insert(entity);
        return entity.getId();
    }

    @Override
    public boolean update(Long id, StudentUpdateRequest request) {
        Student entity = new Student();
        entity.setId(id);
        entity.setName(request.getName());
        entity.setSex(request.getSex());
        entity.setBirthday(request.getBirthday());
        entity.setDescription(request.getDescription());
        if (StringUtils.hasText(request.getUpdater())) {
            entity.setUpdater(request.getUpdater());
        }
        return studentMapper.updateById(entity) > 0;
    }
}