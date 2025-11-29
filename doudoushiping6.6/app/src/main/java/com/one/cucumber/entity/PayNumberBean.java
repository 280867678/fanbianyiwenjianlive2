package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class PayNumberBean implements Serializable {
    private int coinNumber;
    private String correctNumber;
    private String createUserIcon;
    private int createUserId;
    private String createUserName;
    private int discuzNum;
    private String gmtCreate;

    /* renamed from: id */
    private int f29537id;
    private String imageUrl;
    private int movId;
    private String movUrl;
    private int myUp;
    private int respondent;
    private String respondentNickName;
    private boolean showGif;
    private int status;
    private int upCnt;

    public String getMovUrl() {
        return this.movUrl;
    }

    public void setMovUrl(String str) {
        this.movUrl = str;
    }

    public boolean isShowGif() {
        return this.showGif;
    }

    public void setShowGif(boolean z) {
        this.showGif = z;
    }

    public int getMyUp() {
        return this.myUp;
    }

    public void setMyUp(int i) {
        this.myUp = i;
    }

    public int getCoinNumber() {
        return this.coinNumber;
    }

    public void setCoinNumber(int i) {
        this.coinNumber = i;
    }

    public String getCorrectNumber() {
        return this.correctNumber;
    }

    public void setCorrectNumber(String str) {
        this.correctNumber = str;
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
        return this.f29537id;
    }

    public void setId(int i) {
        this.f29537id = i;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public int getRespondent() {
        return this.respondent;
    }

    public void setRespondent(int i) {
        this.respondent = i;
    }

    public String getRespondentNickName() {
        return this.respondentNickName;
    }

    public void setRespondentNickName(String str) {
        this.respondentNickName = str;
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
