package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class PayMyMovieBean implements Serializable {
    private String createUserIcon;
    private int createUserId;
    private String createUserName;
    private String description;
    private int discuzNum;
    private String gmtCreate;

    /* renamed from: id */
    private int f29536id;
    private int movId;
    private String movNumber;
    private String movUrl;
    private int myUp;
    private int status;
    private int upCnt;

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public int getMyUp() {
        return this.myUp;
    }

    public void setMyUp(int i) {
        this.myUp = i;
    }

    public String getCreateUserIcon() {
        return this.createUserIcon;
    }

    public void setCreateUserIcon(String str) {
        this.createUserIcon = str;
    }

    public int getCreateUserId() {
        return this.createUserId;
    }

    public void setCreateUserId(int i) {
        this.createUserId = i;
    }

    public String getCreateUserName() {
        return this.createUserName;
    }

    public void setCreateUserName(String str) {
        this.createUserName = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getDiscuzNum() {
        return this.discuzNum;
    }

    public void setDiscuzNum(int i) {
        this.discuzNum = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getId() {
        return this.f29536id;
    }

    public void setId(int i) {
        this.f29536id = i;
    }

    public String getMovNumber() {
        return this.movNumber;
    }

    public void setMovNumber(String str) {
        this.movNumber = str;
    }

    public String getMovUrl() {
        return this.movUrl;
    }

    public void setMovUrl(String str) {
        this.movUrl = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getUpCnt() {
        return this.upCnt;
    }

    public void setUpCnt(int i) {
        this.upCnt = i;
    }
}
