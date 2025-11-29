package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHResponse */
/* loaded from: classes.dex */
public final class KHResponse<T> {
    private final int code;
    private final T data;
    private final String message;

    public KHResponse(int i, T t, String str) {
        C5964j.m2153e(str, "message");
        this.code = i;
        this.data = t;
        this.message = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHResponse copy$default(KHResponse kHResponse, int i, Object obj, String str, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = kHResponse.code;
        }
        if ((i2 & 2) != 0) {
            obj = kHResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = kHResponse.message;
        }
        return kHResponse.copy(i, obj, str);
    }

    public final int component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final KHResponse<T> copy(int i, T t, String str) {
        C5964j.m2153e(str, "message");
        return new KHResponse<>(i, t, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHResponse)) {
            return false;
        }
        KHResponse kHResponse = (KHResponse) obj;
        return this.code == kHResponse.code && C5964j.m2157a(this.data, kHResponse.data) && C5964j.m2157a(this.message, kHResponse.message);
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
        int hashCode = Integer.hashCode(this.code) * 31;
        T t = this.data;
        return this.message.hashCode() + ((hashCode + (t == null ? 0 : t.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHResponse(code=");
        T.append(this.code);
        T.append(", data=");
        T.append(this.data);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
