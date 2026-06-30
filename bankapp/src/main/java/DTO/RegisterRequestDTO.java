package DTO;

public class RegisterRequestDTO {

    private String username;
    private String password;
    private String email;

    public String getUsername(){return username;}

    public void setUsername(String userName){
        this.username = username;
    }
    public String getPassword(){return password;}

    public void setPassword(String password){
        this.password = password;
    }

    public String getEmail(){ return email;}
    public void setEmail(){
        this.email = email;
    }


}
