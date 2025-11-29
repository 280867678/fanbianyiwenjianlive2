package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class VipMembershipPackageBean implements Serializable {
    private String activityName;
    private int dailySend;
    private String desc;
    private String discount;
    private float discountedPrice;
    private long endTime;
    private int firstSend;

    /* renamed from: id */
    private int f29568id;
    private int isFirstRecharge;
    private int isRecommend;
    private float orignalPrice;
    private String packageIcon;
    private int packageIntegral;
    private int packageMonth;
    private String packageName;
    private String skuId;

    public String getActivityName() {
        return this.activityName;
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public float getDiscountedPrice() {
        return this.discountedPrice;
    }

    public void setDiscountedPrice(float f) {
        this.discountedPrice = f;
    }

    public int getId() {
        return this.f29568id;
    }

    public void setId(int i) {
        this.f29568id = i;
    }

    public int getIsRecommend() {
        return this.isRecommend;
    }

    public void setIsRecommend(int i) {
        this.isRecommend = i;
    }

    public float getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(float f) {
        this.orignalPrice = f;
    }

    public String getPackageIcon() {
        return this.packageIcon;
    }

    public void setPackageIcon(String str) {
        this.packageIcon = str;
    }

    public int getPackageIntegral() {
        return this.packageIntegral;
    }

    public void setPackageIntegral(int i) {
        this.packageIntegral = i;
    }

    public int getPackageMonth() {
        return this.packageMonth;
    }

    public void setPackageMonth(int i) {
        this.packageMonth = i;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public void setSkuId(String str) {
        this.skuId = str;
    }

    public int getIsFirstRecharge() {
        return this.isFirstRecharge;
    }

    public void setIsFirstRecharge(int i) {
        this.isFirstRecharge = i;
    }

    public int getFirstSend() {
        return this.firstSend;
    }

    public void setFirstSend(int i) {
        this.firstSend = i;
    }

    public int getDailySend() {
        return this.dailySend;
    }

    public void setDailySend(int i) {
        this.dailySend = i;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public void setEndTime(long j) {
        this.endTime = j;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getDiscount() {
        return this.discount;
    }

    public void setDiscount(String str) {
        this.discount = str;
    }
}
