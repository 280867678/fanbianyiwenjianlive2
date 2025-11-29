package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTHotWordResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTHotWordResponse */
/* loaded from: classes2.dex */
public final class SMTHotWordResponse {
    @NotNull
    public final List<SMTHotWordItem> list;

    public SMTHotWordResponse(@NotNull List<SMTHotWordItem> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTHotWordResponse copy$default(SMTHotWordResponse sMTHotWordResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTHotWordResponse.list;
        }
        return sMTHotWordResponse.copy(list);
    }

    @NotNull
    public final List<SMTHotWordItem> component1() {
        return this.list;
    }

    @NotNull
    public final SMTHotWordResponse copy(@NotNull List<SMTHotWordItem> list) {
        Intrinsics.m3923c(list, "list");
        return new SMTHotWordResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTHotWordResponse) && Intrinsics.m3933a(this.list, ((SMTHotWordResponse) obj).list);
    }

    @NotNull
    public final List<SMTHotWordItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTHotWordResponse(list=" + this.list + ')';
    }
}
