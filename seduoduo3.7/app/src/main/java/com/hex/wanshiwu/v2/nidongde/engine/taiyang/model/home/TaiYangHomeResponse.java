package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home;

import com.google.gson.annotations.Expose;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home.TaiYangHomeResponse */
/* loaded from: classes2.dex */
public class TaiYangHomeResponse {
    @Expose
    public Long code;
    @Expose
    public String msg;
    @Expose
    public Rescont rescont;

    public Long getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public Rescont getRescont() {
        return this.rescont;
    }

    public void setCode(Long l) {
        this.code = l;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRescont(Rescont rescont) {
        this.rescont = rescont;
    }
}
