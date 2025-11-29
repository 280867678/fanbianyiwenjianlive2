package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGVideosListRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGVideosListRequest */
/* loaded from: classes2.dex */
public final class HGVideosListRequest {
    @NotNull
    public final String moduleId;
    @NotNull
    public final String pageNo;
    @NotNull
    public final String pageSize;
    @NotNull
    public final String selectionType;

    public HGVideosListRequest(@NotNull String selectionType, @NotNull String pageNo, @NotNull String pageSize, @NotNull String moduleId) {
        Intrinsics.m3923c(selectionType, "selectionType");
        Intrinsics.m3923c(pageNo, "pageNo");
        Intrinsics.m3923c(pageSize, "pageSize");
        Intrinsics.m3923c(moduleId, "moduleId");
        this.selectionType = selectionType;
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.moduleId = moduleId;
    }

    public static /* synthetic */ HGVideosListRequest copy$default(HGVideosListRequest hGVideosListRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hGVideosListRequest.selectionType;
        }
        if ((i & 2) != 0) {
            str2 = hGVideosListRequest.pageNo;
        }
        if ((i & 4) != 0) {
            str3 = hGVideosListRequest.pageSize;
        }
        if ((i & 8) != 0) {
            str4 = hGVideosListRequest.moduleId;
        }
        return hGVideosListRequest.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.selectionType;
    }

    @NotNull
    public final String component2() {
        return this.pageNo;
    }

    @NotNull
    public final String component3() {
        return this.pageSize;
    }

    @NotNull
    public final String component4() {
        return this.moduleId;
    }

    @NotNull
    public final HGVideosListRequest copy(@NotNull String selectionType, @NotNull String pageNo, @NotNull String pageSize, @NotNull String moduleId) {
        Intrinsics.m3923c(selectionType, "selectionType");
        Intrinsics.m3923c(pageNo, "pageNo");
        Intrinsics.m3923c(pageSize, "pageSize");
        Intrinsics.m3923c(moduleId, "moduleId");
        return new HGVideosListRequest(selectionType, pageNo, pageSize, moduleId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideosListRequest)) {
            return false;
        }
        HGVideosListRequest hGVideosListRequest = (HGVideosListRequest) obj;
        return Intrinsics.m3933a((Object) this.selectionType, (Object) hGVideosListRequest.selectionType) && Intrinsics.m3933a((Object) this.pageNo, (Object) hGVideosListRequest.pageNo) && Intrinsics.m3933a((Object) this.pageSize, (Object) hGVideosListRequest.pageSize) && Intrinsics.m3933a((Object) this.moduleId, (Object) hGVideosListRequest.moduleId);
    }

    @NotNull
    public final String getModuleId() {
        return this.moduleId;
    }

    @NotNull
    public final String getPageNo() {
        return this.pageNo;
    }

    @NotNull
    public final String getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getSelectionType() {
        return this.selectionType;
    }

    public int hashCode() {
        return (((((this.selectionType.hashCode() * 31) + this.pageNo.hashCode()) * 31) + this.pageSize.hashCode()) * 31) + this.moduleId.hashCode();
    }

    @NotNull
    public String toString() {
        return "HGVideosListRequest(selectionType=" + this.selectionType + ", pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ", moduleId=" + this.moduleId + ')';
    }
}
