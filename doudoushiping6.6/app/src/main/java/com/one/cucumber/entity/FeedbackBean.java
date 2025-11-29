package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class FeedbackBean {
    private String content;
    private String gmtCreate;

    /* renamed from: id */
    private int f29509id;
    private Object img;
    private String tags;
    private long userId;

    public FeedbackBean(int i, int i2, String str, String str2, Object obj, String str3) {
        this.f29509id = i;
        this.userId = i2;
        this.tags = str;
        this.content = str2;
        this.img = obj;
        this.gmtCreate = str3;
    }

    public int getId() {
        return this.f29509id;
    }

    public void setId(int i) {
        this.f29509id = i;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public String getTags() {
        return this.tags;
    }

    public void setTags(String str) {
        this.tags = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public Object getImg() {
        return this.img;
    }

    public void setImg(Object obj) {
        this.img = obj;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }
}
