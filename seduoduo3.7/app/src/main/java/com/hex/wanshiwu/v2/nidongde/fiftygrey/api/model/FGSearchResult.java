package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGSearchResult.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSearchResult */
/* loaded from: classes2.dex */
public final class FGSearchResult {
    @NotNull
    public final List<FGVideo> list;

    public FGSearchResult(@NotNull List<FGVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGSearchResult copy$default(FGSearchResult fGSearchResult, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fGSearchResult.list;
        }
        return fGSearchResult.copy(list);
    }

    @NotNull
    public final List<FGVideo> component1() {
        return this.list;
    }

    @NotNull
    public final FGSearchResult copy(@NotNull List<FGVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new FGSearchResult(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FGSearchResult) && Intrinsics.m3933a(this.list, ((FGSearchResult) obj).list);
    }

    @NotNull
    public final List<FGVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGSearchResult(list=" + this.list + ')';
    }
}
