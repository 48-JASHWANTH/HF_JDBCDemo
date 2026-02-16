package org.example.ui;


import org.example.dao.PhoneDao;
import org.example.dao.PhoneDaoImpl;
import org.example.entity.Person;
import org.example.entity.Phone;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class PhoneInterface {
    public static void main(String[] args){
        PhoneDao p = new PhoneDaoImpl();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Choose 1)addPhone\n 2)DiplayPhoneById\n 3)displayAllPhones\n 4)DeleteById\n 5)sortbyprice\n 6)sortbyprice(desc)\n" +
                    " 7)sortByName\n 8)sortByName(Desc)\n 9)sortByBrand\n 10)sortByBrand(desc)\n 11)sortByPurchaseDate\n 12)filterBybrand\n 13)filterByName\n 0)exit\n");
            System.out.print("Enter choice:");
            int n = sc.nextInt();
            sc.nextLine();
            switch(n){
                case 1:
                    System.out.print("Enter name:");
                    String name = sc.nextLine();
                    System.out.print("Enter brand:");
                    String brand = sc.nextLine();
                    System.out.print("Enter cost:");
                    int cost = sc.nextInt();
                    System.out.print("Enter camPix:");
                    int camPix = sc.nextInt();
                    sc.nextLine();
                    Date purchaseDate = Date.valueOf(LocalDate.now());
                    p.addPhone(new Phone(name, brand, cost, camPix, purchaseDate));
                    System.out.println("New Phone added successfully!!!");
                    break;
                case 2:
                    System.out.print("Enter id to search:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Phone pho = p.findByPhoneId(id);
                    if(pho != null){
                        System.out.println(pho);
                    } else {
                        System.out.println("Phone not found for id: " + id);
                    }
                    break;
                case 3:
                    List<Phone> plist = p.displayPhones();
                    if(plist.isEmpty()){
                        System.out.println("No phones to display.");
                    } else {
                        for(Phone ph : plist){
                            System.out.println(ph);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter id to delete:");
                    int id1 = sc.nextInt();
                    sc.nextLine();
                    p.removePhone(id1);
                    System.out.println("Delete operation attempted for id: " + id1);
                    break;
                case 5:
                    List<Phone> byPrice = p.sortByPrice();
                    if(byPrice.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byPrice) System.out.println(ph);
                    }
                    break;
                case 6:
                    List<Phone> byPriceDesc = p.sortByPriceDesc();
                    if(byPriceDesc.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byPriceDesc) System.out.println(ph);
                    }
                    break;
                case 7:
                    List<Phone> byName = p.sortByName();
                    if(byName.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byName) System.out.println(ph);
                    }
                    break;
                case 8:
                    List<Phone> byNameDesc = p.sortByNameDesc();
                    if(byNameDesc.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byNameDesc) System.out.println(ph);
                    }
                    break;
                case 9:
                    List<Phone> byBrand = p.sortByBrand();
                    if(byBrand.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byBrand) System.out.println(ph);
                    }
                    break;
                case 10:
                    List<Phone> byBrandDesc = p.sortByBrandDesc();
                    if(byBrandDesc.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byBrandDesc) System.out.println(ph);
                    }
                    break;
                case 11:
                    List<Phone> byDate = p.sortByPurchaseDate();
                    if(byDate.isEmpty()){
                        System.out.println("No phones found.");
                    } else {
                        for(Phone ph : byDate) System.out.println(ph);
                    }
                    break;
                case 12:
                    System.out.print("Enter brand to filter:");
                    String brandFilter = sc.nextLine();
                    List<Phone> filteredByBrand = p.filterByBrand(brandFilter);
                    if(filteredByBrand.isEmpty()){
                        System.out.println("No phones found for brand: " + brandFilter);
                    } else {
                        for(Phone ph : filteredByBrand) System.out.println(ph);
                    }
                    break;
                case 13:
                    System.out.print("Enter name to filter:");
                    String nameFilter = sc.nextLine();
                    List<Phone> filteredByName = p.filterByName(nameFilter);
                    if(filteredByName == null || filteredByName.isEmpty()){
                        System.out.println("No phones found for name/model: " + nameFilter);
                    } else {
                        System.out.println("Phones filtered by name/model '" + nameFilter + "':");
                        for(Phone ph : filteredByName) System.out.println(ph);
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
