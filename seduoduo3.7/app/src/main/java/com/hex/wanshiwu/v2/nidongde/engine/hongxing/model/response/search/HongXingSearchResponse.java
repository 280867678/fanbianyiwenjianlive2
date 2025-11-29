package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.search;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.search.HongXingSearchResponse */
/* loaded from: classes2.dex */
public class HongXingSearchResponse {
    public long code;
    public List<Datum> data;
    public String msg;

    public long getCode() {
        return this.code;
    }

    public List<Datum> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(long j) {
        this.code = j;
    }

    public void setData(List<Datum> list) {
        this.data = list;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
