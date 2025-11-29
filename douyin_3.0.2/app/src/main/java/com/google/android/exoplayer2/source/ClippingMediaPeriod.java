package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.d */
/* loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC2366a {

    /* renamed from: a */
    public final MediaPeriod f15945a;

    /* renamed from: b */
    long f15946b;

    /* renamed from: c */
    long f15947c;

    /* renamed from: d */
    private MediaPeriod.AbstractC2366a f15948d;

    /* renamed from: e */
    private C2296a[] f15949e = new C2296a[0];

    /* renamed from: f */
    private long f15950f;

    public ClippingMediaPeriod(MediaPeriod rVar, boolean z, long j, long j2) {
        this.f15945a = rVar;
        this.f15950f = z ? j : C2061C.f13111b;
        this.f15946b = j;
        this.f15947c = j2;
    }

    /* renamed from: a */
    public void m22089a(long j, long j2) {
        this.f15946b = j;
        this.f15947c = j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        this.f15948d = aVar;
        this.f15945a.mo21425a(this, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
        this.f15945a.mo21418j_();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f15945a.mo21422b();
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
    public long mo21423a(com.google.android.exoplayer2.trackselection.TrackSelection[] r13, boolean[] r14, com.google.android.exoplayer2.source.SampleStream[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.d$a[] r2 = new com.google.android.exoplayer2.source.ClippingMediaPeriod.C2296a[r2]
            r0.f15949e = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.x[] r9 = new com.google.android.exoplayer2.source.SampleStream[r2]
            r10 = 0
            r2 = 0
        L_0x000c:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L_0x0025
            com.google.android.exoplayer2.source.d$a[] r3 = r0.f15949e
            r4 = r1[r2]
            com.google.android.exoplayer2.source.d$a r4 = (com.google.android.exoplayer2.source.ClippingMediaPeriod.C2296a) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L_0x0020
            r3 = r3[r2]
            com.google.android.exoplayer2.source.x r11 = r3.f15951a
        L_0x0020:
            r9[r2] = r11
            int r2 = r2 + 1
            goto L_0x000c
        L_0x0025:
            com.google.android.exoplayer2.source.r r2 = r0.f15945a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.mo21423a(r3, r4, r5, r6, r7)
            boolean r4 = r12.m22085f()
            if (r4 == 0) goto L_0x0047
            long r4 = r0.f15946b
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0047
            r6 = r13
            boolean r4 = m22088a(r4, r13)
            if (r4 == 0) goto L_0x0047
            r4 = r2
            goto L_0x004c
        L_0x0047:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x004c:
            r0.f15950f = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L_0x0067
            long r4 = r0.f15946b
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0065
            long r4 = r0.f15947c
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
            com.google.android.exoplayer2.util.Assertions.m20400b(r4)
        L_0x006b:
            int r4 = r1.length
            if (r10 >= r4) goto L_0x0099
            r4 = r9[r10]
            if (r4 != 0) goto L_0x0077
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f15949e
            r4[r10] = r11
            goto L_0x0090
        L_0x0077:
            r4 = r1[r10]
            if (r4 == 0) goto L_0x0085
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f15949e
            r4 = r4[r10]
            com.google.android.exoplayer2.source.x r4 = r4.f15951a
            r5 = r9[r10]
            if (r4 == r5) goto L_0x0090
        L_0x0085:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f15949e
            com.google.android.exoplayer2.source.d$a r5 = new com.google.android.exoplayer2.source.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L_0x0090:
            com.google.android.exoplayer2.source.d$a[] r4 = r0.f15949e
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L_0x006b
        L_0x0099:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo21423a(com.google.android.exoplayer2.trackselection.f[], boolean[], com.google.android.exoplayer2.source.x[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
        this.f15945a.mo21426a(j, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
        this.f15945a.mo21346a(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (m22085f()) {
            long j = this.f15950f;
            this.f15950f = C2061C.f13111b;
            long c = mo21419c();
            return c != C2061C.f13111b ? c : j;
        }
        long c2 = this.f15945a.mo21419c();
        if (c2 == C2061C.f13111b) {
            return C2061C.f13111b;
        }
        boolean z = true;
        Assertions.m20400b(c2 >= this.f15946b);
        long j2 = this.f15947c;
        if (j2 != Long.MIN_VALUE && c2 > j2) {
            z = false;
        }
        Assertions.m20400b(z);
        return c2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        long d = this.f15945a.mo21344d();
        if (d != Long.MIN_VALUE) {
            long j = this.f15947c;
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
    public long mo21421b(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f15950f = r0
            com.google.android.exoplayer2.source.d$a[] r0 = r6.f15949e
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x000c:
            if (r3 >= r1) goto L_0x0018
            r4 = r0[r3]
            if (r4 == 0) goto L_0x0015
            r4.m22084a()
        L_0x0015:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0018:
            com.google.android.exoplayer2.source.r r0 = r6.f15945a
            long r0 = r0.mo21421b(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L_0x0034
            long r7 = r6.f15946b
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L_0x0035
            long r7 = r6.f15947c
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0034
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            com.google.android.exoplayer2.util.Assertions.m20400b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo21421b(long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        long j2 = this.f15946b;
        if (j == j2) {
            return j2;
        }
        return this.f15945a.mo21427a(j, m22087b(j, aaVar));
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        long e = this.f15945a.mo21343e();
        if (e != Long.MIN_VALUE) {
            long j = this.f15947c;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        return this.f15945a.mo21345c(j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2366a
    /* renamed from: a */
    public void mo21424a(MediaPeriod rVar) {
        this.f15948d.mo21424a((MediaPeriod) this);
    }

    /* renamed from: b */
    public void mo21342a(MediaPeriod rVar) {
        this.f15948d.mo21342a((MediaPeriod.AbstractC2366a) this);
    }

    /* renamed from: f */
    boolean m22085f() {
        return this.f15950f != C2061C.f13111b;
    }

    /* renamed from: b */
    private SeekParameters m22087b(long j, SeekParameters aaVar) {
        long a = C2493ab.m20386a(aaVar.f13258f, 0L, j - this.f15946b);
        long j2 = aaVar.f13259g;
        long j3 = this.f15947c;
        long a2 = C2493ab.m20386a(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (a == aaVar.f13258f && a2 == aaVar.f13259g) ? aaVar : new SeekParameters(a, a2);
    }

    /* renamed from: a */
    private static boolean m22088a(long j, TrackSelection[] fVarArr) {
        if (j != 0) {
            for (TrackSelection fVar : fVarArr) {
                if (!(fVar == null || MimeTypes.m20248a(fVar.mo20900h().f13187h))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: ClippingMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.d$a */
    /* loaded from: classes.dex */
    private final class C2296a implements SampleStream {

        /* renamed from: a */
        public final SampleStream f15951a;

        /* renamed from: c */
        private boolean f15953c;

        public C2296a(SampleStream xVar) {
            this.f15951a = xVar;
        }

        /* renamed from: a */
        public void m22084a() {
            this.f15953c = false;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo21348b() {
            return !ClippingMediaPeriod.this.m22085f() && this.f15951a.mo21348b();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo21347c() throws IOException {
            this.f15951a.mo21347c();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ClippingMediaPeriod.this.m22085f()) {
                return -3;
            }
            if (this.f15953c) {
                decoderInputBuffer.m23410b_(4);
                return -4;
            }
            int a = this.f15951a.mo21350a(mVar, decoderInputBuffer, z);
            if (a == -5) {
                Format format = mVar.f15307a;
                if (!(format.f13203x == 0 && format.f13204y == 0)) {
                    int i = 0;
                    int i2 = ClippingMediaPeriod.this.f15946b != 0 ? 0 : format.f13203x;
                    if (ClippingMediaPeriod.this.f15947c == Long.MIN_VALUE) {
                        i = format.f13204y;
                    }
                    mVar.f15307a = format.m23794a(i2, i);
                }
                return -5;
            } else if (ClippingMediaPeriod.this.f15947c == Long.MIN_VALUE || ((a != -4 || decoderInputBuffer.f13670f < ClippingMediaPeriod.this.f15947c) && (a != -3 || ClippingMediaPeriod.this.mo21344d() != Long.MIN_VALUE))) {
                return a;
            } else {
                decoderInputBuffer.mo21176a();
                decoderInputBuffer.m23410b_(4);
                this.f15953c = true;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo21349a_(long j) {
            if (ClippingMediaPeriod.this.m22085f()) {
                return -3;
            }
            return this.f15951a.mo21349a_(j);
        }
    }
}
