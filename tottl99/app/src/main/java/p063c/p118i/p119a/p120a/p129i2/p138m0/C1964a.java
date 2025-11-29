package p063c.p118i.p119a.p120a.p129i2.p138m0;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.m0.a */
/* loaded from: classes.dex */
public final class C1964a implements AbstractC1899j {

    /* renamed from: a */
    private final C2503v0 f8575a;

    /* renamed from: c */
    private AbstractC1849b0 f8577c;

    /* renamed from: e */
    private int f8579e;

    /* renamed from: f */
    private long f8580f;

    /* renamed from: g */
    private int f8581g;

    /* renamed from: h */
    private int f8582h;

    /* renamed from: b */
    private final C2419b0 f8576b = new C2419b0(9);

    /* renamed from: d */
    private int f8578d = 0;

    public C1964a(C2503v0 c2503v0) {
        this.f8575a = c2503v0;
    }

    /* renamed from: a */
    private boolean m9472a(AbstractC1910k abstractC1910k) {
        this.f8576b.mo8861L(8);
        if (abstractC1910k.mo7643c(this.f8576b.mo8870d(), 0, 8, true)) {
            if (this.f8576b.mo8880n() != 1380139777) {
                throw new IOException("Input not RawCC");
            }
            this.f8579e = this.f8576b.mo8853D();
            return true;
        }
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    /* renamed from: d */
    private void m9473d(AbstractC1910k abstractC1910k) {
        while (this.f8581g > 0) {
            this.f8576b.mo8861L(3);
            abstractC1910k.readFully(this.f8576b.mo8870d(), 0, 3);
            this.f8577c.mo7624c(this.f8576b, 3);
            this.f8582h += 3;
            this.f8581g--;
        }
        int i = this.f8582h;
        if (i > 0) {
            this.f8577c.mo7625d(this.f8580f, 1, i, 0, null);
        }
    }

    /* renamed from: f */
    private boolean m9474f(AbstractC1910k abstractC1910k) {
        long mo8889w;
        int i = this.f8579e;
        if (i == 0) {
            this.f8576b.mo8861L(5);
            if (!abstractC1910k.mo7643c(this.f8576b.mo8870d(), 0, 5, true)) {
                return false;
            }
            mo8889w = (this.f8576b.mo8855F() * 1000) / 45;
        } else if (i != 1) {
            int i2 = this.f8579e;
            StringBuilder sb = new StringBuilder(39);
            sb.append("Unsupported version number: ");
            sb.append(i2);
            throw new C1834h1(sb.toString());
        } else {
            this.f8576b.mo8861L(9);
            if (!abstractC1910k.mo7643c(this.f8576b.mo8870d(), 0, 9, true)) {
                return false;
            }
            mo8889w = this.f8576b.mo8889w();
        }
        this.f8580f = mo8889w;
        this.f8581g = this.f8576b.mo8853D();
        this.f8582h = 0;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        abstractC1944l.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(0, 3);
        this.f8577c = mo7663f;
        mo7663f.mo7626e(this.f8575a);
        abstractC1944l.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8578d = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        this.f8576b.mo8861L(8);
        abstractC1910k.mo7653o(this.f8576b.mo8870d(), 0, 8);
        return this.f8576b.mo8880n() == 1380139777;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2427f.m11769h(this.f8577c);
        while (true) {
            int i = this.f8578d;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    m9473d(abstractC1910k);
                    this.f8578d = 1;
                    return 0;
                } else if (!m9474f(abstractC1910k)) {
                    this.f8578d = 0;
                    return -1;
                } else {
                    this.f8578d = 2;
                }
            } else if (!m9472a(abstractC1910k)) {
                return -1;
            } else {
                this.f8578d = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
