package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoSearchResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoSearchResponse */
/* loaded from: classes2.dex */
public final class WoWoSearchResponse {
    @NotNull
    public final List<WoWoVideo> data;

    public WoWoSearchResponse(@NotNull List<WoWoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoSearchResponse copy$default(WoWoSearchResponse woWoSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = woWoSearchResponse.data;
        }
        return woWoSearchResponse.copy(list);
    }

    @NotNull
    public final List<WoWoVideo> component1() {
        return this.data;
    }

    @NotNull
    public final WoWoSearchResponse copy(@NotNull List<WoWoVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new WoWoSearchResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoSearchResponse) && Intrinsics.m3933a(this.data, ((WoWoSearchResponse) obj).data);
    }

    @NotNull
    public final List<WoWoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoSearchResponse(data=" + this.data + ')';
    }
}
