package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHZQLabel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHZQLabel */
/* loaded from: classes.dex */
public final class KHZQLabel {
    private final String labelClassifyId;
    private final String labelClassifyName;

    public KHZQLabel(String str, String str2) {
        C5964j.m2153e(str, "labelClassifyName");
        C5964j.m2153e(str2, "labelClassifyId");
        this.labelClassifyName = str;
        this.labelClassifyId = str2;
    }

    public static /* synthetic */ KHZQLabel copy$default(KHZQLabel kHZQLabel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHZQLabel.labelClassifyName;
        }
        if ((i & 2) != 0) {
            str2 = kHZQLabel.labelClassifyId;
        }
        return kHZQLabel.copy(str, str2);
    }

    public final String component1() {
        return this.labelClassifyName;
    }

    public final String component2() {
        return this.labelClassifyId;
    }

    public final KHZQLabel copy(String str, String str2) {
        C5964j.m2153e(str, "labelClassifyName");
        C5964j.m2153e(str2, "labelClassifyId");
        return new KHZQLabel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabel)) {
            return false;
        }
        KHZQLabel kHZQLabel = (KHZQLabel) obj;
        return C5964j.m2157a(this.labelClassifyName, kHZQLabel.labelClassifyName) && C5964j.m2157a(this.labelClassifyId, kHZQLabel.labelClassifyId);
    }

    public final String getLabelClassifyId() {
        return this.labelClassifyId;
    }

    public final String getLabelClassifyName() {
        return this.labelClassifyName;
    }

    public int hashCode() {
        return this.labelClassifyId.hashCode() + (this.labelClassifyName.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHZQLabel(labelClassifyName=");
        T.append(this.labelClassifyName);
        T.append(", labelClassifyId=");
        return outline.m3654L(T, this.labelClassifyId, ')');
    }
}
