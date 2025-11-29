package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* renamed from: c */
    public final int f13695c;

    /* renamed from: d */
    public final ShuffleOrder f13696d;

    /* renamed from: e */
    public final boolean f13697e;

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder shuffleOrder) {
        this.f13697e = z;
        this.f13696d = shuffleOrder;
        this.f13695c = shuffleOrder.getLength();
    }

    /* renamed from: a */
    public static Object m30819a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: c */
    public static Object m30817c(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: d */
    public static Object m30816d(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: b */
    public abstract int mo28203b(int i);

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo28204b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f13697e) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int c = mo28201c(i);
        int f = mo28198f(c);
        Timeline g = mo28197g(c);
        int i4 = i - f;
        if (i2 != 2) {
            i3 = i2;
        }
        int b = g.mo28204b(i4, i3, z);
        if (b != -1) {
            return f + b;
        }
        int b2 = m30818b(c, z);
        while (b2 != -1 && mo28197g(b2).m30081c()) {
            b2 = m30818b(b2, z);
        }
        if (b2 != -1) {
            return mo28198f(b2) + mo28197g(b2).mo28210b(z);
        }
        if (i2 == 2) {
            return mo28210b(z);
        }
        return -1;
    }

    /* renamed from: b */
    public abstract int mo28202b(Object obj);

    /* renamed from: c */
    public abstract int mo28201c(int i);

    /* renamed from: d */
    public abstract Object mo28200d(int i);

    /* renamed from: e */
    public abstract int mo28199e(int i);

    /* renamed from: f */
    public abstract int mo28198f(int i);

    /* renamed from: g */
    public abstract Timeline mo28197g(int i);

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo28205a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f13697e) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int c = mo28201c(i);
        int f = mo28198f(c);
        Timeline g = mo28197g(c);
        int i4 = i - f;
        if (i2 != 2) {
            i3 = i2;
        }
        int a = g.mo28205a(i4, i3, z);
        if (a != -1) {
            return f + a;
        }
        int a2 = m30820a(c, z);
        while (a2 != -1 && mo28197g(a2).m30081c()) {
            a2 = m30820a(a2, z);
        }
        if (a2 != -1) {
            return mo28198f(a2) + mo28197g(a2).mo28211a(z);
        }
        if (i2 == 2) {
            return mo28211a(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo28210b(boolean z) {
        if (this.f13695c == 0) {
            return -1;
        }
        if (this.f13697e) {
            z = false;
        }
        int a = z ? this.f13696d.mo28001a() : this.f13695c - 1;
        while (mo28197g(a).m30081c()) {
            a = m30818b(a, z);
            if (a == -1) {
                return -1;
            }
        }
        return mo28198f(a) + mo28197g(a).mo28210b(z);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo28211a(boolean z) {
        if (this.f13695c == 0) {
            return -1;
        }
        int i = 0;
        if (this.f13697e) {
            z = false;
        }
        if (z) {
            i = this.f13696d.mo27995c();
        }
        while (mo28197g(i).m30081c()) {
            i = m30820a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo28198f(i) + mo28197g(i).mo28211a(z);
    }

    /* renamed from: b */
    public final int m30818b(int i, boolean z) {
        if (z) {
            return this.f13696d.mo28000a(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
        int c = mo28201c(i);
        int f = mo28198f(c);
        int e = mo28199e(c);
        mo28197g(c).mo27151a(i - f, window, j);
        Object d = mo28200d(c);
        if (!Timeline.Window.f14338a.equals(window.f14342e)) {
            d = m30819a(d, window.f14342e);
        }
        window.f14342e = d;
        window.f14356s += e;
        window.f14357t += e;
        return window;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.Period mo30083a(Object obj, Timeline.Period period) {
        Object d = m30816d(obj);
        Object c = m30817c(obj);
        int b = mo28202b(d);
        int f = mo28198f(b);
        mo28197g(b).mo30083a(c, period);
        period.f14329d += f;
        period.f14328c = obj;
        return period;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
        int b = mo28203b(i);
        int f = mo28198f(b);
        mo28197g(b).mo27152a(i - mo28199e(b), period, z);
        period.f14329d += f;
        if (z) {
            Object d = mo28200d(b);
            Object obj = period.f14328c;
            Assertions.m25717a(obj);
            period.f14328c = m30819a(d, obj);
        }
        return period;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final int mo27794a(Object obj) {
        int a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object d = m30816d(obj);
        Object c = m30817c(obj);
        int b = mo28202b(d);
        if (b == -1 || (a = mo28197g(b).mo27794a(c)) == -1) {
            return -1;
        }
        return mo28199e(b) + a;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public final Object mo27797a(int i) {
        int b = mo28203b(i);
        return m30819a(mo28200d(b), mo28197g(b).mo27797a(i - mo28199e(b)));
    }

    /* renamed from: a */
    public final int m30820a(int i, boolean z) {
        if (z) {
            return this.f13696d.mo27997b(i);
        }
        if (i < this.f13695c - 1) {
            return i + 1;
        }
        return -1;
    }
}
