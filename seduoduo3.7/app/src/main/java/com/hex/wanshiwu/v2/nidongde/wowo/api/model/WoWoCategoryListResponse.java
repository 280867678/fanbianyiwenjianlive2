package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoCategoryListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoCategoryListResponse */
/* loaded from: classes2.dex */
public final class WoWoCategoryListResponse {
    @NotNull
    public final List<WoWoCategory> classifyList;
    @NotNull
    public final List<WoWoVideo> data;

    public WoWoCategoryListResponse(@NotNull List<WoWoCategory> classifyList, @NotNull List<WoWoVideo> data) {
        Intrinsics.m3923c(classifyList, "classifyList");
        Intrinsics.m3923c(data, "data");
        this.classifyList = classifyList;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoCategoryListResponse copy$default(WoWoCategoryListResponse woWoCategoryListResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = woWoCategoryListResponse.classifyList;
        }
        if ((i & 2) != 0) {
            list2 = woWoCategoryListResponse.data;
        }
        return woWoCategoryListResponse.copy(list, list2);
    }

    @NotNull
    public final List<WoWoCategory> component1() {
        return this.classifyList;
    }

    @NotNull
    public final List<WoWoVideo> component2() {
        return this.data;
    }

    @NotNull
    public final WoWoCategoryListResponse copy(@NotNull List<WoWoCategory> classifyList, @NotNull List<WoWoVideo> data) {
        Intrinsics.m3923c(classifyList, "classifyList");
        Intrinsics.m3923c(data, "data");
        return new WoWoCategoryListResponse(classifyList, data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoCategoryListResponse)) {
            return false;
        }
        WoWoCategoryListResponse woWoCategoryListResponse = (WoWoCategoryListResponse) obj;
        return Intrinsics.m3933a(this.classifyList, woWoCategoryListResponse.classifyList) && Intrinsics.m3933a(this.data, woWoCategoryListResponse.data);
    }

    @NotNull
    public final List<WoWoCategory> getClassifyList() {
        return this.classifyList;
    }

    @NotNull
    public final List<WoWoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.classifyList.hashCode() * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoCategoryListResponse(classifyList=" + this.classifyList + ", data=" + this.data + ')';
    }
}
