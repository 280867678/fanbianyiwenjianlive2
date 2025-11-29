package com.qq.ssw.v2.nidongde.bale.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLResponse */
/* loaded from: classes.dex */
public final class BLResponse<T> {
    private final String message;
    private final T result;
    private final int status;

    public BLResponse(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        this.status = i;
        this.message = str;
        this.result = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLResponse copy$default(BLResponse bLResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = bLResponse.status;
        }
        if ((i2 & 2) != 0) {
            str = bLResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = bLResponse.result;
        }
        return bLResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.status;
    }

    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.result;
    }

    public final BLResponse<T> copy(int i, String str, T t) {
        C5964j.m2153e(str, "message");
        return new BLResponse<>(i, str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLResponse)) {
            return false;
        }
        BLResponse bLResponse = (BLResponse) obj;
        return this.status == bLResponse.status && C5964j.m2157a(this.message, bLResponse.message) && C5964j.m2157a(this.result, bLResponse.result);
    }

    public final String getMessage() {
        return this.message;
    }

    public final T getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int S = outline.m3647S(this.message, Integer.hashCode(this.status) * 31, 31);
        T t = this.result;
        return S + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLResponse(status=");
        T.append(this.status);
        T.append(", message=");
        T.append(this.message);
        T.append(", result=");
        return outline.m3655K(T, this.result, ')');
    }
}
