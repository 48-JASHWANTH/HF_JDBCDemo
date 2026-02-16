package org.example.ui;

import org.example.dao.PersonDao;
import org.example.dao.PersonDaoImpl;
import org.example.entity.Person;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args){
        PersonDao p = new PersonDaoImpl();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Choose 1)addperson 2)findById 3)deleteById 4)findAll 5)fnameContains 6)SortPersons 7)Exit");
            int n = sc.nextInt();
            switch(n){
                case 1:
                    System.out.print("Enter fname:");
                    String fname = sc.next();
                    System.out.print("Enter lname:");
                    String lname = sc.next();
                    p.addPerson(new Person(fname,lname));
                    break;
                case 2:
                    System.out.print("Enter id to search:");
                    int id = sc.nextInt();
                    Person per = p.findById(id);
                    System.out.println(per);
                    break;
                case 3:
                    System.out.print("Enter id to delete:");
                    int id1 = sc.nextInt();
                    p.deleteById(id1);
                    break;
                case 4:
                    List<Person> plist = p.findAll();
                    System.out.println(plist);
                    break;
                case 5:
                    System.out.print("Enter a string to search based on fname:");
                    String s = sc.next();
                    List<Person> plist1 = p.findByFnameContaining(s);
                    System.out.println(plist1);
                    break;
                case 6:
                    List<Person> plist2 = p.sortPersons();
                    System.out.println(plist2);
                    break;
                case 7:
                    System.out.print("Enter id to search:");
                    int id4 = sc.nextInt();
                    Boolean ans = p.isExistsById(id4);
                    System.out.println(ans);
                case 8:
                    return;
            }
        }
    }
}
