
package hotel;

public class User  {
    private String name ; 
    private String address ; 

    public User(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
    
    public void display (){
        System.out.println("name is : " + this.getName());
        System.out.println("address is : " + this.getAddress());
    }

    public void setAddress(String address) {
        this.address = address;
    }
    
    

    
    
}
