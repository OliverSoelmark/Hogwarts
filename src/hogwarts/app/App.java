package hogwarts.app;
import hogwarts.app.ui.TextUi;
import hogwarts.data.House;
import hogwarts.data.Student;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;



public class App {
ArrayList<Student> students = new ArrayList<>();

TextUi ui = new TextUi();
//Constructor
    public App() {

    }
//Metoder
    public void start(){
        System.out.println("Staring apliccation");
        loadStudent();
        showMenu();

    }

    private void loadStudent(){
// create houses
        House h1 = new House("Gryffindor");
        House h2 = new House("Ravenclaw");
        House h3 = new House("Huffle Puff");
        House h4 = new House("Slytherin");


        try {
            File file = new File("students.csv");
            System.out.println("Indhold af filen:" + file.getName());

            Scanner scanner = new Scanner(file);
            scanner.useDelimiter("[;\n]");
            String header = scanner.next(); // Skip header row

            while(scanner.hasNext()){
            String name = scanner.next();
            String house = scanner.next();
            int age = Integer.parseInt(scanner.next().trim());

            House house1 = new House(house);
            Student student = new Student(name,house1,age);
            students.add(student);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }



        // create students
       /* Student s1 = new Student("Harry Potter ", h1 , 12);
        Student s2 = new Student("Hermione Granger", h1 , 12);
        Student s3 = new Student("Ron Weasley", h1 , 12);

        students.add(s1);
        students.add(s2);
        students.add(s3);*/
    }

    private void showMenu(){
int choice;

//Scanner scan = new Scanner(System.in);


while (true) {
    choice = ui.promptNumeric("""
            Student Menu
            -------------
            1) List All Students
            2) Create New Student
            
            0) Exit Application
            -------------
            """);
    if (choice == 1) {
        listAllStudents();
    } else if (choice == 2) {
        createNewStudent();
    } else if (choice == 0) {
        System.out.println("Exiting Application");
        return;
    } else {
        System.out.println("pls only put correct input");
    }
}
    }

    private void listAllStudents(){
        System.out.println("There are " + students.size() + " Students in the system");
        System.out.println("------------------------------------------");
        for (Student s : students) {
            System.out.printf("%20s - age %-2d - house: %s\n", s.getName(), s.getAge(), s.getHouse().getName());

        }

    }

    private void createNewStudent(){
 // spørg om navn
String name = ui.promptText("Enter student name: ");

// spørg om alder
        int age = ui.promptNumeric("Enter student age: ");

        //spørg om house name
        String houseName = ui.promptText("Enter house name: ");

        //laver et House object
        House chosenHouse = new House(houseName);

        //lav en ny student
        Student s = new Student(name, chosenHouse, age);
        // tilføjer til listen
        students.add(s);

        System.out.println("Student created: " + s.getName() +
                " (" + s.getHouse().getName() + ", age " + s.getAge() + ")");
    }
}
