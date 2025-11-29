package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.k0.q */
/* loaded from: classes.dex */
final class C1960q {

    /* renamed from: a */
    public C1943g f8486a;

    /* renamed from: b */
    public long f8487b;

    /* renamed from: c */
    public long f8488c;

    /* renamed from: d */
    public long f8489d;

    /* renamed from: e */
    public int f8490e;

    /* renamed from: f */
    public int f8491f;

    /* renamed from: m */
    public boolean f8498m;

    /* renamed from: o */
    public C1959p f8500o;

    /* renamed from: q */
    public boolean f8502q;

    /* renamed from: r */
    public long f8503r;

    /* renamed from: s */
    public boolean f8504s;

    /* renamed from: g */
    public long[] f8492g = new long[0];

    /* renamed from: h */
    public int[] f8493h = new int[0];

    /* renamed from: i */
    public int[] f8494i = new int[0];

    /* renamed from: j */
    public int[] f8495j = new int[0];

    /* renamed from: k */
    public long[] f8496k = new long[0];

    /* renamed from: l */
    public boolean[] f8497l = new boolean[0];

    /* renamed from: n */
    public boolean[] f8499n = new boolean[0];

    /* renamed from: p */
    public final C2437b0 f8501p = new C2437b0();

    /* renamed from: a */
    public void m19198a(AbstractC1928k abstractC1928k) {
        abstractC1928k.readFully(this.f8501p.m17604d(), 0, this.f8501p.m17602f());
        this.f8501p.m17609P(0);
        this.f8502q = false;
    }

    /* renamed from: b */
    public void m19197b(C2437b0 c2437b0) {
        c2437b0.m17598j(this.f8501p.m17604d(), 0, this.f8501p.m17602f());
        this.f8501p.m17609P(0);
        this.f8502q = false;
    }

    /* renamed from: c */
    public long m19196c(int i) {
        return this.f8496k[i] + this.f8495j[i];
    }

    /* renamed from: d */
    public void m19195d(int i) {
        this.f8501p.m17613L(i);
        this.f8498m = true;
        this.f8502q = true;
    }

    /* renamed from: e */
    public void m19194e(int i, int i2) {
        this.f8490e = i;
        this.f8491f = i2;
        if (this.f8493h.length < i) {
            this.f8492g = new long[i];
            this.f8493h = new int[i];
        }
        if (this.f8494i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f8494i = new int[i3];
            this.f8495j = new int[i3];
            this.f8496k = new long[i3];
            this.f8497l = new boolean[i3];
            this.f8499n = new boolean[i3];
        }
    }

    /* renamed from: f */
    public void m19193f() {
        this.f8490e = 0;
        this.f8503r = 0L;
        this.f8504s = false;
        this.f8498m = false;
        this.f8502q = false;
        this.f8500o = null;
    }

    /* renamed from: g */
    public boolean m19192g(int i) {
        return this.f8498m && this.f8499n[i];
    }
}
