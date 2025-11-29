package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGPDD.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGPDD */
/* loaded from: classes2.dex */
public final class FGPDD {
    @NotNull
    public final List<FGCollection> list;

    public FGPDD(@NotNull List<FGCollection> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGPDD copy$default(FGPDD fgpdd, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fgpdd.list;
        }
        return fgpdd.copy(list);
    }

    @NotNull
    public final List<FGCollection> component1() {
        return this.list;
    }

    @NotNull
    public final FGPDD copy(@NotNull List<FGCollection> list) {
        Intrinsics.m3923c(list, "list");
        return new FGPDD(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FGPDD) && Intrinsics.m3933a(this.list, ((FGPDD) obj).list);
    }

    @NotNull
    public final List<FGCollection> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGPDD(list=" + this.list + ')';
    }
}
