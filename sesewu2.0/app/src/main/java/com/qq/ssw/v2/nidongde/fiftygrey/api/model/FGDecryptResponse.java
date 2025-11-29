package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGDecryptResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse */
/* loaded from: classes.dex */
public final class FGDecryptResponse<T> {
    private final T data;
    private final int status;

    public FGDecryptResponse(int i, T t) {
        this.status = i;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGDecryptResponse copy$default(FGDecryptResponse fGDecryptResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = fGDecryptResponse.status;
        }
        if ((i2 & 2) != 0) {
            obj = fGDecryptResponse.data;
        }
        return fGDecryptResponse.copy(i, obj);
    }

    public final int component1() {
        return this.status;
    }

    public final T component2() {
        return this.data;
    }

    public final FGDecryptResponse<T> copy(int i, T t) {
        return new FGDecryptResponse<>(i, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGDecryptResponse)) {
            return false;
        }
        FGDecryptResponse fGDecryptResponse = (FGDecryptResponse) obj;
        return this.status == fGDecryptResponse.status && C5964j.m2157a(this.data, fGDecryptResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.status) * 31;
        T t = this.data;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGDecryptResponse(status=");
        T.append(this.status);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
