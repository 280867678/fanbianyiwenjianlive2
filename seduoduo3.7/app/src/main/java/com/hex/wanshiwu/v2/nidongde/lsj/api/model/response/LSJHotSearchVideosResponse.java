package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJHotSearchVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse */
/* loaded from: classes2.dex */
public final class LSJHotSearchVideosResponse {
    @NotNull
    public final List<LSJVideo> data;

    public LSJHotSearchVideosResponse(@NotNull List<LSJVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJHotSearchVideosResponse copy$default(LSJHotSearchVideosResponse lSJHotSearchVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJHotSearchVideosResponse.data;
        }
        return lSJHotSearchVideosResponse.copy(list);
    }

    @NotNull
    public final List<LSJVideo> component1() {
        return this.data;
    }

    @NotNull
    public final LSJHotSearchVideosResponse copy(@NotNull List<LSJVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new LSJHotSearchVideosResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotSearchVideosResponse) && Intrinsics.m3933a(this.data, ((LSJHotSearchVideosResponse) obj).data);
    }

    @NotNull
    public final List<LSJVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJHotSearchVideosResponse(data=" + this.data + ')';
    }
}
