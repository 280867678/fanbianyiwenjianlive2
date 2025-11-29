package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTBSort.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.YTBSort */
/* loaded from: classes2.dex */
public final class YTBSort {
    @PrimaryKey

    /* renamed from: a */
    public final int f31256a;
    @NotNull

    /* renamed from: b */
    public final String f31257b;

    public YTBSort(int i, @NotNull String sortName) {
        Intrinsics.m3923c(sortName, "sortName");
        this.f31256a = i;
        this.f31257b = sortName;
    }

    /* renamed from: a */
    public final int m11291a() {
        return this.f31256a;
    }

    @NotNull
    /* renamed from: b */
    public final String m11290b() {
        return this.f31257b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTBSort)) {
            return false;
        }
        YTBSort yTBSort = (YTBSort) obj;
        return this.f31256a == yTBSort.f31256a && Intrinsics.m3933a((Object) this.f31257b, (Object) yTBSort.f31257b);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31256a).hashCode();
        return (hashCode * 31) + this.f31257b.hashCode();
    }

    @NotNull
    public String toString() {
        return "YTBSort(id=" + this.f31256a + ", sortName=" + this.f31257b + ')';
    }
}
