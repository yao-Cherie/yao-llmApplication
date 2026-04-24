package com.ayao.ai.tools;

import com.ayao.ai.entity.po.Course;
import com.ayao.ai.entity.po.CourseReservation;
import com.ayao.ai.entity.po.School;
import com.ayao.ai.entity.query.CourseQuery;
import com.ayao.ai.service.CourseReservationService;
import com.ayao.ai.service.CourseService;
import com.ayao.ai.service.SchoolService;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class CourseTools {

    private final CourseService courseService;

    private final SchoolService schoolService;

    private final CourseReservationService reservationService;

    /**
     * 根据条件筛选和查询课程
     *
     * @param query 课程查询条件
     * @return 课程列表
     */
    @Tool(description = "根据条件查询课程")
    public List<Course> QueryCourse(@ToolParam(description = "课程查询条件", required = false) CourseQuery query) {
        if (query == null) {
            return courseService.list();
        }

        QueryChainWrapper<Course> wrapper = courseService.query()
                .eq(query.getType() != null, "type", query.getType())  //type = ''
                .le(query.getEdu() != null, "edu", query.getEdu());//edu <= 3
        if(query.getSorts() != null && !query.getSorts().isEmpty()){
            for (CourseQuery.Sort sort : query.getSorts()) {
                wrapper.orderBy(true, sort.getAsc(), sort.getField());  //排序
            }
        }
        return wrapper.list();
    }

    /**
     * 查询校区列表
      * @return 校区列表
     */
    @Tool(description = "查询所有校区")
    //TODO:school表增加学科字段，可以根据上面的课程查询校区
    public List<School> QuerySchool() {
        return schoolService.list();
    }

    /**
     * 新增试听预约单
     */
    @Tool(description = "新增试听预约单，返回预约单号")
    public Integer CreateCourseReservation(
            @ToolParam(description = "预约人姓名") String studentName,
            @ToolParam(description = "预约人手机号") String contactInfo,
            @ToolParam(description = "预约校区") String school,
            @ToolParam(description = "预约课程") String course,
            @ToolParam(description = "备注", required = false) String remark) {

        CourseReservation courseReservation = new CourseReservation();

        courseReservation.setStudentName(studentName);
        courseReservation.setContactInfo(contactInfo);
        courseReservation.setSchool(school);
        courseReservation.setCourse(course);
        courseReservation.setRemark(remark);

        reservationService.save(courseReservation);

        return courseReservation.getId();

    }


}
