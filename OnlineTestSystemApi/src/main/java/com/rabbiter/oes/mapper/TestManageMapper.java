package com.rabbiter.oes.mapper;

import com.rabbiter.oes.entity.TestManage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Delete;

@Mapper
public interface TestManageMapper {

    @Select("select * from test_manage")
    Page<TestManage> findAll(Page page);

    @Select("select * from test_manage where testCode = #{testCode}")
    TestManage findById(Integer testCode);

    @Delete("delete from test_manage where testCode = #{testCode}")
    int delete(Integer testCode);

    @Update("update test_manage set description = #{description},source = #{source},paperId = #{paperId}," +
            "testDate = #{testDate},totalTime = #{totalTime},grade = #{grade},term = #{term}," +
            "major = #{major},institute = #{institute},totalScore = #{totalScore}," +
            "type = #{type},tips = #{tips} where testCode = #{testCode}")
    int update(TestManage testmanage);

    @Options(useGeneratedKeys = true,keyProperty = "testCode")
    @Insert("insert into test_manage(description,source,paperId,testDate,totalTime,grade,term,major,institute,totalScore,type,tips)" +
            " values(#{description},#{source},#{paperId},#{testDate},#{totalTime},#{grade},#{term},#{major},#{institute},#{totalScore},#{type},#{tips})")
    int add(TestManage testmanage);

    @Select("select paperId from test_manage order by paperId desc limit 1")
    TestManage findOnlyPaperId();

}
