package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingDetailRequest */
/* loaded from: classes2.dex */
public class HongXingDetailRequest {
    public String uid;
    public String vid;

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
