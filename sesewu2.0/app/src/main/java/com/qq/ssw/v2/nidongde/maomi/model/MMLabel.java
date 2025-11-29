package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMLabel */
/* loaded from: classes.dex */
public final class MMLabel {
    private final String name;

    public MMLabel(String str) {
        C5964j.m2153e(str, "name");
        this.name = str;
    }

    public static /* synthetic */ MMLabel copy$default(MMLabel mMLabel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mMLabel.name;
        }
        return mMLabel.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    public final MMLabel copy(String str) {
        C5964j.m2153e(str, "name");
        return new MMLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MMLabel) && C5964j.m2157a(this.name, ((MMLabel) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MMLabel(name="), this.name, ')');
    }
}
