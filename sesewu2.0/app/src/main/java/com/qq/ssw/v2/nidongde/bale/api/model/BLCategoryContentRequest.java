package com.qq.ssw.v2.nidongde.bale.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLCategoryContentRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLCategoryContentRequest */
/* loaded from: classes.dex */
public final class BLCategoryContentRequest {
    private final String sortId;
    private final String tagId;

    public BLCategoryContentRequest(String str, String str2) {
        C5964j.m2153e(str, "sortId");
        C5964j.m2153e(str2, "tagId");
        this.sortId = str;
        this.tagId = str2;
    }

    public static /* synthetic */ BLCategoryContentRequest copy$default(BLCategoryContentRequest bLCategoryContentRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLCategoryContentRequest.sortId;
        }
        if ((i & 2) != 0) {
            str2 = bLCategoryContentRequest.tagId;
        }
        return bLCategoryContentRequest.copy(str, str2);
    }

    public final String component1() {
        return this.sortId;
    }

    public final String component2() {
        return this.tagId;
    }

    public final BLCategoryContentRequest copy(String str, String str2) {
        C5964j.m2153e(str, "sortId");
        C5964j.m2153e(str2, "tagId");
        return new BLCategoryContentRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLCategoryContentRequest)) {
            return false;
        }
        BLCategoryContentRequest bLCategoryContentRequest = (BLCategoryContentRequest) obj;
        return C5964j.m2157a(this.sortId, bLCategoryContentRequest.sortId) && C5964j.m2157a(this.tagId, bLCategoryContentRequest.tagId);
    }

    public final String getSortId() {
        return this.sortId;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public int hashCode() {
        return this.tagId.hashCode() + (this.sortId.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLCategoryContentRequest(sortId=");
        T.append(this.sortId);
        T.append(", tagId=");
        return outline.m3654L(T, this.tagId, ')');
    }
}
