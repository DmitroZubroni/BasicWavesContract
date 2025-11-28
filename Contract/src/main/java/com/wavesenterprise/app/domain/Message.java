package com.wavesenterprise.app.domain;

public class Message {

    public String name;
    public String jobTitle;
    public String message;
    public String typeMessage;

    public User(String name, String homeAddress, String message,  String typeMessage) {
        this.name = name;
        this.homeAddress = homeAddress;
        this.message = message;
        this.typeMessage = typeMessage;
    }

    public User() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTypeMessage() {
        return typeMessage;
    }

    public void setTypeMessage(String typeMessage) {
        this.typeMessage = typeMessage;
    }
}
