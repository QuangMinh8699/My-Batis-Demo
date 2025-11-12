package com.mybatis.demo.mapper;

import com.mybatis.demo.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {

    @Select("SELECT * FROM student")
    List<Student> findAll();

    @Select("SELECT * FROM student WHERE id = #{id}")
    Student findById(String id);

    @Insert("INSERT INTO student(id, name) VALUES(#{id}, #{name})")
    void insert(Student student);

    @Update("UPDATE student SET name = #{name} WHERE id = #{id}")
    void update(Student student);

    @Delete("DELETE FROM student WHERE id = #{id}")
    void delete(String id);
}
