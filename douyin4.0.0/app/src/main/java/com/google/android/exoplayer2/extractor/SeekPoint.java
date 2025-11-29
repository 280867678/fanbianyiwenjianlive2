package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.extractor.n */
/* loaded from: classes.dex */
public final class SeekPoint {

    /* renamed from: a */
    public static final SeekPoint f16776a = new SeekPoint(0, 0);

    /* renamed from: b */
    public final long f16777b;

    /* renamed from: c */
    public final long f16778c;

    public SeekPoint(long j, long j2) {
        this.f16777b = j;
        this.f16778c = j2;
    }

    public String toString() {
        return "[timeUs=" + this.f16777b + ", position=" + this.f16778c + "]";
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekPoint nVar = (SeekPoint) obj;
        return this.f16777b == nVar.f16777b && this.f16778c == nVar.f16778c;
    }

    public int hashCode() {
        return (((int) this.f16777b) * 31) + ((int) this.f16778c);
    }
}
