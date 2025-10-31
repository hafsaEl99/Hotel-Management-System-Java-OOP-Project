
package hotel;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class Customer  extends User{

    private String passportNumber ; 
    public String email ; 
    public String phoneNumber ; 
    public int nonights ; 
    public String checkin  = "";
    public String checkout ;
    public Room room ; 
    public String roomType ; 
    public Payment payment ; 

    public Customer(String name, String address) {
        super(name, address);
    }
    
    
    public Customer(String passportNumber, String email, int nonights, String phoneNumber,  String checkin, String checkout, Room room, String name, String address ) {
        super(name, address);
        this.passportNumber = passportNumber;
        this.email = email;
        this.nonights = nonights ; 
        this.phoneNumber = phoneNumber;
        this.checkin = checkin;
        this.checkout = checkout;
        this.room = room;
        if (room instanceof MeetingRoom) roomType = "MeetingRoom" ;
        else roomType = "BedRoom" ; 
    }
    
    @Override
    public String toString() {
        return "Customer{" +
                "passportNumber='" + passportNumber + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", nonights=" + nonights +
                ", checkin='" + checkin + '\'' +
                ", checkout='" + checkout + '\'' +
                ", room=" + room +
                ", roomType='" + roomType + '\'' +
                ", payment=" + payment +
                '}';
    }

   
    public void setCheckinToday() {
        Date d = new Date();
        SimpleDateFormat todayDate = new SimpleDateFormat("dd/MM/yyyy");
        this.checkin = todayDate.format(d) ; 
    }
    
   
    public String getPassportNumber() {
        return passportNumber;
    }
    
    @Override
    public void display (){
        System.out.println("passportNumber is :" +  this.getPassportNumber());
        System.out.println("name is : " + this.getName());
        System.out.println("address is : " + this.getAddress());
        System.out.println("email is : " + this.email);
        System.out.println("phoneNumber is : " + this.phoneNumber);
        System.out.println("check in  is : " + this.checkin);
        System.out.println("check out is : " + this.checkout);
    }
    public void display (String s){
        if ("name".equals(s)) System.out.println("name is : " + this.getName());
        else if ("address".equals(s))System.out.println("address is : " + this.getAddress());
        else if ("email".equals(s))System.out.println("email is : " + this.email);
        else if ("phoneNumber".equals(s))System.out.println("phoneNumber is : " + this.phoneNumber);
        else if ("check_in".equals(s))System.out.println("check_in is : " + this.checkin);
        else if ("check_out".equals(s))System.out.println("check_out: " + this.checkout);
        else System.out.println("I dont have this data ");
    }
    
    public void newBooking ( Customer[] customer )
    {
        boolean found = false  ; 
        for (int i = 0 ; i < customer.length ; i++)
        {
            if (customer[i]==null || customer[i].room.avaliable==true ) {
                this.room.avaliable = false ; 
                customer[i] = this ; 
                found =  true ;
                break;
                 
            }
        }
        if (!found) System.out.println("soory but hotel is full ");
    }
    
    public double getCash ()
    {
        return this.payment.amount ; 
    }
    
    
    
    
    
}
