package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse */
/* loaded from: classes.dex */
public final class RiYeResponse<T> {
    private final int code;
    private final T data;
    private final String msg;

    public RiYeResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeResponse copy$default(RiYeResponse riYeResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = riYeResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = riYeResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = riYeResponse.data;
        }
        return riYeResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.data;
    }

    public final RiYeResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new RiYeResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeResponse)) {
            return false;
        }
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        return this.code == riYeResponse.code && C5964j.m2157a(this.msg, riYeResponse.msg) && C5964j.m2157a(this.data, riYeResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int S = outline.m3647S(this.msg, Integer.hashCode(this.code) * 31, 31);
        T t = this.data;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
