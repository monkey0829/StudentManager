package com.student.manager;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static StudentManager manager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====== 欢迎使用学生管理系统 ======");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("请输入您的选择: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: deleteStudent(); break;
                case 3: updateStudent(); break;
                case 4: queryAllStudents(); break;
                case 5: queryStudentById(); break;
                case 0:
                    running = false;
                    System.out.println("系统已退出，再见！");
                    break;
                default:
                    System.out.println("无效的选择，请重新输入！");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n[1] 添加学生");
        System.out.println("[2] 删除学生");
        System.out.println("[3] 修改学生");
        System.out.println("[4] 查询所有学生");
        System.out.println("[5] 按学号查询");
        System.out.println("[0] 退出系统");
    }

    // 添加逻辑
    private static void addStudent() {
        System.out.print("请输入学号: "); String id = scanner.nextLine();
        System.out.print("请输入姓名: "); String name = scanner.nextLine();
        System.out.print("请输入年龄: "); int age = getIntInput("");
        System.out.print("请输入性别: "); String gender = scanner.nextLine();

        Student student = new Student(id, name, age, gender);
        if (manager.addStudent(student)) {
            System.out.println("✅ 添加成功！");
        } else {
            System.out.println("❌ 添加失败，学号已存在！");
        }
    }

    // 删除逻辑
    private static void deleteStudent() {
        System.out.print("请输入要删除的学号: ");
        String id = scanner.nextLine();
        if (manager.deleteStudent(id)) {
            System.out.println("✅ 删除成功！");
        } else {
            System.out.println("❌ 删除失败，未找到该学号！");
        }
    }

    // 修改逻辑
    private static void updateStudent() {
        System.out.print("请输入要修改的学号: ");
        String id = scanner.nextLine();
        if (manager.getStudentById(id) == null) {
            System.out.println("❌ 未找到该学号！"); return;
        }
        System.out.print("请输入新姓名: "); String name = scanner.nextLine();
        System.out.print("请输入新年龄: "); int age = getIntInput("");
        System.out.print("请输入新性别: "); String gender = scanner.nextLine();

        Student newStudent = new Student(id, name, age, gender);
        if (manager.updateStudent(id, newStudent)) {
            System.out.println("✅ 修改成功！");
        }
    }

    // 查询所有
    private static void queryAllStudents() {
        List<Student> list = manager.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("暂无学生数据。"); return;
        }
        System.out.println("====== 学生列表 ======");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // 按学号查询
    private static void queryStudentById() {
        System.out.print("请输入要查询的学号: ");
        String id = scanner.nextLine();
        Student s = manager.getStudentById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("❌ 未找到该学号！");
        }
    }

    // 辅助方法：安全地获取整数输入，防止输入非数字报错
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("输入无效，请输入数字: ");
            scanner.next(); // 清除错误输入
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符
        return value;
    }
}
