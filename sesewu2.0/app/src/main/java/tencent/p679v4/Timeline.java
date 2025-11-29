package tencent.p679v4;

import android.net.Uri;
import android.util.Pair;
import java.util.Objects;
import tencent.p026a6.AdPlaybackState;
import tencent.p679v4.MediaItem;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.z1 */
/* loaded from: classes.dex */
public abstract class Timeline {

    /* renamed from: a */
    public static final Timeline f22261a = new C5789a();

    /* compiled from: Timeline.java */
    /* renamed from: tencent.v4.z1$a */
    /* loaded from: classes.dex */
    public class C5789a extends Timeline {
        @Override // tencent.p679v4.Timeline
        /* renamed from: b */
        public int mo196b(Object obj) {
            return -1;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: g */
        public C5790b mo195g(int i, C5790b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: i */
        public int mo194i() {
            return 0;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: m */
        public Object mo193m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: o */
        public C5791c mo192o(int i, C5791c cVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: p */
        public int mo191p() {
            return 0;
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: tencent.v4.z1$b */
    /* loaded from: classes.dex */
    public static final class C5790b {

        /* renamed from: a */
        public Object f22262a;

        /* renamed from: b */
        public Object f22263b;

        /* renamed from: c */
        public int f22264c;

        /* renamed from: d */
        public long f22265d;

        /* renamed from: e */
        public long f22266e;

        /* renamed from: f */
        public boolean f22267f;

        /* renamed from: g */
        public AdPlaybackState f22268g = AdPlaybackState.f5340g;

        /* renamed from: a */
        public long m2565a(int i, int i2) {
            AdPlaybackState.C0847a aVar = this.f22268g.f5345d[i];
            if (aVar.f5348a != -1) {
                return aVar.f5351d[i2];
            }
            return -9223372036854775807L;
        }

        /* renamed from: b */
        public int m2564b(long j) {
            AdPlaybackState bVar = this.f22268g;
            long j2 = this.f22265d;
            Objects.requireNonNull(bVar);
            if (j == Long.MIN_VALUE) {
                return -1;
            }
            if (j2 != -9223372036854775807L && j >= j2) {
                return -1;
            }
            int i = 0;
            while (true) {
                long[] jArr = bVar.f5344c;
                if (i >= jArr.length || ((jArr[i] == Long.MIN_VALUE || jArr[i] > j) && bVar.f5345d[i].m9911b())) {
                    break;
                }
                i++;
            }
            if (i < bVar.f5344c.length) {
                return i;
            }
            return -1;
        }

        /* renamed from: c */
        public long m2563c(int i) {
            return this.f22268g.f5344c[i];
        }

        /* renamed from: d */
        public int m2562d(int i) {
            return this.f22268g.f5345d[i].m9912a(-1);
        }

        /* renamed from: e */
        public C5790b m2561e(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState bVar, boolean z) {
            this.f22262a = obj;
            this.f22263b = obj2;
            this.f22264c = i;
            this.f22265d = j;
            this.f22266e = j2;
            this.f22268g = bVar;
            this.f22267f = z;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C5790b.class.equals(obj.getClass())) {
                return false;
            }
            C5790b bVar = (C5790b) obj;
            return C6958m0.m628a(this.f22262a, bVar.f22262a) && C6958m0.m628a(this.f22263b, bVar.f22263b) && this.f22264c == bVar.f22264c && this.f22265d == bVar.f22265d && this.f22266e == bVar.f22266e && this.f22267f == bVar.f22267f && C6958m0.m628a(this.f22268g, bVar.f22268g);
        }

        public int hashCode() {
            Object obj = this.f22262a;
            int i = 0;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f22263b;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.f22265d;
            long j2 = this.f22266e;
            return this.f22268g.hashCode() + ((((((((((hashCode + i) * 31) + this.f22264c) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f22267f ? 1 : 0)) * 31);
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: tencent.v4.z1$c */
    /* loaded from: classes.dex */
    public static final class C5791c {

        /* renamed from: t */
        public static final MediaItem f22271t;
        @Deprecated

        /* renamed from: b */
        public Object f22274b;

        /* renamed from: d */
        public Object f22276d;

        /* renamed from: e */
        public long f22277e;

        /* renamed from: f */
        public long f22278f;

        /* renamed from: g */
        public long f22279g;

        /* renamed from: h */
        public boolean f22280h;

        /* renamed from: i */
        public boolean f22281i;
        @Deprecated

        /* renamed from: j */
        public boolean f22282j;

        /* renamed from: k */
        public MediaItem.C5724f f22283k;

        /* renamed from: l */
        public boolean f22284l;

        /* renamed from: m */
        public long f22285m;

        /* renamed from: n */
        public long f22286n;

        /* renamed from: o */
        public int f22287o;

        /* renamed from: p */
        public int f22288p;

        /* renamed from: q */
        public long f22289q;

        /* renamed from: r */
        public static final Object f22269r = new Object();

        /* renamed from: s */
        public static final Object f22270s = new Object();

        /* renamed from: u */
        public static final Bundleable<C5791c> f22272u = C5718d0.f21717a;

        /* renamed from: a */
        public Object f22273a = f22269r;

        /* renamed from: c */
        public MediaItem f22275c = f22271t;

        static {
            MediaItem.C5721c cVar = new MediaItem.C5721c();
            cVar.f21726a = "com.google.android.exoplayer2.Timeline";
            cVar.f21727b = Uri.EMPTY;
            f22271t = cVar.m2844a();
        }

        /* renamed from: a */
        public long m2560a() {
            return C.m2787c(this.f22285m);
        }

        /* renamed from: b */
        public long m2559b() {
            return C.m2787c(this.f22286n);
        }

        /* renamed from: c */
        public boolean m2558c() {
            C5817h0.m2426r(this.f22282j == (this.f22283k != null));
            return this.f22283k != null;
        }

        /* renamed from: d */
        public C5791c m2557d(Object obj, MediaItem d1Var, Object obj2, long j, long j2, long j3, boolean z, boolean z2, MediaItem.C5724f fVar, long j4, long j5, int i, int i2, long j6) {
            MediaItem.C5725g gVar;
            this.f22273a = obj;
            this.f22275c = d1Var != null ? d1Var : f22271t;
            this.f22274b = (d1Var == null || (gVar = d1Var.f21719b) == null) ? null : gVar.f21778h;
            this.f22276d = obj2;
            this.f22277e = j;
            this.f22278f = j2;
            this.f22279g = j3;
            this.f22280h = z;
            this.f22281i = z2;
            this.f22282j = fVar != null;
            this.f22283k = fVar;
            this.f22285m = j4;
            this.f22286n = j5;
            this.f22287o = i;
            this.f22288p = i2;
            this.f22289q = j6;
            this.f22284l = false;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C5791c.class.equals(obj.getClass())) {
                return false;
            }
            C5791c cVar = (C5791c) obj;
            return C6958m0.m628a(this.f22273a, cVar.f22273a) && C6958m0.m628a(this.f22275c, cVar.f22275c) && C6958m0.m628a(this.f22276d, cVar.f22276d) && C6958m0.m628a(this.f22283k, cVar.f22283k) && this.f22277e == cVar.f22277e && this.f22278f == cVar.f22278f && this.f22279g == cVar.f22279g && this.f22280h == cVar.f22280h && this.f22281i == cVar.f22281i && this.f22284l == cVar.f22284l && this.f22285m == cVar.f22285m && this.f22286n == cVar.f22286n && this.f22287o == cVar.f22287o && this.f22288p == cVar.f22288p && this.f22289q == cVar.f22289q;
        }

        public int hashCode() {
            int hashCode = (this.f22275c.hashCode() + ((this.f22273a.hashCode() + 217) * 31)) * 31;
            Object obj = this.f22276d;
            int i = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.C5724f fVar = this.f22283k;
            if (fVar != null) {
                i = fVar.hashCode();
            }
            long j = this.f22277e;
            long j2 = this.f22278f;
            long j3 = this.f22279g;
            long j4 = this.f22285m;
            long j5 = this.f22286n;
            long j6 = this.f22289q;
            return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f22280h ? 1 : 0)) * 31) + (this.f22281i ? 1 : 0)) * 31) + (this.f22284l ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f22287o) * 31) + this.f22288p) * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    /* renamed from: a */
    public int mo230a(boolean z) {
        return m2566q() ? -1 : 0;
    }

    /* renamed from: b */
    public abstract int mo196b(Object obj);

    /* renamed from: c */
    public int mo229c(boolean z) {
        if (m2566q()) {
            return -1;
        }
        return mo191p() - 1;
    }

    /* renamed from: d */
    public final int m2572d(int i, C5790b bVar, C5791c cVar, int i2, boolean z) {
        int i3 = mo195g(i, bVar, false).f22264c;
        if (m2567n(i3, cVar).f22288p != i) {
            return i + 1;
        }
        int e = mo228e(i3, i2, z);
        if (e == -1) {
            return -1;
        }
        return m2567n(e, cVar).f22287o;
    }

    /* renamed from: e */
    public int mo228e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo229c(z)) {
                return mo230a(z);
            } else {
                return i + 1;
            }
        } else if (i == mo229c(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline z1Var = (Timeline) obj;
        if (!(z1Var.mo191p() == mo191p() && z1Var.mo194i() == mo194i())) {
            return false;
        }
        C5791c cVar = new C5791c();
        C5790b bVar = new C5790b();
        C5791c cVar2 = new C5791c();
        C5790b bVar2 = new C5790b();
        for (int i = 0; i < mo191p(); i++) {
            if (!m2567n(i, cVar).equals(z1Var.m2567n(i, cVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < mo194i(); i2++) {
            if (!mo195g(i2, bVar, true).equals(z1Var.mo195g(i2, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C5790b m2571f(int i, C5790b bVar) {
        return mo195g(i, bVar, false);
    }

    /* renamed from: g */
    public abstract C5790b mo195g(int i, C5790b bVar, boolean z);

    /* renamed from: h */
    public C5790b mo2570h(Object obj, C5790b bVar) {
        return mo195g(mo196b(obj), bVar, true);
    }

    public int hashCode() {
        C5791c cVar = new C5791c();
        C5790b bVar = new C5790b();
        int p = mo191p() + 217;
        for (int i = 0; i < mo191p(); i++) {
            p = (p * 31) + m2567n(i, cVar).hashCode();
        }
        int i2 = mo194i() + (p * 31);
        for (int i3 = 0; i3 < mo194i(); i3++) {
            i2 = (i2 * 31) + mo195g(i3, bVar, true).hashCode();
        }
        return i2;
    }

    /* renamed from: i */
    public abstract int mo194i();

    /* renamed from: j */
    public final Pair<Object, Long> m2569j(C5791c cVar, C5790b bVar, int i, long j) {
        Pair<Object, Long> k = m2568k(cVar, bVar, i, j, 0L);
        Objects.requireNonNull(k);
        return k;
    }

    /* renamed from: k */
    public final Pair<Object, Long> m2568k(C5791c cVar, C5790b bVar, int i, long j, long j2) {
        C5817h0.m2445k(i, 0, mo191p());
        mo192o(i, cVar, j2);
        if (j == -9223372036854775807L) {
            j = cVar.f22285m;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.f22287o;
        m2571f(i2, bVar);
        while (i2 < cVar.f22288p && bVar.f22266e != j) {
            int i3 = i2 + 1;
            if (m2571f(i3, bVar).f22266e > j) {
                break;
            }
            i2 = i3;
        }
        mo195g(i2, bVar, true);
        Object obj = bVar.f22263b;
        Objects.requireNonNull(obj);
        return Pair.create(obj, Long.valueOf(j - bVar.f22266e));
    }

    /* renamed from: l */
    public int mo227l(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo230a(z)) {
                return mo229c(z);
            } else {
                return i - 1;
            }
        } else if (i == mo230a(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    /* renamed from: m */
    public abstract Object mo193m(int i);

    /* renamed from: n */
    public final C5791c m2567n(int i, C5791c cVar) {
        return mo192o(i, cVar, 0L);
    }

    /* renamed from: o */
    public abstract C5791c mo192o(int i, C5791c cVar, long j);

    /* renamed from: p */
    public abstract int mo191p();

    /* renamed from: q */
    public final boolean m2566q() {
        return mo191p() == 0;
    }
}
