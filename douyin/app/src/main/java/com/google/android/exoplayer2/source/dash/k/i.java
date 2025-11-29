package com.google.android.exoplayer2.source.dash.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: RepresentationKey.java */
/* loaded from: classes.dex */
public final class i implements Comparable<i> {
    public final int o0;
    public final int p0;
    public final int q0;

    public i(int i, int i2, int i3) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = i3;
    }

    /* renamed from: a */
    public int compareTo(@NonNull i iVar) {
        int i = this.o0 - iVar.o0;
        if (i != 0) {
            return i;
        }
        int i2 = this.p0 - iVar.p0;
        return i2 == 0 ? this.q0 - iVar.q0 : i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.o0 == iVar.o0 && this.p0 == iVar.p0 && this.q0 == iVar.q0;
    }

    public int hashCode() {
        return (((this.o0 * 31) + this.p0) * 31) + this.q0;
    }

    public String toString() {
        return this.o0 + "." + this.p0 + "." + this.q0;
    }
}
