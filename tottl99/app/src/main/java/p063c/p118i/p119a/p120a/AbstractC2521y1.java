package p063c.p118i.p119a.p120a;

import android.net.Uri;
import android.util.Pair;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2252a;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.y1 */
/* loaded from: classes.dex */
public abstract class AbstractC2521y1 {

    /* renamed from: a */
    public static final AbstractC2521y1 f10797a = new C2522a();

    /* renamed from: c.i.a.a.y1$a */
    /* loaded from: classes.dex */
    class C2522a extends AbstractC2521y1 {
        C2522a() {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: b */
        public int mo7335b(Object obj) {
            return -1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: g */
        public C2523b mo7338g(int i, C2523b c2523b, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: i */
        public int mo8451i() {
            return 0;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: m */
        public Object mo7341m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: o */
        public C2524c mo7342o(int i, C2524c c2524c, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: p */
        public int mo8452p() {
            return 0;
        }
    }

    /* renamed from: c.i.a.a.y1$b */
    /* loaded from: classes.dex */
    public static final class C2523b {

        /* renamed from: a */
        public Object f10798a;

        /* renamed from: b */
        public Object f10799b;

        /* renamed from: c */
        public int f10800c;

        /* renamed from: d */
        public long f10801d;

        /* renamed from: e */
        private long f10802e;

        /* renamed from: f */
        private C2252a f10803f = C2252a.f9639a;

        /* renamed from: a */
        public int mo9124a(int i) {
            return this.f10803f.f9643e[i].f9646a;
        }

        /* renamed from: b */
        public long mo9125b(int i, int i2) {
            C2252a.C2253a c2253a = this.f10803f.f9643e[i];
            if (c2253a.f9646a != -1) {
                return c2253a.f9649d[i2];
            }
            return -9223372036854775807L;
        }

        /* renamed from: c */
        public int mo9126c() {
            return this.f10803f.f9641c;
        }

        /* renamed from: d */
        public int mo9127d(long j) {
            return this.f10803f.mo8474a(j, this.f10801d);
        }

        /* renamed from: e */
        public int mo9128e(long j) {
            return this.f10803f.mo8475b(j, this.f10801d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2523b.class.equals(obj.getClass())) {
                return false;
            }
            C2523b c2523b = (C2523b) obj;
            return C2458p0.m11948b(this.f10798a, c2523b.f10798a) && C2458p0.m11948b(this.f10799b, c2523b.f10799b) && this.f10800c == c2523b.f10800c && this.f10801d == c2523b.f10801d && this.f10802e == c2523b.f10802e && C2458p0.m11948b(this.f10803f, c2523b.f10803f);
        }

        /* renamed from: f */
        public long mo9130f(int i) {
            return this.f10803f.f9642d[i];
        }

        /* renamed from: g */
        public long mo9131g() {
            return this.f10803f.f9644f;
        }

        /* renamed from: h */
        public long mo9132h() {
            return C1838i0.m8818d(this.f10801d);
        }

        public int hashCode() {
            Object obj = this.f10798a;
            int i = 0;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f10799b;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.f10801d;
            long j2 = this.f10802e;
            return ((((((((hashCode + i) * 31) + this.f10800c) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f10803f.hashCode();
        }

        /* renamed from: i */
        public long mo9134i() {
            return this.f10801d;
        }

        /* renamed from: j */
        public int mo9135j(int i) {
            return this.f10803f.f9643e[i].mo8479a();
        }

        /* renamed from: k */
        public int mo9136k(int i, int i2) {
            return this.f10803f.f9643e[i].mo8480b(i2);
        }

        /* renamed from: l */
        public long mo9137l() {
            return C1838i0.m8818d(this.f10802e);
        }

        /* renamed from: m */
        public long mo9138m() {
            return this.f10802e;
        }

        /* renamed from: n */
        public boolean mo9139n(int i) {
            return !this.f10803f.f9643e[i].mo8481c();
        }

        /* renamed from: o */
        public C2523b mo9140o(Object obj, Object obj2, int i, long j, long j2) {
            return mo9141p(obj, obj2, i, j, j2, C2252a.f9639a);
        }

        /* renamed from: p */
        public C2523b mo9141p(Object obj, Object obj2, int i, long j, long j2, C2252a c2252a) {
            this.f10798a = obj;
            this.f10799b = obj2;
            this.f10800c = i;
            this.f10801d = j;
            this.f10802e = j2;
            this.f10803f = c2252a;
            return this;
        }
    }

    /* renamed from: c.i.a.a.y1$c */
    /* loaded from: classes.dex */
    public static final class C2524c {

        /* renamed from: a */
        public static final Object f10804a = new Object();

        /* renamed from: b */
        private static final C1585a1 f10805b = new C1585a1.C1588c().mo6970d("com.google.android.exoplayer2.Timeline").mo6973g(Uri.EMPTY).mo6967a();
        @Deprecated

        /* renamed from: d */
        public Object f10807d;

        /* renamed from: f */
        public Object f10809f;

        /* renamed from: g */
        public long f10810g;

        /* renamed from: h */
        public long f10811h;

        /* renamed from: i */
        public long f10812i;

        /* renamed from: j */
        public boolean f10813j;

        /* renamed from: k */
        public boolean f10814k;
        @Deprecated

        /* renamed from: l */
        public boolean f10815l;

        /* renamed from: m */
        public C1585a1.C1591f f10816m;

        /* renamed from: n */
        public boolean f10817n;

        /* renamed from: o */
        public int f10818o;

        /* renamed from: p */
        public int f10819p;

        /* renamed from: q */
        public long f10820q;

        /* renamed from: r */
        public long f10821r;

        /* renamed from: s */
        public long f10822s;

        /* renamed from: c */
        public Object f10806c = f10804a;

        /* renamed from: e */
        public C1585a1 f10808e = f10805b;

        /* renamed from: a */
        public long mo9142a() {
            return C2458p0.m11940X(this.f10812i);
        }

        /* renamed from: b */
        public long mo9143b() {
            return C1838i0.m8818d(this.f10820q);
        }

        /* renamed from: c */
        public long mo9144c() {
            return this.f10820q;
        }

        /* renamed from: d */
        public long mo9145d() {
            return C1838i0.m8818d(this.f10821r);
        }

        /* renamed from: e */
        public long mo9146e() {
            return this.f10822s;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C2524c.class.equals(obj.getClass())) {
                return false;
            }
            C2524c c2524c = (C2524c) obj;
            return C2458p0.m11948b(this.f10806c, c2524c.f10806c) && C2458p0.m11948b(this.f10808e, c2524c.f10808e) && C2458p0.m11948b(this.f10809f, c2524c.f10809f) && C2458p0.m11948b(this.f10816m, c2524c.f10816m) && this.f10810g == c2524c.f10810g && this.f10811h == c2524c.f10811h && this.f10812i == c2524c.f10812i && this.f10813j == c2524c.f10813j && this.f10814k == c2524c.f10814k && this.f10817n == c2524c.f10817n && this.f10820q == c2524c.f10820q && this.f10821r == c2524c.f10821r && this.f10818o == c2524c.f10818o && this.f10819p == c2524c.f10819p && this.f10822s == c2524c.f10822s;
        }

        /* renamed from: f */
        public boolean mo9148f() {
            C2427f.m11767f(this.f10815l == (this.f10816m != null));
            return this.f10816m != null;
        }

        /* renamed from: g */
        public C2524c mo9149g(Object obj, C1585a1 c1585a1, Object obj2, long j, long j2, long j3, boolean z, boolean z2, C1585a1.C1591f c1591f, long j4, long j5, int i, int i2, long j6) {
            C1585a1.C1592g c1592g;
            this.f10806c = obj;
            this.f10808e = c1585a1 != null ? c1585a1 : f10805b;
            this.f10807d = (c1585a1 == null || (c1592g = c1585a1.f7132b) == null) ? null : c1592g.f7192h;
            this.f10809f = obj2;
            this.f10810g = j;
            this.f10811h = j2;
            this.f10812i = j3;
            this.f10813j = z;
            this.f10814k = z2;
            this.f10815l = c1591f != null;
            this.f10816m = c1591f;
            this.f10820q = j4;
            this.f10821r = j5;
            this.f10818o = i;
            this.f10819p = i2;
            this.f10822s = j6;
            this.f10817n = false;
            return this;
        }

        public int hashCode() {
            int hashCode = (((217 + this.f10806c.hashCode()) * 31) + this.f10808e.hashCode()) * 31;
            Object obj = this.f10809f;
            int i = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C1585a1.C1591f c1591f = this.f10816m;
            if (c1591f != null) {
                i = c1591f.hashCode();
            }
            long j = this.f10810g;
            long j2 = this.f10811h;
            long j3 = this.f10812i;
            long j4 = this.f10820q;
            long j5 = this.f10821r;
            long j6 = this.f10822s;
            return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f10813j ? 1 : 0)) * 31) + (this.f10814k ? 1 : 0)) * 31) + (this.f10817n ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f10818o) * 31) + this.f10819p) * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* renamed from: a */
    public int mo7334a(boolean z) {
        return mo9122q() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo7335b(Object obj);

    /* renamed from: c */
    public int mo7336c(boolean z) {
        if (mo9122q()) {
            return -1;
        }
        return mo8452p() - 1;
    }

    /* renamed from: d */
    public final int mo9115d(int i, C2523b c2523b, C2524c c2524c, int i2, boolean z) {
        int i3 = mo9117f(i, c2523b).f10800c;
        if (mo9121n(i3, c2524c).f10819p == i) {
            int mo7337e = mo7337e(i3, i2, z);
            if (mo7337e != -1) {
                return mo9121n(mo7337e, c2524c).f10818o;
            }
            return -1;
        }
        return i + 1;
    }

    /* renamed from: e */
    public int mo7337e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo7336c(z)) {
                return i + 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo7336c(z) ? mo7334a(z) : i + 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2521y1)) {
            return false;
        }
        AbstractC2521y1 abstractC2521y1 = (AbstractC2521y1) obj;
        if (abstractC2521y1.mo8452p() != mo8452p() || abstractC2521y1.mo8451i() != mo8451i()) {
            return false;
        }
        C2524c c2524c = new C2524c();
        C2523b c2523b = new C2523b();
        C2524c c2524c2 = new C2524c();
        C2523b c2523b2 = new C2523b();
        for (int i = 0; i < mo8452p(); i++) {
            if (!mo9121n(i, c2524c).equals(abstractC2521y1.mo9121n(i, c2524c2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < mo8451i(); i2++) {
            if (!mo7338g(i2, c2523b, true).equals(abstractC2521y1.mo7338g(i2, c2523b2, true))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C2523b mo9117f(int i, C2523b c2523b) {
        return mo7338g(i, c2523b, false);
    }

    /* renamed from: g */
    public abstract C2523b mo7338g(int i, C2523b c2523b, boolean z);

    /* renamed from: h */
    public C2523b mo7339h(Object obj, C2523b c2523b) {
        return mo7338g(mo7335b(obj), c2523b, true);
    }

    public int hashCode() {
        int i;
        C2524c c2524c = new C2524c();
        C2523b c2523b = new C2523b();
        int mo8452p = 217 + mo8452p();
        int i2 = 0;
        while (true) {
            i = mo8452p * 31;
            if (i2 >= mo8452p()) {
                break;
            }
            mo8452p = i + mo9121n(i2, c2524c).hashCode();
            i2++;
        }
        int mo8451i = i + mo8451i();
        for (int i3 = 0; i3 < mo8451i(); i3++) {
            mo8451i = (mo8451i * 31) + mo7338g(i3, c2523b, true).hashCode();
        }
        return mo8451i;
    }

    /* renamed from: i */
    public abstract int mo8451i();

    /* renamed from: j */
    public final Pair<Object, Long> mo9119j(C2524c c2524c, C2523b c2523b, int i, long j) {
        return (Pair) C2427f.m11766e(mo9120k(c2524c, c2523b, i, j, 0L));
    }

    /* renamed from: k */
    public final Pair<Object, Long> mo9120k(C2524c c2524c, C2523b c2523b, int i, long j, long j2) {
        C2427f.m11764c(i, 0, mo8452p());
        mo7342o(i, c2524c, j2);
        if (j == -9223372036854775807L) {
            j = c2524c.mo9144c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = c2524c.f10818o;
        long mo9146e = c2524c.mo9146e() + j;
        while (true) {
            long mo9134i = mo7338g(i2, c2523b, true).mo9134i();
            if (mo9134i == -9223372036854775807L || mo9146e < mo9134i || i2 >= c2524c.f10819p) {
                break;
            }
            mo9146e -= mo9134i;
            i2++;
        }
        return Pair.create(C2427f.m11766e(c2523b.f10799b), Long.valueOf(mo9146e));
    }

    /* renamed from: l */
    public int mo7340l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i != mo7334a(z)) {
                return i - 1;
            }
            return -1;
        } else if (i2 == 1) {
            return i;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException();
            }
            return i == mo7334a(z) ? mo7336c(z) : i - 1;
        }
    }

    /* renamed from: m */
    public abstract Object mo7341m(int i);

    /* renamed from: n */
    public final C2524c mo9121n(int i, C2524c c2524c) {
        return mo7342o(i, c2524c, 0L);
    }

    /* renamed from: o */
    public abstract C2524c mo7342o(int i, C2524c c2524c, long j);

    /* renamed from: p */
    public abstract int mo8452p();

    /* renamed from: q */
    public final boolean mo9122q() {
        return mo8452p() == 0;
    }

    /* renamed from: r */
    public final boolean mo9123r(int i, C2523b c2523b, C2524c c2524c, int i2, boolean z) {
        return mo9115d(i, c2523b, c2524c, i2, z) == -1;
    }
}
