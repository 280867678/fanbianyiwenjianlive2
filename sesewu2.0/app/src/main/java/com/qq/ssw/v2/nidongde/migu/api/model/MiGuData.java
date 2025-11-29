package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuData */
/* loaded from: classes.dex */
public final class MiGuData<T> {
    private final T info;

    public MiGuData(T t) {
        this.info = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MiGuData copy$default(MiGuData miGuData, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = miGuData.info;
        }
        return miGuData.copy(obj);
    }

    public final T component1() {
        return this.info;
    }

    public final MiGuData<T> copy(T t) {
        return new MiGuData<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MiGuData) && C5964j.m2157a(this.info, ((MiGuData) obj).info);
    }

    public final T getInfo() {
        return this.info;
    }

    public int hashCode() {
        T t = this.info;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    public String toString() {
        return outline.m3655K(outline.m3646T("MiGuData(info="), this.info, ')');
    }
}
