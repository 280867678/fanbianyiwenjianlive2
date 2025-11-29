package e.j.a.a.r0;

import android.util.Pair;
import e.j.a.a.g0;

/* compiled from: AbstractConcatenatedTimeline.java */
/* loaded from: classes.dex */
public abstract class m extends g0 {

    /* renamed from: b  reason: collision with root package name */
    public final int f10294b;

    /* renamed from: c  reason: collision with root package name */
    public final f0 f10295c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f10296d;

    public m(boolean z, f0 f0Var) {
        this.f10296d = z;
        this.f10295c = f0Var;
        this.f10294b = f0Var.a();
    }

    public static Object a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public static Object c(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object d(Object obj) {
        return ((Pair) obj).first;
    }

    public abstract int b(int i2);

    @Override // e.j.a.a.g0
    public int b(int i2, int i3, boolean z) {
        int i4 = 0;
        if (this.f10296d) {
            if (i3 == 1) {
                i3 = 2;
            }
            z = false;
        }
        int c2 = c(i2);
        int f2 = f(c2);
        g0 g2 = g(c2);
        int i5 = i2 - f2;
        if (i3 != 2) {
            i4 = i3;
        }
        int b2 = g2.b(i5, i4, z);
        if (b2 != -1) {
            return f2 + b2;
        }
        int b3 = b(c2, z);
        while (b3 != -1 && g(b3).c()) {
            b3 = b(b3, z);
        }
        if (b3 != -1) {
            return f(b3) + g(b3).b(z);
        }
        if (i3 == 2) {
            return b(z);
        }
        return -1;
    }

    public abstract int b(Object obj);

    public abstract int c(int i2);

    public abstract Object d(int i2);

    public abstract int e(int i2);

    public abstract int f(int i2);

    public abstract g0 g(int i2);

    @Override // e.j.a.a.g0
    public int a(int i2, int i3, boolean z) {
        int i4 = 0;
        if (this.f10296d) {
            if (i3 == 1) {
                i3 = 2;
            }
            z = false;
        }
        int c2 = c(i2);
        int f2 = f(c2);
        g0 g2 = g(c2);
        int i5 = i2 - f2;
        if (i3 != 2) {
            i4 = i3;
        }
        int a2 = g2.a(i5, i4, z);
        if (a2 != -1) {
            return f2 + a2;
        }
        int a3 = a(c2, z);
        while (a3 != -1 && g(a3).c()) {
            a3 = a(a3, z);
        }
        if (a3 != -1) {
            return f(a3) + g(a3).a(z);
        }
        if (i3 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // e.j.a.a.g0
    public int b(boolean z) {
        if (this.f10294b == 0) {
            return -1;
        }
        if (this.f10296d) {
            z = false;
        }
        int c2 = z ? this.f10295c.c() : this.f10294b - 1;
        while (g(c2).c()) {
            c2 = b(c2, z);
            if (c2 == -1) {
                return -1;
            }
        }
        return f(c2) + g(c2).b(z);
    }

    @Override // e.j.a.a.g0
    public int a(boolean z) {
        if (this.f10294b == 0) {
            return -1;
        }
        int i2 = 0;
        if (this.f10296d) {
            z = false;
        }
        if (z) {
            i2 = this.f10295c.b();
        }
        while (g(i2).c()) {
            i2 = a(i2, z);
            if (i2 == -1) {
                return -1;
            }
        }
        return f(i2) + g(i2).a(z);
    }

    public final int b(int i2, boolean z) {
        if (z) {
            return this.f10295c.a(i2);
        }
        if (i2 > 0) {
            return i2 - 1;
        }
        return -1;
    }

    @Override // e.j.a.a.g0
    public final g0.c a(int i2, g0.c cVar, boolean z, long j) {
        int c2 = c(i2);
        int f2 = f(c2);
        int e2 = e(c2);
        g(c2).a(i2 - f2, cVar, z, j);
        cVar.f8913c += e2;
        cVar.f8914d += e2;
        return cVar;
    }

    @Override // e.j.a.a.g0
    public final g0.b a(Object obj, g0.b bVar) {
        Object d2 = d(obj);
        Object c2 = c(obj);
        int b2 = b(d2);
        int f2 = f(b2);
        g(b2).a(c2, bVar);
        bVar.f8907b += f2;
        bVar.f8906a = obj;
        return bVar;
    }

    @Override // e.j.a.a.g0
    public final g0.b a(int i2, g0.b bVar, boolean z) {
        int b2 = b(i2);
        int f2 = f(b2);
        g(b2).a(i2 - e(b2), bVar, z);
        bVar.f8907b += f2;
        if (z) {
            bVar.f8906a = a(d(b2), bVar.f8906a);
        }
        return bVar;
    }

    @Override // e.j.a.a.g0
    public final int a(Object obj) {
        int a2;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object d2 = d(obj);
        Object c2 = c(obj);
        int b2 = b(d2);
        if (b2 == -1 || (a2 = g(b2).a(c2)) == -1) {
            return -1;
        }
        return e(b2) + a2;
    }

    @Override // e.j.a.a.g0
    public final Object a(int i2) {
        int b2 = b(i2);
        return a(d(b2), g(b2).a(i2 - e(b2)));
    }

    public final int a(int i2, boolean z) {
        if (z) {
            return this.f10295c.b(i2);
        }
        if (i2 < this.f10294b - 1) {
            return i2 + 1;
        }
        return -1;
    }
}
