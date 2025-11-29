package com.qq.ssw.v2.nidongde.regou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouBaseResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse */
/* loaded from: classes.dex */
public final class ReGouBaseResponse<T> {
    private final int code;
    private final T data;
    private final String message;

    public ReGouBaseResponse(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        this.code = i;
        this.message = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReGouBaseResponse copy$default(ReGouBaseResponse reGouBaseResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = reGouBaseResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = reGouBaseResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = reGouBaseResponse.data;
        }
        return reGouBaseResponse.copy(i, str, obj);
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

    public final ReGouBaseResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        return new ReGouBaseResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouBaseResponse)) {
            return false;
        }
        ReGouBaseResponse reGouBaseResponse = (ReGouBaseResponse) obj;
        return this.code == reGouBaseResponse.code && C5964j.m2157a(this.message, reGouBaseResponse.message) && C5964j.m2157a(this.data, reGouBaseResponse.data);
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
        StringBuilder T = outline.m3646T("ReGouBaseResponse(code=");
        T.append(this.code);
        T.append(", message=");
        T.append(this.message);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
