package com.student.manager;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    // 1. 添加学生
    public boolean addStudent(Student student) {
        // 简单校验：学号不能重复
        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                return false; // 学号已存在
            }
        }
        students.add(student);
        return true;
    }

    // 2. 删除学生
    public boolean deleteStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return true;
            }
        }
        return false; // 未找到该学生
    }

    // 3. 修改学生信息
    public boolean updateStudent(String id, Student newStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.set(i, newStudent);
                return true;
            }
        }
        return false;
    }

    // 4. 查询所有学生
    public List<Student> getAllStudents() {
        return students;
    }

    // 5. 根据学号查询
    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }
}
