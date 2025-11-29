package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search.SeBoSearchResponse */
/* loaded from: classes2.dex */
public class SeBoSearchResponse {
    @SerializedName("data")
    public Data mData;
    @SerializedName("status")
    public Long mStatus;

    public Data getData() {
        return this.mData;
    }

    public Long getStatus() {
        return this.mStatus;
    }

    public void setData(Data data) {
        this.mData = data;
    }

    public void setStatus(Long l) {
        this.mStatus = l;
    }
}
