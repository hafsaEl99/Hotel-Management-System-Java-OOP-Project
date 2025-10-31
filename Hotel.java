
package hotel;

import java.util.ArrayList;
import java.util.Scanner;

public class Hotel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Customer cs1 = new Customer("Ahmed","AAA");
        Customer cs2 = new Customer("Salah","sss");
        Customer cs3 = new Customer("Salma","dddd");
        Customer cs4 = new Customer("DDD","AAA");
        Customer cs5 = new Customer("abc","abc");

        ArrayList<Customer> customers = new ArrayList<Customer>();
        customers.add(cs1);     customers.add(cs2); customers.add(cs5);
        customers.add(cs3);     customers.add(cs4);
        
        try {
            Scanner input = new Scanner (System.in) ; 
        Customer[] customer = new Customer [30] ; 
        
        System.out.println("welcome in our hotel System  "
                + "if you are customer enter (1) if staff enter (2) ");
        int x = input.nextInt() ; 
        if (x<1 || x>2) {
            System.out.println("INVALID INPUT! please try again. ");
        }
        else 
        {
           // customer
           while (x==1)
           {
               System.out.println("************************************************************");
               System.out.println("to make new booking press 1 ");
               System.out.println("to view your booking press 2 ");
               System.out.println("to exit press 3 ");
               int press = input.nextInt() ; 
               // new booking
               if (press==1)
               {
                    System.out.println("please enter your data as follow: \n"
                        + "passportNumber,  email,  number of nights,  " +
                            "\nphoneNumber,  checkin,  checkout, " +
                            "\ntype of room [1 for BedRoom or 2 for MeetingRoom],\ncapacityOfRoom " +
                            "[1 or 2 or 4 for Bedroom] [10 or 20 for Meetingroom]," +
                            "\n  name ,  address");
                    
                   String passportNumber = input.next(); 
                    String email = input.next(); 
                    int nonights = input.nextInt();
                    String phoneNumber = input.next();
                    String checkin = input.next();
                    String checkout = input.next();  
                    int roomType = input.nextInt();
                    int capacityOfRoom = input.nextInt();
                    String name = input.next(); 
                    String address = input.next();
                    if (roomType==1  )
                    {
                        BedRoom m1 = null ; 
                        if (!(capacityOfRoom==1 || capacityOfRoom==2 || capacityOfRoom==4 ))
                            System.out.println("ther is no room with this capacity ");
                        else {
                            if (capacityOfRoom==1) m1 = new BedRoom(Capacity.one) ;
                         else if (capacityOfRoom==2) m1 = new BedRoom(Capacity.two) ;
                         else if (capacityOfRoom==4) m1 = new BedRoom(Capacity.four) ;
                         Customer c1 ;
                         c1 = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                         Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,c1) ;
                         c1.payment = p1 ;
                         c1.newBooking(customer);
                         c1.display();
                         System.out.println("the customer payment is : " + c1.getCash() );
                        }

                    }
                    else if (roomType==2)
                    {
                        MeetingRoom m1 = null ; 
                        if (!(capacityOfRoom==10 || capacityOfRoom==20))
                            System.out.println("ther is no room with this capacity ");
                        else {
                             if (capacityOfRoom==10) m1 = new MeetingRoom(Capacity.ten) ;
                             else if (capacityOfRoom==20) m1 = new MeetingRoom(Capacity.twenty) ;
                             Customer c1 ;
                             c1 = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                             Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,c1) ;
                             c1.payment = p1 ;
                             c1.newBooking(customer);
                             c1.display();
                             System.out.println("the customer payment is : " + c1.getCash() );
                        }

                    }
                    else 
                    {
                        System.out.println("there is no type of this room ");
                    }
               }
               // display
               else if(press==2) {
                   System.out.println("please enter your passportnumber"); 
                   String passportNumber = input.next() ; 
                   boolean found = false ; 
                   for (int i = 0 ; i <customer.length ;i++) {
                       if (customer[i]!=null && customer[i].getPassportNumber().equals(passportNumber)) {
                           found = true ; 
                           customer[i].display();
                           System.out.println("the customer payment is : " + customer[i].getCash() ); 
                           break;
                       }
                   }
                   if (!found) System.out.println("You don't have any booking");
               }
               // exit
               else if (press==3) {
                   System.out.println("Thanks for visiting our hotel1");
                   break;
               }
               else System.out.println("wrong input");
               
           }
           // staff
           if(x==2)
           {
               
               System.out.println("hello staff , please enter your id , name , address");
               String id = input.next() ; 
               String staffname = input.next() ;  
               String staffaddress = input.next() ; 
               Staff s1 = new Staff(id , staffname, staffaddress) ;
               while (true) {
                   System.out.println("************************************************************");
                    System.out.println("to make check in  press 1 ");
                    System.out.println("to make check out press 2 ");
                    System.out.println("to edit a customer record press 3 ");
                    System.out.println("to search press 4 ");
                    System.out.println("to exit press 5 ");
                    int press = input.nextInt() ;
                    // check in 
                    if (press == 1 )
                    {
                        System.out.println("please enter your data as follow: \n"
                        + "passportNumber,  email,  number of nights,  " +
                            "\nphoneNumber,  checkin,  checkout, " +
                            "\ntype of room [1 for BedRoom or 2 for MeetingRoom],\ncapacityOfRoom " +
                            "[1 or 2 or 4 for Bedroom] [10 or 20 for Meetingroom]," +
                            "\n  name ,  address");
                        String passportNumber = input.next(); 
                         String email = input.next(); 
                         int nonights = input.nextInt();
                         String phoneNumber = input.next();
                         String checkin = input.next();
                         String checkout = input.next();  
                         int roomType = input.nextInt();
                         int capacityOfRoom = input.nextInt();
                         String name = input.next(); 
                         String address = input.next();
                         if (roomType==1  )
                         {
                              BedRoom m1 = null ; 
                              if (!(capacityOfRoom==1 || capacityOfRoom==2 || capacityOfRoom==4 ))
                                  System.out.println("ther is no room with this capacity ");
                              else {
                                  if (capacityOfRoom==1) m1 = new BedRoom(Capacity.one) ;
                                  else if (capacityOfRoom==2) m1 = new BedRoom(Capacity.two) ;
                                  else if (capacityOfRoom==4) m1 = new BedRoom(Capacity.four) ;
                                  Customer c1 ;
                                  c1 = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                                  Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,c1) ;
                                  c1.payment = p1 ;
                                  s1.checkIn(c1, customer);
                                  s1.displayCustomer(c1);
                                  System.out.println("the customer payment is : " + p1.amount);
                              }
                         }
                         else if (roomType==2)
                         {
                             MeetingRoom m1 = null ; 
                             if (!(capacityOfRoom==10 || capacityOfRoom==20))
                                 System.out.println("ther is no room with this capacity ");
                             else {
                                  if (capacityOfRoom==10) m1 = new MeetingRoom(Capacity.ten) ;
                                  else if (capacityOfRoom==20) m1 = new MeetingRoom(Capacity.twenty) ;
                                  Customer c1 ;
                                  c1 = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                                  Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,c1) ;
                                  c1.payment = p1 ;
                                  s1.checkIn(c1, customer);
                                  s1.displayCustomer(c1);
                                  System.out.println("the customer payment is : " + p1.amount + "SR");
                             }
                         }
                         else 
                         {
                             System.out.println("there is no type of this room ");
                         }
                    }
                    // check out 
                    else if (press==2){
                        System.out.println("please enter customer passport number"); 
                        String passport = input.next() ; 
                        boolean found = s1.checkOut(passport, customer) ; 
                        if (!found) System.out.println("There is no customer with this data ");
                        System.out.println("Customer data has been deleted successfully ");
                    }
                    // edit 
                    else if (press==3){
                        System.out.println("please enter customer passport number"); 
                        String passport = input.next() ; 
                        if (s1.search(passport, customer)!=null) {
                            System.out.println("please enter the new  data as follow "
                             + "passportNumber,  email,  number of nights,  phoneNumber,  checkin,  checkout, type of room(1 for BedRoom or 2 for MeetingRoom),capacityOfRoom [1 or 2 or 4 for Bedroom] [10 or 20 for Meetingroom],  name ,  address");
                            String passportNumber = input.next(); 
                            String email = input.next(); 
                            int nonights = input.nextInt();
                            String phoneNumber = input.next();
                            String checkin = input.next();
                            String checkout = input.next();  
                            int roomType = input.nextInt();
                            int capacityOfRoom = input.nextInt();
                            String name = input.next(); 
                            String address = input.next();
                            Customer newData = null ;
                            if (roomType==1  )
                            {
                                 BedRoom m1 = null ; 
                                 if (!(capacityOfRoom==1 || capacityOfRoom==2 || capacityOfRoom==4 ))
                                     System.out.println("ther is no room with this capacity ");
                                 else {
                                     if (capacityOfRoom==1) m1 = new BedRoom(Capacity.one) ;
                                     else if (capacityOfRoom==2) m1 = new BedRoom(Capacity.two) ;
                                     else if (capacityOfRoom==4) m1 = new BedRoom(Capacity.four) ;

                                     newData = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                                     Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,newData) ;
                                     newData.payment = p1 ;
                                     s1.checkIn(newData, customer);
                                     s1.displayCustomer(newData);
                                     System.out.println("the customer payment is : " + p1.amount);
                                     s1.edit(passport, customer, newData);
                                 }
                            }
                            else if (roomType==2)
                            {
                                MeetingRoom m1 = null ; 
                                if (!(capacityOfRoom==10 || capacityOfRoom==20))
                                    System.out.println("ther is no room with this capacity ");
                                else {
                                     if (capacityOfRoom==10) m1 = new MeetingRoom(Capacity.ten) ;
                                     else if (capacityOfRoom==20) m1 = new MeetingRoom(Capacity.twenty) ;
                                     newData = new Customer(passportNumber , email , nonights ,phoneNumber , checkin , checkout , m1 , name , address );
                                     Payment p1 = new Payment("1" , "5-10" , "Credit Card" ,newData) ;
                                     newData.payment = p1 ;
                                     s1.checkIn(newData, customer);
                                     s1.displayCustomer(newData);
                                     System.out.println("the customer payment is : " + p1.amount + "SR");
                                     s1.edit(passport, customer, newData);
                                }
                            }
                            else 
                            {
                                System.out.println("there is no type of this room ");
                            }
                        }
                        else System.out.println("soory this user isn't here ");
                        
                         

                    }
                    // search 
                    else if (press==4) {
                         System.out.println("please enter customer passport number"); 
                         String passport = input.next() ; 
                         Customer c = s1.search(passport, customer) ; 
                         if (c!=null) s1.displayCustomer(c) ;
                         else System.out.println("soory this user isn't here ");
                    }
                    // exit
                    else if (press==5){
                         System.out.println("Thanks for visiting our system");
                        break;
                    }
                    else {
                        System.out.println("wrong input");
                    }
               }
               
                
           }
        }
            
        }
        catch(Exception e) {
            System.out.println("INVALID INPUT! please try again. ");
        }
        
    }//end of main
    
}//end of class
