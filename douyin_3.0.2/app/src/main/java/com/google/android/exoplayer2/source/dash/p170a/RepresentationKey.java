package com.google.android.exoplayer2.source.dash.p170a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.source.dash.a.i */
/* loaded from: classes.dex */
public final class RepresentationKey implements Comparable<RepresentationKey> {

    /* renamed from: a */
    public final int f16050a;

    /* renamed from: b */
    public final int f16051b;

    /* renamed from: c */
    public final int f16052c;

    public RepresentationKey(int i, int i2, int i3) {
        this.f16050a = i;
        this.f16051b = i2;
        this.f16052c = i3;
    }

    public String toString() {
        return this.f16050a + "." + this.f16051b + "." + this.f16052c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RepresentationKey iVar = (RepresentationKey) obj;
        return this.f16050a == iVar.f16050a && this.f16051b == iVar.f16051b && this.f16052c == iVar.f16052c;
    }

    public int hashCode() {
        return (((this.f16050a * 31) + this.f16051b) * 31) + this.f16052c;
    }

    /* renamed from: a */
    public int compareTo(@NonNull RepresentationKey iVar) {
        int i = this.f16050a - iVar.f16050a;
        if (i != 0) {
            return i;
        }
        int i2 = this.f16051b - iVar.f16051b;
        return i2 == 0 ? this.f16052c - iVar.f16052c : i2;
    }
}
