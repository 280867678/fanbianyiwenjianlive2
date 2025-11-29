package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGPDD.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGCollection */
/* loaded from: classes2.dex */
public final class FGCollection {
    @NotNull
    public final String date;
    @NotNull
    public final List<FGVideo> list;

    public FGCollection(@NotNull String date, @NotNull List<FGVideo> list) {
        Intrinsics.m3923c(date, "date");
        Intrinsics.m3923c(list, "list");
        this.date = date;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGCollection copy$default(FGCollection fGCollection, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGCollection.date;
        }
        if ((i & 2) != 0) {
            list = fGCollection.list;
        }
        return fGCollection.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.date;
    }

    @NotNull
    public final List<FGVideo> component2() {
        return this.list;
    }

    @NotNull
    public final FGCollection copy(@NotNull String date, @NotNull List<FGVideo> list) {
        Intrinsics.m3923c(date, "date");
        Intrinsics.m3923c(list, "list");
        return new FGCollection(date, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGCollection)) {
            return false;
        }
        FGCollection fGCollection = (FGCollection) obj;
        return Intrinsics.m3933a((Object) this.date, (Object) fGCollection.date) && Intrinsics.m3933a(this.list, fGCollection.list);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final List<FGVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return (this.date.hashCode() * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGCollection(date=" + this.date + ", list=" + this.list + ')';
    }
}
