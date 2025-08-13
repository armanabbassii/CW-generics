package repository.impl;

import DBUtil.DBUtil;
import base.repository.BaseRepository;
import base.repository.impl.BaseRepositoryImpl;
import model.Student;
import repository.StudentRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepositoryImpl extends BaseRepositoryImpl <Student,Integer> implements StudentRepository{

    DBUtil dbUtil = new DBUtil();


    @Override
    public String getTableName() {
        return "student";
    }

    @Override
    public void save(Student student) {
        String sql = "insert into " + getTableName() + " (name, email, age) values (?,?,?)";
        dbUtil.updateQuery(sql, student.getName(), student.getEmail(), student.getAge());
        System.out.println("save execute correctly");
    }

    @Override
    public void update(Student student) {
    }




}
