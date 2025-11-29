package com.qq.ssw.v2.nidongde.yaojing.api.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse */
/* loaded from: classes.dex */
public final class YJResponse<T> {
    private final int err;
    private final T ext;
    private final String msg;

    public YJResponse(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        this.err = i;
        this.msg = str;
        this.ext = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJResponse copy$default(YJResponse yJResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yJResponse.err;
        }
        if ((i2 & 2) != 0) {
            str = yJResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = yJResponse.ext;
        }
        return yJResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.err;
    }

    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.ext;
    }

    public final YJResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "msg");
        return new YJResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJResponse)) {
            return false;
        }
        YJResponse yJResponse = (YJResponse) obj;
        return this.err == yJResponse.err && C5964j.m2157a(this.msg, yJResponse.msg) && C5964j.m2157a(this.ext, yJResponse.ext);
    }

    public final int getErr() {
        return this.err;
    }

    public final T getExt() {
        return this.ext;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int S = outline.m3647S(this.msg, Integer.hashCode(this.err) * 31, 31);
        T t = this.ext;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJResponse(err=");
        T.append(this.err);
        T.append(", msg=");
        T.append(this.msg);
        T.append(", ext=");
        return outline.m3655K(T, this.ext, ')');
    }
}
