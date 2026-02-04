package com.hibernate;

import com.hibernate.entities.Student;
import com.hibernate.util.HIbernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//        Student student = new Student();
//        student.setId(1);
//        student.setName("Aayush");
//        student.setAge(22);

        Session session = HIbernateUtil
                .getSessionFactory()
                .openSession();

        Student student = session.load(Student.class,1);
        session.close();

        if(student != null){
            System.out.println(student.getName());
            System.out.println(student.getAge());
        }
        else{
            System.out.println("Student Not found");
        }
    }
}
