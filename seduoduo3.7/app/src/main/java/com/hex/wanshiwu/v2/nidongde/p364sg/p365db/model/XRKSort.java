package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XRKSort.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.XRKSort */
/* loaded from: classes2.dex */
public final class XRKSort {
    @PrimaryKey

    /* renamed from: a */
    public final int f31250a;
    @NotNull

    /* renamed from: b */
    public final String f31251b;

    public XRKSort(int i, @NotNull String sortName) {
        Intrinsics.m3923c(sortName, "sortName");
        this.f31250a = i;
        this.f31251b = sortName;
    }

    /* renamed from: a */
    public final int m11296a() {
        return this.f31250a;
    }

    @NotNull
    /* renamed from: b */
    public final String m11295b() {
        return this.f31251b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XRKSort)) {
            return false;
        }
        XRKSort xRKSort = (XRKSort) obj;
        return this.f31250a == xRKSort.f31250a && Intrinsics.m3933a((Object) this.f31251b, (Object) xRKSort.f31251b);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31250a).hashCode();
        return (hashCode * 31) + this.f31251b.hashCode();
    }

    @NotNull
    public String toString() {
        return "XRKSort(id=" + this.f31250a + ", sortName=" + this.f31251b + ')';
    }
}
