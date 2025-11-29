package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.d */
/* loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2728a {

    /* renamed from: a */
    public final MediaPeriod f17971a;

    /* renamed from: b */
    long f17972b;

    /* renamed from: c */
    long f17973c;

    /* renamed from: d */
    private MediaPeriod.AbstractC2728a f17974d;

    /* renamed from: e */
    private C2658a[] f17975e = new C2658a[0];

    /* renamed from: f */
    private long f17976f;

    public ClippingMediaPeriod(MediaPeriod rVar, boolean z, long j, long j2) {
        this.f17971a = rVar;
        this.f17976f = z ? j : C2423C.f15137b;
        this.f17972b = j;
        this.f17973c = j2;
    }

    /* renamed from: a */
    public void m24674a(long j, long j2) {
        this.f17972b = j;
        this.f17973c = j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        this.f17974d = aVar;
        this.f17971a.mo24010a(this, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
        this.f17971a.mo24003i_();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f17971a.mo24007b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L_0x0065;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo24008a(com.google.android.exoplayer2.trackselection.TrackSelection[] r13, boolean[] r14, com.google.android.exoplayer2.source.SampleStream[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.d$a[] r2 = new com.google.android.exoplayer2.source.ClippingMediaPeriod.C2658a[r2]
            r0.f17975e = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.x[] r9 = new com.google.android.exoplayer2.source.SampleStream[r2]
            r10 = 0
            r2 = 0
        L_0x000c:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L_0x0025
            com.google.android.exoplayer2.source.d$a[] r3 = r0.f17975e
            r4 = r1[r2]
            com.google.android.exoplayer2.source.d$a r4 = (com.google.android.exoplayer2.source.ClippingMediaPeriod.C2658a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L_0x0020
            r3 = r3[r2]
            com.google.android.exoplayer2.source.x r11 = r3.f17977a
        L_0x0020:
            r9[r2] = r11
            int r2 = r2 + 1
            goto L_0x000c
        L_0x0025:
            com.google.android.exoplayer2.source.r r2 = r0.f17971a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.mo24008a(r3, r4, r5, r6, r7)
            boolean r4 = r12.m24670f()
            if (r4 == 0) goto L_0x0047
            long r4 = r0.f17972b
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0047
            r6 = r13
            boolean r4 = m24673a(r4, r13)
            if (r4 == 0) goto L_0x0047
            r4 = r2
            goto L_0x004c
        L_0x0047:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x004c:
            r0.f17976f = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L_0x0067
            long r4 = r0.f17972b
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0065
            long r4 = r0.f17973c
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
            com.google.android.exoplayer2.util.Assertions.m22985b(r4)
        L_0x006b:
            int r4 = r1.length
            if (r10 >= r4) goto L_0x0099
            r4 = r9[r10]
            if (r4 != 0) goto L_0x0077
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f17975e
            r4[r10] = r11
            goto L_0x0090
        L_0x0077:
            r4 = r1[r10]
            if (r4 == 0) goto L_0x0085
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f17975e
            r4 = r4[r10]
            com.google.android.exoplayer2.source.x r4 = r4.f17977a
            r5 = r9[r10]
            if (r4 == r5) goto L_0x0090
        L_0x0085:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f17975e
            com.google.android.exoplayer2.source.d$a r5 = new com.google.android.exoplayer2.source.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L_0x0090:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f17975e
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L_0x006b
        L_0x0099:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo24008a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
        this.f17971a.mo24011a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
        this.f17971a.mo23931a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (m24670f()) {
            long j = this.f17976f;
            this.f17976f = C2423C.f15137b;
            long c = mo24004c();
            return c != C2423C.f15137b ? c : j;
        }
        long c2 = this.f17971a.mo24004c();
        if (c2 == C2423C.f15137b) {
            return C2423C.f15137b;
        }
        boolean z = true;
        Assertions.m22985b(c2 >= this.f17972b);
        long j2 = this.f17973c;
        if (j2 != Long.MIN_VALUE && c2 > j2) {
            z = false;
        }
        Assertions.m22985b(z);
        return c2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        long d = this.f17971a.mo23929d();
        if (d != Long.MIN_VALUE) {
            long j = this.f17973c;
            if (j == Long.MIN_VALUE || d < j) {
                return d;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L_0x0035;
     */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo24006b(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f17976f = r0
            com.google.android.exoplayer2.source.d$a[] r0 = r6.f17975e
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x000c:
            if (r3 >= r1) goto L_0x0018
            r4 = r0[r3]
            if (r4 == 0) goto L_0x0015
            r4.m24669a()
        L_0x0015:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0018:
            com.google.android.exoplayer2.source.r r0 = r6.f17971a
            long r0 = r0.mo24006b(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0034
            long r7 = r6.f17972b
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x0035
            long r7 = r6.f17973c
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0034
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            com.google.android.exoplayer2.util.Assertions.m22985b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo24006b(long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        long j2 = this.f17972b;
        if (j == j2) {
            return j2;
        }
        return this.f17971a.mo24012a(j, m24672b(j, aaVar));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        long e = this.f17971a.mo23928e();
        if (e != Long.MIN_VALUE) {
            long j = this.f17973c;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        return this.f17971a.mo23930c(j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2728a
    /* renamed from: a */
    public void mo24009a(MediaPeriod rVar) {
        this.f17974d.mo24009a((MediaPeriod) this);
    }

    /* renamed from: b */
    public void mo23927a(MediaPeriod rVar) {
        this.f17974d.mo23927a((MediaPeriod.AbstractC2728a) this);
    }

    /* renamed from: f */
    boolean m24670f() {
        return this.f17976f != C2423C.f15137b;
    }

    /* renamed from: b */
    private SeekParameters m24672b(long j, SeekParameters aaVar) {
        long a = C2855ab.m22971a(aaVar.f15284f, 0L, j - this.f17972b);
        long j2 = aaVar.f15285g;
        long j3 = this.f17973c;
        long a2 = C2855ab.m22971a(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (a == aaVar.f15284f && a2 == aaVar.f15285g) ? aaVar : new SeekParameters(a, a2);
    }

    /* renamed from: a */
    private static boolean m24673a(long j, TrackSelection[] fVarArr) {
        if (j != 0) {
            for (TrackSelection fVar : fVarArr) {
                if (!(fVar == null || MimeTypes.m22833a(fVar.mo23485h().f15213h))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: ClippingMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.d$a */
    /* loaded from: classes.dex */
    private final class C2658a implements SampleStream {

        /* renamed from: a */
        public final SampleStream f17977a;

        /* renamed from: c */
        private boolean f17979c;

        public C2658a(SampleStream xVar) {
            this.f17977a = xVar;
        }

        /* renamed from: a */
        public void m24669a() {
            this.f17979c = false;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo23933b() {
            return !ClippingMediaPeriod.this.m24670f() && this.f17977a.mo23933b();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo23932c() throws IOException {
            this.f17977a.mo23932c();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ClippingMediaPeriod.this.m24670f()) {
                return -3;
            }
            if (this.f17979c) {
                decoderInputBuffer.m25991d_(4);
                return -4;
            }
            int a = this.f17977a.mo23935a(mVar, decoderInputBuffer, z);
            if (a == -5) {
                Format format = mVar.f17333a;
                if (!(format.f15229x == 0 && format.f15230y == 0)) {
                    int i = 0;
                    int i2 = ClippingMediaPeriod.this.f17972b != 0 ? 0 : format.f15229x;
                    if (ClippingMediaPeriod.this.f17973c == Long.MIN_VALUE) {
                        i = format.f15230y;
                    }
                    mVar.f17333a = format.m26379a(i2, i);
                }
                return -5;
            } else if (ClippingMediaPeriod.this.f17973c == Long.MIN_VALUE || ((a != -4 || decoderInputBuffer.f15696f < ClippingMediaPeriod.this.f17973c) && (a != -3 || ClippingMediaPeriod.this.mo23929d() != Long.MIN_VALUE))) {
                return a;
            } else {
                decoderInputBuffer.mo23761a();
                decoderInputBuffer.m25991d_(4);
                this.f17979c = true;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo23934a_(long j) {
            if (ClippingMediaPeriod.this.m24670f()) {
                return -3;
            }
            return this.f17977a.mo23934a_(j);
        }
    }
}
