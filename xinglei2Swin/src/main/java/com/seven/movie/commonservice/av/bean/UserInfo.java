package com.seven.movie.commonservice.av.bean;

public class UserInfo {
    private String name;

    public UserInfo(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
