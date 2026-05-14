package com.example;
import java.util.*;
import java.util.stream.Collectors;



class employee {
    String name;
    int age;
    String department;
    int salary;

    public employee(String name, int age, String department, int salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName(){
        return this.name;
    }

    public String getDepartment(){
        return this.department;
    }
    public int getAge(){
            return this.age;
    }
    public int getSalary(){
        return this.salary;
    }
    
        @Override
        public String toString() {
            return "employee{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", department='" + department + '\'' +
                    ", salary=" + salary +
                    '}';
        }

}

public class Main {

    /* */

    public static void main(String[] args) {
        List<employee> employees = new ArrayList<>();
        employees.add(new employee("Alice", 30, "Engineering", 50000));
        employees.add(new employee("Bob", 25, "Marketing", 45000));
        employees.add(new employee("Charlie", 35, "Engineering", 60000));
        employees.add(new employee("David", 28, "Sales", 40000));   
        employees.add(new employee("Eve", 32, "Marketing", 55000)); 


        // emp salary > 50000 find first employee
        Optional<employee> temp=employees.stream().filter(emp->emp.getSalary()>50000).findFirst();

        System.err.println(temp.get());

        //top 2 highest paid employees
        List<employee> ans2=employees.stream().sorted((a,b)->b.getSalary()-a.getSalary()).limit(2).collect(Collectors.toList());
        System.err.println(ans2);

        //sort on salary and then name

        List<employee> ans3= employees.stream().sorted((a,b)->{
            if(a.getSalary()>b.getSalary()){
                return 1;
            }else if(a.getSalary()<b.getSalary()){
                return -1;
            }else{
                return a.getName().compareTo(b.getName());
            }
        }).collect(Collectors.toList());

        System.err.println(ans3);

        //group employees by department and get the count

        Map<String,Long> ans4= employees.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.counting()));
        System.err.println(ans4);

        //average salary of emp in each department
        Map<Object,Double>ans5=employees.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.averagingInt(emp->emp.getSalary())));
        System.err.println(ans5);

        //highest paid emp in each department
        Map<String,Optional<employee>>ans6=employees.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.maxBy((e1,e2)->e1.getSalary()-e2.getSalary())));
        System.err.println(ans6);

        //comma seprated name of emp in each department
        String ans7=employees.stream().map(emp->emp.getName()).collect(Collectors.joining(","));
        System.err.println(ans7);

        //sum of the salary of emp in each department
        int ans8=employees.parallelStream().map(emp->emp.getSalary()).reduce(0,(a,b)->a+b);
        System.err.println(ans8);

    }
}