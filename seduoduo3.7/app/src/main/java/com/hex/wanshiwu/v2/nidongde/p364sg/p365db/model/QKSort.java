package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QKSort.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.QKSort */
/* loaded from: classes2.dex */
public final class QKSort {
    @PrimaryKey

    /* renamed from: a */
    public final int f31237a;
    @NotNull

    /* renamed from: b */
    public final String f31238b;

    public QKSort(int i, @NotNull String sortName) {
        Intrinsics.m3923c(sortName, "sortName");
        this.f31237a = i;
        this.f31238b = sortName;
    }

    /* renamed from: a */
    public final int m11307a() {
        return this.f31237a;
    }

    @NotNull
    /* renamed from: b */
    public final String m11306b() {
        return this.f31238b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QKSort)) {
            return false;
        }
        QKSort qKSort = (QKSort) obj;
        return this.f31237a == qKSort.f31237a && Intrinsics.m3933a((Object) this.f31238b, (Object) qKSort.f31238b);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31237a).hashCode();
        return (hashCode * 31) + this.f31238b.hashCode();
    }

    @NotNull
    public String toString() {
        return "QKSort(id=" + this.f31237a + ", sortName=" + this.f31238b + ')';
    }
}
