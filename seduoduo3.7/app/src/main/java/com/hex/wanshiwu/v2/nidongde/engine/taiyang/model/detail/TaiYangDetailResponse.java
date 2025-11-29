package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail.TaiYangDetailResponse */
/* loaded from: classes2.dex */
public class TaiYangDetailResponse {
    @SerializedName("code")
    public Long mCode;
    @SerializedName("msg")
    public String mMsg;
    @SerializedName("rescont")
    public Rescont mRescont;

    public Long getCode() {
        return this.mCode;
    }

    public String getMsg() {
        return this.mMsg;
    }

    public Rescont getRescont() {
        return this.mRescont;
    }

    public void setCode(Long l) {
        this.mCode = l;
    }

    public void setMsg(String str) {
        this.mMsg = str;
    }

    public void setRescont(Rescont rescont) {
        this.mRescont = rescont;
    }
}
