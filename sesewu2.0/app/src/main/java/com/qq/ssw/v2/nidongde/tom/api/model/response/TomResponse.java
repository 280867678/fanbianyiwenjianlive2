package com.qq.ssw.v2.nidongde.tom.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TomResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.model.response.TomResponse */
/* loaded from: classes.dex */
public final class TomResponse<T> {
    private final T data;
    private final String message;
    private final int status_code;

    public TomResponse(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        this.status_code = i;
        this.message = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TomResponse copy$default(TomResponse tomResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = tomResponse.status_code;
        }
        if ((i2 & 2) != 0) {
            str = tomResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = tomResponse.data;
        }
        return tomResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.status_code;
    }

    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.data;
    }

    public final TomResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        return new TomResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomResponse)) {
            return false;
        }
        TomResponse tomResponse = (TomResponse) obj;
        return this.status_code == tomResponse.status_code && C5964j.m2157a(this.message, tomResponse.message) && C5964j.m2157a(this.data, tomResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public int hashCode() {
        int S = outline.m3647S(this.message, Integer.hashCode(this.status_code) * 31, 31);
        T t = this.data;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TomResponse(status_code=");
        T.append(this.status_code);
        T.append(", message=");
        T.append(this.message);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
