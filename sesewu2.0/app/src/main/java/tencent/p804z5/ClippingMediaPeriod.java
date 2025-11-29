package tencent.p804z5;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p679v4.SeekParameters;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.MediaPeriod;

/* renamed from: tencent.z5.p */
/* loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC7131a {

    /* renamed from: a */
    public final MediaPeriod f27185a;

    /* renamed from: b */
    public MediaPeriod.AbstractC7131a f27186b;

    /* renamed from: c */
    public C7162a[] f27187c = new C7162a[0];

    /* renamed from: d */
    public long f27188d;

    /* renamed from: e */
    public long f27189e;

    /* renamed from: f */
    public long f27190f;

    /* compiled from: ClippingMediaPeriod.java */
    /* renamed from: tencent.z5.p$a */
    /* loaded from: classes.dex */
    public final class C7162a implements SampleStream {

        /* renamed from: a */
        public final SampleStream f27191a;

        /* renamed from: b */
        public boolean f27192b;

        public C7162a(SampleStream l0Var) {
            this.f27191a = l0Var;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: a */
        public void mo234a() {
            this.f27191a.mo234a();
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: g */
        public boolean mo233g() {
            return !ClippingMediaPeriod.this.m253a() && this.f27191a.mo233g();
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: i */
        public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
            if (ClippingMediaPeriod.this.m253a()) {
                return -3;
            }
            if (this.f27192b) {
                fVar.f26930a = 4;
                return -4;
            }
            int i2 = this.f27191a.mo232i(z0Var, fVar, i);
            if (i2 == -5) {
                Format y0Var = z0Var.f22260b;
                Objects.requireNonNull(y0Var);
                int i3 = y0Var.f22189B;
                if (!(i3 == 0 && y0Var.f22190C == 0)) {
                    ClippingMediaPeriod pVar = ClippingMediaPeriod.this;
                    int i4 = 0;
                    if (pVar.f27189e != 0) {
                        i3 = 0;
                    }
                    if (pVar.f27190f == Long.MIN_VALUE) {
                        i4 = y0Var.f22190C;
                    }
                    Format.C5784b a = y0Var.m2584a();
                    a.f22220A = i3;
                    a.f22221B = i4;
                    z0Var.f22260b = a.m2579a();
                }
                return -5;
            }
            ClippingMediaPeriod pVar2 = ClippingMediaPeriod.this;
            long j = pVar2.f27190f;
            if (j == Long.MIN_VALUE || ((i2 != -4 || fVar.f26957e < j) && (i2 != -3 || pVar2.mo216e() != Long.MIN_VALUE || fVar.f26956d))) {
                return i2;
            }
            fVar.mo375n();
            fVar.f26930a = 4;
            this.f27192b = true;
            return -4;
        }

        @Override // tencent.p804z5.SampleStream
        /* renamed from: q */
        public int mo231q(long j) {
            if (ClippingMediaPeriod.this.m253a()) {
                return -3;
            }
            return this.f27191a.mo231q(j);
        }
    }

    public ClippingMediaPeriod(MediaPeriod b0Var, boolean z, long j, long j2) {
        this.f27185a = b0Var;
        this.f27188d = z ? j : -9223372036854775807L;
        this.f27189e = j;
        this.f27190f = j2;
    }

    /* renamed from: a */
    public boolean m253a() {
        return this.f27188d != -9223372036854775807L;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        return this.f27185a.mo219b();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: c */
    public long mo218c(long j, SeekParameters w1Var) {
        long j2 = this.f27189e;
        if (j == j2) {
            return j2;
        }
        long j3 = C6958m0.m619j(w1Var.f22125a, 0L, j - j2);
        long j4 = w1Var.f22126b;
        long j5 = this.f27190f;
        long j6 = C6958m0.m619j(j4, 0L, j5 == Long.MIN_VALUE ? RecyclerView.FOREVER_NS : j5 - j);
        if (!(j3 == w1Var.f22125a && j6 == w1Var.f22126b)) {
            w1Var = new SeekParameters(j3, j6);
        }
        return this.f27185a.mo218c(j, w1Var);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public long mo217d() {
        long d = this.f27185a.mo217d();
        if (d != Long.MIN_VALUE) {
            long j = this.f27190f;
            if (j == Long.MIN_VALUE || d < j) {
                return d;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public long mo216e() {
        long e = this.f27185a.mo216e();
        if (e != Long.MIN_VALUE) {
            long j = this.f27190f;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        return this.f27185a.mo215f(j);
    }

    @Override // tencent.p804z5.MediaPeriod, tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public void mo214h(long j) {
        this.f27185a.mo214h(j);
    }

    @Override // tencent.p804z5.MediaPeriod.AbstractC7131a
    /* renamed from: i */
    public void mo213i(MediaPeriod b0Var) {
        MediaPeriod.AbstractC7131a aVar = this.f27186b;
        Objects.requireNonNull(aVar);
        aVar.mo213i(this);
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(MediaPeriod b0Var) {
        MediaPeriod.AbstractC7131a aVar = this.f27186b;
        Objects.requireNonNull(aVar);
        aVar.mo212j(this);
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: l */
    public long mo211l() {
        if (m253a()) {
            long j = this.f27188d;
            this.f27188d = -9223372036854775807L;
            long l = mo211l();
            return l != -9223372036854775807L ? l : j;
        }
        long l2 = this.f27185a.mo211l();
        if (l2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        C5817h0.m2426r(l2 >= this.f27189e);
        long j2 = this.f27190f;
        if (j2 != Long.MIN_VALUE && l2 > j2) {
            z = false;
        }
        C5817h0.m2426r(z);
        return l2;
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: m */
    public void mo210m(MediaPeriod.AbstractC7131a aVar, long j) {
        this.f27186b = aVar;
        this.f27185a.mo210m(this, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0085, code lost:
        if (r1 > r5) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo209n(tencent.p650u6.ExoTrackSelection[] r16, boolean[] r17, tencent.p804z5.SampleStream[] r18, boolean[] r19, long r20) {
        /*
            r15 = this;
            r0 = r15
            r8 = r16
            r9 = r18
            int r1 = r9.length
            tencent.z5.p$a[] r1 = new tencent.p804z5.ClippingMediaPeriod.C7162a[r1]
            r0.f27187c = r1
            int r1 = r9.length
            tencent.z5.l0[] r10 = new tencent.p804z5.SampleStream[r1]
            r11 = 0
            r1 = r11
        Lf:
            int r2 = r9.length
            r12 = 0
            if (r1 >= r2) goto L28
            tencent.z5.p$a[] r2 = r0.f27187c
            r3 = r9[r1]
            tencent.z5.p$a r3 = (tencent.p804z5.ClippingMediaPeriod.C7162a) r3
            r2[r1] = r3
            r3 = r2[r1]
            if (r3 == 0) goto L23
            r2 = r2[r1]
            tencent.z5.l0 r12 = r2.f27191a
        L23:
            r10[r1] = r12
            int r1 = r1 + 1
            goto Lf
        L28:
            tencent.z5.b0 r1 = r0.f27185a
            r2 = r16
            r3 = r17
            r4 = r10
            r5 = r19
            r6 = r20
            long r1 = r1.mo209n(r2, r3, r4, r5, r6)
            boolean r3 = r15.m253a()
            r4 = 1
            if (r3 == 0) goto L6a
            long r5 = r0.f27189e
            int r3 = (r20 > r5 ? 1 : (r20 == r5 ? 0 : -1))
            if (r3 != 0) goto L6a
            r13 = 0
            int r3 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r3 == 0) goto L65
            int r3 = r8.length
            r5 = r11
        L4c:
            if (r5 >= r3) goto L65
            r6 = r8[r5]
            if (r6 == 0) goto L62
            tencent.v4.y0 r6 = r6.mo3098m()
            java.lang.String r7 = r6.f22205l
            java.lang.String r6 = r6.f22202i
            boolean r6 = tencent.p774y6.MimeTypes.m577a(r7, r6)
            if (r6 != 0) goto L62
            r3 = r4
            goto L66
        L62:
            int r5 = r5 + 1
            goto L4c
        L65:
            r3 = r11
        L66:
            if (r3 == 0) goto L6a
            r5 = r1
            goto L6f
        L6a:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L6f:
            r0.f27188d = r5
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 == 0) goto L89
            long r5 = r0.f27189e
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 < 0) goto L88
            long r5 = r0.f27190f
            r7 = -9223372036854775808
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L89
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 > 0) goto L88
            goto L89
        L88:
            r4 = r11
        L89:
            tencent.p681v6.C5817h0.m2426r(r4)
        L8c:
            int r3 = r9.length
            if (r11 >= r3) goto Lb8
            r3 = r10[r11]
            if (r3 != 0) goto L98
            tencent.z5.p$a[] r3 = r0.f27187c
            r3[r11] = r12
            goto Laf
        L98:
            tencent.z5.p$a[] r3 = r0.f27187c
            r4 = r3[r11]
            if (r4 == 0) goto La6
            r4 = r3[r11]
            tencent.z5.l0 r4 = r4.f27191a
            r5 = r10[r11]
            if (r4 == r5) goto Laf
        La6:
            tencent.z5.p$a r4 = new tencent.z5.p$a
            r5 = r10[r11]
            r4.<init>(r5)
            r3[r11] = r4
        Laf:
            tencent.z5.p$a[] r3 = r0.f27187c
            r3 = r3[r11]
            r9[r11] = r3
            int r11 = r11 + 1
            goto L8c
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.ClippingMediaPeriod.mo209n(tencent.u6.g[], boolean[], tencent.z5.l0[], boolean[], long):long");
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: o */
    public TrackGroupArray mo208o() {
        return this.f27185a.mo208o();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: s */
    public void mo207s() {
        this.f27185a.mo207s();
    }

    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: t */
    public void mo206t(long j, boolean z) {
        this.f27185a.mo206t(j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r0 > r6) goto L17;
     */
    @Override // tencent.p804z5.MediaPeriod
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo205u(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f27188d = r0
            tencent.z5.p$a[] r0 = r5.f27187c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.f27192b = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            tencent.z5.b0 r0 = r5.f27185a
            long r0 = r0.mo205u(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.f27189e
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r6 = r5.f27190f
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L34
        L33:
            r2 = 1
        L34:
            tencent.p681v6.C5817h0.m2426r(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.ClippingMediaPeriod.mo205u(long):long");
    }
}
