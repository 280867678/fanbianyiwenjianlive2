package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.extractor.n */
/* loaded from: classes.dex */
public final class SeekPoint {

    /* renamed from: a */
    public static final SeekPoint f14750a = new SeekPoint(0, 0);

    /* renamed from: b */
    public final long f14751b;

    /* renamed from: c */
    public final long f14752c;

    public SeekPoint(long j, long j2) {
        this.f14751b = j;
        this.f14752c = j2;
    }

    public String toString() {
        return "[timeUs=" + this.f14751b + ", position=" + this.f14752c + "]";
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekPoint nVar = (SeekPoint) obj;
        return this.f14751b == nVar.f14751b && this.f14752c == nVar.f14752c;
    }

    public int hashCode() {
        return (((int) this.f14751b) * 31) + ((int) this.f14752c);
    }
}
