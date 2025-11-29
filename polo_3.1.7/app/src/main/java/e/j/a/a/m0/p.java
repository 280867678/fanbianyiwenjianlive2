package e.j.a.a.m0;

import android.support.annotation.Nullable;

/* compiled from: SeekPoint.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: c  reason: collision with root package name */
    public static final p f9244c = new p(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final long f9245a;

    /* renamed from: b  reason: collision with root package name */
    public final long f9246b;

    public p(long j, long j2) {
        this.f9245a = j;
        this.f9246b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f9245a == pVar.f9245a && this.f9246b == pVar.f9246b;
    }

    public int hashCode() {
        return (((int) this.f9245a) * 31) + ((int) this.f9246b);
    }

    public String toString() {
        return "[timeUs=" + this.f9245a + ", position=" + this.f9246b + "]";
    }
}
