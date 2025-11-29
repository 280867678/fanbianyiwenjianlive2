package com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.search;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.search.QiuKuiSearchResponse */
/* loaded from: classes2.dex */
public class QiuKuiSearchResponse {
    public long code;
    public String msg;
    public Rescont rescont;

    public long getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public Rescont getRescont() {
        return this.rescont;
    }

    public void setCode(long j) {
        this.code = j;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRescont(Rescont rescont) {
        this.rescont = rescont;
    }
}
