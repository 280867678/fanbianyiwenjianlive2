package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.io.EOFException;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.l0.b */
/* loaded from: classes.dex */
public final class C1947b implements AbstractC1955g {

    /* renamed from: a */
    private final C1954f f8509a;

    /* renamed from: b */
    private final long f8510b;

    /* renamed from: c */
    private final long f8511c;

    /* renamed from: d */
    private final AbstractC1957i f8512d;

    /* renamed from: e */
    private int f8513e;

    /* renamed from: f */
    private long f8514f;

    /* renamed from: g */
    private long f8515g;

    /* renamed from: h */
    private long f8516h;

    /* renamed from: i */
    private long f8517i;

    /* renamed from: j */
    private long f8518j;

    /* renamed from: k */
    private long f8519k;

    /* renamed from: l */
    private long f8520l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.l0.b$b */
    /* loaded from: classes.dex */
    public final class C1949b implements AbstractC2042y {
        private C1949b() {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: f */
        public boolean mo7615f() {
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: h */
        public AbstractC2042y.C2043a mo7616h(long j) {
            return new AbstractC2042y.C2043a(new C2045z(j, C2458p0.m11980r((C1947b.this.f8510b + ((C1947b.this.f8512d.mo7759c(j) * (C1947b.this.f8511c - C1947b.this.f8510b)) / C1947b.this.f8514f)) - 30000, C1947b.this.f8510b, C1947b.this.f8511c - 1)));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: i */
        public long mo7617i() {
            return C1947b.this.f8512d.mo7758b(C1947b.this.f8514f);
        }
    }

    public C1947b(AbstractC1957i abstractC1957i, long j, long j2, long j3, long j4, boolean z) {
        C2427f.m11762a(j >= 0 && j2 > j);
        this.f8512d = abstractC1957i;
        this.f8510b = j;
        this.f8511c = j2;
        if (j3 == j2 - j || z) {
            this.f8514f = j4;
            this.f8513e = 4;
        } else {
            this.f8513e = 0;
        }
        this.f8509a = new C1954f();
    }

    /* renamed from: i */
    private long m9400i(AbstractC1910k abstractC1910k) {
        if (this.f8517i == this.f8518j) {
            return -1L;
        }
        long position = abstractC1910k.getPosition();
        if (!this.f8509a.mo7757e(abstractC1910k, this.f8518j)) {
            long j = this.f8517i;
            if (j == position) {
                throw new IOException("No ogg page can be found.");
            }
            return j;
        }
        this.f8509a.mo7754b(abstractC1910k, false);
        abstractC1910k.mo7650k();
        long j2 = this.f8516h;
        C1954f c1954f = this.f8509a;
        long j3 = c1954f.f8539c;
        long j4 = j2 - j3;
        int i = c1954f.f8544h + c1954f.f8545i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0) {
            this.f8518j = position;
            this.f8520l = j3;
        } else {
            this.f8517i = abstractC1910k.getPosition() + i;
            this.f8519k = this.f8509a.f8539c;
        }
        long j5 = this.f8518j;
        long j6 = this.f8517i;
        if (j5 - j6 < 100000) {
            this.f8518j = j6;
            return j6;
        }
        long j7 = i * (i2 <= 0 ? 2L : 1L);
        long j8 = this.f8518j;
        long j9 = this.f8517i;
        return C2458p0.m11980r((abstractC1910k.getPosition() - j7) + ((j4 * (j8 - j9)) / (this.f8520l - this.f8519k)), j9, j8 - 1);
    }

    /* renamed from: k */
    private void m9401k(AbstractC1910k abstractC1910k) {
        while (true) {
            this.f8509a.mo7756d(abstractC1910k);
            this.f8509a.mo7754b(abstractC1910k, false);
            C1954f c1954f = this.f8509a;
            if (c1954f.f8539c > this.f8516h) {
                abstractC1910k.mo7650k();
                return;
            }
            abstractC1910k.mo7651l(c1954f.f8544h + c1954f.f8545i);
            this.f8517i = abstractC1910k.getPosition();
            this.f8519k = this.f8509a.f8539c;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
    /* renamed from: a */
    public long mo7740a(AbstractC1910k abstractC1910k) {
        int i = this.f8513e;
        if (i == 0) {
            long position = abstractC1910k.getPosition();
            this.f8515g = position;
            this.f8513e = 1;
            long j = this.f8511c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long m9400i = m9400i(abstractC1910k);
                if (m9400i != -1) {
                    return m9400i;
                }
                this.f8513e = 3;
            } else if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                return -1L;
            }
            m9401k(abstractC1910k);
            this.f8513e = 4;
            return -(this.f8519k + 2);
        }
        this.f8514f = mo7744j(abstractC1910k);
        this.f8513e = 4;
        return this.f8515g;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
    /* renamed from: c */
    public void mo7742c(long j) {
        this.f8516h = C2458p0.m11980r(j, 0L, this.f8514f - 1);
        this.f8513e = 2;
        this.f8517i = this.f8510b;
        this.f8518j = this.f8511c;
        this.f8519k = 0L;
        this.f8520l = this.f8514f;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1955g
    /* renamed from: h */
    public C1949b mo7741b() {
        if (this.f8514f != 0) {
            return new C1949b();
        }
        return null;
    }

    /* renamed from: j */
    long mo7744j(AbstractC1910k abstractC1910k) {
        this.f8509a.mo7755c();
        if (this.f8509a.mo7756d(abstractC1910k)) {
            do {
                this.f8509a.mo7754b(abstractC1910k, false);
                C1954f c1954f = this.f8509a;
                abstractC1910k.mo7651l(c1954f.f8544h + c1954f.f8545i);
                C1954f c1954f2 = this.f8509a;
                if ((c1954f2.f8538b & 4) == 4 || !c1954f2.mo7756d(abstractC1910k)) {
                    break;
                }
            } while (abstractC1910k.getPosition() < this.f8511c);
            return this.f8509a.f8539c;
        }
        throw new EOFException();
    }
}
