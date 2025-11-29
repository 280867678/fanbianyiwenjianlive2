package p063c.p120j.p121a.p122a;

import android.net.Uri;
import android.util.Pair;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p153m2.p154u0.C2294a;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.y1 */
/* loaded from: classes.dex */
public abstract class AbstractC2563y1 {

    /* renamed from: a */
    public static final AbstractC2563y1 f10831a = new C2564a();

    /* renamed from: c.j.a.a.y1$a */
    /* loaded from: classes.dex */
    class C2564a extends AbstractC2563y1 {
        C2564a() {
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: b */
        public int mo13136b(Object obj) {
            return -1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: g */
        public C2565b mo13135g(int i, C2565b c2565b, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: i */
        public int mo13134i() {
            return 0;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: m */
        public Object mo13133m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: o */
        public C2566c mo13132o(int i, C2566c c2566c, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: p */
        public int mo13131p() {
            return 0;
        }
    }

    /* renamed from: c.j.a.a.y1$b */
    /* loaded from: classes.dex */
    public static final class C2565b {

        /* renamed from: a */
        public Object f10832a;

        /* renamed from: b */
        public Object f10833b;

        /* renamed from: c */
        public int f10834c;

        /* renamed from: d */
        public long f10835d;

        /* renamed from: e */
        private long f10836e;

        /* renamed from: f */
        private C2294a f10837f = C2294a.f9673a;

        /* renamed from: a */
        public int m17827a(int i) {
            return this.f10837f.f9677e[i].f9680a;
        }

        /* renamed from: b */
        public long m17826b(int i, int i2) {
            C2294a.C2295a c2295a = this.f10837f.f9677e[i];
            if (c2295a.f9680a != -1) {
                return c2295a.f9683d[i2];
            }
            return -9223372036854775807L;
        }

        /* renamed from: c */
        public int m17825c() {
            return this.f10837f.f9675c;
        }

        /* renamed from: d */
        public int m17824d(long j) {
            return this.f10837f.m19262a(j, this.f10835d);
        }

        /* renamed from: e */
        public int m17823e(long j) {
            return this.f10837f.m19261b(j, this.f10835d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2565b.class.equals(obj.getClass())) {
                return false;
            }
            C2565b c2565b = (C2565b) obj;
            return C2500p0.m18408b(this.f10832a, c2565b.f10832a) && C2500p0.m18408b(this.f10833b, c2565b.f10833b) && this.f10834c == c2565b.f10834c && this.f10835d == c2565b.f10835d && this.f10836e == c2565b.f10836e && C2500p0.m18408b(this.f10837f, c2565b.f10837f);
        }

        /* renamed from: f */
        public long m17822f(int i) {
            return this.f10837f.f9676d[i];
        }

        /* renamed from: g */
        public long m17821g() {
            return this.f10837f.f9678f;
        }

        /* renamed from: h */
        public long m17820h() {
            return C1880i0.m20605d(this.f10835d);
        }

        public int hashCode() {
            Object obj = this.f10832a;
            int i = 0;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f10833b;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.f10835d;
            long j2 = this.f10836e;
            return ((((((((hashCode + i) * 31) + this.f10834c) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f10837f.hashCode();
        }

        /* renamed from: i */
        public long m17819i() {
            return this.f10835d;
        }

        /* renamed from: j */
        public int m17818j(int i) {
            return this.f10837f.f9677e[i].m19259a();
        }

        /* renamed from: k */
        public int m17817k(int i, int i2) {
            return this.f10837f.f9677e[i].m19258b(i2);
        }

        /* renamed from: l */
        public long m17816l() {
            return C1880i0.m20605d(this.f10836e);
        }

        /* renamed from: m */
        public long m17815m() {
            return this.f10836e;
        }

        /* renamed from: n */
        public boolean m17814n(int i) {
            return !this.f10837f.f9677e[i].m19257c();
        }

        /* renamed from: o */
        public C2565b m17813o(Object obj, Object obj2, int i, long j, long j2) {
            return m17812p(obj, obj2, i, j, j2, C2294a.f9673a);
        }

        /* renamed from: p */
        public C2565b m17812p(Object obj, Object obj2, int i, long j, long j2, C2294a c2294a) {
            this.f10832a = obj;
            this.f10833b = obj2;
            this.f10834c = i;
            this.f10835d = j;
            this.f10836e = j2;
            this.f10837f = c2294a;
            return this;
        }
    }

    /* renamed from: c.j.a.a.y1$c */
    /* loaded from: classes.dex */
    public static final class C2566c {

        /* renamed from: a */
        public static final Object f10838a = new Object();

        /* renamed from: b */
        private static final C1627a1 f10839b = new C1627a1.C1630c().m21353d("com.google.android.exoplayer2.Timeline").m21350g(Uri.EMPTY).m21356a();
        @Deprecated

        /* renamed from: d */
        public Object f10841d;

        /* renamed from: f */
        public Object f10843f;

        /* renamed from: g */
        public long f10844g;

        /* renamed from: h */
        public long f10845h;

        /* renamed from: i */
        public long f10846i;

        /* renamed from: j */
        public boolean f10847j;

        /* renamed from: k */
        public boolean f10848k;
        @Deprecated

        /* renamed from: l */
        public boolean f10849l;

        /* renamed from: m */
        public C1627a1.C1633f f10850m;

        /* renamed from: n */
        public boolean f10851n;

        /* renamed from: o */
        public int f10852o;

        /* renamed from: p */
        public int f10853p;

        /* renamed from: q */
        public long f10854q;

        /* renamed from: r */
        public long f10855r;

        /* renamed from: s */
        public long f10856s;

        /* renamed from: c */
        public Object f10840c = f10838a;

        /* renamed from: e */
        public C1627a1 f10842e = f10839b;

        /* renamed from: a */
        public long m17811a() {
            return C2500p0.m18416X(this.f10846i);
        }

        /* renamed from: b */
        public long m17810b() {
            return C1880i0.m20605d(this.f10854q);
        }

        /* renamed from: c */
        public long m17809c() {
            return this.f10854q;
        }

        /* renamed from: d */
        public long m17808d() {
            return C1880i0.m20605d(this.f10855r);
        }

        /* renamed from: e */
        public long m17807e() {
            return this.f10856s;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2566c.class.equals(obj.getClass())) {
                return false;
            }
            C2566c c2566c = (C2566c) obj;
            return C2500p0.m18408b(this.f10840c, c2566c.f10840c) && C2500p0.m18408b(this.f10842e, c2566c.f10842e) && C2500p0.m18408b(this.f10843f, c2566c.f10843f) && C2500p0.m18408b(this.f10850m, c2566c.f10850m) && this.f10844g == c2566c.f10844g && this.f10845h == c2566c.f10845h && this.f10846i == c2566c.f10846i && this.f10847j == c2566c.f10847j && this.f10848k == c2566c.f10848k && this.f10851n == c2566c.f10851n && this.f10854q == c2566c.f10854q && this.f10855r == c2566c.f10855r && this.f10852o == c2566c.f10852o && this.f10853p == c2566c.f10853p && this.f10856s == c2566c.f10856s;
        }

        /* renamed from: f */
        public boolean m17806f() {
            C2469f.m18566f(this.f10849l == (this.f10850m != null));
            return this.f10850m != null;
        }

        /* renamed from: g */
        public C2566c m17805g(Object obj, C1627a1 c1627a1, Object obj2, long j, long j2, long j3, boolean z, boolean z2, C1627a1.C1633f c1633f, long j4, long j5, int i, int i2, long j6) {
            C1627a1.C1634g c1634g;
            this.f10840c = obj;
            this.f10842e = c1627a1 != null ? c1627a1 : f10839b;
            this.f10841d = (c1627a1 == null || (c1634g = c1627a1.f7166b) == null) ? null : c1634g.f7226h;
            this.f10843f = obj2;
            this.f10844g = j;
            this.f10845h = j2;
            this.f10846i = j3;
            this.f10847j = z;
            this.f10848k = z2;
            this.f10849l = c1633f != null;
            this.f10850m = c1633f;
            this.f10854q = j4;
            this.f10855r = j5;
            this.f10852o = i;
            this.f10853p = i2;
            this.f10856s = j6;
            this.f10851n = false;
            return this;
        }

        public int hashCode() {
            int hashCode = (((217 + this.f10840c.hashCode()) * 31) + this.f10842e.hashCode()) * 31;
            Object obj = this.f10843f;
            int i = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C1627a1.C1633f c1633f = this.f10850m;
            if (c1633f != null) {
                i = c1633f.hashCode();
            }
            long j = this.f10844g;
            long j2 = this.f10845h;
            long j3 = this.f10846i;
            long j4 = this.f10854q;
            long j5 = this.f10855r;
            long j6 = this.f10856s;
            return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f10847j ? 1 : 0)) * 31) + (this.f10848k ? 1 : 0)) * 31) + (this.f10851n ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f10852o) * 31) + this.f10853p) * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* renamed from: a */
    public int mo17839a(boolean z) {
        return m17829q() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo13136b(Object obj);

    /* renamed from: c */
    public int mo17838c(boolean z) {
        if (m17829q()) {
            return -1;
        }
        return mo13131p() - 1;
    }

    /* renamed from: d */
    public final int m17837d(int i, C2565b c2565b, C2566c c2566c, int i2, boolean z) {
        int i3 = m17835f(i, c2565b).f10834c;
        if (m17830n(i3, c2566c).f10853p == i) {
            int mo17836e = mo17836e(i3, i2, z);
            if (mo17836e != -1) {
                return m17830n(mo17836e, c2566c).f10852o;
            }
            return -1;
        }
        return i + 1;
    }

    /* renamed from: e */
    public int mo17836e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo17838c(z)) {
                return i + 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo17838c(z) ? mo17839a(z) : i + 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2563y1)) {
            return false;
        }
        AbstractC2563y1 abstractC2563y1 = (AbstractC2563y1) obj;
        if (abstractC2563y1.mo13131p() != mo13131p() || abstractC2563y1.mo13134i() != mo13134i()) {
            return false;
        }
        C2566c c2566c = new C2566c();
        C2565b c2565b = new C2565b();
        C2566c c2566c2 = new C2566c();
        C2565b c2565b2 = new C2565b();
        for (int i = 0; i < mo13131p(); i++) {
            if (!m17830n(i, c2566c).equals(abstractC2563y1.m17830n(i, c2566c2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < mo13134i(); i2++) {
            if (!mo13135g(i2, c2565b, true).equals(abstractC2563y1.mo13135g(i2, c2565b2, true))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C2565b m17835f(int i, C2565b c2565b) {
        return mo13135g(i, c2565b, false);
    }

    /* renamed from: g */
    public abstract C2565b mo13135g(int i, C2565b c2565b, boolean z);

    /* renamed from: h */
    public C2565b mo17834h(Object obj, C2565b c2565b) {
        return mo13135g(mo13136b(obj), c2565b, true);
    }

    public int hashCode() {
        int i;
        C2566c c2566c = new C2566c();
        C2565b c2565b = new C2565b();
        int mo13131p = 217 + mo13131p();
        int i2 = 0;
        while (true) {
            i = mo13131p * 31;
            if (i2 >= mo13131p()) {
                break;
            }
            mo13131p = i + m17830n(i2, c2566c).hashCode();
            i2++;
        }
        int mo13134i = i + mo13134i();
        for (int i3 = 0; i3 < mo13134i(); i3++) {
            mo13134i = (mo13134i * 31) + mo13135g(i3, c2565b, true).hashCode();
        }
        return mo13134i;
    }

    /* renamed from: i */
    public abstract int mo13134i();

    /* renamed from: j */
    public final Pair<Object, Long> m17833j(C2566c c2566c, C2565b c2565b, int i, long j) {
        return (Pair) C2469f.m18567e(m17832k(c2566c, c2565b, i, j, 0L));
    }

    /* renamed from: k */
    public final Pair<Object, Long> m17832k(C2566c c2566c, C2565b c2565b, int i, long j, long j2) {
        C2469f.m18569c(i, 0, mo13131p());
        mo13132o(i, c2566c, j2);
        if (j == -9223372036854775807L) {
            j = c2566c.m17809c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = c2566c.f10852o;
        long m17807e = c2566c.m17807e() + j;
        while (true) {
            long m17819i = mo13135g(i2, c2565b, true).m17819i();
            if (m17819i == -9223372036854775807L || m17807e < m17819i || i2 >= c2566c.f10853p) {
                break;
            }
            m17807e -= m17819i;
            i2++;
        }
        return Pair.create(C2469f.m18567e(c2565b.f10833b), Long.valueOf(m17807e));
    }

    /* renamed from: l */
    public int mo17831l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo17839a(z)) {
                return i - 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo17839a(z) ? mo17838c(z) : i - 1;
        }
    }

    /* renamed from: m */
    public abstract Object mo13133m(int i);

    /* renamed from: n */
    public final C2566c m17830n(int i, C2566c c2566c) {
        return mo13132o(i, c2566c, 0L);
    }

    /* renamed from: o */
    public abstract C2566c mo13132o(int i, C2566c c2566c, long j);

    /* renamed from: p */
    public abstract int mo13131p();

    /* renamed from: q */
    public final boolean m17829q() {
        return mo13131p() == 0;
    }

    /* renamed from: r */
    public final boolean m17828r(int i, C2565b c2565b, C2566c c2566c, int i2, boolean z) {
        return m17837d(i, c2565b, c2566c, i2, z) == -1;
    }
}
