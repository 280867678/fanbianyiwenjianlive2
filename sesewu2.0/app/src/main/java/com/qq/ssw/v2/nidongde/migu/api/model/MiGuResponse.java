package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse */
/* loaded from: classes.dex */
public final class MiGuResponse<T> {
    private final MiGuData<T> data;
    private final int ret;

    public MiGuResponse(int i, MiGuData<T> miGuData) {
        C5964j.m2153e(miGuData, "data");
        this.ret = i;
        this.data = miGuData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MiGuResponse copy$default(MiGuResponse miGuResponse, int i, MiGuData miGuData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = miGuResponse.ret;
        }
        if ((i2 & 2) != 0) {
            miGuData = miGuResponse.data;
        }
        return miGuResponse.copy(i, miGuData);
    }

    public final int component1() {
        return this.ret;
    }

    public final MiGuData<T> component2() {
        return this.data;
    }

    public final MiGuResponse<T> copy(int i, MiGuData<T> miGuData) {
        C5964j.m2153e(miGuData, "data");
        return new MiGuResponse<>(i, miGuData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuResponse)) {
            return false;
        }
        MiGuResponse miGuResponse = (MiGuResponse) obj;
        return this.ret == miGuResponse.ret && C5964j.m2157a(this.data, miGuResponse.data);
    }

    public final MiGuData<T> getData() {
        return this.data;
    }

    public final int getRet() {
        return this.ret;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.ret) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuResponse(ret=");
        T.append(this.ret);
        T.append(", data=");
        T.append(this.data);
        T.append(')');
        return T.toString();
    }
}
