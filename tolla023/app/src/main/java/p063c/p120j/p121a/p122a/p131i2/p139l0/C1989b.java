package p063c.p120j.p121a.p122a.p131i2.p139l0;

import java.io.EOFException;
import java.io.IOException;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.l0.b */
/* loaded from: classes.dex */
public final class C1989b implements AbstractC1997g {

    /* renamed from: a */
    private final C1996f f8543a;

    /* renamed from: b */
    private final long f8544b;

    /* renamed from: c */
    private final long f8545c;

    /* renamed from: d */
    private final AbstractC1999i f8546d;

    /* renamed from: e */
    private int f8547e;

    /* renamed from: f */
    private long f8548f;

    /* renamed from: g */
    private long f8549g;

    /* renamed from: h */
    private long f8550h;

    /* renamed from: i */
    private long f8551i;

    /* renamed from: j */
    private long f8552j;

    /* renamed from: k */
    private long f8553k;

    /* renamed from: l */
    private long f8554l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.l0.b$b */
    /* loaded from: classes.dex */
    public final class C1991b implements AbstractC2084y {
        private C1991b() {
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: f */
        public boolean mo19890f() {
            return true;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: h */
        public AbstractC2084y.C2085a mo19889h(long j) {
            return new AbstractC2084y.C2085a(new C2087z(j, C2500p0.m18376r((C1989b.this.f8544b + ((C1989b.this.f8546d.m20166c(j) * (C1989b.this.f8545c - C1989b.this.f8544b)) / C1989b.this.f8548f)) - 30000, C1989b.this.f8544b, C1989b.this.f8545c - 1)));
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: i */
        public long mo19888i() {
            return C1989b.this.f8546d.m20167b(C1989b.this.f8548f);
        }
    }

    public C1989b(AbstractC1999i abstractC1999i, long j, long j2, long j3, long j4, boolean z) {
        C2469f.m18571a(j >= 0 && j2 > j);
        this.f8546d = abstractC1999i;
        this.f8544b = j;
        this.f8545c = j2;
        if (j3 == j2 - j || z) {
            this.f8548f = j4;
            this.f8547e = 4;
        } else {
            this.f8547e = 0;
        }
        this.f8543a = new C1996f();
    }

    /* renamed from: i */
    private long m20191i(AbstractC1952k abstractC1952k) {
        if (this.f8551i == this.f8552j) {
            return -1L;
        }
        long position = abstractC1952k.getPosition();
        if (!this.f8543a.m20171e(abstractC1952k, this.f8552j)) {
            long j = this.f8551i;
            if (j == position) {
                throw new IOException("No ogg page can be found.");
            }
            return j;
        }
        this.f8543a.m20174b(abstractC1952k, false);
        abstractC1952k.mo19899k();
        long j2 = this.f8550h;
        C1996f c1996f = this.f8543a;
        long j3 = c1996f.f8573c;
        long j4 = j2 - j3;
        int i = c1996f.f8578h + c1996f.f8579i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        int i2 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        if (i2 < 0) {
            this.f8552j = position;
            this.f8554l = j3;
        } else {
            this.f8551i = abstractC1952k.getPosition() + i;
            this.f8553k = this.f8543a.f8573c;
        }
        long j5 = this.f8552j;
        long j6 = this.f8551i;
        if (j5 - j6 < 100000) {
            this.f8552j = j6;
            return j6;
        }
        long j7 = i * (i2 <= 0 ? 2L : 1L);
        long j8 = this.f8552j;
        long j9 = this.f8551i;
        return C2500p0.m18376r((abstractC1952k.getPosition() - j7) + ((j4 * (j8 - j9)) / (this.f8554l - this.f8553k)), j9, j8 - 1);
    }

    /* renamed from: k */
    private void m20189k(AbstractC1952k abstractC1952k) {
        while (true) {
            this.f8543a.m20172d(abstractC1952k);
            this.f8543a.m20174b(abstractC1952k, false);
            C1996f c1996f = this.f8543a;
            if (c1996f.f8573c > this.f8550h) {
                abstractC1952k.mo19899k();
                return;
            }
            abstractC1952k.mo19898l(c1996f.f8578h + c1996f.f8579i);
            this.f8551i = abstractC1952k.getPosition();
            this.f8553k = this.f8543a.f8573c;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
    /* renamed from: a */
    public long mo20159a(AbstractC1952k abstractC1952k) {
        int i = this.f8547e;
        if (i == 0) {
            long position = abstractC1952k.getPosition();
            this.f8549g = position;
            this.f8547e = 1;
            long j = this.f8545c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long m20191i = m20191i(abstractC1952k);
                if (m20191i != -1) {
                    return m20191i;
                }
                this.f8547e = 3;
            } else if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException();
                }
                return -1L;
            }
            m20189k(abstractC1952k);
            this.f8547e = 4;
            return -(this.f8553k + 2);
        }
        this.f8548f = m20190j(abstractC1952k);
        this.f8547e = 4;
        return this.f8549g;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
    /* renamed from: c */
    public void mo20157c(long j) {
        this.f8550h = C2500p0.m18376r(j, 0L, this.f8548f - 1);
        this.f8547e = 2;
        this.f8551i = this.f8544b;
        this.f8552j = this.f8545c;
        this.f8553k = 0L;
        this.f8554l = this.f8548f;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p139l0.AbstractC1997g
    /* renamed from: h */
    public C1991b mo20158b() {
        if (this.f8548f != 0) {
            return new C1991b();
        }
        return null;
    }

    /* renamed from: j */
    long m20190j(AbstractC1952k abstractC1952k) {
        this.f8543a.m20173c();
        if (this.f8543a.m20172d(abstractC1952k)) {
            do {
                this.f8543a.m20174b(abstractC1952k, false);
                C1996f c1996f = this.f8543a;
                abstractC1952k.mo19898l(c1996f.f8578h + c1996f.f8579i);
                C1996f c1996f2 = this.f8543a;
                if ((c1996f2.f8572b & 4) == 4 || !c1996f2.m20172d(abstractC1952k)) {
                    break;
                }
            } while (abstractC1952k.getPosition() < this.f8545c);
            return this.f8543a.f8573c;
        }
        throw new EOFException();
    }
}
