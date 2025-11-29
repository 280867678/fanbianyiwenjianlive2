package tencent.p120d5;

import tencent.p120d5.SeekMap;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.a */
/* loaded from: classes.dex */
public abstract class BinarySearchSeeker {

    /* renamed from: a */
    public final C1481a f7218a;

    /* renamed from: b */
    public final AbstractC1486f f7219b;

    /* renamed from: c */
    public C1483c f7220c;

    /* renamed from: d */
    public final int f7221d;

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$a */
    /* loaded from: classes.dex */
    public static class C1481a implements SeekMap {

        /* renamed from: a */
        public final AbstractC1484d f7222a;

        /* renamed from: b */
        public final long f7223b;

        /* renamed from: c */
        public final long f7224c;

        /* renamed from: d */
        public final long f7225d;

        /* renamed from: e */
        public final long f7226e;

        /* renamed from: f */
        public final long f7227f;

        /* renamed from: g */
        public final long f7228g;

        public C1481a(AbstractC1484d dVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f7222a = dVar;
            this.f7223b = j;
            this.f7224c = j2;
            this.f7225d = j3;
            this.f7226e = j4;
            this.f7227f = j5;
            this.f7228g = j6;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: f */
        public boolean mo6414f() {
            return true;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: g */
        public SeekMap.C1490a mo6413g(long j) {
            return new SeekMap.C1490a(new SeekPoint(j, C1483c.m9240a(this.f7222a.mo8726a(j), this.f7224c, this.f7225d, this.f7226e, this.f7227f, this.f7228g)));
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: i */
        public long mo6412i() {
            return this.f7223b;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$b */
    /* loaded from: classes.dex */
    public static final class C1482b implements AbstractC1484d {
        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1484d
        /* renamed from: a */
        public long mo8726a(long j) {
            return j;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$c */
    /* loaded from: classes.dex */
    public static class C1483c {

        /* renamed from: a */
        public final long f7229a;

        /* renamed from: b */
        public final long f7230b;

        /* renamed from: c */
        public final long f7231c;

        /* renamed from: d */
        public long f7232d;

        /* renamed from: e */
        public long f7233e;

        /* renamed from: f */
        public long f7234f;

        /* renamed from: g */
        public long f7235g;

        /* renamed from: h */
        public long f7236h;

        public C1483c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f7229a = j;
            this.f7230b = j2;
            this.f7232d = j3;
            this.f7233e = j4;
            this.f7234f = j5;
            this.f7235g = j6;
            this.f7231c = j7;
            this.f7236h = m9240a(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: a */
        public static long m9240a(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return C6958m0.m619j(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC1484d {
        /* renamed from: a */
        long mo8726a(long j);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$e */
    /* loaded from: classes.dex */
    public static final class C1485e {

        /* renamed from: d */
        public static final C1485e f7237d = new C1485e(-3, -9223372036854775807L, -1);

        /* renamed from: a */
        public final int f7238a;

        /* renamed from: b */
        public final long f7239b;

        /* renamed from: c */
        public final long f7240c;

        public C1485e(int i, long j, long j2) {
            this.f7238a = i;
            this.f7239b = j;
            this.f7240c = j2;
        }

        /* renamed from: a */
        public static C1485e m9239a(long j, long j2) {
            return new C1485e(-1, j, j2);
        }

        /* renamed from: b */
        public static C1485e m9238b(long j) {
            return new C1485e(0, -9223372036854775807L, j);
        }

        /* renamed from: c */
        public static C1485e m9237c(long j, long j2) {
            return new C1485e(-2, j, j2);
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: tencent.d5.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC1486f {
        /* renamed from: a */
        default void mo6829a() {
        }

        /* renamed from: b */
        C1485e mo6828b(ExtractorInput hVar, long j);
    }

    public BinarySearchSeeker(AbstractC1484d dVar, AbstractC1486f fVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f7219b = fVar;
        this.f7221d = i;
        this.f7218a = new C1481a(dVar, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    public int m9246a(ExtractorInput hVar, PositionHolder qVar) {
        while (true) {
            C1483c cVar = this.f7220c;
            C5817h0.m2418v(cVar);
            long j = cVar.f7234f;
            long j2 = cVar.f7235g;
            long j3 = cVar.f7236h;
            if (j2 - j <= this.f7221d) {
                m9244c(false, j);
                return m9243d(hVar, j, qVar);
            } else if (!m9241f(hVar, j3)) {
                return m9243d(hVar, j3, qVar);
            } else {
                hVar.mo8339j();
                C1485e b = this.f7219b.mo6828b(hVar, cVar.f7230b);
                int i = b.f7238a;
                if (i == -3) {
                    m9244c(false, j3);
                    return m9243d(hVar, j3, qVar);
                } else if (i == -2) {
                    long j4 = b.f7239b;
                    long j5 = b.f7240c;
                    cVar.f7232d = j4;
                    cVar.f7234f = j5;
                    cVar.f7236h = C1483c.m9240a(cVar.f7230b, j4, cVar.f7233e, j5, cVar.f7235g, cVar.f7231c);
                } else if (i == -1) {
                    long j6 = b.f7239b;
                    long j7 = b.f7240c;
                    cVar.f7233e = j6;
                    cVar.f7235g = j7;
                    cVar.f7236h = C1483c.m9240a(cVar.f7230b, cVar.f7232d, j6, cVar.f7234f, j7, cVar.f7231c);
                } else if (i == 0) {
                    m9241f(hVar, b.f7240c);
                    m9244c(true, b.f7240c);
                    return m9243d(hVar, b.f7240c, qVar);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m9245b() {
        return this.f7220c != null;
    }

    /* renamed from: c */
    public final void m9244c(boolean z, long j) {
        this.f7220c = null;
        this.f7219b.mo6829a();
    }

    /* renamed from: d */
    public final int m9243d(ExtractorInput hVar, long j, PositionHolder qVar) {
        if (j == hVar.mo8333t()) {
            return 0;
        }
        qVar.f7289a = j;
        return 1;
    }

    /* renamed from: e */
    public final void m9242e(long j) {
        C1483c cVar = this.f7220c;
        if (cVar == null || cVar.f7229a != j) {
            long a = this.f7218a.f7222a.mo8726a(j);
            C1481a aVar = this.f7218a;
            this.f7220c = new C1483c(j, a, aVar.f7224c, aVar.f7225d, aVar.f7226e, aVar.f7227f, aVar.f7228g);
        }
    }

    /* renamed from: f */
    public final boolean m9241f(ExtractorInput hVar, long j) {
        long t = j - hVar.mo8333t();
        if (t < 0 || t > 262144) {
            return false;
        }
        hVar.mo8338k((int) t);
        return true;
    }
}
