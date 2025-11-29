package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTLableCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTLabelCategory */
/* loaded from: classes2.dex */
public final class SMTLabelCategory {
    @NotNull
    public final List<SMTLableCategory> items;
    @NotNull
    public final String name;

    public SMTLabelCategory(@NotNull String name, @NotNull List<SMTLableCategory> items) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(items, "items");
        this.name = name;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTLabelCategory copy$default(SMTLabelCategory sMTLabelCategory, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sMTLabelCategory.name;
        }
        if ((i & 2) != 0) {
            list = sMTLabelCategory.items;
        }
        return sMTLabelCategory.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final List<SMTLableCategory> component2() {
        return this.items;
    }

    @NotNull
    public final SMTLabelCategory copy(@NotNull String name, @NotNull List<SMTLableCategory> items) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(items, "items");
        return new SMTLabelCategory(name, items);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTLabelCategory)) {
            return false;
        }
        SMTLabelCategory sMTLabelCategory = (SMTLabelCategory) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) sMTLabelCategory.name) && Intrinsics.m3933a(this.items, sMTLabelCategory.items);
    }

    @NotNull
    public final List<SMTLableCategory> getItems() {
        return this.items;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTLabelCategory(name=" + this.name + ", items=" + this.items + ')';
    }
}
