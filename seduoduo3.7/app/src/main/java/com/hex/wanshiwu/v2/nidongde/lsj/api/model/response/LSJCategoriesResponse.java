package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoriesResponse */
/* loaded from: classes2.dex */
public final class LSJCategoriesResponse {
    @NotNull
    public final List<LSJCategory> list;

    public LSJCategoriesResponse(@NotNull List<LSJCategory> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJCategoriesResponse copy$default(LSJCategoriesResponse lSJCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJCategoriesResponse.list;
        }
        return lSJCategoriesResponse.copy(list);
    }

    @NotNull
    public final List<LSJCategory> component1() {
        return this.list;
    }

    @NotNull
    public final LSJCategoriesResponse copy(@NotNull List<LSJCategory> list) {
        Intrinsics.m3923c(list, "list");
        return new LSJCategoriesResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJCategoriesResponse) && Intrinsics.m3933a(this.list, ((LSJCategoriesResponse) obj).list);
    }

    @NotNull
    public final List<LSJCategory> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJCategoriesResponse(list=" + this.list + ')';
    }
}
