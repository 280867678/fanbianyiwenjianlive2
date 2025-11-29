package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class GridItem implements Serializable {
    private AddressBean address;
    private int classId;
    private int filter;
    private String image;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String mins;
    private String movScore;
    private int movid;
    private int navCls;
    private String navLink;
    private int navid;
    private int pay;
    private String title;
    private int vipFlag;

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getPay() {
        return this.pay;
    }

    public void setPay(int i) {
        this.pay = i;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public String getNavLink() {
        return this.navLink;
    }

    public void setNavLink(String str) {
        this.navLink = str;
    }

    public int getFilter() {
        return this.filter;
    }

    public void setFilter(int i) {
        this.filter = i;
    }

    public int getClassId() {
        return this.classId;
    }

    public void setClassId(int i) {
        this.classId = i;
    }

    public int getNavCls() {
        return this.navCls;
    }

    public void setNavCls(int i) {
        this.navCls = i;
    }

    public int getNavid() {
        return this.navid;
    }

    public void setNavid(int i) {
        this.navid = i;
    }

    public int getMovid() {
        return this.movid;
    }

    public void setMovid(int i) {
        this.movid = i;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
