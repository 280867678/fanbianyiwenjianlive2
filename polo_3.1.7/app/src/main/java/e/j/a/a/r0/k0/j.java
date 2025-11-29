package e.j.a.a.r0.k0;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.n;
import e.j.a.a.o0.g.b;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.k0.q.d;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HlsMediaChunk.java */
/* loaded from: classes.dex */
public final class j extends l {
    public static final AtomicInteger G = new AtomicInteger();
    public n A;
    public int B;
    public int C;
    public boolean D;
    public volatile boolean E;
    public boolean F;
    public final int j;
    public final int k;
    public final d.a l;
    public final e.j.a.a.v0.j m;
    public final e.j.a.a.v0.l n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final f0 r;
    public final boolean s;
    public final h t;
    public final List<Format> u;
    public final DrmInitData v;
    public final g w;
    public final b x;
    public final v y;
    public g z;

    public j(h hVar, e.j.a.a.v0.j jVar, e.j.a.a.v0.l lVar, e.j.a.a.v0.l lVar2, d.a aVar, List<Format> list, int i2, Object obj, long j, long j2, long j3, int i3, boolean z, boolean z2, f0 f0Var, j jVar2, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(a(jVar, bArr, bArr2), lVar, aVar.f10217b, i2, obj, j, j2, j3);
        this.k = i3;
        this.n = lVar2;
        this.l = aVar;
        this.p = z2;
        this.r = f0Var;
        boolean z3 = true;
        this.o = bArr != null;
        this.q = z;
        this.t = hVar;
        this.u = list;
        this.v = drmInitData;
        g gVar = null;
        if (jVar2 != null) {
            this.x = jVar2.x;
            this.y = jVar2.y;
            if (jVar2.l == aVar && jVar2.F) {
                z3 = false;
            }
            this.s = z3;
            if (jVar2.k == i3 && !this.s) {
                gVar = jVar2.z;
            }
        } else {
            this.x = new b();
            this.y = new v(10);
            this.s = false;
        }
        this.w = gVar;
        this.m = jVar;
        this.j = G.getAndIncrement();
    }

    public void a(n nVar) {
        this.A = nVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void b() {
        this.E = true;
    }

    @Override // e.j.a.a.r0.i0.l
    public boolean h() {
        return this.F;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:15:0x0037, B:17:0x003f, B:22:0x0060, B:19:0x0046, B:21:0x004a), top: B:28:0x0037 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() throws java.io.IOException, java.lang.InterruptedException {
        /*
            r8 = this;
            boolean r0 = r8.o
            r1 = 0
            if (r0 == 0) goto L_0x000d
            e.j.a.a.v0.l r0 = r8.f9922a
            int r2 = r8.C
            if (r2 == 0) goto L_0x0016
            r2 = 1
            goto L_0x0017
        L_0x000d:
            e.j.a.a.v0.l r0 = r8.f9922a
            int r2 = r8.C
            long r2 = (long) r2
            e.j.a.a.v0.l r0 = r0.a(r2)
        L_0x0016:
            r2 = 0
        L_0x0017:
            boolean r3 = r8.p
            if (r3 != 0) goto L_0x0021
            e.j.a.a.w0.f0 r3 = r8.r
            r3.e()
            goto L_0x0037
        L_0x0021:
            e.j.a.a.w0.f0 r3 = r8.r
            long r3 = r3.a()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0037
            e.j.a.a.w0.f0 r3 = r8.r
            long r4 = r8.f9927f
            r3.c(r4)
        L_0x0037:
            e.j.a.a.v0.y r3 = r8.f9929h     // Catch: all -> 0x0072
            e.j.a.a.m0.d r0 = r8.a(r3, r0)     // Catch: all -> 0x0072
            if (r2 == 0) goto L_0x0044
            int r2 = r8.C     // Catch: all -> 0x0072
            r0.c(r2)     // Catch: all -> 0x0072
        L_0x0044:
            if (r1 != 0) goto L_0x0060
            boolean r1 = r8.E     // Catch: all -> 0x0052
            if (r1 != 0) goto L_0x0060
            e.j.a.a.m0.g r1 = r8.z     // Catch: all -> 0x0052
            r2 = 0
            int r1 = r1.a(r0, r2)     // Catch: all -> 0x0052
            goto L_0x0044
        L_0x0052:
            r1 = move-exception
            long r2 = r0.getPosition()     // Catch: all -> 0x0072
            e.j.a.a.v0.l r0 = r8.f9922a     // Catch: all -> 0x0072
            long r4 = r0.f10753d     // Catch: all -> 0x0072
            long r2 = r2 - r4
            int r0 = (int) r2     // Catch: all -> 0x0072
            r8.C = r0     // Catch: all -> 0x0072
            throw r1     // Catch: all -> 0x0072
        L_0x0060:
            long r0 = r0.getPosition()     // Catch: all -> 0x0072
            e.j.a.a.v0.l r2 = r8.f9922a     // Catch: all -> 0x0072
            long r2 = r2.f10753d     // Catch: all -> 0x0072
            long r0 = r0 - r2
            int r1 = (int) r0     // Catch: all -> 0x0072
            r8.C = r1     // Catch: all -> 0x0072
            e.j.a.a.v0.y r0 = r8.f9929h
            e.j.a.a.w0.i0.a(r0)
            return
        L_0x0072:
            r0 = move-exception
            e.j.a.a.v0.y r1 = r8.f9929h
            e.j.a.a.w0.i0.a(r1)
            goto L_0x007a
        L_0x0079:
            throw r0
        L_0x007a:
            goto L_0x0079
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.r0.k0.j.i():void");
    }

    /* JADX WARN: Finally extract failed */
    public final void j() throws IOException, InterruptedException {
        e.j.a.a.v0.l lVar;
        if (!this.D && (lVar = this.n) != null) {
            try {
                e.j.a.a.m0.d a2 = a(this.m, lVar.a(this.B));
                int i2 = 0;
                while (i2 == 0 && !this.E) {
                    i2 = this.z.a(a2, (n) null);
                }
                this.B = (int) (a2.getPosition() - this.n.f10753d);
                i0.a(this.m);
                this.D = true;
            } catch (Throwable th) {
                i0.a(this.m);
                throw th;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException, InterruptedException {
        j();
        if (!this.E) {
            if (!this.q) {
                i();
            }
            this.F = true;
        }
    }

    public final e.j.a.a.m0.d a(e.j.a.a.v0.j jVar, e.j.a.a.v0.l lVar) throws IOException, InterruptedException {
        long j;
        e.j.a.a.m0.d dVar = new e.j.a.a.m0.d(jVar, lVar.f10753d, jVar.a(lVar));
        if (this.z != null) {
            return dVar;
        }
        long a2 = a(dVar);
        dVar.c();
        Pair<g, Boolean> a3 = this.t.a(this.w, lVar.f10750a, this.f9924c, this.u, this.v, this.r, jVar.a(), dVar);
        this.z = (g) a3.first;
        boolean z = true;
        boolean z2 = this.z == this.w;
        if (((Boolean) a3.second).booleanValue()) {
            n nVar = this.A;
            if (a2 != -9223372036854775807L) {
                j = this.r.b(a2);
            } else {
                j = this.f9927f;
            }
            nVar.e(j);
        }
        if (!z2 || this.n == null) {
            z = false;
        }
        this.D = z;
        this.A.a(this.j, this.s, z2);
        if (z2) {
            return dVar;
        }
        this.z.a(this.A);
        return dVar;
    }

    public final long a(h hVar) throws IOException, InterruptedException {
        hVar.c();
        try {
            hVar.a(this.y.f10906a, 0, 10);
            this.y.c(10);
        } catch (EOFException unused) {
        }
        if (this.y.x() != b.f9803b) {
            return -9223372036854775807L;
        }
        this.y.f(3);
        int t = this.y.t();
        int i2 = t + 10;
        if (i2 > this.y.b()) {
            v vVar = this.y;
            byte[] bArr = vVar.f10906a;
            vVar.c(i2);
            System.arraycopy(bArr, 0, this.y.f10906a, 0, 10);
        }
        hVar.a(this.y.f10906a, 10, t);
        Metadata a2 = this.x.a(this.y.f10906a, t);
        if (a2 == null) {
            return -9223372036854775807L;
        }
        int n = a2.n();
        for (int i3 = 0; i3 < n; i3++) {
            Metadata.Entry a3 = a2.a(i3);
            if (a3 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a3;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f2474c)) {
                    System.arraycopy(privFrame.f2475d, 0, this.y.f10906a, 0, 8);
                    this.y.c(8);
                    return this.y.q() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static e.j.a.a.v0.j a(e.j.a.a.v0.j jVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new c(jVar, bArr, bArr2) : jVar;
    }
}
