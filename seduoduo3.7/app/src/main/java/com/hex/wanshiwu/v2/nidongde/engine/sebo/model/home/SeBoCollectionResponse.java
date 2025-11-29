package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home;

import com.google.gson.annotations.Expose;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home.SeBoCollectionResponse */
/* loaded from: classes2.dex */
public class SeBoCollectionResponse {
    @Expose
    public Data data;
    @Expose
    public String message;
    @Expose
    public Boolean rel;
    @Expose
    public Long status;

    public Data getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public Boolean getRel() {
        return this.rel;
    }

    public Long getStatus() {
        return this.status;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRel(Boolean bool) {
        this.rel = bool;
    }

    public void setStatus(Long l) {
        this.status = l;
    }
}
