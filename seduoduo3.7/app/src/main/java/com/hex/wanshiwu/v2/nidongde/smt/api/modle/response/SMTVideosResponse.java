package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideosResponse */
/* loaded from: classes2.dex */
public final class SMTVideosResponse {
    @NotNull
    public final List<SMTVideo> list;

    public SMTVideosResponse(@NotNull List<SMTVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTVideosResponse copy$default(SMTVideosResponse sMTVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTVideosResponse.list;
        }
        return sMTVideosResponse.copy(list);
    }

    @NotNull
    public final List<SMTVideo> component1() {
        return this.list;
    }

    @NotNull
    public final SMTVideosResponse copy(@NotNull List<SMTVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new SMTVideosResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVideosResponse) && Intrinsics.m3933a(this.list, ((SMTVideosResponse) obj).list);
    }

    @NotNull
    public final List<SMTVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTVideosResponse(list=" + this.list + ')';
    }
}
