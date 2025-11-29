package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class VipPayrecordBean {
    private String gmt_create;
    private int orderAmount;
    private String order_id;
    private String package_name;
    private String pay_name;
    private int recharge_money;
    private String state;

    public String getGmt_create() {
        return this.gmt_create;
    }

    public void setGmt_create(String str) {
        this.gmt_create = str;
    }

    public int getRecharge_money() {
        return this.recharge_money;
    }

    public void setRecharge_money(int i) {
        this.recharge_money = i;
    }

    public String getPackage_name() {
        return this.package_name;
    }

    public void setPackage_name(String str) {
        this.package_name = str;
    }

    public String getPay_name() {
        return this.pay_name;
    }

    public void setPay_name(String str) {
        this.pay_name = str;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String getOrder_id() {
        return this.order_id;
    }

    public void setOrder_id(String str) {
        this.order_id = str;
    }

    public int getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(int i) {
        this.orderAmount = i;
    }
}
