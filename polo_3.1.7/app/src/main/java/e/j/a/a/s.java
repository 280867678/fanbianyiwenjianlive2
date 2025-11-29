package e.j.a.a;

import android.support.annotation.Nullable;
import android.util.Pair;
import e.j.a.a.g0;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.t0.h;
import e.j.a.a.v0.d;
import e.j.a.a.w0.e;

/* compiled from: MediaPeriodQueue.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: c  reason: collision with root package name */
    public long f10369c;

    /* renamed from: e  reason: collision with root package name */
    public int f10371e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f10372f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public q f10373g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public q f10374h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public q f10375i;
    public int j;
    @Nullable
    public Object k;
    public long l;

    /* renamed from: a  reason: collision with root package name */
    public final g0.b f10367a = new g0.b();

    /* renamed from: b  reason: collision with root package name */
    public final g0.c f10368b = new g0.c();

    /* renamed from: d  reason: collision with root package name */
    public g0 f10370d = g0.f8905a;

    public void a(g0 g0Var) {
        this.f10370d = g0Var;
    }

    public boolean b(boolean z) {
        this.f10372f = z;
        return i();
    }

    public q c() {
        return g() ? this.f10373g : this.f10375i;
    }

    public q d() {
        return this.f10375i;
    }

    public q e() {
        return this.f10373g;
    }

    public q f() {
        return this.f10374h;
    }

    public boolean g() {
        return this.f10373g != null;
    }

    public boolean h() {
        q qVar = this.f10375i;
        return qVar == null || (!qVar.f9822g.f9831f && qVar.e() && this.f10375i.f9822g.f9829d != -9223372036854775807L && this.j < 100);
    }

    public final boolean i() {
        q qVar;
        q c2 = c();
        if (c2 == null) {
            return true;
        }
        int a2 = this.f10370d.a(c2.f9817b);
        while (true) {
            a2 = this.f10370d.a(a2, this.f10367a, this.f10368b, this.f10371e, this.f10372f);
            while (true) {
                q qVar2 = c2.f9823h;
                if (qVar2 == null || c2.f9822g.f9830e) {
                    break;
                }
                c2 = qVar2;
            }
            if (a2 == -1 || (qVar = c2.f9823h) == null || this.f10370d.a(qVar.f9817b) != a2) {
                break;
            }
            c2 = c2.f9823h;
        }
        boolean a3 = a(c2);
        c2.f9822g = a(c2.f9822g);
        return !a3 || !g();
    }

    public boolean a(int i2) {
        this.f10371e = i2;
        return i();
    }

    public q b() {
        q qVar = this.f10374h;
        e.b((qVar == null || qVar.f9823h == null) ? false : true);
        this.f10374h = this.f10374h.f9823h;
        return this.f10374h;
    }

    public boolean a(y yVar) {
        q qVar = this.f10375i;
        return qVar != null && qVar.f9816a == yVar;
    }

    public void a(long j) {
        q qVar = this.f10375i;
        if (qVar != null) {
            qVar.b(j);
        }
    }

    public final z.a b(Object obj, long j, long j2) {
        this.f10370d.a(obj, this.f10367a);
        int b2 = this.f10367a.b(j);
        if (b2 != -1) {
            return new z.a(obj, b2, this.f10367a.c(b2), j2);
        }
        int a2 = this.f10367a.a(j);
        return new z.a(obj, j2, a2 == -1 ? Long.MIN_VALUE : this.f10367a.b(a2));
    }

    @Nullable
    public r a(long j, t tVar) {
        q qVar = this.f10375i;
        if (qVar == null) {
            return a(tVar);
        }
        return a(qVar, j);
    }

    public y a(b0[] b0VarArr, h hVar, d dVar, z zVar, r rVar) {
        q qVar = this.f10375i;
        q qVar2 = new q(b0VarArr, qVar == null ? rVar.f9827b : qVar.c() + this.f10375i.f9822g.f9829d, hVar, dVar, zVar, rVar);
        if (this.f10375i != null) {
            e.b(g());
            this.f10375i.f9823h = qVar2;
        }
        this.k = null;
        this.f10375i = qVar2;
        this.j++;
        return qVar2.f9816a;
    }

    public q a() {
        q qVar = this.f10373g;
        if (qVar != null) {
            if (qVar == this.f10374h) {
                this.f10374h = qVar.f9823h;
            }
            this.f10373g.f();
            this.j--;
            if (this.j == 0) {
                this.f10375i = null;
                q qVar2 = this.f10373g;
                this.k = qVar2.f9817b;
                this.l = qVar2.f9822g.f9826a.f10365d;
            }
            this.f10373g = this.f10373g.f9823h;
        } else {
            q qVar3 = this.f10375i;
            this.f10373g = qVar3;
            this.f10374h = qVar3;
        }
        return this.f10373g;
    }

    public boolean a(q qVar) {
        boolean z = false;
        e.b(qVar != null);
        this.f10375i = qVar;
        while (true) {
            qVar = qVar.f9823h;
            if (qVar != null) {
                if (qVar == this.f10374h) {
                    this.f10374h = this.f10373g;
                    z = true;
                }
                qVar.f();
                this.j--;
            } else {
                this.f10375i.f9823h = null;
                return z;
            }
        }
    }

    public void a(boolean z) {
        q c2 = c();
        if (c2 != null) {
            this.k = z ? c2.f9817b : null;
            this.l = c2.f9822g.f9826a.f10365d;
            c2.f();
            a(c2);
        } else if (!z) {
            this.k = null;
        }
        this.f10373g = null;
        this.f10375i = null;
        this.f10374h = null;
        this.j = 0;
    }

    public boolean a(z.a aVar, long j) {
        int a2 = this.f10370d.a(aVar.f10362a);
        q qVar = null;
        q c2 = c();
        while (c2 != null) {
            if (qVar == null) {
                c2.f9822g = a(c2.f9822g);
            } else if (a2 == -1 || !c2.f9817b.equals(this.f10370d.a(a2))) {
                return !a(qVar);
            } else {
                r a3 = a(qVar, j);
                if (a3 == null) {
                    return !a(qVar);
                }
                c2.f9822g = a(c2.f9822g);
                if (!a(c2, a3)) {
                    return !a(qVar);
                }
            }
            if (c2.f9822g.f9830e) {
                a2 = this.f10370d.a(a2, this.f10367a, this.f10368b, this.f10371e, this.f10372f);
            }
            c2 = c2.f9823h;
            qVar = c2;
        }
        return true;
    }

    public r a(r rVar) {
        long j;
        boolean a2 = a(rVar.f9826a);
        boolean a3 = a(rVar.f9826a, a2);
        this.f10370d.a(rVar.f9826a.f10362a, this.f10367a);
        if (rVar.f9826a.a()) {
            g0.b bVar = this.f10367a;
            z.a aVar = rVar.f9826a;
            j = bVar.a(aVar.f10363b, aVar.f10364c);
        } else {
            j = rVar.f9826a.f10366e;
            if (j == Long.MIN_VALUE) {
                j = this.f10367a.d();
            }
        }
        return new r(rVar.f9826a, rVar.f9827b, rVar.f9828c, j, a2, a3);
    }

    public z.a a(Object obj, long j) {
        return b(obj, j, a(obj));
    }

    public final long a(Object obj) {
        int a2;
        int i2 = this.f10370d.a(obj, this.f10367a).f8907b;
        Object obj2 = this.k;
        if (!(obj2 == null || (a2 = this.f10370d.a(obj2)) == -1 || this.f10370d.a(a2, this.f10367a).f8907b != i2)) {
            return this.l;
        }
        for (q c2 = c(); c2 != null; c2 = c2.f9823h) {
            if (c2.f9817b.equals(obj)) {
                return c2.f9822g.f9826a.f10365d;
            }
        }
        for (q c3 = c(); c3 != null; c3 = c3.f9823h) {
            int a3 = this.f10370d.a(c3.f9817b);
            if (a3 != -1 && this.f10370d.a(a3, this.f10367a).f8907b == i2) {
                return c3.f9822g.f9826a.f10365d;
            }
        }
        long j = this.f10369c;
        this.f10369c = 1 + j;
        return j;
    }

    public final boolean a(q qVar, r rVar) {
        r rVar2 = qVar.f9822g;
        return rVar2.f9827b == rVar.f9827b && rVar2.f9826a.equals(rVar.f9826a);
    }

    public final r a(t tVar) {
        return a(tVar.f10578c, tVar.f10580e, tVar.f10579d);
    }

    @Nullable
    public final r a(q qVar, long j) {
        long j2;
        r rVar = qVar.f9822g;
        long c2 = (qVar.c() + rVar.f9829d) - j;
        long j3 = 0;
        if (rVar.f9830e) {
            int a2 = this.f10370d.a(this.f10370d.a(rVar.f9826a.f10362a), this.f10367a, this.f10368b, this.f10371e, this.f10372f);
            if (a2 == -1) {
                return null;
            }
            int i2 = this.f10370d.a(a2, this.f10367a, true).f8907b;
            Object obj = this.f10367a.f8906a;
            long j4 = rVar.f9826a.f10365d;
            if (this.f10370d.a(i2, this.f10368b).f8913c == a2) {
                Pair<Object, Long> a3 = this.f10370d.a(this.f10368b, this.f10367a, i2, -9223372036854775807L, Math.max(0L, c2));
                if (a3 == null) {
                    return null;
                }
                Object obj2 = a3.first;
                j3 = ((Long) a3.second).longValue();
                q qVar2 = qVar.f9823h;
                if (qVar2 == null || !qVar2.f9817b.equals(obj2)) {
                    j4 = this.f10369c;
                    this.f10369c = 1 + j4;
                } else {
                    j4 = qVar.f9823h.f9822g.f9826a.f10365d;
                }
                obj = obj2;
            }
            return a(b(obj, j3, j4), j3, j3);
        }
        z.a aVar = rVar.f9826a;
        this.f10370d.a(aVar.f10362a, this.f10367a);
        if (aVar.a()) {
            int i3 = aVar.f10363b;
            int a4 = this.f10367a.a(i3);
            if (a4 == -1) {
                return null;
            }
            int b2 = this.f10367a.b(i3, aVar.f10364c);
            if (b2 >= a4) {
                long j5 = rVar.f9828c;
                if (this.f10367a.a() == 1 && this.f10367a.b(0) == 0) {
                    g0 g0Var = this.f10370d;
                    g0.c cVar = this.f10368b;
                    g0.b bVar = this.f10367a;
                    Pair<Object, Long> a5 = g0Var.a(cVar, bVar, bVar.f8907b, -9223372036854775807L, Math.max(0L, c2));
                    if (a5 == null) {
                        return null;
                    }
                    j2 = ((Long) a5.second).longValue();
                } else {
                    j2 = j5;
                }
                return a(aVar.f10362a, j2, aVar.f10365d);
            } else if (!this.f10367a.c(i3, b2)) {
                return null;
            } else {
                return a(aVar.f10362a, i3, b2, rVar.f9828c, aVar.f10365d);
            }
        } else {
            long j6 = rVar.f9826a.f10366e;
            if (j6 != Long.MIN_VALUE) {
                int b3 = this.f10367a.b(j6);
                if (b3 == -1) {
                    return a(aVar.f10362a, rVar.f9826a.f10366e, aVar.f10365d);
                }
                int c3 = this.f10367a.c(b3);
                if (!this.f10367a.c(b3, c3)) {
                    return null;
                }
                return a(aVar.f10362a, b3, c3, rVar.f9826a.f10366e, aVar.f10365d);
            }
            int a6 = this.f10367a.a();
            if (a6 == 0) {
                return null;
            }
            int i4 = a6 - 1;
            if (this.f10367a.b(i4) != Long.MIN_VALUE || this.f10367a.d(i4)) {
                return null;
            }
            int c4 = this.f10367a.c(i4);
            if (!this.f10367a.c(i4, c4)) {
                return null;
            }
            return a(aVar.f10362a, i4, c4, this.f10367a.d(), aVar.f10365d);
        }
    }

    public final r a(z.a aVar, long j, long j2) {
        this.f10370d.a(aVar.f10362a, this.f10367a);
        if (!aVar.a()) {
            return a(aVar.f10362a, j2, aVar.f10365d);
        }
        if (!this.f10367a.c(aVar.f10363b, aVar.f10364c)) {
            return null;
        }
        return a(aVar.f10362a, aVar.f10363b, aVar.f10364c, j, aVar.f10365d);
    }

    public final r a(Object obj, int i2, int i3, long j, long j2) {
        z.a aVar = new z.a(obj, i2, i3, j2);
        boolean a2 = a(aVar);
        boolean a3 = a(aVar, a2);
        return new r(aVar, i3 == this.f10367a.c(i2) ? this.f10367a.b() : 0L, j, this.f10370d.a(aVar.f10362a, this.f10367a).a(aVar.f10363b, aVar.f10364c), a2, a3);
    }

    public final r a(Object obj, long j, long j2) {
        int a2 = this.f10367a.a(j);
        long b2 = a2 == -1 ? Long.MIN_VALUE : this.f10367a.b(a2);
        z.a aVar = new z.a(obj, j2, b2);
        this.f10370d.a(aVar.f10362a, this.f10367a);
        boolean a3 = a(aVar);
        return new r(aVar, j, -9223372036854775807L, b2 == Long.MIN_VALUE ? this.f10367a.d() : b2, a3, a(aVar, a3));
    }

    public final boolean a(z.a aVar) {
        int a2 = this.f10370d.a(aVar.f10362a, this.f10367a).a();
        if (a2 == 0) {
            return true;
        }
        int i2 = a2 - 1;
        boolean a3 = aVar.a();
        if (this.f10367a.b(i2) != Long.MIN_VALUE) {
            return !a3 && aVar.f10366e == Long.MIN_VALUE;
        }
        int a4 = this.f10367a.a(i2);
        if (a4 == -1) {
            return false;
        }
        if (!(a3 && aVar.f10363b == i2 && aVar.f10364c == a4 + (-1))) {
            return !a3 && this.f10367a.c(i2) == a4;
        }
        return true;
    }

    public final boolean a(z.a aVar, boolean z) {
        int a2 = this.f10370d.a(aVar.f10362a);
        return !this.f10370d.a(this.f10370d.a(a2, this.f10367a).f8907b, this.f10368b).f8912b && this.f10370d.b(a2, this.f10367a, this.f10368b, this.f10371e, this.f10372f) && z;
    }
}
