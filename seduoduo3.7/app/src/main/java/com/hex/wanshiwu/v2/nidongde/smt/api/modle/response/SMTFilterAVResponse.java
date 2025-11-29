package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTFilterAVResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse */
/* loaded from: classes2.dex */
public final class SMTFilterAVResponse {
    @NotNull
    public final List<SMTLabelCategory> category;
    @NotNull
    public final List<SMTVideo> list;

    public SMTFilterAVResponse(@NotNull List<SMTLabelCategory> category, @NotNull List<SMTVideo> list) {
        Intrinsics.m3923c(category, "category");
        Intrinsics.m3923c(list, "list");
        this.category = category;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTFilterAVResponse copy$default(SMTFilterAVResponse sMTFilterAVResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTFilterAVResponse.category;
        }
        if ((i & 2) != 0) {
            list2 = sMTFilterAVResponse.list;
        }
        return sMTFilterAVResponse.copy(list, list2);
    }

    @NotNull
    public final List<SMTLabelCategory> component1() {
        return this.category;
    }

    @NotNull
    public final List<SMTVideo> component2() {
        return this.list;
    }

    @NotNull
    public final SMTFilterAVResponse copy(@NotNull List<SMTLabelCategory> category, @NotNull List<SMTVideo> list) {
        Intrinsics.m3923c(category, "category");
        Intrinsics.m3923c(list, "list");
        return new SMTFilterAVResponse(category, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTFilterAVResponse)) {
            return false;
        }
        SMTFilterAVResponse sMTFilterAVResponse = (SMTFilterAVResponse) obj;
        return Intrinsics.m3933a(this.category, sMTFilterAVResponse.category) && Intrinsics.m3933a(this.list, sMTFilterAVResponse.list);
    }

    @NotNull
    public final List<SMTLabelCategory> getCategory() {
        return this.category;
    }

    @NotNull
    public final List<SMTVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return (this.category.hashCode() * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTFilterAVResponse(category=" + this.category + ", list=" + this.list + ')';
    }
}
