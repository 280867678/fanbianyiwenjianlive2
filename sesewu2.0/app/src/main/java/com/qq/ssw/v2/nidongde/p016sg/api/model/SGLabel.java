package com.qq.ssw.v2.nidongde.p016sg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.api.model.SGLabel */
/* loaded from: classes.dex */
public final class SGLabel {

    /* renamed from: id */
    private final int f2946id;
    private final String name;

    public SGLabel(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2946id = i;
        this.name = str;
    }

    public static /* synthetic */ SGLabel copy$default(SGLabel sGLabel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGLabel.f2946id;
        }
        if ((i2 & 2) != 0) {
            str = sGLabel.name;
        }
        return sGLabel.copy(i, str);
    }

    public final int component1() {
        return this.f2946id;
    }

    public final String component2() {
        return this.name;
    }

    public final SGLabel copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new SGLabel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGLabel)) {
            return false;
        }
        SGLabel sGLabel = (SGLabel) obj;
        return this.f2946id == sGLabel.f2946id && C5964j.m2157a(this.name, sGLabel.name);
    }

    public final int getId() {
        return this.f2946id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2946id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGLabel(id=");
        T.append(this.f2946id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
