package tencent.p679v4;

import android.os.Handler;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p026a6.AdPlaybackState;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p710w4.AnalyticsCollector;
import tencent.p804z5.AbstractC7134d0;

/* renamed from: tencent.v4.h1 */
/* loaded from: classes.dex */
public final class MediaPeriodQueue {

    /* renamed from: a */
    public final Timeline.C5790b f21863a = new Timeline.C5790b();

    /* renamed from: b */
    public final Timeline.C5791c f21864b = new Timeline.C5791c();

    /* renamed from: c */
    public final AnalyticsCollector f21865c;

    /* renamed from: d */
    public final Handler f21866d;

    /* renamed from: e */
    public long f21867e;

    /* renamed from: f */
    public int f21868f;

    /* renamed from: g */
    public boolean f21869g;

    /* renamed from: h */
    public MediaPeriodHolder f21870h;

    /* renamed from: i */
    public MediaPeriodHolder f21871i;

    /* renamed from: j */
    public MediaPeriodHolder f21872j;

    /* renamed from: k */
    public int f21873k;

    /* renamed from: l */
    public Object f21874l;

    /* renamed from: m */
    public long f21875m;

    public MediaPeriodQueue(AnalyticsCollector f1Var, Handler handler) {
        this.f21865c = f1Var;
        this.f21866d = handler;
    }

    /* renamed from: o */
    public static AbstractC7134d0.C7135a m2807o(Timeline z1Var, Object obj, long j, long j2, Timeline.C5790b bVar) {
        z1Var.mo2570h(obj, bVar);
        AdPlaybackState bVar2 = bVar.f22268g;
        long j3 = bVar.f22265d;
        int length = bVar2.f5344c.length - 1;
        while (length >= 0) {
            boolean z = false;
            if (j != Long.MIN_VALUE) {
                long j4 = bVar2.f5344c[length];
                if (j4 != Long.MIN_VALUE ? j < j4 : !(j3 != -9223372036854775807L && j >= j3)) {
                    z = true;
                }
            }
            if (!z) {
                break;
            }
            length--;
        }
        if (length < 0 || !bVar2.f5345d[length].m9911b()) {
            length = -1;
        }
        if (length == -1) {
            return new AbstractC7134d0.C7135a(obj, j2, bVar.m2564b(j));
        }
        return new AbstractC7134d0.C7135a(obj, length, bVar.m2562d(length), j2);
    }

    /* renamed from: a */
    public MediaPeriodHolder m2821a() {
        MediaPeriodHolder f1Var = this.f21870h;
        if (f1Var == null) {
            return null;
        }
        if (f1Var == this.f21871i) {
            this.f21871i = f1Var.f21839l;
        }
        f1Var.m2831h();
        int i = this.f21873k - 1;
        this.f21873k = i;
        if (i == 0) {
            this.f21872j = null;
            MediaPeriodHolder f1Var2 = this.f21870h;
            this.f21874l = f1Var2.f21829b;
            this.f21875m = f1Var2.f21833f.f21853a.f27002d;
        }
        this.f21870h = this.f21870h.f21839l;
        m2811k();
        return this.f21870h;
    }

    /* renamed from: b */
    public void m2820b() {
        if (this.f21873k != 0) {
            MediaPeriodHolder f1Var = this.f21870h;
            C5817h0.m2418v(f1Var);
            MediaPeriodHolder f1Var2 = f1Var;
            this.f21874l = f1Var2.f21829b;
            this.f21875m = f1Var2.f21833f.f21853a.f27002d;
            while (f1Var2 != null) {
                f1Var2.m2831h();
                f1Var2 = f1Var2.f21839l;
            }
            this.f21870h = null;
            this.f21872j = null;
            this.f21871i = null;
            this.f21873k = 0;
            m2811k();
        }
    }

    /* renamed from: c */
    public final MediaPeriodInfo m2819c(Timeline z1Var, MediaPeriodHolder f1Var, long j) {
        long j2;
        MediaPeriodInfo g1Var = f1Var.f21833f;
        long j3 = (f1Var.f21842o + g1Var.f21857e) - j;
        long j4 = 0;
        if (g1Var.f21858f) {
            int d = z1Var.m2572d(z1Var.mo196b(g1Var.f21853a.f26999a), this.f21863a, this.f21864b, this.f21868f, this.f21869g);
            if (d == -1) {
                return null;
            }
            int i = z1Var.mo195g(d, this.f21863a, true).f22264c;
            Object obj = this.f21863a.f22263b;
            long j5 = g1Var.f21853a.f27002d;
            if (z1Var.m2567n(i, this.f21864b).f22287o == d) {
                Pair<Object, Long> k = z1Var.m2568k(this.f21864b, this.f21863a, i, -9223372036854775807L, Math.max(0L, j3));
                if (k == null) {
                    return null;
                }
                obj = k.first;
                j2 = ((Long) k.second).longValue();
                MediaPeriodHolder f1Var2 = f1Var.f21839l;
                if (f1Var2 == null || !f1Var2.f21829b.equals(obj)) {
                    j5 = this.f21867e;
                    this.f21867e = 1 + j5;
                } else {
                    j5 = f1Var2.f21833f.f21853a.f27002d;
                }
                j4 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            return m2818d(z1Var, m2807o(z1Var, obj, j2, j5, this.f21863a), j4, j2);
        }
        AbstractC7134d0.C7135a aVar = g1Var.f21853a;
        z1Var.mo2570h(aVar.f26999a, this.f21863a);
        if (aVar.m361a()) {
            int i2 = aVar.f27000b;
            AdPlaybackState.C0847a[] aVarArr = this.f21863a.f22268g.f5345d;
            int i3 = aVarArr[i2].f5348a;
            if (i3 == -1) {
                return null;
            }
            int a = aVarArr[i2].m9912a(aVar.f27001c);
            if (a < i3) {
                return m2817e(z1Var, aVar.f26999a, i2, a, g1Var.f21855c, aVar.f27002d);
            }
            long j6 = g1Var.f21855c;
            if (j6 == -9223372036854775807L) {
                Timeline.C5791c cVar = this.f21864b;
                Timeline.C5790b bVar = this.f21863a;
                Pair<Object, Long> k2 = z1Var.m2568k(cVar, bVar, bVar.f22264c, -9223372036854775807L, Math.max(0L, j3));
                if (k2 == null) {
                    return null;
                }
                j6 = ((Long) k2.second).longValue();
            }
            return m2816f(z1Var, aVar.f26999a, j6, g1Var.f21855c, aVar.f27002d);
        }
        int d2 = this.f21863a.m2562d(aVar.f27003e);
        Timeline.C5790b bVar2 = this.f21863a;
        int i4 = aVar.f27003e;
        if (d2 != bVar2.f22268g.f5345d[i4].f5348a) {
            return m2817e(z1Var, aVar.f26999a, i4, d2, g1Var.f21857e, aVar.f27002d);
        }
        Object obj2 = aVar.f26999a;
        long j7 = g1Var.f21857e;
        return m2816f(z1Var, obj2, j7, j7, aVar.f27002d);
    }

    /* renamed from: d */
    public final MediaPeriodInfo m2818d(Timeline z1Var, AbstractC7134d0.C7135a aVar, long j, long j2) {
        z1Var.mo2570h(aVar.f26999a, this.f21863a);
        return aVar.m361a() ? m2817e(z1Var, aVar.f26999a, aVar.f27000b, aVar.f27001c, j, aVar.f27002d) : m2816f(z1Var, aVar.f26999a, j2, j, aVar.f27002d);
    }

    /* renamed from: e */
    public final MediaPeriodInfo m2817e(Timeline z1Var, Object obj, int i, int i2, long j, long j2) {
        AbstractC7134d0.C7135a aVar = new AbstractC7134d0.C7135a(obj, i, i2, j2);
        long a = z1Var.mo2570h(obj, this.f21863a).m2565a(aVar.f27000b, aVar.f27001c);
        long j3 = i2 == this.f21863a.f22268g.f5345d[i].m9912a(-1) ? this.f21863a.f22268g.f5346e : 0L;
        return new MediaPeriodInfo(aVar, (a == -9223372036854775807L || j3 < a) ? j3 : Math.max(0L, a - 1), j, -9223372036854775807L, a, false, false, false);
    }

    /* renamed from: f */
    public final MediaPeriodInfo m2816f(Timeline z1Var, Object obj, long j, long j2, long j3) {
        long j4 = j;
        z1Var.mo2570h(obj, this.f21863a);
        int b = this.f21863a.m2564b(j4);
        AbstractC7134d0.C7135a aVar = new AbstractC7134d0.C7135a(obj, j3, b);
        boolean h = m2814h(aVar);
        boolean j5 = m2812j(z1Var, aVar);
        boolean i = m2813i(z1Var, aVar, h);
        long c = b != -1 ? this.f21863a.m2563c(b) : -9223372036854775807L;
        long j6 = (c == -9223372036854775807L || c == Long.MIN_VALUE) ? this.f21863a.f22265d : c;
        if (j6 != -9223372036854775807L && j4 >= j6) {
            j4 = Math.max(0L, j6 - 1);
        }
        return new MediaPeriodInfo(aVar, j4, j2, c, j6, h, j5, i);
    }

    /* renamed from: g */
    public MediaPeriodInfo m2815g(Timeline z1Var, MediaPeriodInfo g1Var) {
        long j;
        AbstractC7134d0.C7135a aVar = g1Var.f21853a;
        boolean h = m2814h(aVar);
        boolean j2 = m2812j(z1Var, aVar);
        boolean i = m2813i(z1Var, aVar, h);
        z1Var.mo2570h(g1Var.f21853a.f26999a, this.f21863a);
        if (aVar.m361a()) {
            j = this.f21863a.m2565a(aVar.f27000b, aVar.f27001c);
        } else {
            j = g1Var.f21856d;
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j = this.f21863a.f22265d;
            }
        }
        return new MediaPeriodInfo(aVar, g1Var.f21854b, g1Var.f21855c, g1Var.f21856d, j, h, j2, i);
    }

    /* renamed from: h */
    public final boolean m2814h(AbstractC7134d0.C7135a aVar) {
        return !aVar.m361a() && aVar.f27003e == -1;
    }

    /* renamed from: i */
    public final boolean m2813i(Timeline z1Var, AbstractC7134d0.C7135a aVar, boolean z) {
        int b = z1Var.mo196b(aVar.f26999a);
        if (!z1Var.m2567n(z1Var.m2571f(b, this.f21863a).f22264c, this.f21864b).f22281i) {
            if ((z1Var.m2572d(b, this.f21863a, this.f21864b, this.f21868f, this.f21869g) == -1) && z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public final boolean m2812j(Timeline z1Var, AbstractC7134d0.C7135a aVar) {
        if (!m2814h(aVar)) {
            return false;
        }
        return z1Var.m2567n(z1Var.mo2570h(aVar.f26999a, this.f21863a).f22264c, this.f21864b).f22288p == z1Var.mo196b(aVar.f26999a);
    }

    /* renamed from: k */
    public final void m2811k() {
        if (this.f21865c != null) {
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            final ImmutableList.C1320a aVar2 = new ImmutableList.C1320a();
            for (MediaPeriodHolder f1Var = this.f21870h; f1Var != null; f1Var = f1Var.f21839l) {
                aVar2.m9421b(f1Var.f21833f.f21853a);
            }
            MediaPeriodHolder f1Var2 = this.f21871i;
            final AbstractC7134d0.C7135a aVar3 = f1Var2 == null ? null : f1Var2.f21833f.f21853a;
            this.f21866d.post(new Runnable() { // from class: tencent.v4.a0
                @Override // java.lang.Runnable
                public final void run() {
                    MediaPeriodQueue h1Var = MediaPeriodQueue.this;
                    ImmutableList.C1320a aVar4 = aVar2;
                    AbstractC7134d0.C7135a aVar5 = aVar3;
                    AnalyticsCollector f1Var3 = h1Var.f21865c;
                    ImmutableList c = aVar4.m9420c();
                    AnalyticsCollector.C6069a aVar6 = f1Var3.f23288d;
                    Player o1Var = f1Var3.f23291g;
                    Objects.requireNonNull(o1Var);
                    Objects.requireNonNull(aVar6);
                    aVar6.f23294b = ImmutableList.m9427r(c);
                    if (!c.isEmpty()) {
                        aVar6.f23297e = (AbstractC7134d0.C7135a) c.get(0);
                        Objects.requireNonNull(aVar5);
                        aVar6.f23298f = aVar5;
                    }
                    if (aVar6.f23296d == null) {
                        aVar6.f23296d = AnalyticsCollector.C6069a.m1893b(o1Var, aVar6.f23294b, aVar6.f23297e, aVar6.f23293a);
                    }
                    aVar6.m1891d(o1Var.mo2637J());
                }
            });
        }
    }

    /* renamed from: l */
    public void m2810l(long j) {
        MediaPeriodHolder f1Var = this.f21872j;
        if (f1Var != null) {
            C5817h0.m2426r(f1Var.m2832g());
            if (f1Var.f21831d) {
                f1Var.f21828a.mo214h(j - f1Var.f21842o);
            }
        }
    }

    /* renamed from: m */
    public boolean m2809m(MediaPeriodHolder f1Var) {
        boolean z = false;
        C5817h0.m2426r(f1Var != null);
        if (f1Var.equals(this.f21872j)) {
            return false;
        }
        this.f21872j = f1Var;
        while (true) {
            f1Var = f1Var.f21839l;
            if (f1Var == null) {
                break;
            }
            if (f1Var == this.f21871i) {
                this.f21871i = this.f21870h;
                z = true;
            }
            f1Var.m2831h();
            this.f21873k--;
        }
        MediaPeriodHolder f1Var2 = this.f21872j;
        if (f1Var2.f21839l != null) {
            f1Var2.m2837b();
            f1Var2.f21839l = null;
            f1Var2.m2836c();
        }
        m2811k();
        return z;
    }

    /* renamed from: n */
    public AbstractC7134d0.C7135a m2808n(Timeline z1Var, Object obj, long j) {
        long j2;
        int b;
        int i = z1Var.mo2570h(obj, this.f21863a).f22264c;
        Object obj2 = this.f21874l;
        if (obj2 == null || (b = z1Var.mo196b(obj2)) == -1 || z1Var.m2571f(b, this.f21863a).f22264c != i) {
            MediaPeriodHolder f1Var = this.f21870h;
            while (true) {
                if (f1Var == null) {
                    MediaPeriodHolder f1Var2 = this.f21870h;
                    while (true) {
                        if (f1Var2 != null) {
                            int b2 = z1Var.mo196b(f1Var2.f21829b);
                            if (b2 != -1 && z1Var.m2571f(b2, this.f21863a).f22264c == i) {
                                j2 = f1Var2.f21833f.f21853a.f27002d;
                                break;
                            }
                            f1Var2 = f1Var2.f21839l;
                        } else {
                            j2 = this.f21867e;
                            this.f21867e = 1 + j2;
                            if (this.f21870h == null) {
                                this.f21874l = obj;
                                this.f21875m = j2;
                            }
                        }
                    }
                } else if (f1Var.f21829b.equals(obj)) {
                    j2 = f1Var.f21833f.f21853a.f27002d;
                    break;
                } else {
                    f1Var = f1Var.f21839l;
                }
            }
        } else {
            j2 = this.f21875m;
        }
        return m2807o(z1Var, obj, j, j2, this.f21863a);
    }

    /* renamed from: p */
    public final boolean m2806p(Timeline z1Var) {
        MediaPeriodHolder f1Var;
        MediaPeriodHolder f1Var2 = this.f21870h;
        if (f1Var2 == null) {
            return true;
        }
        int b = z1Var.mo196b(f1Var2.f21829b);
        while (true) {
            b = z1Var.m2572d(b, this.f21863a, this.f21864b, this.f21868f, this.f21869g);
            while (true) {
                f1Var = f1Var2.f21839l;
                if (f1Var == null || f1Var2.f21833f.f21858f) {
                    break;
                }
                f1Var2 = f1Var;
            }
            if (b == -1 || f1Var == null || z1Var.mo196b(f1Var.f21829b) != b) {
                break;
            }
            f1Var2 = f1Var;
        }
        boolean m = m2809m(f1Var2);
        f1Var2.f21833f = m2815g(z1Var, f1Var2.f21833f);
        return !m;
    }

    /* renamed from: q */
    public boolean m2805q(Timeline z1Var, long j, long j2) {
        MediaPeriodInfo g1Var;
        boolean m;
        MediaPeriodHolder f1Var = this.f21870h;
        MediaPeriodHolder f1Var2 = null;
        while (f1Var != null) {
            MediaPeriodInfo g1Var2 = f1Var.f21833f;
            if (f1Var2 == null) {
                g1Var = m2815g(z1Var, g1Var2);
            } else {
                MediaPeriodInfo c = m2819c(z1Var, f1Var2, j);
                if (c == null) {
                    m = m2809m(f1Var2);
                } else {
                    if (!(g1Var2.f21854b == c.f21854b && g1Var2.f21853a.equals(c.f21853a))) {
                        m = m2809m(f1Var2);
                    } else {
                        g1Var = c;
                    }
                }
                return !m;
            }
            f1Var.f21833f = g1Var.m2824a(g1Var2.f21855c);
            long j3 = g1Var2.f21857e;
            long j4 = g1Var.f21857e;
            if (!(j3 == -9223372036854775807L || j3 == j4)) {
                return !m2809m(f1Var) && !(f1Var == this.f21871i && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? RecyclerView.FOREVER_NS : f1Var.f21842o + j4) ? 1 : (j2 == ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? RecyclerView.FOREVER_NS : f1Var.f21842o + j4) ? 0 : -1)) >= 0));
            }
            f1Var2 = f1Var;
            f1Var = f1Var.f21839l;
        }
        return true;
    }
}
