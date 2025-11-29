package com.tomatolive.library.model;

/* loaded from: classes2.dex */
public class ExpenseCarDetailEntity {
    private String createTime = "";
    private String carId = "";
    private String gold = "";
    private String carName = "";
    private String duringDate = "";

    public String getCarId() {
        return this.carId;
    }

    public String getCarName() {
        return this.carName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getDuringDate() {
        return this.duringDate;
    }

    public String getGold() {
        return this.gold;
    }

    public void setCarId(String str) {
        this.carId = str;
    }

    public void setCarName(String str) {
        this.carName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setDuringDate(String str) {
        this.duringDate = str;
    }

    public void setGold(String str) {
        this.gold = str;
    }

    public String toString() {
        return "ExpenseCarDetailEntity{createTime='" + this.createTime + "', carId='" + this.carId + "', gold='" + this.gold + "', carName='" + this.carName + "', duringDate='" + this.duringDate + "'}";
    }
}
