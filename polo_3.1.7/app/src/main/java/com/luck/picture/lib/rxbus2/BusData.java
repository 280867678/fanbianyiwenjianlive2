package com.luck.picture.lib.rxbus2;

/* loaded from: classes.dex */
public class BusData {
    public String id;
    public String status;

    public BusData() {
    }

    public String getId() {
        return this.id;
    }

    public String getStatus() {
        return this.status;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public BusData(String str, String str2) {
        this.id = str;
        this.status = str2;
    }
}
