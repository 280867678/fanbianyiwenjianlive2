package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJActorsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActorsResponse */
/* loaded from: classes2.dex */
public final class LSJActorsResponse {
    @NotNull
    public final List<LSJActor> data;

    public LSJActorsResponse(@NotNull List<LSJActor> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJActorsResponse copy$default(LSJActorsResponse lSJActorsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJActorsResponse.data;
        }
        return lSJActorsResponse.copy(list);
    }

    @NotNull
    public final List<LSJActor> component1() {
        return this.data;
    }

    @NotNull
    public final LSJActorsResponse copy(@NotNull List<LSJActor> data) {
        Intrinsics.m3923c(data, "data");
        return new LSJActorsResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJActorsResponse) && Intrinsics.m3933a(this.data, ((LSJActorsResponse) obj).data);
    }

    @NotNull
    public final List<LSJActor> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJActorsResponse(data=" + this.data + ')';
    }
}
