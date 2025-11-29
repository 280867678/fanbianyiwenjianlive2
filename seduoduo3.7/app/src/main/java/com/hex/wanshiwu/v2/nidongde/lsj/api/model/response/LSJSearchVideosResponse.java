package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJSearchVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponse */
/* loaded from: classes2.dex */
public final class LSJSearchVideosResponse {
    @NotNull
    public final List<LSJVideo> list;

    public LSJSearchVideosResponse(@NotNull List<LSJVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJSearchVideosResponse copy$default(LSJSearchVideosResponse lSJSearchVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJSearchVideosResponse.list;
        }
        return lSJSearchVideosResponse.copy(list);
    }

    @NotNull
    public final List<LSJVideo> component1() {
        return this.list;
    }

    @NotNull
    public final LSJSearchVideosResponse copy(@NotNull List<LSJVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new LSJSearchVideosResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJSearchVideosResponse) && Intrinsics.m3933a(this.list, ((LSJSearchVideosResponse) obj).list);
    }

    @NotNull
    public final List<LSJVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJSearchVideosResponse(list=" + this.list + ')';
    }
}
