package e.j.b.t.e;

/* compiled from: Codeword.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f11276a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11277b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11278c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11279d;

    /* renamed from: e  reason: collision with root package name */
    public int f11280e = -1;

    public d(int i2, int i3, int i4, int i5) {
        this.f11276a = i2;
        this.f11277b = i3;
        this.f11278c = i4;
        this.f11279d = i5;
    }

    public boolean a(int i2) {
        return i2 != -1 && this.f11278c == (i2 % 3) * 3;
    }

    public int b() {
        return this.f11277b;
    }

    public int c() {
        return this.f11280e;
    }

    public int d() {
        return this.f11276a;
    }

    public int e() {
        return this.f11279d;
    }

    public int f() {
        return this.f11277b - this.f11276a;
    }

    public boolean g() {
        return a(this.f11280e);
    }

    public void h() {
        this.f11280e = ((this.f11279d / 30) * 3) + (this.f11278c / 3);
    }

    public String toString() {
        return this.f11280e + "|" + this.f11279d;
    }

    public int a() {
        return this.f11278c;
    }

    public void b(int i2) {
        this.f11280e = i2;
    }
}
