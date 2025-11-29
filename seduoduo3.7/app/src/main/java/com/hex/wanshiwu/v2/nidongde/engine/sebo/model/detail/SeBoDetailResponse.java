package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.detail;

import com.google.gson.annotations.Expose;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.detail.SeBoDetailResponse */
/* loaded from: classes2.dex */
public class SeBoDetailResponse {
    @Expose
    public Data data;
    @Expose
    public Long status;

    public Data getData() {
        return this.data;
    }

    public Long getStatus() {
        return this.status;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setStatus(Long l) {
        this.status = l;
    }
}
