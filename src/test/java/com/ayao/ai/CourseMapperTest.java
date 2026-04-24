package com.ayao.ai;

import com.ayao.ai.entity.po.Course;
import com.ayao.ai.entity.po.CourseReservation;
import com.ayao.ai.entity.po.School;
import com.ayao.ai.mapper.CourseMapper;
import com.ayao.ai.mapper.CourseReservationMapper;
import com.ayao.ai.mapper.SchoolMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@MapperScan("com.ayao.ai.mapper")
@Transactional  // 测试结束自动回滚，不污染数据库
class CourseMapperTest {

    @Resource
    private CourseMapper courseMapper;

    @Resource
    private SchoolMapper schoolMapper;

    @Resource
    private CourseReservationMapper reservationMapper;

    @Test
    void testSelectByCondition() {
        // 条件查询：查找类型为“编程”的课程
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Course::getType, "编程");

        List<Course> courses = courseMapper.selectList(wrapper);
        System.out.println("查询结果数: " + courses.size());
        courses.forEach(System.out::println);
    }

    @Test
    void testSelectAllSchools() {
        List<School> schools = schoolMapper.selectList(null);
        System.out.println("校区数量: " + schools.size());
        schools.forEach(System.out::println);
    }

    @Test
    void testInsertReservation() {
        CourseReservation reservation = new CourseReservation();
        reservation.setCourse("新媒体运营");
        reservation.setStudentName("测试用户");
        reservation.setContactInfo("13800138000");
        reservation.setSchool("广东校区");
        reservation.setRemark("测试预约");

        int rows = reservationMapper.insert(reservation);

        // 断言插入成功
        assertEquals(1, rows);
        // 验证自增ID是否正确赋值
        assertNotNull(reservation.getId());
        System.out.println("新插入记录的ID: " + reservation.getId());
    }
}