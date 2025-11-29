package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.m0.p */
/* loaded from: classes.dex */
public final class SeekPoint {

    /* renamed from: c */
    public static final SeekPoint f13878c = new SeekPoint(0, 0);

    /* renamed from: a */
    public final long f13879a;

    /* renamed from: b */
    public final long f13880b;

    public SeekPoint(long j, long j2) {
        this.f13879a = j;
        this.f13880b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekPoint.class != obj.getClass()) {
            return false;
        }
        SeekPoint pVar = (SeekPoint) obj;
        return this.f13879a == pVar.f13879a && this.f13880b == pVar.f13880b;
    }

    public int hashCode() {
        return (((int) this.f13879a) * 31) + ((int) this.f13880b);
    }

    public String toString() {
        return "[timeUs=" + this.f13879a + ", position=" + this.f13880b + "]";
    }
}
