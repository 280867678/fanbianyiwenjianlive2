package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDVideoListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoListResponse */
/* loaded from: classes2.dex */
public final class MDVideoListResponse {
    @NotNull
    public final List<MDVideo> vodlist;

    public MDVideoListResponse(@NotNull List<MDVideo> vodlist) {
        Intrinsics.m3923c(vodlist, "vodlist");
        this.vodlist = vodlist;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoListResponse copy$default(MDVideoListResponse mDVideoListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDVideoListResponse.vodlist;
        }
        return mDVideoListResponse.copy(list);
    }

    @NotNull
    public final List<MDVideo> component1() {
        return this.vodlist;
    }

    @NotNull
    public final MDVideoListResponse copy(@NotNull List<MDVideo> vodlist) {
        Intrinsics.m3923c(vodlist, "vodlist");
        return new MDVideoListResponse(vodlist);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDVideoListResponse) && Intrinsics.m3933a(this.vodlist, ((MDVideoListResponse) obj).vodlist);
    }

    @NotNull
    public final List<MDVideo> getVodlist() {
        return this.vodlist;
    }

    public int hashCode() {
        return this.vodlist.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDVideoListResponse(vodlist=" + this.vodlist + ')';
    }
}
