package service;

public class Address
{
    private String city;

    Address()
    {
        System.out.println("Constructor injection");
    }

    public void setCity(String city)
    {
        this.city=city;
    }

    public String getCity()
    {
        return city;
    }
}
