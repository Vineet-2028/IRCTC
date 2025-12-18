package org.example.entities;

import java.util.List;

public class User
{
    private String name;
    private String password;
    private String hashedPassword;
    private List<Ticket> ticketbooked;
    private String userId;

    public User(String name, String password, String hashedPassword, List<Ticket> ticketbooked,String userId){
        this.name = name;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.ticketbooked = ticketbooked;
        this.userId = userId;
    }

    public User() {}

    public String getName() {
        return name;
    }

    public String getPassword(){
        return password;
    }

    public String getHashedPassword(){
        return hashedPassword;
    }

    public List<Ticket> getTicketbooked() {
        return ticketbooked;
    }

    public void printTickets(){
        for(int i=0;i<ticketbooked.size();i++){
            System.out.println((ticketbooked.get(i).getTicketInfo()));
        }
    }

    public String getUserId(){
        return userId;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setHashedPassword(String hashedPassword){
        this.hashedPassword = hashedPassword;
    }

    public void setTicketbooked(List<Ticket> ticketbooked){
        this.ticketbooked = ticketbooked;
    }

    public void setUserId(String userId){
        this.userId = userId;
    }
}
