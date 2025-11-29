package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoResponse */
/* loaded from: classes2.dex */
public final class RiYeVideoResponse {
    @NotNull
    public final List<RiYeVideo> list;

    public RiYeVideoResponse(@NotNull List<RiYeVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeVideoResponse copy$default(RiYeVideoResponse riYeVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeVideoResponse.list;
        }
        return riYeVideoResponse.copy(list);
    }

    @NotNull
    public final List<RiYeVideo> component1() {
        return this.list;
    }

    @NotNull
    public final RiYeVideoResponse copy(@NotNull List<RiYeVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new RiYeVideoResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeVideoResponse) && Intrinsics.m3933a(this.list, ((RiYeVideoResponse) obj).list);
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
        return "RiYeVideoResponse(list=" + this.list + ')';
    }
}
