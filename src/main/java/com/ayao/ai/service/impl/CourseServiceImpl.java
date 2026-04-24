package com.ayao.ai.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ayao.ai.entity.po.Course;
import com.ayao.ai.service.CourseService;
import com.ayao.ai.mapper.CourseMapper;
import org.springframework.stereotype.Service;

/**
* @author Cherie
* @description 针对表【course(学科表)】的数据库操作Service实现
* @createDate 2026-04-23 23:40:42
*/
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course>
    implements CourseService{

}




