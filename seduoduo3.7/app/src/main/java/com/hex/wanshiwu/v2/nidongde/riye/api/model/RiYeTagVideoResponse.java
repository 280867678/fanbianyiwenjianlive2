package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeTagVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeTagVideoResponse */
/* loaded from: classes2.dex */
public final class RiYeTagVideoResponse {
    @NotNull
    public final List<RiYeVideo> list;

    public RiYeTagVideoResponse(@NotNull List<RiYeVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeTagVideoResponse copy$default(RiYeTagVideoResponse riYeTagVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeTagVideoResponse.list;
        }
        return riYeTagVideoResponse.copy(list);
    }

    @NotNull
    public final List<RiYeVideo> component1() {
        return this.list;
    }

    @NotNull
    public final RiYeTagVideoResponse copy(@NotNull List<RiYeVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new RiYeTagVideoResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeTagVideoResponse) && Intrinsics.m3933a(this.list, ((RiYeTagVideoResponse) obj).list);
    }

    @NotNull
    public final List<RiYeVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "RiYeTagVideoResponse(list=" + this.list + ')';
    }
}
