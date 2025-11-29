package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.search.YuMiSearchResponse */
/* loaded from: classes2.dex */
public class YuMiSearchResponse {
    public Data data;
    public String errmsg;
    public long retcode;

    public Data getData() {
        return this.data;
    }

    public String getErrmsg() {
        return this.errmsg;
    }

    public long getRetcode() {
        return this.retcode;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setErrmsg(String str) {
        this.errmsg = str;
    }

    public void setRetcode(long j) {
        this.retcode = j;
    }
}
