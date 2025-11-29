package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuRandomRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomRequest */
/* loaded from: classes2.dex */
public final class AiQuRandomRequest {
    public final int getAdv;
    public final int pageNo;
    public final int pageSize;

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

    @NotNull
    public final AiQuRandomRequest copy(int i, int i2, int i3) {
        return new AiQuRandomRequest(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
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
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.pageNo).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        hashCode3 = Integer.valueOf(this.getAdv).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "AiQuRandomRequest(pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ", getAdv=" + this.getAdv + ')';
    }

    public /* synthetic */ AiQuRandomRequest(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? 5 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
