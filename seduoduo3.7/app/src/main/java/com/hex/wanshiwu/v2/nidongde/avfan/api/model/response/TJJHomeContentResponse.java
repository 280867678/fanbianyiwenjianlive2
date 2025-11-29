package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJHomeContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentResponse */
/* loaded from: classes2.dex */
public final class TJJHomeContentResponse {
    @NotNull
    public final List<TJJHomeContentModel> list;

    public TJJHomeContentResponse(@NotNull List<TJJHomeContentModel> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TJJHomeContentResponse copy$default(TJJHomeContentResponse tJJHomeContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tJJHomeContentResponse.list;
        }
        return tJJHomeContentResponse.copy(list);
    }

    @NotNull
    public final List<TJJHomeContentModel> component1() {
        return this.list;
    }

    @NotNull
    public final TJJHomeContentResponse copy(@NotNull List<TJJHomeContentModel> list) {
        Intrinsics.m3923c(list, "list");
        return new TJJHomeContentResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJHomeContentResponse) && Intrinsics.m3933a(this.list, ((TJJHomeContentResponse) obj).list);
    }

    @NotNull
    public final List<TJJHomeContentModel> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "TJJHomeContentResponse(list=" + this.list + ')';
    }
}
