package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.c */
/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey> {

    /* renamed from: a */
    public final int f18861a;

    /* renamed from: b */
    public final int f18862b;

    public StreamKey(int i, int i2) {
        this.f18861a = i;
        this.f18862b = i2;
    }

    public String toString() {
        return this.f18861a + "." + this.f18862b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StreamKey cVar = (StreamKey) obj;
        return this.f18861a == cVar.f18861a && this.f18862b == cVar.f18862b;
    }

    public int hashCode() {
        return (this.f18861a * 31) + this.f18862b;
    }

    /* renamed from: a */
    public int compareTo(@NonNull StreamKey cVar) {
        int i = this.f18861a - cVar.f18861a;
        return i == 0 ? this.f18862b - cVar.f18862b : i;
    }
}
