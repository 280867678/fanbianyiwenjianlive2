package com.qq.ssw.v2.nidongde.engine.aiqu.model.response.home;

import java.util.List;

/* renamed from: com.qq.ssw.v2.nidongde.engine.aiqu.model.response.home.AiQuHomeResponse */
/* loaded from: classes.dex */
public class AiQuHomeResponse {
    private long code;
    private List<Datum> data;
    private String msg;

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
