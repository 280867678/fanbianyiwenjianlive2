package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.c */
/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey> {

    /* renamed from: a */
    public final int f16835a;

    /* renamed from: b */
    public final int f16836b;

    public StreamKey(int i, int i2) {
        this.f16835a = i;
        this.f16836b = i2;
    }

    public String toString() {
        return this.f16835a + "." + this.f16836b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StreamKey cVar = (StreamKey) obj;
        return this.f16835a == cVar.f16835a && this.f16836b == cVar.f16836b;
    }

    public int hashCode() {
        return (this.f16835a * 31) + this.f16836b;
    }

    /* renamed from: a */
    public int compareTo(@NonNull StreamKey cVar) {
        int i = this.f16835a - cVar.f16835a;
        return i == 0 ? this.f16836b - cVar.f16836b : i;
    }
}
