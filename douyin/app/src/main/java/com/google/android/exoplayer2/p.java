package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.trackselection.h;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.a;

/* compiled from: MediaPeriodQueue.java */
/* loaded from: classes.dex */
final class p {
    private static final int m = 100;

    /* renamed from: a  reason: collision with root package name */
    private final a0.b f5033a = new a0.b();

    /* renamed from: b  reason: collision with root package name */
    private final a0.c f5034b = new a0.c();

    /* renamed from: c  reason: collision with root package name */
    private long f5035c;

    /* renamed from: d  reason: collision with root package name */
    private a0 f5036d;
    private int e;
    private boolean f;
    private n g;
    private n h;
    private n i;
    private int j;
    private Object k;
    private long l;

    private boolean i() {
        n nVar;
        n c2 = c();
        if (c2 == null) {
            return true;
        }
        while (true) {
            int a2 = this.f5036d.a(c2.h.f4988a.f5281a, this.f5033a, this.f5034b, this.e, this.f);
            while (true) {
                n nVar2 = c2.i;
                if (nVar2 == null || c2.h.f) {
                    break;
                }
                c2 = nVar2;
            }
            if (a2 == -1 || (nVar = c2.i) == null || nVar.h.f4988a.f5281a != a2) {
                break;
            }
            c2 = nVar;
        }
        boolean a3 = a(c2);
        o oVar = c2.h;
        c2.h = a(oVar, oVar.f4988a);
        return !a3 || !g();
    }

    public void a(a0 a0Var) {
        this.f5036d = a0Var;
    }

    public boolean b(boolean z) {
        this.f = z;
        return i();
    }

    public n c() {
        return g() ? this.g : this.i;
    }

    public n d() {
        return this.i;
    }

    public n e() {
        return this.g;
    }

    public n f() {
        return this.h;
    }

    public boolean g() {
        return this.g != null;
    }

    public boolean h() {
        n nVar = this.i;
        return nVar == null || (!nVar.h.g && nVar.d() && this.i.h.e != C.f4435b && this.j < 100);
    }

    public boolean a(int i) {
        this.e = i;
        return i();
    }

    public n b() {
        n nVar = this.h;
        a.b((nVar == null || nVar.i == null) ? false : true);
        this.h = this.h.i;
        return this.h;
    }

    public boolean a(r rVar) {
        n nVar = this.i;
        return nVar != null && nVar.f4984a == rVar;
    }

    public void a(long j) {
        n nVar = this.i;
        if (nVar != null) {
            nVar.b(j);
        }
    }

    private s.a b(int i, long j, long j2) {
        this.f5036d.a(i, this.f5033a);
        int b2 = this.f5033a.b(j);
        if (b2 == -1) {
            return new s.a(i, j2);
        }
        return new s.a(i, b2, this.f5033a.c(b2), j2);
    }

    @Nullable
    public o a(long j, PlaybackInfo rVar) {
        n nVar = this.i;
        if (nVar == null) {
            return a(rVar);
        }
        return a(nVar, j);
    }

    public r a(v[] vVarArr, h hVar, b bVar, s sVar, Object obj, o oVar) {
        n nVar = this.i;
        n nVar2 = new n(vVarArr, nVar == null ? oVar.f4989b : nVar.c() + this.i.h.e, hVar, bVar, sVar, obj, oVar);
        if (this.i != null) {
            a.b(g());
            this.i.i = nVar2;
        }
        this.k = null;
        this.i = nVar2;
        this.j++;
        return nVar2.f4984a;
    }

    private long b(int i) {
        int a2;
        Object obj = this.f5036d.a(i, this.f5033a, true).f4445b;
        int i2 = this.f5033a.f4446c;
        Object obj2 = this.k;
        if (!(obj2 == null || (a2 = this.f5036d.a(obj2)) == -1 || this.f5036d.a(a2, this.f5033a).f4446c != i2)) {
            return this.l;
        }
        for (n c2 = c(); c2 != null; c2 = c2.i) {
            if (c2.f4985b.equals(obj)) {
                return c2.h.f4988a.f5284d;
            }
        }
        for (n c3 = c(); c3 != null; c3 = c3.i) {
            int a3 = this.f5036d.a(c3.f4985b);
            if (a3 != -1 && this.f5036d.a(a3, this.f5033a).f4446c == i2) {
                return c3.h.f4988a.f5284d;
            }
        }
        long j = this.f5035c;
        this.f5035c = 1 + j;
        return j;
    }

    public n a() {
        n nVar = this.g;
        if (nVar != null) {
            if (nVar == this.h) {
                this.h = nVar.i;
            }
            this.g.e();
            this.j--;
            if (this.j == 0) {
                this.i = null;
                n nVar2 = this.g;
                this.k = nVar2.f4985b;
                this.l = nVar2.h.f4988a.f5284d;
            }
            this.g = this.g.i;
        } else {
            n nVar3 = this.i;
            this.g = nVar3;
            this.h = nVar3;
        }
        return this.g;
    }

    private boolean b(s.a aVar, long j) {
        int a2 = this.f5036d.a(aVar.f5281a, this.f5033a).a();
        if (a2 == 0) {
            return true;
        }
        int i = a2 - 1;
        boolean a3 = aVar.a();
        if (this.f5033a.b(i) != Long.MIN_VALUE) {
            return !a3 && j == Long.MIN_VALUE;
        }
        int a4 = this.f5033a.a(i);
        if (a4 == -1) {
            return false;
        }
        if (!(a3 && aVar.f5282b == i && aVar.f5283c == a4 + (-1))) {
            return !a3 && this.f5033a.c(i) == a4;
        }
        return true;
    }

    public boolean a(n nVar) {
        boolean z = false;
        a.b(nVar != null);
        this.i = nVar;
        while (true) {
            nVar = nVar.i;
            if (nVar != null) {
                if (nVar == this.h) {
                    this.h = this.g;
                    z = true;
                }
                nVar.e();
                this.j--;
            } else {
                this.i.i = null;
                return z;
            }
        }
    }

    public void a(boolean z) {
        n c2 = c();
        if (c2 != null) {
            this.k = z ? c2.f4985b : null;
            this.l = c2.h.f4988a.f5284d;
            c2.e();
            a(c2);
        } else if (!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    public boolean a(s.a aVar, long j) {
        int i = aVar.f5281a;
        n nVar = null;
        int i2 = i;
        n c2 = c();
        while (c2 != null) {
            if (nVar == null) {
                c2.h = a(c2.h, i2);
            } else if (i2 == -1 || !c2.f4985b.equals(this.f5036d.a(i2, this.f5033a, true).f4445b)) {
                return !a(nVar);
            } else {
                o a2 = a(nVar, j);
                if (a2 == null) {
                    return !a(nVar);
                }
                c2.h = a(c2.h, i2);
                if (!a(c2, a2)) {
                    return !a(nVar);
                }
            }
            if (c2.h.f) {
                i2 = this.f5036d.a(i2, this.f5033a, this.f5034b, this.e, this.f);
            }
            c2 = c2.i;
            nVar = c2;
        }
        return true;
    }

    public o a(o oVar, int i) {
        return a(oVar, oVar.f4988a.a(i));
    }

    public s.a a(int i, long j) {
        return b(i, j, b(i));
    }

    private boolean a(n nVar, o oVar) {
        o oVar2 = nVar.h;
        return oVar2.f4989b == oVar.f4989b && oVar2.f4990c == oVar.f4990c && oVar2.f4988a.equals(oVar.f4988a);
    }

    private o a(PlaybackInfo rVar) {
        return a(rVar.f5039c, rVar.e, rVar.f5040d);
    }

    @Nullable
    private o a(n nVar, long j) {
        int i;
        o oVar = nVar.h;
        if (oVar.f) {
            int a2 = this.f5036d.a(oVar.f4988a.f5281a, this.f5033a, this.f5034b, this.e, this.f);
            if (a2 == -1) {
                return null;
            }
            int i2 = this.f5036d.a(a2, this.f5033a, true).f4446c;
            Object obj = this.f5033a.f4445b;
            long j2 = oVar.f4988a.f5284d;
            long j3 = 0;
            if (this.f5036d.a(i2, this.f5034b).f == a2) {
                Pair<Integer, Long> a3 = this.f5036d.a(this.f5034b, this.f5033a, i2, C.f4435b, Math.max(0L, (nVar.c() + oVar.e) - j));
                if (a3 == null) {
                    return null;
                }
                i = ((Integer) a3.first).intValue();
                j3 = ((Long) a3.second).longValue();
                n nVar2 = nVar.i;
                if (nVar2 == null || !nVar2.f4985b.equals(obj)) {
                    j2 = this.f5035c;
                    this.f5035c = 1 + j2;
                } else {
                    j2 = nVar.i.h.f4988a.f5284d;
                }
            } else {
                i = a2;
            }
            return a(b(i, j3, j2), j3, j3);
        }
        s.a aVar = oVar.f4988a;
        this.f5036d.a(aVar.f5281a, this.f5033a);
        if (aVar.a()) {
            int i3 = aVar.f5282b;
            int a4 = this.f5033a.a(i3);
            if (a4 == -1) {
                return null;
            }
            int b2 = this.f5033a.b(i3, aVar.f5283c);
            if (b2 >= a4) {
                return a(aVar.f5281a, oVar.f4991d, aVar.f5284d);
            }
            if (!this.f5033a.c(i3, b2)) {
                return null;
            }
            return a(aVar.f5281a, i3, b2, oVar.f4991d, aVar.f5284d);
        }
        long j4 = oVar.f4990c;
        if (j4 != Long.MIN_VALUE) {
            int b3 = this.f5033a.b(j4);
            if (b3 == -1) {
                return a(aVar.f5281a, oVar.f4990c, aVar.f5284d);
            }
            int c2 = this.f5033a.c(b3);
            if (!this.f5033a.c(b3, c2)) {
                return null;
            }
            return a(aVar.f5281a, b3, c2, oVar.f4990c, aVar.f5284d);
        }
        int a5 = this.f5033a.a();
        if (a5 == 0) {
            return null;
        }
        int i4 = a5 - 1;
        if (this.f5033a.b(i4) != Long.MIN_VALUE || this.f5033a.d(i4)) {
            return null;
        }
        int c3 = this.f5033a.c(i4);
        if (!this.f5033a.c(i4, c3)) {
            return null;
        }
        return a(aVar.f5281a, i4, c3, this.f5033a.d(), aVar.f5284d);
    }

    private o a(o oVar, s.a aVar) {
        long j;
        long j2 = oVar.f4989b;
        long j3 = oVar.f4990c;
        boolean b2 = b(aVar, j3);
        boolean a2 = a(aVar, b2);
        this.f5036d.a(aVar.f5281a, this.f5033a);
        if (aVar.a()) {
            j = this.f5033a.a(aVar.f5282b, aVar.f5283c);
        } else if (j3 == Long.MIN_VALUE) {
            j = this.f5033a.d();
        } else {
            j = j3;
            return new o(aVar, j2, j3, oVar.f4991d, j, b2, a2);
        }
        return new o(aVar, j2, j3, oVar.f4991d, j, b2, a2);
    }

    private o a(s.a aVar, long j, long j2) {
        this.f5036d.a(aVar.f5281a, this.f5033a);
        if (!aVar.a()) {
            return a(aVar.f5281a, j2, aVar.f5284d);
        }
        if (!this.f5033a.c(aVar.f5282b, aVar.f5283c)) {
            return null;
        }
        return a(aVar.f5281a, aVar.f5282b, aVar.f5283c, j, aVar.f5284d);
    }

    private o a(int i, int i2, int i3, long j, long j2) {
        s.a aVar = new s.a(i, i2, i3, j2);
        boolean b2 = b(aVar, Long.MIN_VALUE);
        boolean a2 = a(aVar, b2);
        return new o(aVar, i3 == this.f5033a.c(i2) ? this.f5033a.b() : 0L, Long.MIN_VALUE, j, this.f5036d.a(aVar.f5281a, this.f5033a).a(aVar.f5282b, aVar.f5283c), b2, a2);
    }

    private o a(int i, long j, long j2) {
        s.a aVar = new s.a(i, j2);
        this.f5036d.a(aVar.f5281a, this.f5033a);
        int a2 = this.f5033a.a(j);
        long b2 = a2 == -1 ? Long.MIN_VALUE : this.f5033a.b(a2);
        boolean b3 = b(aVar, b2);
        return new o(aVar, j, b2, C.f4435b, b2 == Long.MIN_VALUE ? this.f5033a.d() : b2, b3, a(aVar, b3));
    }

    private boolean a(s.a aVar, boolean z) {
        return !this.f5036d.a(this.f5036d.a(aVar.f5281a, this.f5033a).f4446c, this.f5034b).e && this.f5036d.b(aVar.f5281a, this.f5033a, this.f5034b, this.e, this.f) && z;
    }
}
