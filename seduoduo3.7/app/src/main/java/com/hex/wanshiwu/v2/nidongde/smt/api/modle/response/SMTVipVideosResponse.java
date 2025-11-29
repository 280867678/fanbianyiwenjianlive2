package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTVipVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse */
/* loaded from: classes2.dex */
public final class SMTVipVideosResponse {
    @NotNull
    public final List<SMTCategory> list;

    public SMTVipVideosResponse(@NotNull List<SMTCategory> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTVipVideosResponse copy$default(SMTVipVideosResponse sMTVipVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTVipVideosResponse.list;
        }
        return sMTVipVideosResponse.copy(list);
    }

    @NotNull
    public final List<SMTCategory> component1() {
        return this.list;
    }

    @NotNull
    public final SMTVipVideosResponse copy(@NotNull List<SMTCategory> list) {
        Intrinsics.m3923c(list, "list");
        return new SMTVipVideosResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVipVideosResponse) && Intrinsics.m3933a(this.list, ((SMTVipVideosResponse) obj).list);
    }

    @NotNull
    public final List<SMTCategory> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTVipVideosResponse(list=" + this.list + ')';
    }
}
