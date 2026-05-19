package com.trysol.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

class Parent  {
    void show() throws IOException
    {
        System.out.println("parent method");
    }
}
class Child extends Parent{
    void show()  throws IOException
    {
        System.out.println("child method");
    }
}
class Main1
{
    public static void main(String[] args)  throws IOException{
        Child c1=new Child();

        c1.show();
    }
}