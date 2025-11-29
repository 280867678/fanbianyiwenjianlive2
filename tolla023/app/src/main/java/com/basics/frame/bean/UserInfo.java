package com.basics.frame.bean;

import java.io.Serializable;
import p063c.p120j.p189c.p191x.AbstractC2836c;

/* loaded from: classes.dex */
public class UserInfo implements Serializable {
    private String account;
    private String avatar;
    private int bind_ob;
    private String expire_time;
    private String expire_time1;
    private int is_sex;
    private int is_super_vip;
    private int is_vip;
    private int is_visitor;
    private String mobile;
    private String nick_name;
    private String ob_name;
    private String re_today_view_times;
    private int sex;
    private String super_vip_expire_time;
    private String token;
    @AbstractC2836c("id")
    private String userId;

    public String getAccount() {
        return this.account;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getBind_ob() {
        return this.bind_ob;
    }

    public String getExpire_time() {
        return this.expire_time;
    }

    public String getExpire_time1() {
        return this.expire_time1;
    }

    public int getIs_sex() {
        return this.is_sex;
    }

    public int getIs_super_vip() {
        return this.is_super_vip;
    }

    public int getIs_vip() {
        return this.is_vip;
    }

    public int getIs_visitor() {
        return this.is_visitor;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getNick_name() {
        return this.nick_name;
    }

    public String getOb_name() {
        return this.ob_name;
    }

    public String getRe_today_view_times() {
        return this.re_today_view_times;
    }

    public int getSex() {
        return this.sex;
    }

    public String getSuper_vip_expire_time() {
        return this.super_vip_expire_time;
    }

    public String getToken() {
        return this.token;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBind_ob(int i) {
        this.bind_ob = i;
    }

    public void setExpire_time(String str) {
        this.expire_time = str;
    }

    public void setExpire_time1(String str) {
        this.expire_time1 = str;
    }

    public void setIs_sex(int i) {
        this.is_sex = i;
    }

    public void setIs_super_vip(int i) {
        this.is_super_vip = i;
    }

    public void setIs_vip(int i) {
        this.is_vip = i;
    }

    public void setIs_visitor(int i) {
        this.is_visitor = i;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setNick_name(String str) {
        this.nick_name = str;
    }

    public void setOb_name(String str) {
        this.ob_name = str;
    }

    public void setRe_today_view_times(String str) {
        this.re_today_view_times = str;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public void setSuper_vip_expire_time(String str) {
        this.super_vip_expire_time = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        return "UserInfo{userId='" + this.userId + "', token='" + this.token + "'}";
    }
}
