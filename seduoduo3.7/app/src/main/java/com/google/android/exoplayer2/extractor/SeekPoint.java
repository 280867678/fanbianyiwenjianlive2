package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class SeekPoint {

    /* renamed from: a */
    public static final SeekPoint f15093a = new SeekPoint(0, 0);

    /* renamed from: b */
    public final long f15094b;

    /* renamed from: c */
    public final long f15095c;

    public SeekPoint(long j, long j2) {
        this.f15094b = j;
        this.f15095c = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekPoint.class != obj.getClass()) {
            return false;
        }
        SeekPoint seekPoint = (SeekPoint) obj;
        return this.f15094b == seekPoint.f15094b && this.f15095c == seekPoint.f15095c;
    }

    public int hashCode() {
        return (((int) this.f15094b) * 31) + ((int) this.f15095c);
    }

    public String toString() {
        long j = this.f15094b;
        long j2 = this.f15095c;
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(j);
        sb.append(", position=");
        sb.append(j2);
        sb.append("]");
        return sb.toString();
    }
}
