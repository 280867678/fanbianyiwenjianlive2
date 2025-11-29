package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDVideoWithCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse */
/* loaded from: classes2.dex */
public final class MDVideoWithCategoryResponse {
    @NotNull
    public final List<MDVideoWithCategory> start;

    public MDVideoWithCategoryResponse(@NotNull List<MDVideoWithCategory> start) {
        Intrinsics.m3923c(start, "start");
        this.start = start;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoWithCategoryResponse copy$default(MDVideoWithCategoryResponse mDVideoWithCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDVideoWithCategoryResponse.start;
        }
        return mDVideoWithCategoryResponse.copy(list);
    }

    @NotNull
    public final List<MDVideoWithCategory> component1() {
        return this.start;
    }

    @NotNull
    public final MDVideoWithCategoryResponse copy(@NotNull List<MDVideoWithCategory> start) {
        Intrinsics.m3923c(start, "start");
        return new MDVideoWithCategoryResponse(start);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDVideoWithCategoryResponse) && Intrinsics.m3933a(this.start, ((MDVideoWithCategoryResponse) obj).start);
    }

    @NotNull
    public final List<MDVideoWithCategory> getStart() {
        return this.start;
    }

    public int hashCode() {
        return this.start.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDVideoWithCategoryResponse(start=" + this.start + ')';
    }
}
