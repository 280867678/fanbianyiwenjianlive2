package com.google.android.exoplayer2;

import android.util.Log;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.d;
import com.google.android.exoplayer2.source.m;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.trackselection.h;
import com.google.android.exoplayer2.trackselection.i;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.a;

/* compiled from: MediaPeriodHolder.java */
/* loaded from: classes.dex */
final class n {
    private static final String p = "MediaPeriodHolder";

    /* renamed from: a  reason: collision with root package name */
    public final r f4984a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4985b;

    /* renamed from: c  reason: collision with root package name */
    public final x[] f4986c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean[] f4987d;
    public long e;
    public boolean f;
    public boolean g;
    public o h;
    public n i;
    public TrackGroupArray j;
    public i k;
    private final v[] l;
    private final h m;
    private final s n;
    private i o;

    public n(v[] vVarArr, long j, h hVar, b bVar, s sVar, Object obj, o oVar) {
        this.l = vVarArr;
        this.e = j - oVar.f4989b;
        this.m = hVar;
        this.n = sVar;
        this.f4985b = a.a(obj);
        this.h = oVar;
        this.f4986c = new x[vVarArr.length];
        this.f4987d = new boolean[vVarArr.length];
        r a2 = sVar.a(oVar.f4988a, bVar);
        long j2 = oVar.f4990c;
        this.f4984a = j2 != Long.MIN_VALUE ? new d(a2, true, 0L, j2) : a2;
    }

    public long a() {
        return this.h.e;
    }

    public long b() {
        if (!this.f) {
            return 0L;
        }
        return this.f4984a.b();
    }

    public long c(long j) {
        return j - c();
    }

    public long d(long j) {
        return j + c();
    }

    public void e() {
        c((i) null);
        try {
            if (this.h.f4990c != Long.MIN_VALUE) {
                this.n.a(((d) this.f4984a).o0);
            } else {
                this.n.a(this.f4984a);
            }
        } catch (RuntimeException e) {
            Log.e(p, "Period release failed.", e);
        }
    }

    public long a(boolean z) {
        if (!this.f) {
            return this.h.f4989b;
        }
        long f = this.f4984a.f();
        return (f != Long.MIN_VALUE || !z) ? f : this.h.e;
    }

    public void b(long j) {
        if (this.f) {
            this.f4984a.c(c(j));
        }
    }

    public long c() {
        return this.e;
    }

    public boolean d() {
        return this.f && (!this.g || this.f4984a.f() == Long.MIN_VALUE);
    }

    private void c(i iVar) {
        i iVar2 = this.o;
        if (iVar2 != null) {
            a(iVar2);
        }
        this.o = iVar;
        i iVar3 = this.o;
        if (iVar3 != null) {
            b(iVar3);
        }
    }

    public boolean b(float f) throws ExoPlaybackException {
        f[] a2;
        i a3 = this.m.a(this.l, this.j);
        if (a3.a(this.o)) {
            return false;
        }
        this.k = a3;
        for (f fVar : this.k.f5470c.a()) {
            if (fVar != null) {
                fVar.a(f);
            }
        }
        return true;
    }

    public void a(float f) throws ExoPlaybackException {
        this.f = true;
        this.j = this.f4984a.e();
        b(f);
        long a2 = a(this.h.f4989b, false);
        long j = this.e;
        o oVar = this.h;
        this.e = j + (oVar.f4989b - a2);
        this.h = oVar.a(a2);
    }

    private void b(i iVar) {
        for (int i = 0; i < iVar.f5468a; i++) {
            boolean a2 = iVar.a(i);
            f a3 = iVar.f5470c.a(i);
            if (a2 && a3 != null) {
                a3.c();
            }
        }
    }

    public void a(long j) {
        this.f4984a.b(c(j));
    }

    private void b(x[] xVarArr) {
        int i = 0;
        while (true) {
            v[] vVarArr = this.l;
            if (i < vVarArr.length) {
                if (vVarArr[i].d() == 5) {
                    xVarArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public long a(long j, boolean z) {
        return a(j, z, new boolean[this.l.length]);
    }

    public long a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            i iVar = this.k;
            boolean z2 = true;
            if (i >= iVar.f5468a) {
                break;
            }
            boolean[] zArr2 = this.f4987d;
            if (z || !iVar.a(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        b(this.f4986c);
        c(this.k);
        g gVar = this.k.f5470c;
        long a2 = this.f4984a.a(gVar.a(), this.f4987d, this.f4986c, zArr, j);
        a(this.f4986c);
        this.g = false;
        int i2 = 0;
        while (true) {
            x[] xVarArr = this.f4986c;
            if (i2 >= xVarArr.length) {
                return a2;
            }
            if (xVarArr[i2] != null) {
                a.b(this.k.a(i2));
                if (this.l[i2].d() != 5) {
                    this.g = true;
                }
            } else {
                a.b(gVar.a(i2) == null);
            }
            i2++;
        }
    }

    private void a(i iVar) {
        for (int i = 0; i < iVar.f5468a; i++) {
            boolean a2 = iVar.a(i);
            f a3 = iVar.f5470c.a(i);
            if (a2 && a3 != null) {
                a3.e();
            }
        }
    }

    private void a(x[] xVarArr) {
        int i = 0;
        while (true) {
            v[] vVarArr = this.l;
            if (i < vVarArr.length) {
                if (vVarArr[i].d() == 5 && this.k.a(i)) {
                    xVarArr[i] = new m();
                }
                i++;
            } else {
                return;
            }
        }
    }
}
