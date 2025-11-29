package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTResponse */
/* loaded from: classes.dex */
public final class MTResponse<T> {
    private final int code;
    private final T data;
    private final String msg;

    public MTResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTResponse copy$default(MTResponse mTResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = mTResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = mTResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = mTResponse.data;
        }
        return mTResponse.copy(i, str, obj);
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

    public final MTResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new MTResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTResponse)) {
            return false;
        }
        MTResponse mTResponse = (MTResponse) obj;
        return this.code == mTResponse.code && C5964j.m2157a(this.msg, mTResponse.msg) && C5964j.m2157a(this.data, mTResponse.data);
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
        StringBuilder T = outline.m3646T("MTResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
