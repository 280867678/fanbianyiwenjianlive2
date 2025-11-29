package com.qq.ssw.v2.nidongde.miehuoguan.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MieHuoGuanResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanResponse */
/* loaded from: classes.dex */
public final class MieHuoGuanResponse<T> {
    private final String code;
    private final T data;

    public MieHuoGuanResponse(String str, T t) {
        C5964j.m2153e(str, "code");
        this.code = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MieHuoGuanResponse copy$default(MieHuoGuanResponse mieHuoGuanResponse, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = mieHuoGuanResponse.code;
        }
        if ((i & 2) != 0) {
            obj = mieHuoGuanResponse.data;
        }
        return mieHuoGuanResponse.copy(str, obj);
    }

    public final String component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    public final MieHuoGuanResponse<T> copy(String str, T t) {
        C5964j.m2153e(str, "code");
        return new MieHuoGuanResponse<>(str, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MieHuoGuanResponse)) {
            return false;
        }
        MieHuoGuanResponse mieHuoGuanResponse = (MieHuoGuanResponse) obj;
        return C5964j.m2157a(this.code, mieHuoGuanResponse.code) && C5964j.m2157a(this.data, mieHuoGuanResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode = this.code.hashCode() * 31;
        T t = this.data;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MieHuoGuanResponse(code=");
        T.append(this.code);
        T.append(", data=");
        return outline.m3655K(T, this.data, ')');
    }
}
