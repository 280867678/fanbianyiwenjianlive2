package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YTResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse */
/* loaded from: classes.dex */
public final class YTResponse<T> {
    private final int code;
    private final T data;
    private final String msg;

    public YTResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YTResponse copy$default(YTResponse yTResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yTResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = yTResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = yTResponse.data;
        }
        return yTResponse.copy(i, str, obj);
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

    public final YTResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new YTResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTResponse)) {
            return false;
        }
        YTResponse yTResponse = (YTResponse) obj;
        return this.code == yTResponse.code && C5964j.m2157a(this.msg, yTResponse.msg) && C5964j.m2157a(this.data, yTResponse.data);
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
        StringBuilder T = outline.m3646T("YTResponse(code=");
        T.append(this.code);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
