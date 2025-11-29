package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: StreamKey.java */
/* loaded from: classes.dex */
public final class c implements Comparable<c> {
    public final int o0;
    public final int p0;

    public c(int i, int i2) {
        this.o0 = i;
        this.p0 = i2;
    }

    /* renamed from: a */
    public int compareTo(@NonNull c cVar) {
        int i = this.o0 - cVar.o0;
        return i == 0 ? this.p0 - cVar.p0 : i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.o0 == cVar.o0 && this.p0 == cVar.p0;
    }

    public int hashCode() {
        return (this.o0 * 31) + this.p0;
    }

    public String toString() {
        return this.o0 + "." + this.p0;
    }
}
