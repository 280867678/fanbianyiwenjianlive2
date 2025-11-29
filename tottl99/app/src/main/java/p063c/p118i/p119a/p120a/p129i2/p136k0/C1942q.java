package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.k0.q */
/* loaded from: classes.dex */
final class C1942q {

    /* renamed from: a */
    public C1925g f8480a;

    /* renamed from: b */
    public long f8481b;

    /* renamed from: c */
    public long f8482c;

    /* renamed from: d */
    public long f8483d;

    /* renamed from: e */
    public int f8484e;

    /* renamed from: f */
    public int f8485f;

    /* renamed from: m */
    public boolean f8492m;

    /* renamed from: o */
    public C1941p f8494o;

    /* renamed from: q */
    public boolean f8496q;

    /* renamed from: r */
    public long f8497r;

    /* renamed from: s */
    public boolean f8498s;

    /* renamed from: g */
    public long[] f8486g = new long[0];

    /* renamed from: h */
    public int[] f8487h = new int[0];

    /* renamed from: i */
    public int[] f8488i = new int[0];

    /* renamed from: j */
    public int[] f8489j = new int[0];

    /* renamed from: k */
    public long[] f8490k = new long[0];

    /* renamed from: l */
    public boolean[] f8491l = new boolean[0];

    /* renamed from: n */
    public boolean[] f8493n = new boolean[0];

    /* renamed from: p */
    public final C2419b0 f8495p = new C2419b0();

    /* renamed from: a */
    public void mo7731a(AbstractC1910k abstractC1910k) {
        abstractC1910k.readFully(this.f8495p.mo8870d(), 0, this.f8495p.mo8872f());
        this.f8495p.mo8865P(0);
        this.f8496q = false;
    }

    /* renamed from: b */
    public void mo7732b(C2419b0 c2419b0) {
        c2419b0.mo8876j(this.f8495p.mo8870d(), 0, this.f8495p.mo8872f());
        this.f8495p.mo8865P(0);
        this.f8496q = false;
    }

    /* renamed from: c */
    public long mo7733c(int i) {
        return this.f8490k[i] + this.f8489j[i];
    }

    /* renamed from: d */
    public void mo7734d(int i) {
        this.f8495p.mo8861L(i);
        this.f8492m = true;
        this.f8496q = true;
    }

    /* renamed from: e */
    public void mo7735e(int i, int i2) {
        this.f8484e = i;
        this.f8485f = i2;
        if (this.f8487h.length < i) {
            this.f8486g = new long[i];
            this.f8487h = new int[i];
        }
        if (this.f8488i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f8488i = new int[i3];
            this.f8489j = new int[i3];
            this.f8490k = new long[i3];
            this.f8491l = new boolean[i3];
            this.f8493n = new boolean[i3];
        }
    }

    /* renamed from: f */
    public void mo7736f() {
        this.f8484e = 0;
        this.f8497r = 0L;
        this.f8498s = false;
        this.f8492m = false;
        this.f8496q = false;
        this.f8494o = null;
    }

    /* renamed from: g */
    public boolean mo7737g(int i) {
        return this.f8492m && this.f8493n[i];
    }
}
