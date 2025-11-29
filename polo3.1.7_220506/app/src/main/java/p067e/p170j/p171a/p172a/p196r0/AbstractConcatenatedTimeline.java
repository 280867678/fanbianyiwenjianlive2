package p067e.p170j.p171a.p172a.p196r0;

import android.util.Pair;
import p067e.p170j.p171a.p172a.Timeline;

/* renamed from: e.j.a.a.r0.m */
/* loaded from: classes.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* renamed from: b */
    public final int f15598b;

    /* renamed from: c */
    public final ShuffleOrder f15599c;

    /* renamed from: d */
    public final boolean f15600d;

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder f0Var) {
        this.f15600d = z;
        this.f15599c = f0Var;
        this.f15598b = f0Var.mo7581a();
    }

    /* renamed from: a */
    public static Object m7121a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: c */
    public static Object m7119c(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: d */
    public static Object m7118d(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: b */
    public abstract int mo7035b(int i);

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: b */
    public int mo7038b(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f15600d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int c = mo7033c(i);
        int f = mo7030f(c);
        Timeline g = mo7029g(c);
        int i4 = i - f;
        if (i2 != 2) {
            i3 = i2;
        }
        int b = g.mo7038b(i4, i3, z);
        if (b != -1) {
            return f + b;
        }
        int b2 = m7120b(c, z);
        while (b2 != -1 && mo7029g(b2).m8757c()) {
            b2 = m7120b(b2, z);
        }
        if (b2 != -1) {
            return mo7030f(b2) + mo7029g(b2).mo7045b(z);
        }
        if (i2 == 2) {
            return mo7045b(z);
        }
        return -1;
    }

    /* renamed from: b */
    public abstract int mo7034b(Object obj);

    /* renamed from: c */
    public abstract int mo7033c(int i);

    /* renamed from: d */
    public abstract Object mo7032d(int i);

    /* renamed from: e */
    public abstract int mo7031e(int i);

    /* renamed from: f */
    public abstract int mo7030f(int i);

    /* renamed from: g */
    public abstract Timeline mo7029g(int i);

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7039a(int i, int i2, boolean z) {
        int i3 = 0;
        if (this.f15600d) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int c = mo7033c(i);
        int f = mo7030f(c);
        Timeline g = mo7029g(c);
        int i4 = i - f;
        if (i2 != 2) {
            i3 = i2;
        }
        int a = g.mo7039a(i4, i3, z);
        if (a != -1) {
            return f + a;
        }
        int a2 = m7123a(c, z);
        while (a2 != -1 && mo7029g(a2).m8757c()) {
            a2 = m7123a(a2, z);
        }
        if (a2 != -1) {
            return mo7030f(a2) + mo7029g(a2).mo7046a(z);
        }
        if (i2 == 2) {
            return mo7046a(z);
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: b */
    public int mo7045b(boolean z) {
        if (this.f15598b == 0) {
            return -1;
        }
        if (this.f15600d) {
            z = false;
        }
        int c = z ? this.f15599c.mo7577c() : this.f15598b - 1;
        while (mo7029g(c).m8757c()) {
            c = m7120b(c, z);
            if (c == -1) {
                return -1;
            }
        }
        return mo7030f(c) + mo7029g(c).mo7045b(z);
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public int mo7046a(boolean z) {
        if (this.f15598b == 0) {
            return -1;
        }
        int i = 0;
        if (this.f15600d) {
            z = false;
        }
        if (z) {
            i = this.f15599c.mo7579b();
        }
        while (mo7029g(i).m8757c()) {
            i = m7123a(i, z);
            if (i == -1) {
                return -1;
            }
        }
        return mo7030f(i) + mo7029g(i).mo7046a(z);
    }

    /* renamed from: b */
    public final int m7120b(int i, boolean z) {
        if (z) {
            return this.f15599c.mo7580a(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public final Timeline.C4353c mo7048a(int i, Timeline.C4353c cVar, boolean z, long j) {
        int c = mo7033c(i);
        int f = mo7030f(c);
        int e = mo7031e(c);
        mo7029g(c).mo7048a(i - f, cVar, z, j);
        cVar.f13420c += e;
        cVar.f13421d += e;
        return cVar;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public final Timeline.C4352b mo7122a(Object obj, Timeline.C4352b bVar) {
        Object d = m7118d(obj);
        Object c = m7119c(obj);
        int b = mo7034b(d);
        int f = mo7030f(b);
        mo7029g(b).mo7122a(c, bVar);
        bVar.f13414b += f;
        bVar.f13413a = obj;
        return bVar;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public final Timeline.C4352b mo7049a(int i, Timeline.C4352b bVar, boolean z) {
        int b = mo7035b(i);
        int f = mo7030f(b);
        mo7029g(b).mo7049a(i - mo7031e(b), bVar, z);
        bVar.f13414b += f;
        if (z) {
            bVar.f13413a = m7121a(mo7032d(b), bVar.f13413a);
        }
        return bVar;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public final int mo7047a(Object obj) {
        int a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object d = m7118d(obj);
        Object c = m7119c(obj);
        int b = mo7034b(d);
        if (b == -1 || (a = mo7029g(b).mo7047a(c)) == -1) {
            return -1;
        }
        return mo7031e(b) + a;
    }

    @Override // p067e.p170j.p171a.p172a.Timeline
    /* renamed from: a */
    public final Object mo7050a(int i) {
        int b = mo7035b(i);
        return m7121a(mo7032d(b), mo7029g(b).mo7050a(i - mo7031e(b)));
    }

    /* renamed from: a */
    public final int m7123a(int i, boolean z) {
        if (z) {
            return this.f15599c.mo7578b(i);
        }
        if (i < this.f15598b - 1) {
            return i + 1;
        }
        return -1;
    }
}
