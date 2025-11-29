package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AiQuHomeCategoryDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest */
/* loaded from: classes.dex */
public final class AiQuHomeCategoryDetailRequest {

    /* renamed from: id */
    private final String f2698id;
    private final int pageNo;
    private final int pageSize;

    public AiQuHomeCategoryDetailRequest(int i, String str, int i2) {
        C5964j.m2153e(str, "id");
        this.pageNo = i;
        this.f2698id = str;
        this.pageSize = i2;
    }

    public static /* synthetic */ AiQuHomeCategoryDetailRequest copy$default(AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aiQuHomeCategoryDetailRequest.pageNo;
        }
        if ((i3 & 2) != 0) {
            str = aiQuHomeCategoryDetailRequest.f2698id;
        }
        if ((i3 & 4) != 0) {
            i2 = aiQuHomeCategoryDetailRequest.pageSize;
        }
        return aiQuHomeCategoryDetailRequest.copy(i, str, i2);
    }

    public final int component1() {
        return this.pageNo;
    }

    public final String component2() {
        return this.f2698id;
    }

    public final int component3() {
        return this.pageSize;
    }

    public final AiQuHomeCategoryDetailRequest copy(int i, String str, int i2) {
        C5964j.m2153e(str, "id");
        return new AiQuHomeCategoryDetailRequest(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuHomeCategoryDetailRequest)) {
            return false;
        }
        AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest = (AiQuHomeCategoryDetailRequest) obj;
        return this.pageNo == aiQuHomeCategoryDetailRequest.pageNo && C5964j.m2157a(this.f2698id, aiQuHomeCategoryDetailRequest.f2698id) && this.pageSize == aiQuHomeCategoryDetailRequest.pageSize;
    }

    public final String getId() {
        return this.f2698id;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.pageSize) + outline.m3647S(this.f2698id, Integer.hashCode(this.pageNo) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuHomeCategoryDetailRequest(pageNo=");
        T.append(this.pageNo);
        T.append(", id=");
        T.append(this.f2698id);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }

    public /* synthetic */ AiQuHomeCategoryDetailRequest(int i, String str, int i2, int i3, DefaultConstructorMarker fVar) {
        this(i, str, (i3 & 4) != 0 ? 18 : i2);
    }
}
