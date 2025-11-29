package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.YuMiHomeResponse */
/* loaded from: classes2.dex */
public class YuMiHomeResponse {
    @SerializedName("data")
    public Data mData;
    @SerializedName("errmsg")
    public String mErrmsg;
    @SerializedName("retcode")
    public Long mRetcode;

    public Data getData() {
        return this.mData;
    }

    public String getErrmsg() {
        return this.mErrmsg;
    }

    public Long getRetcode() {
        return this.mRetcode;
    }

    public void setData(Data data) {
        this.mData = data;
    }

    public void setErrmsg(String str) {
        this.mErrmsg = str;
    }

    public void setRetcode(Long l) {
        this.mRetcode = l;
    }
}
