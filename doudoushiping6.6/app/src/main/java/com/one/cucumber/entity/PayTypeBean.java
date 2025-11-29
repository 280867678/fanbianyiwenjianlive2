package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class PayTypeBean implements Serializable {

    /* renamed from: id */
    private int f29540id;
    private boolean isFixed;
    private int largestTransaction;
    private ArrayList<VipPackageBean> onlineLst;
    private String payName;
    private String payType;
    private String showName;
    private int skipType;
    private int smallestTransaction;
    private String switchShow;
    private String warning;

    public String getSwitchShow() {
        return this.switchShow;
    }

    public String getWarning() {
        return this.warning;
    }

    public int getSmallestTransaction() {
        return this.smallestTransaction;
    }

    public void setSmallestTransaction(int i) {
        this.smallestTransaction = i;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public String getShowName() {
        return this.showName;
    }

    public void setShowName(String str) {
        this.showName = str;
    }

    public int getSkipType() {
        return this.skipType;
    }

    public void setSkipType(int i) {
        this.skipType = i;
    }

    public String getPayName() {
        return this.payName;
    }

    public void setPayName(String str) {
        this.payName = str;
    }

    public int getId() {
        return this.f29540id;
    }

    public void setId(int i) {
        this.f29540id = i;
    }

    public boolean getFixed() {
        return this.isFixed;
    }

    public void setFixed(boolean z) {
        this.isFixed = z;
    }

    public ArrayList<VipPackageBean> getOnlineLst() {
        return this.onlineLst;
    }

    public void setOnlineLst(ArrayList<VipPackageBean> arrayList) {
        this.onlineLst = arrayList;
    }

    public int getLargestTransaction() {
        return this.largestTransaction;
    }

    public void setLargestTransaction(int i) {
        this.largestTransaction = i;
    }
}
