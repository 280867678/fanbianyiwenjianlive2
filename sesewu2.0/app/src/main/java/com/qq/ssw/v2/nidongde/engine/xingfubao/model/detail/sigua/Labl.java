package com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Labl.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua.Labl */
/* loaded from: classes.dex */
public final class Labl {

    /* renamed from: id */
    private final int f2745id;
    private final String name;

    public Labl(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2745id = i;
        this.name = str;
    }

    public static /* synthetic */ Labl copy$default(Labl labl, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = labl.f2745id;
        }
        if ((i2 & 2) != 0) {
            str = labl.name;
        }
        return labl.copy(i, str);
    }

    public final int component1() {
        return this.f2745id;
    }

    public final String component2() {
        return this.name;
    }

    public final Labl copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new Labl(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Labl)) {
            return false;
        }
        Labl labl = (Labl) obj;
        return this.f2745id == labl.f2745id && C5964j.m2157a(this.name, labl.name);
    }

    public final int getId() {
        return this.f2745id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2745id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Labl(id=");
        T.append(this.f2745id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
