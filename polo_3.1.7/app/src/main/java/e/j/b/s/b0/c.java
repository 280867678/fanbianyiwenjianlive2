package e.j.b.s.b0;

import e.j.b.k;

/* compiled from: FinderPattern.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f11175a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f11176b;

    /* renamed from: c  reason: collision with root package name */
    public final k[] f11177c;

    public c(int i2, int[] iArr, int i3, int i4, int i5) {
        this.f11175a = i2;
        this.f11176b = iArr;
        float f2 = i5;
        this.f11177c = new k[]{new k(i3, f2), new k(i4, f2)};
    }

    public k[] a() {
        return this.f11177c;
    }

    public int[] b() {
        return this.f11176b;
    }

    public int c() {
        return this.f11175a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f11175a == ((c) obj).f11175a;
    }

    public int hashCode() {
        return this.f11175a;
    }
}
