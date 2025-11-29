package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.io.EOFException;
import java.io.IOException;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.l0.b */
/* loaded from: classes.dex */
public final class C1965b implements AbstractC1973g {

    /* renamed from: a */
    private final C1972f f8515a;

    /* renamed from: b */
    private final long f8516b;

    /* renamed from: c */
    private final long f8517c;

    /* renamed from: d */
    private final AbstractC1975i f8518d;

    /* renamed from: e */
    private int f8519e;

    /* renamed from: f */
    private long f8520f;

    /* renamed from: g */
    private long f8521g;

    /* renamed from: h */
    private long f8522h;

    /* renamed from: i */
    private long f8523i;

    /* renamed from: j */
    private long f8524j;

    /* renamed from: k */
    private long f8525k;

    /* renamed from: l */
    private long f8526l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.l0.b$b */
    /* loaded from: classes.dex */
    public final class C1967b implements AbstractC2060y {
        private C1967b() {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: f */
        public boolean mo18883f() {
            return true;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: h */
        public AbstractC2060y.C2061a mo18882h(long j) {
            return new AbstractC2060y.C2061a(new C2063z(j, C2476p0.m17369r((C1965b.this.f8516b + ((C1965b.this.f8518d.m19159c(j) * (C1965b.this.f8517c - C1965b.this.f8516b)) / C1965b.this.f8520f)) - 30000, C1965b.this.f8516b, C1965b.this.f8517c - 1)));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: i */
        public long mo18881i() {
            return C1965b.this.f8518d.m19160b(C1965b.this.f8520f);
        }
    }

    public C1965b(AbstractC1975i abstractC1975i, long j, long j2, long j3, long j4, boolean z) {
        C2445f.m17564a(j >= 0 && j2 > j);
        this.f8518d = abstractC1975i;
        this.f8516b = j;
        this.f8517c = j2;
        if (j3 == j2 - j || z) {
            this.f8520f = j4;
            this.f8519e = 4;
        } else {
            this.f8519e = 0;
        }
        this.f8515a = new C1972f();
    }

    /* renamed from: i */
    private long m19184i(AbstractC1928k abstractC1928k) {
        if (this.f8523i == this.f8524j) {
            return -1L;
        }
        long position = abstractC1928k.getPosition();
        if (!this.f8515a.m19164e(abstractC1928k, this.f8524j)) {
            long j = this.f8523i;
            if (j == position) {
                throw new IOException("No ogg page can be found.");
            }
            return j;
        }
        this.f8515a.m19167b(abstractC1928k, false);
        abstractC1928k.mo18892k();
        long j2 = this.f8522h;
        C1972f c1972f = this.f8515a;
        long j3 = c1972f.f8545c;
        long j4 = j2 - j3;
        int i = c1972f.f8550h + c1972f.f8551i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0) {
            this.f8524j = position;
            this.f8526l = j3;
        } else {
            this.f8523i = abstractC1928k.getPosition() + i;
            this.f8525k = this.f8515a.f8545c;
        }
        long j5 = this.f8524j;
        long j6 = this.f8523i;
        if (j5 - j6 < 100000) {
            this.f8524j = j6;
            return j6;
        }
        long j7 = i * (i2 <= 0 ? 2L : 1L);
        long j8 = this.f8524j;
        long j9 = this.f8523i;
        return C2476p0.m17369r((abstractC1928k.getPosition() - j7) + ((j4 * (j8 - j9)) / (this.f8526l - this.f8525k)), j9, j8 - 1);
    }

    /* renamed from: k */
    private void m19182k(AbstractC1928k abstractC1928k) {
        while (true) {
            this.f8515a.m19165d(abstractC1928k);
            this.f8515a.m19167b(abstractC1928k, false);
            C1972f c1972f = this.f8515a;
            if (c1972f.f8545c > this.f8522h) {
                abstractC1928k.mo18892k();
                return;
            }
            abstractC1928k.mo18891l(c1972f.f8550h + c1972f.f8551i);
            this.f8523i = abstractC1928k.getPosition();
            this.f8525k = this.f8515a.f8545c;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
    /* renamed from: a */
    public long mo19152a(AbstractC1928k abstractC1928k) {
        int i = this.f8519e;
        if (i == 0) {
            long position = abstractC1928k.getPosition();
            this.f8521g = position;
            this.f8519e = 1;
            long j = this.f8517c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long m19184i = m19184i(abstractC1928k);
                if (m19184i != -1) {
                    return m19184i;
                }
                this.f8519e = 3;
            } else if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                return -1L;
            }
            m19182k(abstractC1928k);
            this.f8519e = 4;
            return -(this.f8525k + 2);
        }
        this.f8520f = m19183j(abstractC1928k);
        this.f8519e = 4;
        return this.f8521g;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
    /* renamed from: c */
    public void mo19150c(long j) {
        this.f8522h = C2476p0.m17369r(j, 0L, this.f8520f - 1);
        this.f8519e = 2;
        this.f8523i = this.f8516b;
        this.f8524j = this.f8517c;
        this.f8525k = 0L;
        this.f8526l = this.f8520f;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1973g
    /* renamed from: h */
    public C1967b mo19151b() {
        if (this.f8520f != 0) {
            return new C1967b();
        }
        return null;
    }

    /* renamed from: j */
    long m19183j(AbstractC1928k abstractC1928k) {
        this.f8515a.m19166c();
        if (this.f8515a.m19165d(abstractC1928k)) {
            do {
                this.f8515a.m19167b(abstractC1928k, false);
                C1972f c1972f = this.f8515a;
                abstractC1928k.mo18891l(c1972f.f8550h + c1972f.f8551i);
                C1972f c1972f2 = this.f8515a;
                if ((c1972f2.f8544b & 4) == 4 || !c1972f2.m19165d(abstractC1928k)) {
                    break;
                }
            } while (abstractC1928k.getPosition() < this.f8517c);
            return this.f8515a.f8545c;
        }
        throw new EOFException();
    }
}
