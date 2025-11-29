package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.upstream.b;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends e<Void> {
    private final boolean A0;
    private final boolean B0;
    private final ArrayList<d> C0;
    private final a0.c D0;
    @Nullable
    private Object E0;
    private a F0;
    private IllegalClippingException G0;
    private long H0;
    private long I0;
    private final s w0;
    private final long x0;
    private final long y0;
    private final boolean z0;

    /* loaded from: classes.dex */
    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + a(i));
            this.reason = i;
        }

        private static String a(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public ClippingMediaSource(s sVar, long j, long j2) {
        this(sVar, j, j2, true, false, false);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void c() {
        super.c();
        this.G0 = null;
        this.F0 = null;
    }

    @Deprecated
    public ClippingMediaSource(s sVar, long j, long j2, boolean z) {
        this(sVar, j, j2, z, false, false);
    }

    public ClippingMediaSource(s sVar, long j) {
        this(sVar, 0L, j, true, false, true);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        super.a(gVar, z);
        a((ClippingMediaSource) null, this.w0);
    }

    public ClippingMediaSource(s sVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        com.google.android.exoplayer2.util.a.a(j >= 0);
        this.w0 = (s) com.google.android.exoplayer2.util.a.a(sVar);
        this.x0 = j;
        this.y0 = j2;
        this.z0 = z;
        this.A0 = z2;
        this.B0 = z3;
        this.C0 = new ArrayList<>();
        this.D0 = new a0.c();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.s
    public void a() throws IOException {
        IllegalClippingException illegalClippingException = this.G0;
        if (illegalClippingException == null) {
            super.a();
            return;
        }
        throw illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, b bVar) {
        d dVar = new d(this.w0.a(aVar, bVar), this.z0, this.H0, this.I0);
        this.C0.add(dVar);
        return dVar;
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        com.google.android.exoplayer2.util.a.b(this.C0.remove(rVar));
        this.w0.a(((d) rVar).o0);
        if (this.C0.isEmpty() && !this.A0) {
            a(this.F0.f5280b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends p {

        /* renamed from: c  reason: collision with root package name */
        private final long f5059c;

        /* renamed from: d  reason: collision with root package name */
        private final long f5060d;
        private final long e;
        private final boolean f;

        /* JADX WARN: Code restructure failed: missing block: B:33:0x006e, code lost:
            if (r13 == r10) goto L_0x0072;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public a(com.google.android.exoplayer2.a0 r10, long r11, long r13) throws com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException {
            /*
                r9 = this;
                r9.<init>(r10)
                int r0 = r10.a()
                r1 = 1
                r2 = 0
                if (r0 != r1) goto L_0x0075
                com.google.android.exoplayer2.a0$c r0 = new com.google.android.exoplayer2.a0$c
                r0.<init>()
                com.google.android.exoplayer2.a0$c r10 = r10.a(r2, r0, r2)
                r3 = 0
                long r11 = java.lang.Math.max(r3, r11)
                r5 = -9223372036854775808
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 != 0) goto L_0x0023
                long r13 = r10.i
                goto L_0x0027
            L_0x0023:
                long r13 = java.lang.Math.max(r3, r13)
            L_0x0027:
                long r5 = r10.i
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r0 == 0) goto L_0x0052
                int r0 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r0 <= 0) goto L_0x0037
                r13 = r5
            L_0x0037:
                int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
                if (r0 == 0) goto L_0x0046
                boolean r0 = r10.f4451d
                if (r0 == 0) goto L_0x0040
                goto L_0x0046
            L_0x0040:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r10 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r10.<init>(r1)
                throw r10
            L_0x0046:
                int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r0 > 0) goto L_0x004b
                goto L_0x0052
            L_0x004b:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r10 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r11 = 2
                r10.<init>(r11)
                throw r10
            L_0x0052:
                r9.f5059c = r11
                r9.f5060d = r13
                int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
                if (r0 != 0) goto L_0x005c
                r11 = r7
                goto L_0x005e
            L_0x005c:
                long r11 = r13 - r11
            L_0x005e:
                r9.e = r11
                boolean r11 = r10.e
                if (r11 == 0) goto L_0x0071
                if (r0 == 0) goto L_0x0072
                long r10 = r10.i
                int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
                if (r12 == 0) goto L_0x0071
                int r12 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r12 != 0) goto L_0x0071
                goto L_0x0072
            L_0x0071:
                r1 = 0
            L_0x0072:
                r9.f = r1
                return
            L_0x0075:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r10 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r10.<init>(r2)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaSource.a.<init>(com.google.android.exoplayer2.a0, long, long):void");
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public a0.c a(int i, a0.c cVar, boolean z, long j) {
            this.f5280b.a(0, cVar, z, 0L);
            long j2 = cVar.j;
            long j3 = this.f5059c;
            cVar.j = j2 + j3;
            cVar.i = this.e;
            cVar.e = this.f;
            long j4 = cVar.h;
            if (j4 != C.f4435b) {
                cVar.h = Math.max(j4, j3);
                long j5 = this.f5060d;
                cVar.h = j5 == C.f4435b ? cVar.h : Math.min(cVar.h, j5);
                cVar.h -= this.f5059c;
            }
            long b2 = C.b(this.f5059c);
            long j6 = cVar.f4449b;
            if (j6 != C.f4435b) {
                cVar.f4449b = j6 + b2;
            }
            long j7 = cVar.f4450c;
            if (j7 != C.f4435b) {
                cVar.f4450c = j7 + b2;
            }
            return cVar;
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public a0.b a(int i, a0.b bVar, boolean z) {
            this.f5280b.a(0, bVar, z);
            long f = bVar.f() - this.f5059c;
            long j = this.e;
            return bVar.a(bVar.f4444a, bVar.f4445b, 0, j == C.f4435b ? -9223372036854775807L : j - f, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Void r1, s sVar, a0 a0Var, @Nullable Object obj) {
        if (this.G0 == null) {
            this.E0 = obj;
            a(a0Var);
        }
    }

    private void a(a0 a0Var) {
        long j;
        a0Var.a(0, this.D0);
        long f = this.D0.f();
        long j2 = Long.MIN_VALUE;
        if (this.F0 == null || this.C0.isEmpty() || this.A0) {
            long j3 = this.x0;
            long j4 = this.y0;
            if (this.B0) {
                long b2 = this.D0.b();
                j3 += b2;
                j4 += b2;
            }
            this.H0 = f + j3;
            if (this.y0 != Long.MIN_VALUE) {
                j2 = f + j4;
            }
            this.I0 = j2;
            int size = this.C0.size();
            for (int i = 0; i < size; i++) {
                this.C0.get(i).a(this.H0, this.I0);
            }
            j = j3;
            j2 = j4;
        } else {
            j = this.H0 - f;
            if (this.y0 != Long.MIN_VALUE) {
                j2 = this.I0 - f;
            }
        }
        try {
            this.F0 = new a(a0Var, j, j2);
            a(this.F0, this.E0);
        } catch (IllegalClippingException e) {
            this.G0 = e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long a(Void r7, long j) {
        if (j == C.f4435b) {
            return C.f4435b;
        }
        long b2 = C.b(this.x0);
        long max = Math.max(0L, j - b2);
        long j2 = this.y0;
        return j2 != Long.MIN_VALUE ? Math.min(C.b(j2) - b2, max) : max;
    }
}
