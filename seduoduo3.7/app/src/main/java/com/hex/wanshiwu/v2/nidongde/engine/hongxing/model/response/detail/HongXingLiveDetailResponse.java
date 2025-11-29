package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail.HongXingLiveDetailResponse */
/* loaded from: classes2.dex */
public class HongXingLiveDetailResponse {
    public long code;
    public HXLiveData data;
    public String msg;

    public long getCode() {
        return this.code;
    }

    public HXLiveData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(long j) {
        this.code = j;
    }

    public void setData(HXLiveData hXLiveData) {
        this.data = hXLiveData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
