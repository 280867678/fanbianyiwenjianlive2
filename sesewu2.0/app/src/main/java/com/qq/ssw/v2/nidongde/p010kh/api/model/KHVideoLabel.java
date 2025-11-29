package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHVideoLabel */
/* loaded from: classes.dex */
public final class KHVideoLabel {
    private final String lableId;

    public KHVideoLabel(String str) {
        C5964j.m2153e(str, "lableId");
        this.lableId = str;
    }

    public static /* synthetic */ KHVideoLabel copy$default(KHVideoLabel kHVideoLabel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHVideoLabel.lableId;
        }
        return kHVideoLabel.copy(str);
    }

    public final String component1() {
        return this.lableId;
    }

    public final KHVideoLabel copy(String str) {
        C5964j.m2153e(str, "lableId");
        return new KHVideoLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHVideoLabel) && C5964j.m2157a(this.lableId, ((KHVideoLabel) obj).lableId);
    }

    public final String getLableId() {
        return this.lableId;
    }

    public int hashCode() {
        return this.lableId.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("KHVideoLabel(lableId="), this.lableId, ')');
    }
}
