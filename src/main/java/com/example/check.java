package com.example;

class test1{

    public void print(){
        System.err.println("this is test1");
    }
}
class test2 extends test1{
}

public class check {

    static public void main(String[] args) {
        test1 t= new test2();
        t.print();
    }
    


}
