package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1664a0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.m */
/* loaded from: classes.dex */
public final class C1997m implements AbstractC1999o {

    /* renamed from: b */
    private final String f8749b;

    /* renamed from: c */
    private String f8750c;

    /* renamed from: d */
    private AbstractC1849b0 f8751d;

    /* renamed from: f */
    private int f8753f;

    /* renamed from: g */
    private int f8754g;

    /* renamed from: h */
    private long f8755h;

    /* renamed from: i */
    private C2503v0 f8756i;

    /* renamed from: j */
    private int f8757j;

    /* renamed from: k */
    private long f8758k;

    /* renamed from: a */
    private final C2419b0 f8748a = new C2419b0(new byte[18]);

    /* renamed from: e */
    private int f8752e = 0;

    public C1997m(String str) {
        this.f8749b = str;
    }

    /* renamed from: a */
    private boolean m9642a(C2419b0 c2419b0, byte[] bArr, int i) {
        int min = Math.min(c2419b0.mo8867a(), i - this.f8753f);
        c2419b0.mo8876j(bArr, this.f8753f, min);
        int i2 = this.f8753f + min;
        this.f8753f = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m9643g() {
        byte[] mo8870d = this.f8748a.mo8870d();
        if (this.f8756i == null) {
            C2503v0 m7998g = C1664a0.m7998g(mo8870d, this.f8750c, this.f8749b, null);
            this.f8756i = m7998g;
            this.f8751d.mo7626e(m7998g);
        }
        this.f8757j = C1664a0.m7992a(mo8870d);
        this.f8755h = (int) ((C1664a0.m7997f(mo8870d) * 1000000) / this.f8756i.f10676z);
    }

    /* renamed from: h */
    private boolean m9644h(C2419b0 c2419b0) {
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8754g << 8;
            this.f8754g = i;
            int mo8853D = i | c2419b0.mo8853D();
            this.f8754g = mo8853D;
            if (C1664a0.m7995d(mo8853D)) {
                byte[] mo8870d = this.f8748a.mo8870d();
                int i2 = this.f8754g;
                mo8870d[0] = (byte) ((i2 >> 24) & 255);
                mo8870d[1] = (byte) ((i2 >> 16) & 255);
                mo8870d[2] = (byte) ((i2 >> 8) & 255);
                mo8870d[3] = (byte) (i2 & 255);
                this.f8753f = 4;
                this.f8754g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8751d);
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8752e;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    int min = Math.min(c2419b0.mo8867a(), this.f8757j - this.f8753f);
                    this.f8751d.mo7624c(c2419b0, min);
                    int i2 = this.f8753f + min;
                    this.f8753f = i2;
                    int i3 = this.f8757j;
                    if (i2 == i3) {
                        this.f8751d.mo7625d(this.f8758k, 1, i3, 0, null);
                        this.f8758k += this.f8755h;
                        this.f8752e = 0;
                    }
                } else if (m9642a(c2419b0, this.f8748a.mo8870d(), 18)) {
                    m9643g();
                    this.f8748a.mo8865P(0);
                    this.f8751d.mo7624c(this.f8748a, 18);
                    this.f8752e = 2;
                }
            } else if (m9644h(c2419b0)) {
                this.f8752e = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8752e = 0;
        this.f8753f = 0;
        this.f8754g = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8750c = c1991d.mo7790b();
        this.f8751d = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8758k = j;
    }
}
