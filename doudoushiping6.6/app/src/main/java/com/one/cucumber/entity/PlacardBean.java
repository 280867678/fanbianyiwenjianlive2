package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class PlacardBean implements Serializable {
    private String content;
    private String gmtCreate;
    private String gmtCreateStr;

    /* renamed from: id */
    private int f29541id;
    private int isNew;
    private String onShowDate;
    private String title;
    private int type;

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getGmtCreateStr() {
        return this.gmtCreateStr;
    }

    public void setGmtCreateStr(String str) {
        this.gmtCreateStr = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getId() {
        return this.f29541id;
    }

    public void setId(int i) {
        this.f29541id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getOnShowDate() {
        return this.onShowDate;
    }

    public void setOnShowDate(String str) {
        this.onShowDate = str;
    }

    public int getIsNew() {
        return this.isNew;
    }

    public void setIsNew(int i) {
        this.isNew = i;
    }
}
