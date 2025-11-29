package p063c.p118i.p119a.p120a.p129i2.p138m0;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.m0.a */
/* loaded from: classes.dex */
public final class C1982a implements AbstractC1917j {

    /* renamed from: a */
    private final C2521v0 f8581a;

    /* renamed from: c */
    private AbstractC1867b0 f8583c;

    /* renamed from: e */
    private int f8585e;

    /* renamed from: f */
    private long f8586f;

    /* renamed from: g */
    private int f8587g;

    /* renamed from: h */
    private int f8588h;

    /* renamed from: b */
    private final C2437b0 f8582b = new C2437b0(9);

    /* renamed from: d */
    private int f8584d = 0;

    public C1982a(C2521v0 c2521v0) {
        this.f8581a = c2521v0;
    }

    /* renamed from: a */
    private boolean m19139a(AbstractC1928k abstractC1928k) {
        this.f8582b.m17613L(8);
        if (abstractC1928k.mo18898c(this.f8582b.m17604d(), 0, 8, true)) {
            if (this.f8582b.m17594n() != 1380139777) {
                throw new IOException("Input not RawCC");
            }
            this.f8585e = this.f8582b.m17621D();
            return true;
        }
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: d */
    private void m19138d(AbstractC1928k abstractC1928k) {
        while (this.f8587g > 0) {
            this.f8582b.m17613L(3);
            abstractC1928k.readFully(this.f8582b.m17604d(), 0, 3);
            this.f8583c.mo11881c(this.f8582b, 3);
            this.f8588h += 3;
            this.f8587g--;
        }
        int i = this.f8588h;
        if (i > 0) {
            this.f8583c.mo11875d(this.f8586f, 1, i, 0, null);
        }
    }

    /* renamed from: f */
    private boolean m19137f(AbstractC1928k abstractC1928k) {
        long m17585w;
        int i = this.f8585e;
        if (i == 0) {
            this.f8582b.m17613L(5);
            if (!abstractC1928k.mo18898c(this.f8582b.m17604d(), 0, 5, true)) {
                return false;
            }
            m17585w = (this.f8582b.m17619F() * 1000) / 45;
        } else if (i != 1) {
            int i2 = this.f8585e;
            StringBuilder sb = new StringBuilder(39);
            sb.append("Unsupported version number: ");
            sb.append(i2);
            throw new C1852h1(sb.toString());
        } else {
            this.f8582b.m17613L(9);
            if (!abstractC1928k.mo18898c(this.f8582b.m17604d(), 0, 9, true)) {
                return false;
            }
            m17585w = this.f8582b.m17585w();
        }
        this.f8586f = m17585w;
        this.f8587g = this.f8582b.m17621D();
        this.f8588h = 0;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        abstractC1962l.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(0, 3);
        this.f8583c = mo11906f;
        mo11906f.mo11880e(this.f8581a);
        abstractC1962l.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8584d = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        this.f8582b.m17613L(8);
        abstractC1928k.mo18889o(this.f8582b.m17604d(), 0, 8);
        return this.f8582b.m17594n() == 1380139777;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        C2445f.m17557h(this.f8583c);
        while (true) {
            int i = this.f8584d;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    m19138d(abstractC1928k);
                    this.f8584d = 1;
                    return 0;
                } else if (!m19137f(abstractC1928k)) {
                    this.f8584d = 0;
                    return -1;
                } else {
                    this.f8584d = 2;
                }
            } else if (!m19139a(abstractC1928k)) {
                return -1;
            } else {
                this.f8584d = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
