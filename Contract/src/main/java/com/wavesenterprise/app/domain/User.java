package com.wavesenterprise.app.domain;

public class User {

    public String userId;
    public String name;
    public String homeAddress;
    public String jobTitle;

    public User(String userId, String name, String homeAddress, String jobTitle) {
        this.userId = userId;
        this.name = name;
        this.homeAddress = homeAddress;
        this.jobTitle = jobTitle;
    }

    public User() {}

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
