package com.qq.ssw.v2.nidongde.hongxing.api.model;

/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HongXingDetailRequest */
/* loaded from: classes.dex */
public class HongXingDetailRequest {
    private String uid;
    private String vid;

    public HongXingDetailRequest() {
    }

    public String getUid() {
        return this.uid;
    }

    public String getVid() {
        return this.vid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }

    public HongXingDetailRequest(String str, String str2) {
        this.uid = str;
        this.vid = str2;
    }
}
