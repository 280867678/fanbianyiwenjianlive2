package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTHotWordResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTHotWordItem */
/* loaded from: classes2.dex */
public final class SMTHotWordItem {
    @NotNull
    public final List<String> data;

    public SMTHotWordItem(@NotNull List<String> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTHotWordItem copy$default(SMTHotWordItem sMTHotWordItem, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTHotWordItem.data;
        }
        return sMTHotWordItem.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.data;
    }

    @NotNull
    public final SMTHotWordItem copy(@NotNull List<String> data) {
        Intrinsics.m3923c(data, "data");
        return new SMTHotWordItem(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTHotWordItem) && Intrinsics.m3933a(this.data, ((SMTHotWordItem) obj).data);
    }

    @NotNull
    public final List<String> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTHotWordItem(data=" + this.data + ')';
    }
}
