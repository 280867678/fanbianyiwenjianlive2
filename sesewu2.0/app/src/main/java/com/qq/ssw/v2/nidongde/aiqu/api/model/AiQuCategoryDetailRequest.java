package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AiQuCategoryDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest */
/* loaded from: classes.dex */
public final class AiQuCategoryDetailRequest {
    private final String classifyId;
    private final int pageNo;
    private final int pageSize;
    private final String sort;

    public AiQuCategoryDetailRequest(String str, String str2, int i, int i2) {
        C5964j.m2153e(str, "classifyId");
        C5964j.m2153e(str2, "sort");
        this.classifyId = str;
        this.sort = str2;
        this.pageNo = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ AiQuCategoryDetailRequest copy$default(AiQuCategoryDetailRequest aiQuCategoryDetailRequest, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiQuCategoryDetailRequest.classifyId;
        }
        if ((i3 & 2) != 0) {
            str2 = aiQuCategoryDetailRequest.sort;
        }
        if ((i3 & 4) != 0) {
            i = aiQuCategoryDetailRequest.pageNo;
        }
        if ((i3 & 8) != 0) {
            i2 = aiQuCategoryDetailRequest.pageSize;
        }
        return aiQuCategoryDetailRequest.copy(str, str2, i, i2);
    }

    public final String component1() {
        return this.classifyId;
    }

    public final String component2() {
        return this.sort;
    }

    public final int component3() {
        return this.pageNo;
    }

    public final int component4() {
        return this.pageSize;
    }

    public final AiQuCategoryDetailRequest copy(String str, String str2, int i, int i2) {
        C5964j.m2153e(str, "classifyId");
        C5964j.m2153e(str2, "sort");
        return new AiQuCategoryDetailRequest(str, str2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuCategoryDetailRequest)) {
            return false;
        }
        AiQuCategoryDetailRequest aiQuCategoryDetailRequest = (AiQuCategoryDetailRequest) obj;
        return C5964j.m2157a(this.classifyId, aiQuCategoryDetailRequest.classifyId) && C5964j.m2157a(this.sort, aiQuCategoryDetailRequest.sort) && this.pageNo == aiQuCategoryDetailRequest.pageNo && this.pageSize == aiQuCategoryDetailRequest.pageSize;
    }

    public final String getClassifyId() {
        return this.classifyId;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getSort() {
        return this.sort;
    }

    public int hashCode() {
        return Integer.hashCode(this.pageSize) + outline.m3637b(this.pageNo, outline.m3647S(this.sort, this.classifyId.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuCategoryDetailRequest(classifyId=");
        T.append(this.classifyId);
        T.append(", sort=");
        T.append(this.sort);
        T.append(", pageNo=");
        T.append(this.pageNo);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }

    public /* synthetic */ AiQuCategoryDetailRequest(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker fVar) {
        this(str, str2, i, (i3 & 8) != 0 ? 20 : i2);
    }
}
