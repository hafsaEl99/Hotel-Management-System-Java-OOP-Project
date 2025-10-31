
package hotel;

public class Staff extends User{
    
    public String id ; 

    public Staff(String id, String name, String address) {
        super(name, address);
        this.id = id;
    }
    
    @Override
    public String toString() {
        return "Staff{" +
                "id='" + id + '\'' +
                '}';
    }
    
    public Customer search (String passportNumber , Customer[] customer ){
        Customer c = null ;
        for (int i = 0 ; i< customer.length ; i++)
        {
            if (customer[i] !=null && customer[i].getPassportNumber().equals(passportNumber) 
                    && customer[i].room.avaliable==false) 
            {
                c = customer[i] ;
                return c ; 
                 
            }
        }
        return null ; 
    }
    public void edit (String passportNumber , Customer[] customer , Customer newData ){
        Customer c = null ;
        boolean found = false ;
        for (int i = 0 ; i< customer.length ; i++)
        {
            if (customer[i] !=null && customer[i].getPassportNumber().equals(passportNumber) 
                    && customer[i].room.avaliable==false) 
            {
                found = true ; 
                customer[i] = newData ; 
            }
        }
        if (!found) System.out.println("It is not possible to edit customer that does not exist  ");
    }
    @Override
    public void display ()
    {
        System.out.println("welcome " + this.getName());
        System.out.println("your address is " + this.getAddress());
        System.out.println("your id is " + this.id);
    }
    public void displayCustomer (Customer c )
    {
        System.out.println("passportNumber is :" +  c.getPassportNumber());
        System.out.println("name is : " + c.getName());
        System.out.println("address is : " + c.getAddress());
        System.out.println("email is : " + c.email);
        System.out.println("phoneNumber is : " + c.phoneNumber);
        System.out.println("checkin in : " + c.checkin);
        System.out.println("checkout out : " + c.checkout);
    }
    public void displayAllCustomer(Customer[]c){
        int counter = 1 ; 
        for (int i = 0 ; i<c.length ;i++ )
        {
            if (c[i]!=null && c[i].room.avaliable==false ){
                System.out.println("customer number " + counter + ":");
                c[i].display();
                System.out.println("");
                counter++ ; 
            }
        }
    }
    public  void checkIn (Customer c , Customer[] customer )
    {
        boolean found = false ; 
        for (int i = 0 ; i < customer.length ; i++)
        {
            if (customer[i]==null || customer[i].room.avaliable==true ) {
                c.room.avaliable = false ; 
                customer[i] = c ; 
                found = true ; 
                break;
            }
        }
        if (!found) System.out.println("soory but hotel is full ");
    }
    public  boolean  checkOut (String passport , Customer[] customer )
    {
        for (int i = 0 ; i < customer.length ; i++)
        {
            if (customer[i]!=null &&  customer[i].getPassportNumber().equals(passport)) {
                customer[i].room.avaliable = true; 
                return true ;
            }
        }
        return false ; 
    }
    
    
    
    

    
}
