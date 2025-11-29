package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuHomeCategoryDetailRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest */
/* loaded from: classes2.dex */
public final class AiQuHomeCategoryDetailRequest {
    @NotNull

    /* renamed from: id */
    public final String f29276id;
    public final int pageNo;
    public final int pageSize;

    public AiQuHomeCategoryDetailRequest(int i, @NotNull String id, int i2) {
        Intrinsics.m3923c(id, "id");
        this.pageNo = i;
        this.f29276id = id;
        this.pageSize = i2;
    }

    public static /* synthetic */ AiQuHomeCategoryDetailRequest copy$default(AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aiQuHomeCategoryDetailRequest.pageNo;
        }
        if ((i3 & 2) != 0) {
            str = aiQuHomeCategoryDetailRequest.f29276id;
        }
        if ((i3 & 4) != 0) {
            i2 = aiQuHomeCategoryDetailRequest.pageSize;
        }
        return aiQuHomeCategoryDetailRequest.copy(i, str, i2);
    }

    public final int component1() {
        return this.pageNo;
    }

    @NotNull
    public final String component2() {
        return this.f29276id;
    }

    public final int component3() {
        return this.pageSize;
    }

    @NotNull
    public final AiQuHomeCategoryDetailRequest copy(int i, @NotNull String id, int i2) {
        Intrinsics.m3923c(id, "id");
        return new AiQuHomeCategoryDetailRequest(i, id, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuHomeCategoryDetailRequest)) {
            return false;
        }
        AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest = (AiQuHomeCategoryDetailRequest) obj;
        return this.pageNo == aiQuHomeCategoryDetailRequest.pageNo && Intrinsics.m3933a((Object) this.f29276id, (Object) aiQuHomeCategoryDetailRequest.f29276id) && this.pageSize == aiQuHomeCategoryDetailRequest.pageSize;
    }

    @NotNull
    public final String getId() {
        return this.f29276id;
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
        hashCode = Integer.valueOf(this.pageNo).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((hashCode * 31) + this.f29276id.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "AiQuHomeCategoryDetailRequest(pageNo=" + this.pageNo + ", id=" + this.f29276id + ", pageSize=" + this.pageSize + ')';
    }

    public /* synthetic */ AiQuHomeCategoryDetailRequest(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? 18 : i2);
    }
}
