package com.google.android.exoplayer2.source.hls;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.a;
import com.google.android.exoplayer2.source.d0.l;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HlsMediaChunk.java */
/* loaded from: classes.dex */
public final class i extends l {
    private static final String F = "com.apple.streaming.transportStreamTimestamp";
    private static final AtomicInteger G = new AtomicInteger();
    private int A;
    private boolean B;
    private boolean C;
    private volatile boolean D;
    private volatile boolean E;
    public final int j;
    public final int k;
    public final b.a l;
    private final h m;
    private final DataSpec n;
    private final boolean o = this.h instanceof a;
    private final boolean p;
    private final boolean q;
    private final y r;
    private final boolean s;
    private final e t;
    private final boolean u;
    private final boolean v;
    private final a w;
    private final q x;
    private m y;
    private int z;

    public i(g gVar, h hVar, DataSpec dataSpec, DataSpec dataSpec2, b.a aVar, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z, boolean z2, y yVar, i iVar, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(a(hVar, bArr, bArr2), dataSpec, aVar.f5255b, i, obj, j, j2, j3);
        e eVar;
        DataSpec dataSpec3;
        q qVar;
        this.k = i2;
        this.n = dataSpec2;
        this.l = aVar;
        this.p = z2;
        this.r = yVar;
        this.q = z;
        boolean z3 = true;
        if (iVar != null) {
            this.s = iVar.l != aVar;
            eVar = (iVar.k != i2 || this.s) ? null : iVar.t;
            dataSpec3 = dataSpec;
        } else {
            this.s = false;
            dataSpec3 = dataSpec;
            eVar = null;
        }
        Pair<e, Boolean> a2 = gVar.a(eVar, dataSpec3.f5500a, this.f5096c, list, drmInitData, yVar);
        this.t = (e) a2.first;
        this.u = ((Boolean) a2.second).booleanValue();
        this.v = this.t == eVar;
        this.C = (!this.v || dataSpec2 == null) ? false : z3;
        if (!this.u) {
            this.w = null;
            this.x = null;
        } else if (iVar == null || (qVar = iVar.x) == null) {
            this.w = new a();
            this.x = new q(10);
        } else {
            this.w = iVar.w;
            this.x = qVar;
        }
        this.m = hVar;
        this.j = G.getAndIncrement();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g() throws java.io.IOException, java.lang.InterruptedException {
        /*
            r13 = this;
            boolean r0 = r13.o
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000e
            com.google.android.exoplayer2.upstream.DataSpec r0 = r13.f5094a
            int r3 = r13.A
            if (r3 == 0) goto L_0x0017
            r3 = 1
            goto L_0x0018
        L_0x000e:
            com.google.android.exoplayer2.upstream.DataSpec r0 = r13.f5094a
            int r3 = r13.A
            long r3 = (long) r3
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.a(r3)
        L_0x0017:
            r3 = 0
        L_0x0018:
            boolean r4 = r13.p
            if (r4 != 0) goto L_0x0022
            com.google.android.exoplayer2.util.y r4 = r13.r
            r4.e()
            goto L_0x0038
        L_0x0022:
            com.google.android.exoplayer2.util.y r4 = r13.r
            long r4 = r4.a()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x0038
            com.google.android.exoplayer2.util.y r4 = r13.r
            long r5 = r13.f
            r4.c(r5)
        L_0x0038:
            com.google.android.exoplayer2.e0.b r4 = new com.google.android.exoplayer2.e0.b     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.upstream.h r8 = r13.h     // Catch: all -> 0x00a2
            long r9 = r0.f5502c     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.upstream.h r5 = r13.h     // Catch: all -> 0x00a2
            long r11 = r5.a(r0)     // Catch: all -> 0x00a2
            r7 = r4
            r7.<init>(r8, r9, r11)     // Catch: all -> 0x00a2
            boolean r0 = r13.u     // Catch: all -> 0x00a2
            if (r0 == 0) goto L_0x006d
            boolean r0 = r13.B     // Catch: all -> 0x00a2
            if (r0 != 0) goto L_0x006d
            long r5 = r13.a(r4)     // Catch: all -> 0x00a2
            r13.B = r1     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.source.hls.m r0 = r13.y     // Catch: all -> 0x00a2
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x0068
            com.google.android.exoplayer2.util.y r1 = r13.r     // Catch: all -> 0x00a2
            long r5 = r1.b(r5)     // Catch: all -> 0x00a2
            goto L_0x006a
        L_0x0068:
            long r5 = r13.f     // Catch: all -> 0x00a2
        L_0x006a:
            r0.d(r5)     // Catch: all -> 0x00a2
        L_0x006d:
            if (r3 == 0) goto L_0x0074
            int r0 = r13.A     // Catch: all -> 0x00a2
            r4.c(r0)     // Catch: all -> 0x00a2
        L_0x0074:
            if (r2 != 0) goto L_0x0090
            boolean r0 = r13.D     // Catch: all -> 0x0082
            if (r0 != 0) goto L_0x0090
            com.google.android.exoplayer2.e0.e r0 = r13.t     // Catch: all -> 0x0082
            r1 = 0
            int r2 = r0.a(r4, r1)     // Catch: all -> 0x0082
            goto L_0x0074
        L_0x0082:
            r0 = move-exception
            long r1 = r4.getPosition()     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.upstream.DataSpec r3 = r13.f5094a     // Catch: all -> 0x00a2
            long r3 = r3.f5502c     // Catch: all -> 0x00a2
            long r1 = r1 - r3
            int r2 = (int) r1     // Catch: all -> 0x00a2
            r13.A = r2     // Catch: all -> 0x00a2
            throw r0     // Catch: all -> 0x00a2
        L_0x0090:
            long r0 = r4.getPosition()     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.upstream.DataSpec r2 = r13.f5094a     // Catch: all -> 0x00a2
            long r2 = r2.f5502c     // Catch: all -> 0x00a2
            long r0 = r0 - r2
            int r1 = (int) r0     // Catch: all -> 0x00a2
            r13.A = r1     // Catch: all -> 0x00a2
            com.google.android.exoplayer2.upstream.h r0 = r13.h
            com.google.android.exoplayer2.util.b0.a(r0)
            return
        L_0x00a2:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.h r1 = r13.h
            com.google.android.exoplayer2.util.b0.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.i.g():void");
    }

    /* JADX WARN: Finally extract failed */
    private void h() throws IOException, InterruptedException {
        DataSpec dataSpec;
        if (!this.C && (dataSpec = this.n) != null) {
            DataSpec a2 = dataSpec.a(this.z);
            try {
                com.google.android.exoplayer2.e0.b bVar = new com.google.android.exoplayer2.e0.b(this.m, a2.f5502c, this.m.a(a2));
                int i = 0;
                while (i == 0 && !this.D) {
                    i = this.t.a(bVar, (com.google.android.exoplayer2.e0.l) null);
                }
                this.z = (int) (bVar.getPosition() - this.n.f5502c);
                b0.a(this.m);
                this.C = true;
            } catch (Throwable th) {
                b0.a(this.m);
                throw th;
            }
        }
    }

    public void a(m mVar) {
        this.y = mVar;
        mVar.a(this.j, this.s, this.v);
        if (!this.v) {
            this.t.a(mVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void b() {
        this.D = true;
    }

    @Override // com.google.android.exoplayer2.source.d0.c
    public long c() {
        return this.A;
    }

    @Override // com.google.android.exoplayer2.source.d0.l
    public boolean f() {
        return this.E;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public void a() throws IOException, InterruptedException {
        h();
        if (!this.D) {
            if (!this.q) {
                g();
            }
            this.E = true;
        }
    }

    private long a(f fVar) throws IOException, InterruptedException {
        Metadata a2;
        fVar.c();
        if (!fVar.b(this.x.f5683a, 0, 10, true)) {
            return C.f4435b;
        }
        this.x.c(10);
        if (this.x.A() != a.f4966d) {
            return C.f4435b;
        }
        this.x.f(3);
        int w = this.x.w();
        int i = w + 10;
        if (i > this.x.b()) {
            q qVar = this.x;
            byte[] bArr = qVar.f5683a;
            qVar.c(i);
            System.arraycopy(bArr, 0, this.x.f5683a, 0, 10);
        }
        if (!fVar.b(this.x.f5683a, 10, w, true) || (a2 = this.w.a(this.x.f5683a, w)) == null) {
            return C.f4435b;
        }
        int a3 = a2.a();
        for (int i2 = 0; i2 < a3; i2++) {
            Metadata.Entry a4 = a2.a(i2);
            if (a4 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a4;
                if (F.equals(privFrame.p0)) {
                    System.arraycopy(privFrame.q0, 0, this.x.f5683a, 0, 8);
                    this.x.c(8);
                    return this.x.t() & 8589934591L;
                }
            }
        }
        return C.f4435b;
    }

    private static h a(h hVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new a(hVar, bArr, bArr2) : hVar;
    }
}
