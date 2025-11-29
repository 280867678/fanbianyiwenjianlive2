package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJHotWordsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse */
/* loaded from: classes2.dex */
public final class LSJHotWordsResponse {
    @NotNull
    public final List<LSJHotWord> list;

    public LSJHotWordsResponse(@NotNull List<LSJHotWord> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJHotWordsResponse copy$default(LSJHotWordsResponse lSJHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJHotWordsResponse.list;
        }
        return lSJHotWordsResponse.copy(list);
    }

    @NotNull
    public final List<LSJHotWord> component1() {
        return this.list;
    }

    @NotNull
    public final LSJHotWordsResponse copy(@NotNull List<LSJHotWord> list) {
        Intrinsics.m3923c(list, "list");
        return new LSJHotWordsResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotWordsResponse) && Intrinsics.m3933a(this.list, ((LSJHotWordsResponse) obj).list);
    }

    @NotNull
    public final List<LSJHotWord> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJHotWordsResponse(list=" + this.list + ')';
    }
}
