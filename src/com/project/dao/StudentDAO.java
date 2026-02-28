package com.project.dao;

public interface StudentDAO {

    void addStudent(int id, String name, String email,
                    int age, String mobile) throws Exception;

    void viewStudents() throws Exception;

    

    void deleteStudent(int id) throws Exception;

    void updateEmailByMobile(String mobileUpdate,
                             String newEmail) throws Exception;
}