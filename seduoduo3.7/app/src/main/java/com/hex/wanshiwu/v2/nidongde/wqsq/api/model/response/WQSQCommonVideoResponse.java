package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQCommonVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse */
/* loaded from: classes2.dex */
public final class WQSQCommonVideoResponse {
    @NotNull
    public final List<WQSQVideo> lists;

    public WQSQCommonVideoResponse(@NotNull List<WQSQVideo> lists) {
        Intrinsics.m3923c(lists, "lists");
        this.lists = lists;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQCommonVideoResponse copy$default(WQSQCommonVideoResponse wQSQCommonVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQCommonVideoResponse.lists;
        }
        return wQSQCommonVideoResponse.copy(list);
    }

    @NotNull
    public final List<WQSQVideo> component1() {
        return this.lists;
    }

    @NotNull
    public final WQSQCommonVideoResponse copy(@NotNull List<WQSQVideo> lists) {
        Intrinsics.m3923c(lists, "lists");
        return new WQSQCommonVideoResponse(lists);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQCommonVideoResponse) && Intrinsics.m3933a(this.lists, ((WQSQCommonVideoResponse) obj).lists);
    }

    @NotNull
    public final List<WQSQVideo> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQCommonVideoResponse(lists=" + this.lists + ')';
    }
}
