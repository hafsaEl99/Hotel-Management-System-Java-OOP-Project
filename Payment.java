
package hotel;


public class Payment {
    public String payID ;
    public String date ; 
    public String method; 
    public double amount ; 

    public Payment(String payID, String date, String method  , Customer c  ) {
        this.payID = payID;
        this.date = date;
        this.method = method;
        this.amount = payment(c) ; 
    }
    
    
    public double  payment(Customer c ) {
        if ("MeetingRoom".equals(c.roomType)) {
            if  ( c.room.capacity== Capacity.ten ) return  ( c.nonights * 500) ; 
            else if ( c.room.capacity== Capacity.twenty ) return  c.nonights * 1000 ; 
            else System.out.println("Metting room dosent have Capacity of " + c.room.capacity );
        }
        else 
        {
            if  ( c.room.capacity== Capacity.one ) return  c.nonights * 200 ; 
            else if ( c.room.capacity== Capacity.two ) return   c.nonights * 400 ; 
            else if ( c.room.capacity== Capacity.four ) return   c.nonights * 600 ; 
            else System.out.println("bed room dosent have Capacity of " + c.room.capacity ) ;
        }
        return 0;
        
    }
    
    
    
    
    
}
