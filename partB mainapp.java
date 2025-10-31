package com.example.hibernate;

public class MainApp {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();

        dao.saveStudent(new Student("Nirmal", "nirmal@example.com"));
        dao.saveStudent(new Student("Tammana", "tammana@example.com"));

        dao.getAllStudents().forEach(s ->
            System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail())
        );

        dao.updateStudent(1, "updated@example.com");
        dao.deleteStudent(2);
    }
}
