package e.j.a.a;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.o;
import e.j.a.a.r0.t;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.t0.f;
import e.j.a.a.t0.g;
import e.j.a.a.t0.h;
import e.j.a.a.t0.i;
import e.j.a.a.v0.d;
import e.j.a.a.w0.e;

/* compiled from: MediaPeriodHolder.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public final y f9816a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9817b;

    /* renamed from: c  reason: collision with root package name */
    public final d0[] f9818c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean[] f9819d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9820e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f9821f;

    /* renamed from: g  reason: collision with root package name */
    public r f9822g;

    /* renamed from: h  reason: collision with root package name */
    public q f9823h;

    /* renamed from: i  reason: collision with root package name */
    public TrackGroupArray f9824i;
    public i j;
    public final b0[] k;
    public final h l;
    public final z m;
    public long n;
    public i o;

    public q(b0[] b0VarArr, long j, h hVar, d dVar, z zVar, r rVar) {
        this.k = b0VarArr;
        this.n = j - rVar.f9827b;
        this.l = hVar;
        this.m = zVar;
        Object obj = rVar.f9826a.f10362a;
        e.a(obj);
        this.f9817b = obj;
        this.f9822g = rVar;
        this.f9818c = new d0[b0VarArr.length];
        this.f9819d = new boolean[b0VarArr.length];
        y a2 = zVar.a(rVar.f9826a, dVar);
        long j2 = rVar.f9826a.f10366e;
        this.f9816a = j2 != Long.MIN_VALUE ? new o(a2, true, 0L, j2) : a2;
    }

    public long a() {
        if (!this.f9820e) {
            return this.f9822g.f9827b;
        }
        long f2 = this.f9821f ? this.f9816a.f() : Long.MIN_VALUE;
        return f2 == Long.MIN_VALUE ? this.f9822g.f9829d : f2;
    }

    public long b() {
        if (!this.f9820e) {
            return 0L;
        }
        return this.f9816a.b();
    }

    public long c(long j) {
        return j - c();
    }

    public long d(long j) {
        return j + c();
    }

    public boolean e() {
        return this.f9820e && (!this.f9821f || this.f9816a.f() == Long.MIN_VALUE);
    }

    public void f() {
        c((i) null);
        try {
            if (this.f9822g.f9826a.f10366e != Long.MIN_VALUE) {
                this.m.a(((o) this.f9816a).f10302b);
            } else {
                this.m.a(this.f9816a);
            }
        } catch (RuntimeException e2) {
            e.j.a.a.w0.o.a("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    public void b(long j) {
        if (this.f9820e) {
            this.f9816a.c(c(j));
        }
    }

    public long c() {
        return this.n;
    }

    public long d() {
        return this.f9822g.f9827b + this.n;
    }

    public final void c(i iVar) {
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

    public boolean b(float f2) throws ExoPlaybackException {
        f[] a2;
        i a3 = this.l.a(this.k, this.f9824i);
        if (a3.a(this.o)) {
            return false;
        }
        this.j = a3;
        for (f fVar : this.j.f10618c.a()) {
            if (fVar != null) {
                fVar.a(f2);
            }
        }
        return true;
    }

    public void a(float f2) throws ExoPlaybackException {
        this.f9820e = true;
        this.f9824i = this.f9816a.e();
        b(f2);
        long a2 = a(this.f9822g.f9827b, false);
        long j = this.n;
        r rVar = this.f9822g;
        this.n = j + (rVar.f9827b - a2);
        this.f9822g = rVar.a(a2);
    }

    public final void b(i iVar) {
        for (int i2 = 0; i2 < iVar.f10616a; i2++) {
            boolean a2 = iVar.a(i2);
            f a3 = iVar.f10618c.a(i2);
            if (a2 && a3 != null) {
                a3.d();
            }
        }
    }

    public void a(long j) {
        this.f9816a.b(c(j));
    }

    public long a(long j, boolean z) {
        return a(j, z, new boolean[this.k.length]);
    }

    public final void b(d0[] d0VarArr) {
        int i2 = 0;
        while (true) {
            b0[] b0VarArr = this.k;
            if (i2 < b0VarArr.length) {
                if (b0VarArr[i2].getTrackType() == 6) {
                    d0VarArr[i2] = null;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public long a(long j, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            i iVar = this.j;
            boolean z2 = true;
            if (i2 >= iVar.f10616a) {
                break;
            }
            boolean[] zArr2 = this.f9819d;
            if (z || !iVar.a(this.o, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        b(this.f9818c);
        c(this.j);
        g gVar = this.j.f10618c;
        long a2 = this.f9816a.a(gVar.a(), this.f9819d, this.f9818c, zArr, j);
        a(this.f9818c);
        this.f9821f = false;
        int i3 = 0;
        while (true) {
            d0[] d0VarArr = this.f9818c;
            if (i3 >= d0VarArr.length) {
                return a2;
            }
            if (d0VarArr[i3] != null) {
                e.b(this.j.a(i3));
                if (this.k[i3].getTrackType() != 6) {
                    this.f9821f = true;
                }
            } else {
                e.b(gVar.a(i3) == null);
            }
            i3++;
        }
    }

    public final void a(i iVar) {
        for (int i2 = 0; i2 < iVar.f10616a; i2++) {
            boolean a2 = iVar.a(i2);
            f a3 = iVar.f10618c.a(i2);
            if (a2 && a3 != null) {
                a3.c();
            }
        }
    }

    public final void a(d0[] d0VarArr) {
        int i2 = 0;
        while (true) {
            b0[] b0VarArr = this.k;
            if (i2 < b0VarArr.length) {
                if (b0VarArr[i2].getTrackType() == 6 && this.j.a(i2)) {
                    d0VarArr[i2] = new t();
                }
                i2++;
            } else {
                return;
            }
        }
    }
}
