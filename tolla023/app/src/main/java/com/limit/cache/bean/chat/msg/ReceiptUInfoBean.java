package com.limit.cache.bean.chat.msg;

import java.io.Serializable;

/* loaded from: classes.dex */
public class ReceiptUInfoBean implements Serializable, Comparable<ReceiptUInfoBean> {
    private String account;
    private String avatar;

    /* renamed from: id */
    private int f23143id;
    private int is_admin;
    private int is_say;
    private String nick_name;
    private int sex;

    public ReceiptUInfoBean(int i, String str) {
        this.nick_name = str;
        this.f23143id = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(ReceiptUInfoBean receiptUInfoBean) {
        return this.is_admin - receiptUInfoBean.is_admin;
    }

    public String getAccount() {
        return this.account;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getId() {
        return this.f23143id;
    }

    public int getIs_admin() {
        return this.is_admin;
    }

    public int getIs_say() {
        return this.is_say;
    }

    public String getNick_name() {
        return this.nick_name;
    }

    public int getSex() {
        return this.sex;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setId(int i) {
        this.f23143id = i;
    }

    public void setIs_admin(int i) {
        this.is_admin = i;
    }

    public void setIs_say(int i) {
        this.is_say = i;
    }

    public void setNick_name(String str) {
        this.nick_name = str;
    }

    public void setSex(int i) {
        this.sex = i;
    }
}
