package com.one.cucumber.entity.event;

import com.one.cucumber.entity.AddressBean;

/* loaded from: classes4.dex */
public class GirlMovChangeEvent {
    private AddressBean address;
    private int movId;
    private String movName;

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public GirlMovChangeEvent(int i, AddressBean addressBean) {
        this.movId = i;
        this.address = addressBean;
    }

    public GirlMovChangeEvent(int i, AddressBean addressBean, String str) {
        this.movId = i;
        this.address = addressBean;
        this.movName = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }
}
