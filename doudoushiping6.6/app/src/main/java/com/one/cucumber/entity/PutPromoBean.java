package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class PutPromoBean {
    private String aliasName;
    private String myInviteCode;
    private String phone;
    private String regisTime;
    private long userId;

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public String getRegisTime() {
        return this.regisTime;
    }

    public void setRegisTime(String str) {
        this.regisTime = str;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }
}
