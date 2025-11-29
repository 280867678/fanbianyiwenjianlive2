package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.k0.q */
/* loaded from: classes.dex */
final class C1984q {

    /* renamed from: a */
    public C1967g f8514a;

    /* renamed from: b */
    public long f8515b;

    /* renamed from: c */
    public long f8516c;

    /* renamed from: d */
    public long f8517d;

    /* renamed from: e */
    public int f8518e;

    /* renamed from: f */
    public int f8519f;

    /* renamed from: m */
    public boolean f8526m;

    /* renamed from: o */
    public C1983p f8528o;

    /* renamed from: q */
    public boolean f8530q;

    /* renamed from: r */
    public long f8531r;

    /* renamed from: s */
    public boolean f8532s;

    /* renamed from: g */
    public long[] f8520g = new long[0];

    /* renamed from: h */
    public int[] f8521h = new int[0];

    /* renamed from: i */
    public int[] f8522i = new int[0];

    /* renamed from: j */
    public int[] f8523j = new int[0];

    /* renamed from: k */
    public long[] f8524k = new long[0];

    /* renamed from: l */
    public boolean[] f8525l = new boolean[0];

    /* renamed from: n */
    public boolean[] f8527n = new boolean[0];

    /* renamed from: p */
    public final C2461b0 f8529p = new C2461b0();

    /* renamed from: a */
    public void m20205a(AbstractC1952k abstractC1952k) {
        abstractC1952k.readFully(this.f8529p.m18611d(), 0, this.f8529p.m18609f());
        this.f8529p.m18616P(0);
        this.f8530q = false;
    }

    /* renamed from: b */
    public void m20204b(C2461b0 c2461b0) {
        c2461b0.m18605j(this.f8529p.m18611d(), 0, this.f8529p.m18609f());
        this.f8529p.m18616P(0);
        this.f8530q = false;
    }

    /* renamed from: c */
    public long m20203c(int i) {
        return this.f8524k[i] + this.f8523j[i];
    }

    /* renamed from: d */
    public void m20202d(int i) {
        this.f8529p.m18620L(i);
        this.f8526m = true;
        this.f8530q = true;
    }

    /* renamed from: e */
    public void m20201e(int i, int i2) {
        this.f8518e = i;
        this.f8519f = i2;
        if (this.f8521h.length < i) {
            this.f8520g = new long[i];
            this.f8521h = new int[i];
        }
        if (this.f8522i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f8522i = new int[i3];
            this.f8523j = new int[i3];
            this.f8524k = new long[i3];
            this.f8525l = new boolean[i3];
            this.f8527n = new boolean[i3];
        }
    }

    /* renamed from: f */
    public void m20200f() {
        this.f8518e = 0;
        this.f8531r = 0L;
        this.f8532s = false;
        this.f8526m = false;
        this.f8530q = false;
        this.f8528o = null;
    }

    /* renamed from: g */
    public boolean m20199g(int i) {
        return this.f8526m && this.f8527n[i];
    }
}
