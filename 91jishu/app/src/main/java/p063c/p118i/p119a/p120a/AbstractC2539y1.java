package p063c.p118i.p119a.p120a;

import android.net.Uri;
import android.util.Pair;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2270a;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.y1 */
/* loaded from: classes.dex */
public abstract class AbstractC2539y1 {

    /* renamed from: a */
    public static final AbstractC2539y1 f10803a = new C2540a();

    /* renamed from: c.i.a.a.y1$a */
    /* loaded from: classes.dex */
    class C2540a extends AbstractC2539y1 {
        C2540a() {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: b */
        public int mo12226b(Object obj) {
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: g */
        public C2541b mo12225g(int i, C2541b c2541b, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: i */
        public int mo12224i() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: m */
        public Object mo12223m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: o */
        public C2542c mo12222o(int i, C2542c c2542c, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: p */
        public int mo12221p() {
            return 0;
        }
    }

    /* renamed from: c.i.a.a.y1$b */
    /* loaded from: classes.dex */
    public static final class C2541b {

        /* renamed from: a */
        public Object f10804a;

        /* renamed from: b */
        public Object f10805b;

        /* renamed from: c */
        public int f10806c;

        /* renamed from: d */
        public long f10807d;

        /* renamed from: e */
        private long f10808e;

        /* renamed from: f */
        private C2270a f10809f = C2270a.f9645a;

        /* renamed from: a */
        public int m16820a(int i) {
            return this.f10809f.f9649e[i].f9652a;
        }

        /* renamed from: b */
        public long m16819b(int i, int i2) {
            C2270a.C2271a c2271a = this.f10809f.f9649e[i];
            if (c2271a.f9652a != -1) {
                return c2271a.f9655d[i2];
            }
            return -9223372036854775807L;
        }

        /* renamed from: c */
        public int m16818c() {
            return this.f10809f.f9647c;
        }

        /* renamed from: d */
        public int m16817d(long j) {
            return this.f10809f.m18255a(j, this.f10807d);
        }

        /* renamed from: e */
        public int m16816e(long j) {
            return this.f10809f.m18254b(j, this.f10807d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2541b.class.equals(obj.getClass())) {
                return false;
            }
            C2541b c2541b = (C2541b) obj;
            return C2476p0.m17401b(this.f10804a, c2541b.f10804a) && C2476p0.m17401b(this.f10805b, c2541b.f10805b) && this.f10806c == c2541b.f10806c && this.f10807d == c2541b.f10807d && this.f10808e == c2541b.f10808e && C2476p0.m17401b(this.f10809f, c2541b.f10809f);
        }

        /* renamed from: f */
        public long m16815f(int i) {
            return this.f10809f.f9648d[i];
        }

        /* renamed from: g */
        public long m16814g() {
            return this.f10809f.f9650f;
        }

        /* renamed from: h */
        public long m16813h() {
            return C1856i0.m19598d(this.f10807d);
        }

        public int hashCode() {
            Object obj = this.f10804a;
            int i = 0;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f10805b;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.f10807d;
            long j2 = this.f10808e;
            return ((((((((hashCode + i) * 31) + this.f10806c) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f10809f.hashCode();
        }

        /* renamed from: i */
        public long m16812i() {
            return this.f10807d;
        }

        /* renamed from: j */
        public int m16811j(int i) {
            return this.f10809f.f9649e[i].m18252a();
        }

        /* renamed from: k */
        public int m16810k(int i, int i2) {
            return this.f10809f.f9649e[i].m18251b(i2);
        }

        /* renamed from: l */
        public long m16809l() {
            return C1856i0.m19598d(this.f10808e);
        }

        /* renamed from: m */
        public long m16808m() {
            return this.f10808e;
        }

        /* renamed from: n */
        public boolean m16807n(int i) {
            return !this.f10809f.f9649e[i].m18250c();
        }

        /* renamed from: o */
        public C2541b m16806o(Object obj, Object obj2, int i, long j, long j2) {
            return m16805p(obj, obj2, i, j, j2, C2270a.f9645a);
        }

        /* renamed from: p */
        public C2541b m16805p(Object obj, Object obj2, int i, long j, long j2, C2270a c2270a) {
            this.f10804a = obj;
            this.f10805b = obj2;
            this.f10806c = i;
            this.f10807d = j;
            this.f10808e = j2;
            this.f10809f = c2270a;
            return this;
        }
    }

    /* renamed from: c.i.a.a.y1$c */
    /* loaded from: classes.dex */
    public static final class C2542c {

        /* renamed from: a */
        public static final Object f10810a = new Object();

        /* renamed from: b */
        private static final C1603a1 f10811b = new C1603a1.C1606c().m20346d("com.google.android.exoplayer2.Timeline").m20343g(Uri.EMPTY).m20349a();
        @Deprecated

        /* renamed from: d */
        public Object f10813d;

        /* renamed from: f */
        public Object f10815f;

        /* renamed from: g */
        public long f10816g;

        /* renamed from: h */
        public long f10817h;

        /* renamed from: i */
        public long f10818i;

        /* renamed from: j */
        public boolean f10819j;

        /* renamed from: k */
        public boolean f10820k;
        @Deprecated

        /* renamed from: l */
        public boolean f10821l;

        /* renamed from: m */
        public C1603a1.C1609f f10822m;

        /* renamed from: n */
        public boolean f10823n;

        /* renamed from: o */
        public int f10824o;

        /* renamed from: p */
        public int f10825p;

        /* renamed from: q */
        public long f10826q;

        /* renamed from: r */
        public long f10827r;

        /* renamed from: s */
        public long f10828s;

        /* renamed from: c */
        public Object f10812c = f10810a;

        /* renamed from: e */
        public C1603a1 f10814e = f10811b;

        /* renamed from: a */
        public long m16804a() {
            return C2476p0.m17409X(this.f10818i);
        }

        /* renamed from: b */
        public long m16803b() {
            return C1856i0.m19598d(this.f10826q);
        }

        /* renamed from: c */
        public long m16802c() {
            return this.f10826q;
        }

        /* renamed from: d */
        public long m16801d() {
            return C1856i0.m19598d(this.f10827r);
        }

        /* renamed from: e */
        public long m16800e() {
            return this.f10828s;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2542c.class.equals(obj.getClass())) {
                return false;
            }
            C2542c c2542c = (C2542c) obj;
            return C2476p0.m17401b(this.f10812c, c2542c.f10812c) && C2476p0.m17401b(this.f10814e, c2542c.f10814e) && C2476p0.m17401b(this.f10815f, c2542c.f10815f) && C2476p0.m17401b(this.f10822m, c2542c.f10822m) && this.f10816g == c2542c.f10816g && this.f10817h == c2542c.f10817h && this.f10818i == c2542c.f10818i && this.f10819j == c2542c.f10819j && this.f10820k == c2542c.f10820k && this.f10823n == c2542c.f10823n && this.f10826q == c2542c.f10826q && this.f10827r == c2542c.f10827r && this.f10824o == c2542c.f10824o && this.f10825p == c2542c.f10825p && this.f10828s == c2542c.f10828s;
        }

        /* renamed from: f */
        public boolean m16799f() {
            C2445f.m17559f(this.f10821l == (this.f10822m != null));
            return this.f10822m != null;
        }

        /* renamed from: g */
        public C2542c m16798g(Object obj, C1603a1 c1603a1, Object obj2, long j, long j2, long j3, boolean z, boolean z2, C1603a1.C1609f c1609f, long j4, long j5, int i, int i2, long j6) {
            C1603a1.C1610g c1610g;
            this.f10812c = obj;
            this.f10814e = c1603a1 != null ? c1603a1 : f10811b;
            this.f10813d = (c1603a1 == null || (c1610g = c1603a1.f7138b) == null) ? null : c1610g.f7198h;
            this.f10815f = obj2;
            this.f10816g = j;
            this.f10817h = j2;
            this.f10818i = j3;
            this.f10819j = z;
            this.f10820k = z2;
            this.f10821l = c1609f != null;
            this.f10822m = c1609f;
            this.f10826q = j4;
            this.f10827r = j5;
            this.f10824o = i;
            this.f10825p = i2;
            this.f10828s = j6;
            this.f10823n = false;
            return this;
        }

        public int hashCode() {
            int hashCode = (((217 + this.f10812c.hashCode()) * 31) + this.f10814e.hashCode()) * 31;
            Object obj = this.f10815f;
            int i = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C1603a1.C1609f c1609f = this.f10822m;
            if (c1609f != null) {
                i = c1609f.hashCode();
            }
            long j = this.f10816g;
            long j2 = this.f10817h;
            long j3 = this.f10818i;
            long j4 = this.f10826q;
            long j5 = this.f10827r;
            long j6 = this.f10828s;
            return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f10819j ? 1 : 0)) * 31) + (this.f10820k ? 1 : 0)) * 31) + (this.f10823n ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f10824o) * 31) + this.f10825p) * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* renamed from: a */
    public int mo16832a(boolean z) {
        return m16822q() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo12226b(Object obj);

    /* renamed from: c */
    public int mo16831c(boolean z) {
        if (m16822q()) {
            return -1;
        }
        return mo12221p() - 1;
    }

    /* renamed from: d */
    public final int m16830d(int i, C2541b c2541b, C2542c c2542c, int i2, boolean z) {
        int i3 = m16828f(i, c2541b).f10806c;
        if (m16823n(i3, c2542c).f10825p == i) {
            int mo16829e = mo16829e(i3, i2, z);
            if (mo16829e != -1) {
                return m16823n(mo16829e, c2542c).f10824o;
            }
            return -1;
        }
        return i + 1;
    }

    /* renamed from: e */
    public int mo16829e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo16831c(z)) {
                return i + 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo16831c(z) ? mo16832a(z) : i + 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2539y1)) {
            return false;
        }
        AbstractC2539y1 abstractC2539y1 = (AbstractC2539y1) obj;
        if (abstractC2539y1.mo12221p() != mo12221p() || abstractC2539y1.mo12224i() != mo12224i()) {
            return false;
        }
        C2542c c2542c = new C2542c();
        C2541b c2541b = new C2541b();
        C2542c c2542c2 = new C2542c();
        C2541b c2541b2 = new C2541b();
        for (int i = 0; i < mo12221p(); i++) {
            if (!m16823n(i, c2542c).equals(abstractC2539y1.m16823n(i, c2542c2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < mo12224i(); i2++) {
            if (!mo12225g(i2, c2541b, true).equals(abstractC2539y1.mo12225g(i2, c2541b2, true))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C2541b m16828f(int i, C2541b c2541b) {
        return mo12225g(i, c2541b, false);
    }

    /* renamed from: g */
    public abstract C2541b mo12225g(int i, C2541b c2541b, boolean z);

    /* renamed from: h */
    public C2541b mo16827h(Object obj, C2541b c2541b) {
        return mo12225g(mo12226b(obj), c2541b, true);
    }

    public int hashCode() {
        int i;
        C2542c c2542c = new C2542c();
        C2541b c2541b = new C2541b();
        int mo12221p = 217 + mo12221p();
        int i2 = 0;
        while (true) {
            i = mo12221p * 31;
            if (i2 >= mo12221p()) {
                break;
            }
            mo12221p = i + m16823n(i2, c2542c).hashCode();
            i2++;
        }
        int mo12224i = i + mo12224i();
        for (int i3 = 0; i3 < mo12224i(); i3++) {
            mo12224i = (mo12224i * 31) + mo12225g(i3, c2541b, true).hashCode();
        }
        return mo12224i;
    }

    /* renamed from: i */
    public abstract int mo12224i();

    /* renamed from: j */
    public final Pair<Object, Long> m16826j(C2542c c2542c, C2541b c2541b, int i, long j) {
        return (Pair) C2445f.m17560e(m16825k(c2542c, c2541b, i, j, 0L));
    }

    /* renamed from: k */
    public final Pair<Object, Long> m16825k(C2542c c2542c, C2541b c2541b, int i, long j, long j2) {
        C2445f.m17562c(i, 0, mo12221p());
        mo12222o(i, c2542c, j2);
        if (j == -9223372036854775807L) {
            j = c2542c.m16802c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = c2542c.f10824o;
        long m16800e = c2542c.m16800e() + j;
        while (true) {
            long m16812i = mo12225g(i2, c2541b, true).m16812i();
            if (m16812i == -9223372036854775807L || m16800e < m16812i || i2 >= c2542c.f10825p) {
                break;
            }
            m16800e -= m16812i;
            i2++;
        }
        return Pair.create(C2445f.m17560e(c2541b.f10805b), Long.valueOf(m16800e));
    }

    /* renamed from: l */
    public int mo16824l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo16832a(z)) {
                return i - 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo16832a(z) ? mo16831c(z) : i - 1;
        }
    }

    /* renamed from: m */
    public abstract Object mo12223m(int i);

    /* renamed from: n */
    public final C2542c m16823n(int i, C2542c c2542c) {
        return mo12222o(i, c2542c, 0L);
    }

    /* renamed from: o */
    public abstract C2542c mo12222o(int i, C2542c c2542c, long j);

    /* renamed from: p */
    public abstract int mo12221p();

    /* renamed from: q */
    public final boolean m16822q() {
        return mo12221p() == 0;
    }

    /* renamed from: r */
    public final boolean m16821r(int i, C2541b c2541b, C2542c c2542c, int i2, boolean z) {
        return m16830d(i, c2541b, c2542c, i2, z) == -1;
    }
}
