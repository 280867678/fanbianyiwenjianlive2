package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGSort.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.SGSort */
/* loaded from: classes2.dex */
public final class SGSort {
    @PrimaryKey

    /* renamed from: a */
    public final int f31244a;
    @NotNull

    /* renamed from: b */
    public final String f31245b;

    public SGSort(int i, @NotNull String sortName) {
        Intrinsics.m3923c(sortName, "sortName");
        this.f31244a = i;
        this.f31245b = sortName;
    }

    /* renamed from: a */
    public final int m11301a() {
        return this.f31244a;
    }

    @NotNull
    /* renamed from: b */
    public final String m11300b() {
        return this.f31245b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGSort)) {
            return false;
        }
        SGSort sGSort = (SGSort) obj;
        return this.f31244a == sGSort.f31244a && Intrinsics.m3933a((Object) this.f31245b, (Object) sGSort.f31245b);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31244a).hashCode();
        return (hashCode * 31) + this.f31245b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGSort(id=" + this.f31244a + ", sortName=" + this.f31245b + ')';
    }
}
