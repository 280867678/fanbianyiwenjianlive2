package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCategoriesResponse */
/* loaded from: classes2.dex */
public final class WQSQCategoriesResponse {
    @NotNull
    public final List<WQSQCategory> data;

    public WQSQCategoriesResponse(@NotNull List<WQSQCategory> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQCategoriesResponse copy$default(WQSQCategoriesResponse wQSQCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQCategoriesResponse.data;
        }
        return wQSQCategoriesResponse.copy(list);
    }

    @NotNull
    public final List<WQSQCategory> component1() {
        return this.data;
    }

    @NotNull
    public final WQSQCategoriesResponse copy(@NotNull List<WQSQCategory> data) {
        Intrinsics.m3923c(data, "data");
        return new WQSQCategoriesResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQCategoriesResponse) && Intrinsics.m3933a(this.data, ((WQSQCategoriesResponse) obj).data);
    }

    @NotNull
    public final List<WQSQCategory> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQCategoriesResponse(data=" + this.data + ')';
    }
}
