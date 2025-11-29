package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXLiveResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveResponse */
/* loaded from: classes2.dex */
public final class HXLiveResponse {
    @NotNull
    public final List<HXLiveModel> lists;

    public HXLiveResponse(@NotNull List<HXLiveModel> lists) {
        Intrinsics.m3923c(lists, "lists");
        this.lists = lists;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXLiveResponse copy$default(HXLiveResponse hXLiveResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXLiveResponse.lists;
        }
        return hXLiveResponse.copy(list);
    }

    @NotNull
    public final List<HXLiveModel> component1() {
        return this.lists;
    }

    @NotNull
    public final HXLiveResponse copy(@NotNull List<HXLiveModel> lists) {
        Intrinsics.m3923c(lists, "lists");
        return new HXLiveResponse(lists);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HXLiveResponse) && Intrinsics.m3933a(this.lists, ((HXLiveResponse) obj).lists);
    }

    @NotNull
    public final List<HXLiveModel> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXLiveResponse(lists=" + this.lists + ')';
    }
}
