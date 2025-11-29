package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJFangYingTingResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponse */
/* loaded from: classes2.dex */
public final class LSJFangYingTingResponse {
    @NotNull
    public final List<LSJCollection> data;

    public LSJFangYingTingResponse(@NotNull List<LSJCollection> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJFangYingTingResponse copy$default(LSJFangYingTingResponse lSJFangYingTingResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJFangYingTingResponse.data;
        }
        return lSJFangYingTingResponse.copy(list);
    }

    @NotNull
    public final List<LSJCollection> component1() {
        return this.data;
    }

    @NotNull
    public final LSJFangYingTingResponse copy(@NotNull List<LSJCollection> data) {
        Intrinsics.m3923c(data, "data");
        return new LSJFangYingTingResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJFangYingTingResponse) && Intrinsics.m3933a(this.data, ((LSJFangYingTingResponse) obj).data);
    }

    @NotNull
    public final List<LSJCollection> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJFangYingTingResponse(data=" + this.data + ')';
    }
}
