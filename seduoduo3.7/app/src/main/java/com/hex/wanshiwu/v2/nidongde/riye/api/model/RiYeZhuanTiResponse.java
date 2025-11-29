package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeZhuanTiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeZhuanTiResponse */
/* loaded from: classes2.dex */
public final class RiYeZhuanTiResponse {
    @NotNull
    public final List<RiYeZhuanTi> list;

    public RiYeZhuanTiResponse(@NotNull List<RiYeZhuanTi> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeZhuanTiResponse copy$default(RiYeZhuanTiResponse riYeZhuanTiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeZhuanTiResponse.list;
        }
        return riYeZhuanTiResponse.copy(list);
    }

    @NotNull
    public final List<RiYeZhuanTi> component1() {
        return this.list;
    }

    @NotNull
    public final RiYeZhuanTiResponse copy(@NotNull List<RiYeZhuanTi> list) {
        Intrinsics.m3923c(list, "list");
        return new RiYeZhuanTiResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeZhuanTiResponse) && Intrinsics.m3933a(this.list, ((RiYeZhuanTiResponse) obj).list);
    }

    @NotNull
    public final List<RiYeZhuanTi> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "RiYeZhuanTiResponse(list=" + this.list + ')';
    }
}
