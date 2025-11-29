package com.google.android.exoplayer2.e0;

import androidx.annotation.Nullable;

/* compiled from: SeekPoint.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: c  reason: collision with root package name */
    public static final n f4644c = new n(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final long f4645a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4646b;

    public n(long j, long j2) {
        this.f4645a = j;
        this.f4646b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f4645a == nVar.f4645a && this.f4646b == nVar.f4646b;
    }

    public int hashCode() {
        return (((int) this.f4645a) * 31) + ((int) this.f4646b);
    }

    public String toString() {
        return "[timeUs=" + this.f4645a + ", position=" + this.f4646b + "]";
    }
}
