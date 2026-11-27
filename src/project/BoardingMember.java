package project;

public class BoardingMember {
    private String name;
    private String phoneNumber;
    private String homePhoneNumber;
    private String password;

    BoardingMember(String name, String phoneNumber, String homePhoneNumber, String password){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.homePhoneNumber = homePhoneNumber;
        this.password = password;
    }

    public String getName(){
        return name;
    }

    public void setName(){
        this.name = name;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(){
        this.phoneNumber = phoneNumber;
    }

    public String getHomePhoneNumber(){
        return homePhoneNumber;
    }

    public void setHomePhoneNumber(){
        this.homePhoneNumber = homePhoneNumber;
    }

    public void setPassword(){
        this.password = password;
    }
}
