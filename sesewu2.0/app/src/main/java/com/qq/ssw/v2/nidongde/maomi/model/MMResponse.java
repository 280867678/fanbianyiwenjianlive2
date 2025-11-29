package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMResponse */
/* loaded from: classes.dex */
public final class MMResponse<T> {
    private final int code;
    private final T data;
    private final String message;

    public MMResponse(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        this.code = i;
        this.message = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMResponse copy$default(MMResponse mMResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = mMResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = mMResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = mMResponse.data;
        }
        return mMResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.data;
    }

    public final MMResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        return new MMResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMResponse)) {
            return false;
        }
        MMResponse mMResponse = (MMResponse) obj;
        return this.code == mMResponse.code && C5964j.m2157a(this.message, mMResponse.message) && C5964j.m2157a(this.data, mMResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int S = outline.m3647S(this.message, Integer.hashCode(this.code) * 31, 31);
        T t = this.data;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Response(code=");
        T.append(this.code);
        T.append(", msg='");
        T.append(this.message);
        T.append("', data=");
        return outline.m3655K(T, this.data, ')');
    }
}
