package com.tomatolive.library.model;

/* loaded from: classes2.dex */
public class IncomeGuardDetailEntity {
    private String guardId = "";
    private String userName = "";
    private String anchorIncomeGold = "";
    private String createTime = "";
    private String guardName = "";
    private String guardType = "";

    public String getAnchorIncomeGold() {
        return this.anchorIncomeGold;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getGuardId() {
        return this.guardId;
    }

    public String getGuardName() {
        return this.guardName;
    }

    public String getGuardType() {
        return this.guardType;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setAnchorIncomeGold(String str) {
        this.anchorIncomeGold = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setGuardId(String str) {
        this.guardId = str;
    }

    public void setGuardName(String str) {
        this.guardName = str;
    }

    public void setGuardType(String str) {
        this.guardType = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String toString() {
        return "IncomeGuardDetailEntity{guardId='" + this.guardId + "', userName='" + this.userName + "', anchorIncomeGold='" + this.anchorIncomeGold + "', createTime='" + this.createTime + "', guardName='" + this.guardName + "', guardType='" + this.guardType + "'}";
    }
}
