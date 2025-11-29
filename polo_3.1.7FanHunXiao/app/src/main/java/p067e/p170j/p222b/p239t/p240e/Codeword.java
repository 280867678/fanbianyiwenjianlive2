package p067e.p170j.p222b.p239t.p240e;

/* renamed from: e.j.b.t.e.d */
/* loaded from: classes.dex */
public final class Codeword {

    /* renamed from: a */
    public final int f16920a;

    /* renamed from: b */
    public final int f16921b;

    /* renamed from: c */
    public final int f16922c;

    /* renamed from: d */
    public final int f16923d;

    /* renamed from: e */
    public int f16924e = -1;

    public Codeword(int i, int i2, int i3, int i4) {
        this.f16920a = i;
        this.f16921b = i2;
        this.f16922c = i3;
        this.f16923d = i4;
    }

    /* renamed from: a */
    public boolean m5412a(int i) {
        return i != -1 && this.f16922c == (i % 3) * 3;
    }

    /* renamed from: b */
    public int m5411b() {
        return this.f16921b;
    }

    /* renamed from: c */
    public int m5409c() {
        return this.f16924e;
    }

    /* renamed from: d */
    public int m5408d() {
        return this.f16920a;
    }

    /* renamed from: e */
    public int m5407e() {
        return this.f16923d;
    }

    /* renamed from: f */
    public int m5406f() {
        return this.f16921b - this.f16920a;
    }

    /* renamed from: g */
    public boolean m5405g() {
        return m5412a(this.f16924e);
    }

    /* renamed from: h */
    public void m5404h() {
        this.f16924e = ((this.f16923d / 30) * 3) + (this.f16922c / 3);
    }

    public String toString() {
        return this.f16924e + "|" + this.f16923d;
    }

    /* renamed from: a */
    public int m5413a() {
        return this.f16922c;
    }

    /* renamed from: b */
    public void m5410b(int i) {
        this.f16924e = i;
    }
}
