package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AiQuSearchRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuSearchRequest */
/* loaded from: classes.dex */
public final class AiQuSearchRequest {
    private final String keywords;
    private final int pageNo;
    private final int pageSize;
    private final String tagId;

    public AiQuSearchRequest(String str, int i, String str2, int i2) {
        C5964j.m2153e(str, "keywords");
        C5964j.m2153e(str2, "tagId");
        this.keywords = str;
        this.pageNo = i;
        this.tagId = str2;
        this.pageSize = i2;
    }

    public static /* synthetic */ AiQuSearchRequest copy$default(AiQuSearchRequest aiQuSearchRequest, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiQuSearchRequest.keywords;
        }
        if ((i3 & 2) != 0) {
            i = aiQuSearchRequest.pageNo;
        }
        if ((i3 & 4) != 0) {
            str2 = aiQuSearchRequest.tagId;
        }
        if ((i3 & 8) != 0) {
            i2 = aiQuSearchRequest.pageSize;
        }
        return aiQuSearchRequest.copy(str, i, str2, i2);
    }

    public final String component1() {
        return this.keywords;
    }

    public final int component2() {
        return this.pageNo;
    }

    public final String component3() {
        return this.tagId;
    }

    public final int component4() {
        return this.pageSize;
    }

    public final AiQuSearchRequest copy(String str, int i, String str2, int i2) {
        C5964j.m2153e(str, "keywords");
        C5964j.m2153e(str2, "tagId");
        return new AiQuSearchRequest(str, i, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuSearchRequest)) {
            return false;
        }
        AiQuSearchRequest aiQuSearchRequest = (AiQuSearchRequest) obj;
        return C5964j.m2157a(this.keywords, aiQuSearchRequest.keywords) && this.pageNo == aiQuSearchRequest.pageNo && C5964j.m2157a(this.tagId, aiQuSearchRequest.tagId) && this.pageSize == aiQuSearchRequest.pageSize;
    }

    public final String getKeywords() {
        return this.keywords;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public int hashCode() {
        return Integer.hashCode(this.pageSize) + outline.m3647S(this.tagId, outline.m3637b(this.pageNo, this.keywords.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuSearchRequest(keywords=");
        T.append(this.keywords);
        T.append(", pageNo=");
        T.append(this.pageNo);
        T.append(", tagId=");
        T.append(this.tagId);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }

    public /* synthetic */ AiQuSearchRequest(String str, int i, String str2, int i2, int i3, DefaultConstructorMarker fVar) {
        this(str, i, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? 20 : i2);
    }
}
