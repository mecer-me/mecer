package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Collection {

    ArrayList<Student> student = new ArrayList<>();
    Scanner s = new Scanner(System.in);
    private int limit = 1;




    public void addStudent() {

        while (student.size() < limit) {
            System.out.println("please enter name");
            String name = s.nextLine();
            System.out.println("please enter id");
            String id = s.nextLine();
            System.out.println("please enter age");
            int age = s.nextInt();
            System.out.println("please enter grade");
            int grade = s.nextInt();
            s.nextLine();

            student.add(new Student(name, id, age, grade));
            System.out.println("student added successful");

            displayStudents();

            if (student.size() > limit) {
                System.out.println("student has reached it limit ");
                break;
            }
        }
    }

    public void removeStudent(){
        System.out.println("remove student");
        String id = s.nextLine();
        boolean removed = student.removeIf(s -> s.getId().equals(id));

        displayStudents();
    }

    public void editStudent(){
        System.out.println("edit the student information");
        System.out.println("enter id number");
         String idedit = s.nextLine();

         boolean found = false;
         for(Student z : student) {
             if (z.getId() == idedit) {
                 System.out.println("please enter name");
                 String newname = s.nextLine();
                 System.out.println("please enter age");
                 int newage = s.nextInt();
                 System.out.println("please enter grade");
                 int newgrade = s.nextInt();

                 z.setName(newname);
                 z.setAge(newage);
                 z.setGrade(newgrade);

                 found = true;
                 break;
             }
         }
             if(!found){
                 System.out.println("id not found " + idedit);
             }else{
                 System.out.println("student edited");
             }
             for(Student z : student){
                 System.out.println(z);
             }
         }


            public void displayStudents(){
                if(student.isEmpty()){
                    System.out.println("the list is emplty no student");
                    return;
                }
                for(Student z : student){
                    z.display();
                }
            }



    }






