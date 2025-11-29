package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.detail;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.detail.YuMiDetailResponse */
/* loaded from: classes2.dex */
public class YuMiDetailResponse {
    @SerializedName("data")
    public Data mData;
    @SerializedName("errmsg")
    public String mErrmsg;
    @SerializedName("retcode")
    public int mRetcode;

    public Data getData() {
        return this.mData;
    }

    public String getErrmsg() {
        return this.mErrmsg;
    }

    public int getRetcode() {
        return this.mRetcode;
    }

    public void setData(Data data) {
        this.mData = data;
    }

    public void setErrmsg(String str) {
        this.mErrmsg = str;
    }

    public void setRetcode(int i) {
        this.mRetcode = i;
    }
}
