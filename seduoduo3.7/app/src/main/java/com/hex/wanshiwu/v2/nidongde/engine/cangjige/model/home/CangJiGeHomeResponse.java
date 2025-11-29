package com.hex.wanshiwu.v2.nidongde.engine.cangjige.model.home;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.cangjige.model.home.CangJiGeHomeResponse */
/* loaded from: classes2.dex */
public class CangJiGeHomeResponse {
    public List<Datum> Data;
    public long code;
    public String msg;

    public long getCode() {
        return this.code;
    }

    public List<Datum> getData() {
        return this.Data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(long j) {
        this.code = j;
    }

    public void setData(List<Datum> list) {
        this.Data = list;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
