package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class CashWithdrawRecordBean implements Serializable {
    private String create_time;
    private String descs;

    /* renamed from: id */
    private int f29484id;
    private String order_id;
    private double order_money;
    private String withdraw_account;
    private String withdraw_account_name;
    private int withdraw_status;
    private int withdraw_type;

    public String getOrder_id() {
        return this.order_id;
    }

    public void setOrder_id(String str) {
        this.order_id = str;
    }

    public String getWithdraw_account() {
        return this.withdraw_account;
    }

    public void setWithdraw_account(String str) {
        this.withdraw_account = str;
    }

    public String getCreate_time() {
        return this.create_time;
    }

    public void setCreate_time(String str) {
        this.create_time = str;
    }

    public int getWithdraw_type() {
        return this.withdraw_type;
    }

    public void setWithdraw_type(int i) {
        this.withdraw_type = i;
    }

    public int getWithdraw_status() {
        return this.withdraw_status;
    }

    public void setWithdraw_status(int i) {
        this.withdraw_status = i;
    }

    public double getOrder_money() {
        return this.order_money;
    }

    public void setOrder_money(double d) {
        this.order_money = d;
    }

    public int getId() {
        return this.f29484id;
    }

    public void setId(int i) {
        this.f29484id = i;
    }

    public String getWithdraw_account_name() {
        return this.withdraw_account_name;
    }

    public void setWithdraw_account_name(String str) {
        this.withdraw_account_name = str;
    }

    public String getDescs() {
        return this.descs;
    }

    public void setDescs(String str) {
        this.descs = str;
    }
}
