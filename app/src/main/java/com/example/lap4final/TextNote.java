package com.example.lap4final;

public class TextNote extends Note {
    public String content;
    public String getContent(){
        return content;
    }
    public void setContent(){
        this.content =content;
    }
    //method
    @Override
    public void getSummary(){
        System.out.println(getTitle() + content +  createdDate);
    }
}
