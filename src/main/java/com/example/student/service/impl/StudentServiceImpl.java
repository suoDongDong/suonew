package com.example.student.service.impl;

import com.example.student.mapper.StudentMapper;
import com.example.student.model.entity.StudentDO;
import com.example.student.model.request.StudentCreateRequest;
import com.example.student.model.request.StudentUpdateRequest;
import com.example.student.model.response.PageResult;
import com.example.student.model.response.StudentVO;
import com.example.student.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public PageResult<StudentVO> pageStudents(int pageNo, int pageSize) {
        int safePageNo = Math.max(pageNo, 1);
        int safePageSize = Math.max(Math.min(pageSize, 200), 1);
        int offset = (safePageNo - 1) * safePageSize;

        List<StudentDO> dataList = studentMapper.selectPage(offset, safePageSize);
        long total = studentMapper.countAll();

        List<StudentVO> voList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(dataList)) {
            for (StudentDO student : dataList) {
                voList.add(toVO(student));
            }
        }
        return new PageResult<>(total, safePageNo, safePageSize, voList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStudent(StudentCreateRequest request) {
        StudentDO entity = new StudentDO();
        entity.setName(request.getName());
        entity.setSex(request.getSex());
        entity.setBirthday(request.getBirthday());
        entity.setDescription(request.getDescription());
        entity.setCreator(request.getCreator());
        entity.setUpdater(request.getCreator());
        entity.setDeleted(false);
        entity.setTenantId(request.getTenantId());

        int inserted = studentMapper.insert(entity);
        if (inserted != 1) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Insert failed");
        }
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStudent(Long id, StudentUpdateRequest request) {
        StudentDO entity = new StudentDO();
        entity.setId(id);
        entity.setName(request.getName());
        entity.setSex(request.getSex());
        entity.setBirthday(request.getBirthday());
        entity.setDescription(request.getDescription());
        entity.setUpdater(request.getUpdater());

        int updated = studentMapper.updateById(entity);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found: " + id);
        }
    }

    private StudentVO toVO(StudentDO entity) {
        StudentVO vo = new StudentVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setSex(entity.getSex());
        vo.setBirthday(entity.getBirthday());
        vo.setDescription(entity.getDescription());
        vo.setCreator(entity.getCreator());
        vo.setCreateTime(entity.getCreateTime());
        vo.setUpdater(entity.getUpdater());
        vo.setUpdateTime(entity.getUpdateTime());
        vo.setTenantId(entity.getTenantId());
        return vo;
    }
}