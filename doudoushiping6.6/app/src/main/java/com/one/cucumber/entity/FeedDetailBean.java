package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class FeedDetailBean {
    String content;
    String head;
    String name;
    String pic;
    String time;

    public FeedDetailBean(String str, String str2, String str3, String str4, String str5) {
        this.head = str;
        this.name = str2;
        this.time = str3;
        this.content = str4;
        this.pic = str5;
    }

    public String getHead() {
        return this.head;
    }

    public void setHead(String str) {
        this.head = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getPic() {
        return this.pic;
    }

    public void setPic(String str) {
        this.pic = str;
    }
}
