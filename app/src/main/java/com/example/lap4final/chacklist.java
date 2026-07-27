package com.example.lap4final;

public class chacklist extends Note{
    public String item;
    public String getItem() {
        return item;
    }
    public void setItem(String program){
        this.item = item;
    }
    @Override
    public void getSummary() {
        System.out.println("Title : " + getTitle() + " Date : " + createdDate + " Item : " + item);
    }
}
