package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJNewVideoCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponse */
/* loaded from: classes2.dex */
public final class LSJNewVideoCategoryResponse {
    @NotNull
    public final List<LSJNewVideoCategory> data;

    public LSJNewVideoCategoryResponse(@NotNull List<LSJNewVideoCategory> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJNewVideoCategoryResponse copy$default(LSJNewVideoCategoryResponse lSJNewVideoCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJNewVideoCategoryResponse.data;
        }
        return lSJNewVideoCategoryResponse.copy(list);
    }

    @NotNull
    public final List<LSJNewVideoCategory> component1() {
        return this.data;
    }

    @NotNull
    public final LSJNewVideoCategoryResponse copy(@NotNull List<LSJNewVideoCategory> data) {
        Intrinsics.m3923c(data, "data");
        return new LSJNewVideoCategoryResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJNewVideoCategoryResponse) && Intrinsics.m3933a(this.data, ((LSJNewVideoCategoryResponse) obj).data);
    }

    @NotNull
    public final List<LSJNewVideoCategory> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJNewVideoCategoryResponse(data=" + this.data + ')';
    }
}
