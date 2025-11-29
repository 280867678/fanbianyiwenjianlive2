package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuCategoryDetailRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest */
/* loaded from: classes2.dex */
public final class AiQuCategoryDetailRequest {
    @NotNull
    public final String classifyId;
    public final int pageNo;
    public final int pageSize;
    @NotNull
    public final String sort;

    public AiQuCategoryDetailRequest(@NotNull String classifyId, @NotNull String sort, int i, int i2) {
        Intrinsics.m3923c(classifyId, "classifyId");
        Intrinsics.m3923c(sort, "sort");
        this.classifyId = classifyId;
        this.sort = sort;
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

    @NotNull
    public final String component1() {
        return this.classifyId;
    }

    @NotNull
    public final String component2() {
        return this.sort;
    }

    public final int component3() {
        return this.pageNo;
    }

    public final int component4() {
        return this.pageSize;
    }

    @NotNull
    public final AiQuCategoryDetailRequest copy(@NotNull String classifyId, @NotNull String sort, int i, int i2) {
        Intrinsics.m3923c(classifyId, "classifyId");
        Intrinsics.m3923c(sort, "sort");
        return new AiQuCategoryDetailRequest(classifyId, sort, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuCategoryDetailRequest)) {
            return false;
        }
        AiQuCategoryDetailRequest aiQuCategoryDetailRequest = (AiQuCategoryDetailRequest) obj;
        return Intrinsics.m3933a((Object) this.classifyId, (Object) aiQuCategoryDetailRequest.classifyId) && Intrinsics.m3933a((Object) this.sort, (Object) aiQuCategoryDetailRequest.sort) && this.pageNo == aiQuCategoryDetailRequest.pageNo && this.pageSize == aiQuCategoryDetailRequest.pageSize;
    }

    @NotNull
    public final String getClassifyId() {
        return this.classifyId;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getSort() {
        return this.sort;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.pageNo).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((((this.classifyId.hashCode() * 31) + this.sort.hashCode()) * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "AiQuCategoryDetailRequest(classifyId=" + this.classifyId + ", sort=" + this.sort + ", pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ')';
    }

    public /* synthetic */ AiQuCategoryDetailRequest(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i3 & 8) != 0 ? 20 : i2);
    }
}
