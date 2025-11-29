package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJStyleResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJStyleResponse */
/* loaded from: classes2.dex */
public final class TJJStyleResponse {
    @NotNull
    public final List<TJJStyle> data;

    public TJJStyleResponse(@NotNull List<TJJStyle> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TJJStyleResponse copy$default(TJJStyleResponse tJJStyleResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tJJStyleResponse.data;
        }
        return tJJStyleResponse.copy(list);
    }

    @NotNull
    public final List<TJJStyle> component1() {
        return this.data;
    }

    @NotNull
    public final TJJStyleResponse copy(@NotNull List<TJJStyle> data) {
        Intrinsics.m3923c(data, "data");
        return new TJJStyleResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJStyleResponse) && Intrinsics.m3933a(this.data, ((TJJStyleResponse) obj).data);
    }

    @NotNull
    public final List<TJJStyle> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "TJJStyleResponse(data=" + this.data + ')';
    }
}
