package com.qq.ssw.v2.nidongde.p009hg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGResponse */
/* loaded from: classes.dex */
public final class HGResponse<T> {
    private final int code;
    private final T data;

    public HGResponse(int i, T t) {
        this.code = i;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HGResponse copy$default(HGResponse hGResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = hGResponse.code;
        }
        if ((i2 & 2) != 0) {
            obj = hGResponse.data;
        }
        return hGResponse.copy(i, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    public final HGResponse<T> copy(int i, T t) {
        return new HGResponse<>(i, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGResponse)) {
            return false;
        }
        HGResponse hGResponse = (HGResponse) obj;
        return this.code == hGResponse.code && C5964j.m2157a(this.data, hGResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.code) * 31;
        T t = this.data;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGResponse(code=");
        T.append(this.code);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
