//Section:202||Name:Dana Elewa||ID:220253837
import java.util.ArrayList;
import java.util.Scanner;

public class Dana_220253837 {

public static void main(String[] args) {  

    Scanner KB = new Scanner(System.in);  

    ArrayList<String> names = new ArrayList<>();  
    ArrayList<String> numbers = new ArrayList<>();  
    ArrayList<String> types = new ArrayList<>();  

    while (true) {  
        System.out.println("Welcome to my address book, please choose:");  
        System.out.println("1- Add new contact");  
        System.out.println("2- Search by name");  
        System.out.println("3- Search by number");  
        System.out.println("4- Delete by name");  
        System.out.println("5- Delete by number");  
        System.out.println("6- Show all contacts");  
        System.out.println("7- Exit");  
        System.out.print("Enter your choice (number): ");  

        int choice = KB.nextInt();  
        KB.nextLine(); 

        if (choice == 1) {  
          System.out.println("Enter contact name:");
          String name= KB.nextLine().trim();
          System.out.println("Enter contact number( put zero to stop):");
          ArrayList<String> numbers2=new ArrayList<>();
          while(true){
            System.out .print("number:");
            String num=KB.nextLine().trim();
            if(num.equals("0")){
               break;}
            if(num.isEmpty()){
              System.out.println( "Empty number is not allowed. Please try again:");
            continue;
            }
            if(numbers2.contains(num)){
              System.out.println("You already entered this number for this contact");
              continue;
            }
            numbers2.add(num);
          }
          if(numbers2.size()==0){
            System.out.println("No numbers entered,add contact cancelled");
            continue;
          }
          boolean isDuplicate = false;

         for (String num : numbers2) {
          if (numbers.contains(num)) {
         isDuplicate = true;
          break;
         }
         }

         if (isDuplicate) {
        System.out.println("Number already exists");
           continue;
         }
         System.out.print("Enter contact type (Family, Personal, Work, Other): ");
         String inputtype = KB.nextLine().trim();

          String type = inputtype.toLowerCase();

         if (!type.equals("family") && !type.equals("personal") && !type.equals("work") && !type.equals("other")) {
           System.out.println("Invalid type! Allowed types: Family, Personal, Work, Other. Type set to Other.");
          type = "other";
         }
         for (String num : numbers2) {
         names.add(name);
         numbers.add(num);
          types.add(type);
         }
           System.out.println("Contact added successfully.");          
          
        } else if (choice == 2) {  
           System.out.print("Enter name to search: ");
           String searchnumber = KB.nextLine();

           boolean isfound = false;

          for (int i = 0; i < names.size(); i++) {
        if (names.get(i).equalsIgnoreCase(searchnumber)) {
            System.out.println("Name: " + names.get(i));
            System.out.println("Number: " + numbers.get(i));
            System.out.println("Type: " + types.get(i));
            isfound = true;
            break;
        }
        }

         if (!isfound) {
        System.out.println("Sorry!! Contact not found.");
        }

         
        } else if (choice == 3) {  
        System.out.print("Enter number to search: ");
        String searchnumber = KB.nextLine();
          boolean isfound = false;
         for (int i = 0; i < numbers.size(); i++) {
         if (numbers.get(i).equals(searchnumber)) {

            System.out.println("Name: " + names.get(i));
            System.out.println("Number: " + numbers.get(i));
            System.out.println("Type: " + types.get(i));

            isfound = true;
            break;
        }
         }

            if (!isfound) {
            System.out.println("Sorry!! Contact not found.");
         }
            
            
        } else if (choice == 4) {  
         System.out.print("Enter name to delete: ");
         String deletename = KB.nextLine();

         boolean isFound = false;

         for (int i = names.size() - 1; i >= 0; i--) {

         if (names.get(i).equalsIgnoreCase(deletename)) {

            names.remove(i);
            numbers.remove(i);
            types.remove(i);

            isFound = true;
        }
    }

         if (isFound) {
        System.out.println("Contact deleted successfully");
         } else {
         System.out.println("Sorry!! Contact not found.");
         }

        } else if (choice == 5) {  
         System.out.print("Enter number to delete: ");
         String deletenumber = KB.nextLine();

          boolean isfound = false;
          for (int i = numbers.size() - 1; i >= 0; i--) {
        if (numbers.get(i).equals(deletenumber)) {
            names.remove(i);
            numbers.remove(i);
            types.remove(i);

            isfound = true;
        }
    }

         if (isfound) {
        System.out.println("Contact deleted successfully.");
        } else {
        System.out.println("Sorry!! Contact not found.");
    } 
         
         
        } else if (choice == 6) {  
            if(names.size() ==0){
              System.out.println("No contact stored");  
            }else{
              System.out.println("........ALL CONTACT........"); 
       for (int i = 0; i < names.size(); i++) {

            String n = names.get(i);
            String num = numbers.get(i);
            String t = types.get(i);

            System.out.println(n + " , " + num + " , " + t);
        }
            }
            
            
        } else if (choice == 7) {  
            System.out.println("GOODBYE!!");  
            break;  

        } else {  
            System.out.println("Invalid choice!");  
        }  
    }  

}

}