package com.example.lap4final;

public class Note {
    private String title;
    public String createdDate;
    private User owner;

    //Method
    public void getSummary() {
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
    public String getTitle (){
        return title;
    }
    public  void setTitle (String title){
        this.title = title;
    }
}
