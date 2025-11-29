package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.y;
import java.io.IOException;

/* compiled from: ClippingMediaPeriod.java */
/* loaded from: classes.dex */
public final class d implements r, r.a {
    public final r o0;
    private r.a p0;
    private a[] q0 = new a[0];
    private long r0;
    long s0;
    long t0;

    /* compiled from: ClippingMediaPeriod.java */
    /* loaded from: classes.dex */
    private final class a implements x {
        public final x o0;
        private boolean p0;

        public a(x xVar) {
            this.o0 = xVar;
        }

        @Override // com.google.android.exoplayer2.source.x
        public void a() throws IOException {
            this.o0.a();
        }

        public void b() {
            this.p0 = false;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int d(long j) {
            if (d.this.a()) {
                return -3;
            }
            return this.o0.d(j);
        }

        @Override // com.google.android.exoplayer2.source.x
        public boolean isReady() {
            return !d.this.a() && this.o0.isReady();
        }

        @Override // com.google.android.exoplayer2.source.x
        public int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (d.this.a()) {
                return -3;
            }
            if (this.p0) {
                decoderInputBuffer.e(4);
                return -4;
            }
            int a2 = this.o0.a(lVar, decoderInputBuffer, z);
            if (a2 == -5) {
                Format format = lVar.f4947a;
                if (!(format.J0 == 0 && format.K0 == 0)) {
                    int i = 0;
                    int i2 = d.this.s0 != 0 ? 0 : format.J0;
                    if (d.this.t0 == Long.MIN_VALUE) {
                        i = format.K0;
                    }
                    lVar.f4947a = format.a(i2, i);
                }
                return -5;
            }
            long j = d.this.t0;
            if (j == Long.MIN_VALUE || ((a2 != -4 || decoderInputBuffer.r0 < j) && (a2 != -3 || d.this.f() != Long.MIN_VALUE))) {
                return a2;
            }
            decoderInputBuffer.b();
            decoderInputBuffer.e(4);
            this.p0 = true;
            return -4;
        }
    }

    public d(r rVar, boolean z, long j, long j2) {
        this.o0 = rVar;
        this.r0 = z ? j : C.f4435b;
        this.s0 = j;
        this.t0 = j2;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long b() {
        long b2 = this.o0.b();
        if (b2 != Long.MIN_VALUE) {
            long j = this.t0;
            if (j == Long.MIN_VALUE || b2 < j) {
                return b2;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void c() throws IOException {
        this.o0.c();
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        if (a()) {
            long j = this.r0;
            this.r0 = C.f4435b;
            long d2 = d();
            return d2 != C.f4435b ? d2 : j;
        }
        long d3 = this.o0.d();
        if (d3 == C.f4435b) {
            return C.f4435b;
        }
        boolean z = true;
        com.google.android.exoplayer2.util.a.b(d3 >= this.s0);
        long j2 = this.t0;
        if (j2 != Long.MIN_VALUE && d3 > j2) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.b(z);
        return d3;
    }

    @Override // com.google.android.exoplayer2.source.r
    public TrackGroupArray e() {
        return this.o0.e();
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public long f() {
        long f = this.o0.f();
        if (f != Long.MIN_VALUE) {
            long j = this.t0;
            if (j == Long.MIN_VALUE || f < j) {
                return f;
            }
        }
        return Long.MIN_VALUE;
    }

    public void a(long j, long j2) {
        this.s0 = j;
        this.t0 = j2;
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public void c(long j) {
        this.o0.c(j);
    }

    @Override // com.google.android.exoplayer2.source.r, com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        return this.o0.b(j);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(r.a aVar, long j) {
        this.p0 = aVar;
        this.o0.a(this, j);
    }

    /* renamed from: b */
    public void a(r rVar) {
        this.p0.a((r.a) this);
    }

    private y b(long j, y yVar) {
        long b2 = b0.b(yVar.f5724a, 0L, j - this.s0);
        long j2 = yVar.f5725b;
        long j3 = this.t0;
        long b3 = b0.b(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (b2 == yVar.f5724a && b3 == yVar.f5725b) ? yVar : new y(b2, b3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L_0x0065;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // com.google.android.exoplayer2.source.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(com.google.android.exoplayer2.trackselection.f[] r13, boolean[] r14, com.google.android.exoplayer2.source.x[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.d$a[] r2 = new com.google.android.exoplayer2.source.d.a[r2]
            r0.q0 = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.x[] r9 = new com.google.android.exoplayer2.source.x[r2]
            r10 = 0
            r2 = 0
        L_0x000c:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L_0x0025
            com.google.android.exoplayer2.source.d$a[] r3 = r0.q0
            r4 = r1[r2]
            com.google.android.exoplayer2.source.d$a r4 = (com.google.android.exoplayer2.source.d.a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L_0x0020
            r3 = r3[r2]
            com.google.android.exoplayer2.source.x r11 = r3.o0
        L_0x0020:
            r9[r2] = r11
            int r2 = r2 + 1
            goto L_0x000c
        L_0x0025:
            com.google.android.exoplayer2.source.r r2 = r0.o0
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.a(r3, r4, r5, r6, r7)
            boolean r4 = r12.a()
            if (r4 == 0) goto L_0x0047
            long r4 = r0.s0
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0047
            r6 = r13
            boolean r4 = a(r4, r13)
            if (r4 == 0) goto L_0x0047
            r4 = r2
            goto L_0x004c
        L_0x0047:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x004c:
            r0.r0 = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L_0x0067
            long r4 = r0.s0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0065
            long r4 = r0.t0
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0067
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0065
            goto L_0x0067
        L_0x0065:
            r4 = 0
            goto L_0x0068
        L_0x0067:
            r4 = 1
        L_0x0068:
            com.google.android.exoplayer2.util.a.b(r4)
        L_0x006b:
            int r4 = r1.length
            if (r10 >= r4) goto L_0x0099
            r4 = r9[r10]
            if (r4 != 0) goto L_0x0077
            com.google.android.exoplayer2.source.d$a[] r4 = r0.q0
            r4[r10] = r11
            goto L_0x0090
        L_0x0077:
            r4 = r1[r10]
            if (r4 == 0) goto L_0x0085
            com.google.android.exoplayer2.source.d$a[] r4 = r0.q0
            r4 = r4[r10]
            com.google.android.exoplayer2.source.x r4 = r4.o0
            r5 = r9[r10]
            if (r4 == r5) goto L_0x0090
        L_0x0085:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.q0
            com.google.android.exoplayer2.source.d$a r5 = new com.google.android.exoplayer2.source.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L_0x0090:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.q0
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L_0x006b
        L_0x0099:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.d.a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, boolean z) {
        this.o0.a(j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L_0x0035;
     */
    @Override // com.google.android.exoplayer2.source.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.r0 = r0
            com.google.android.exoplayer2.source.d$a[] r0 = r6.q0
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x000c:
            if (r3 >= r1) goto L_0x0018
            r4 = r0[r3]
            if (r4 == 0) goto L_0x0015
            r4.b()
        L_0x0015:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0018:
            com.google.android.exoplayer2.source.r r0 = r6.o0
            long r0 = r0.a(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0034
            long r7 = r6.s0
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x0035
            long r7 = r6.t0
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0034
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            com.google.android.exoplayer2.util.a.b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.d.a(long):long");
    }

    @Override // com.google.android.exoplayer2.source.r
    public long a(long j, y yVar) {
        long j2 = this.s0;
        if (j == j2) {
            return j2;
        }
        return this.o0.a(j, b(j, yVar));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.r.a
    public void a(r rVar) {
        this.p0.a((r) this);
    }

    boolean a() {
        return this.r0 != C.f4435b;
    }

    private static boolean a(long j, f[] fVarArr) {
        if (j != 0) {
            for (f fVar : fVarArr) {
                if (!(fVar == null || n.k(fVar.f().t0))) {
                    return true;
                }
            }
        }
        return false;
    }
}
