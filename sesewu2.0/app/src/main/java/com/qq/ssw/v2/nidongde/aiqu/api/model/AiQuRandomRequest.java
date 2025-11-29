package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AiQuRandomRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomRequest */
/* loaded from: classes.dex */
public final class AiQuRandomRequest {
    private final int getAdv;
    private final int pageNo;
    private final int pageSize;

    public AiQuRandomRequest(int i, int i2, int i3) {
        this.pageNo = i;
        this.pageSize = i2;
        this.getAdv = i3;
    }

    public static /* synthetic */ AiQuRandomRequest copy$default(AiQuRandomRequest aiQuRandomRequest, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = aiQuRandomRequest.pageNo;
        }
        if ((i4 & 2) != 0) {
            i2 = aiQuRandomRequest.pageSize;
        }
        if ((i4 & 4) != 0) {
            i3 = aiQuRandomRequest.getAdv;
        }
        return aiQuRandomRequest.copy(i, i2, i3);
    }

    public final int component1() {
        return this.pageNo;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final int component3() {
        return this.getAdv;
    }

    public final AiQuRandomRequest copy(int i, int i2, int i3) {
        return new AiQuRandomRequest(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuRandomRequest)) {
            return false;
        }
        AiQuRandomRequest aiQuRandomRequest = (AiQuRandomRequest) obj;
        return this.pageNo == aiQuRandomRequest.pageNo && this.pageSize == aiQuRandomRequest.pageSize && this.getAdv == aiQuRandomRequest.getAdv;
    }

    public final int getGetAdv() {
        return this.getAdv;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.getAdv) + outline.m3637b(this.pageSize, Integer.hashCode(this.pageNo) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuRandomRequest(pageNo=");
        T.append(this.pageNo);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", getAdv=");
        return outline.m3658H(T, this.getAdv, ')');
    }

    public /* synthetic */ AiQuRandomRequest(int i, int i2, int i3, int i4, DefaultConstructorMarker fVar) {
        this(i, (i4 & 2) != 0 ? 5 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
