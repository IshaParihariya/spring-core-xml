package service;

public class Student
{
    private Address address;

    // setter injection
    public void setAddress(Address address)
    {
        this.address=address;
    }

    public void display()
    {
        System.out.println("Student lives in: " + address.getCity());
    }
}
