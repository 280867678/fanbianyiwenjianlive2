package tencent.p679v4;

import android.util.Pair;
import java.util.Objects;
import tencent.p679v4.Timeline;
import tencent.p774y6.C6958m0;
import tencent.p804z5.ShuffleOrder;

/* renamed from: tencent.v4.e0 */
/* loaded from: classes.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* renamed from: b */
    public final int f21780b;

    /* renamed from: c */
    public final ShuffleOrder f21781c;

    /* renamed from: d */
    public final boolean f21782d;

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder n0Var) {
        this.f21782d = z;
        this.f21781c = n0Var;
        this.f21780b = n0Var.mo262b();
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: a */
    public int mo230a(boolean z) {
        if (this.f21780b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f21782d) {
            z = false;
        }
        if (z) {
            i = this.f21781c.mo259e();
        }
        do {
            PlaylistTimeline q1Var = (PlaylistTimeline) this;
            if (q1Var.f22011i[i].m2566q()) {
                i = m2842r(i, z);
            } else {
                return q1Var.f22011i[i].mo230a(z) + q1Var.f22010h[i];
            }
        } while (i != -1);
        return -1;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: b */
    public final int mo196b(Object obj) {
        int b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        Integer num = q1Var.f22013k.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        if (intValue == -1 || (b = q1Var.f22011i[intValue].mo196b(obj3)) == -1) {
            return -1;
        }
        return q1Var.f22009g[intValue] + b;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: c */
    public int mo229c(boolean z) {
        int i = this.f21780b;
        if (i == 0) {
            return -1;
        }
        if (this.f21782d) {
            z = false;
        }
        int g = z ? this.f21781c.mo257g() : i - 1;
        do {
            PlaylistTimeline q1Var = (PlaylistTimeline) this;
            if (q1Var.f22011i[g].m2566q()) {
                g = m2841s(g, z);
            } else {
                return q1Var.f22011i[g].mo229c(z) + q1Var.f22010h[g];
            }
        } while (g != -1);
        return -1;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: e */
    public int mo228e(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f21782d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        int e = C6958m0.m624e(q1Var.f22010h, i + 1, false, false);
        int i4 = q1Var.f22010h[e];
        Timeline z1Var = q1Var.f22011i[e];
        int i5 = i - i4;
        if (i2 != 2) {
            i3 = i2;
        }
        int e2 = z1Var.mo228e(i5, i3, z);
        if (e2 != -1) {
            return i4 + e2;
        }
        int r = m2842r(e, z);
        while (r != -1 && q1Var.f22011i[r].m2566q()) {
            r = m2842r(r, z);
        }
        if (r != -1) {
            return q1Var.f22011i[r].mo230a(z) + q1Var.f22010h[r];
        } else if (i2 == 2) {
            return mo230a(z);
        } else {
            return -1;
        }
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: g */
    public final Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        int e = C6958m0.m624e(q1Var.f22009g, i + 1, false, false);
        int i2 = q1Var.f22010h[e];
        q1Var.f22011i[e].mo195g(i - q1Var.f22009g[e], bVar, z);
        bVar.f22264c += i2;
        if (z) {
            Object obj = q1Var.f22012j[e];
            Object obj2 = bVar.f22263b;
            Objects.requireNonNull(obj2);
            bVar.f22263b = Pair.create(obj, obj2);
        }
        return bVar;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: h */
    public final Timeline.C5790b mo2570h(Object obj, Timeline.C5790b bVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        Integer num = q1Var.f22013k.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i = q1Var.f22010h[intValue];
        q1Var.f22011i[intValue].mo2570h(obj3, bVar);
        bVar.f22264c += i;
        bVar.f22263b = obj;
        return bVar;
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: l */
    public int mo227l(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f21782d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        int e = C6958m0.m624e(q1Var.f22010h, i + 1, false, false);
        int i4 = q1Var.f22010h[e];
        Timeline z1Var = q1Var.f22011i[e];
        int i5 = i - i4;
        if (i2 != 2) {
            i3 = i2;
        }
        int l = z1Var.mo227l(i5, i3, z);
        if (l != -1) {
            return i4 + l;
        }
        int s = m2841s(e, z);
        while (s != -1 && q1Var.f22011i[s].m2566q()) {
            s = m2841s(s, z);
        }
        if (s != -1) {
            return q1Var.f22011i[s].mo229c(z) + q1Var.f22010h[s];
        } else if (i2 == 2) {
            return mo229c(z);
        } else {
            return -1;
        }
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: m */
    public final Object mo193m(int i) {
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        int e = C6958m0.m624e(q1Var.f22009g, i + 1, false, false);
        return Pair.create(q1Var.f22012j[e], q1Var.f22011i[e].mo193m(i - q1Var.f22009g[e]));
    }

    @Override // tencent.p679v4.Timeline
    /* renamed from: o */
    public final Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
        PlaylistTimeline q1Var = (PlaylistTimeline) this;
        int e = C6958m0.m624e(q1Var.f22010h, i + 1, false, false);
        int i2 = q1Var.f22010h[e];
        int i3 = q1Var.f22009g[e];
        q1Var.f22011i[e].mo192o(i - i2, cVar, j);
        Object obj = q1Var.f22012j[e];
        if (!Timeline.C5791c.f22269r.equals(cVar.f22273a)) {
            obj = Pair.create(obj, cVar.f22273a);
        }
        cVar.f22273a = obj;
        cVar.f22287o += i3;
        cVar.f22288p += i3;
        return cVar;
    }

    /* renamed from: r */
    public final int m2842r(int i, boolean z) {
        if (z) {
            return this.f21781c.mo261c(i);
        }
        if (i < this.f21780b - 1) {
            return i + 1;
        }
        return -1;
    }

    /* renamed from: s */
    public final int m2841s(int i, boolean z) {
        if (z) {
            return this.f21781c.mo258f(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }
}
