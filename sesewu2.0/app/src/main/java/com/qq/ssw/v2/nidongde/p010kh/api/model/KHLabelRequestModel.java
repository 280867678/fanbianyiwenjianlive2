package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHLabelRequestModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHLabelRequestModel */
/* loaded from: classes.dex */
public final class KHLabelRequestModel {
    private final String lableId;

    public KHLabelRequestModel(String str) {
        C5964j.m2153e(str, "lableId");
        this.lableId = str;
    }

    public static /* synthetic */ KHLabelRequestModel copy$default(KHLabelRequestModel kHLabelRequestModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHLabelRequestModel.lableId;
        }
        return kHLabelRequestModel.copy(str);
    }

    public final String component1() {
        return this.lableId;
    }

    public final KHLabelRequestModel copy(String str) {
        C5964j.m2153e(str, "lableId");
        return new KHLabelRequestModel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHLabelRequestModel) && C5964j.m2157a(this.lableId, ((KHLabelRequestModel) obj).lableId);
    }

    public final String getLableId() {
        return this.lableId;
    }

    public int hashCode() {
        return this.lableId.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("KHLabelRequestModel(lableId="), this.lableId, ')');
    }
}
