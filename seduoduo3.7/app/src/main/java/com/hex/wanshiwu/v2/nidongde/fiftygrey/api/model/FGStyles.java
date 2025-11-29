package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStyleCollection */
/* loaded from: classes2.dex */
public final class FGStyles {
    @NotNull
    public final List<FGStyle> child;
    @NotNull
    public final String name;

    public FGStyles(@NotNull String name, @NotNull List<FGStyle> child) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(child, "child");
        this.name = name;
        this.child = child;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGStyles copy$default(FGStyles fGStyleCollection, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGStyleCollection.name;
        }
        if ((i & 2) != 0) {
            list = fGStyleCollection.child;
        }
        return fGStyleCollection.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final List<FGStyle> component2() {
        return this.child;
    }

    @NotNull
    public final FGStyles copy(@NotNull String name, @NotNull List<FGStyle> child) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(child, "child");
        return new FGStyles(name, child);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGStyles)) {
            return false;
        }
        FGStyles fGStyleCollection = (FGStyles) obj;
        return Intrinsics.m3933a((Object) this.name, (Object) fGStyleCollection.name) && Intrinsics.m3933a(this.child, fGStyleCollection.child);
    }

    @NotNull
    public final List<FGStyle> getChild() {
        return this.child;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.child.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGStyleCollection(name=" + this.name + ", child=" + this.child + ')';
    }
}
