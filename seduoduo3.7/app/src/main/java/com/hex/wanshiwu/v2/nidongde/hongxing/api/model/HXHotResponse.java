package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXHotResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotResponse */
/* loaded from: classes2.dex */
public final class HXHotResponse {
    @NotNull
    public final List<HXVideo> lists;

    public HXHotResponse(@NotNull List<HXVideo> lists) {
        Intrinsics.m3923c(lists, "lists");
        this.lists = lists;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHotResponse copy$default(HXHotResponse hXHotResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXHotResponse.lists;
        }
        return hXHotResponse.copy(list);
    }

    @NotNull
    public final List<HXVideo> component1() {
        return this.lists;
    }

    @NotNull
    public final HXHotResponse copy(@NotNull List<HXVideo> lists) {
        Intrinsics.m3923c(lists, "lists");
        return new HXHotResponse(lists);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HXHotResponse) && Intrinsics.m3933a(this.lists, ((HXHotResponse) obj).lists);
    }

    @NotNull
    public final List<HXVideo> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXHotResponse(lists=" + this.lists + ')';
    }
}
