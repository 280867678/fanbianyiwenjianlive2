package com.google.android.exoplayer2.extractor.p188ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.i */
/* loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f16953a = 6;

    /* renamed from: b */
    private static final int f16954b = 7;

    /* renamed from: c */
    private static final int f16955c = 8;

    /* renamed from: d */
    private final SeiReader f16956d;

    /* renamed from: e */
    private final boolean f16957e;

    /* renamed from: f */
    private final boolean f16958f;

    /* renamed from: j */
    private long f16962j;

    /* renamed from: l */
    private String f16964l;

    /* renamed from: m */
    private TrackOutput f16965m;

    /* renamed from: n */
    private C2555a f16966n;

    /* renamed from: o */
    private boolean f16967o;

    /* renamed from: p */
    private long f16968p;

    /* renamed from: k */
    private final boolean[] f16963k = new boolean[3];

    /* renamed from: g */
    private final NalUnitTargetBuffer f16959g = new NalUnitTargetBuffer(7, 128);

    /* renamed from: h */
    private final NalUnitTargetBuffer f16960h = new NalUnitTargetBuffer(8, 128);

    /* renamed from: i */
    private final NalUnitTargetBuffer f16961i = new NalUnitTargetBuffer(6, 128);

    /* renamed from: q */
    private final ParsableByteArray f16969q = new ParsableByteArray();

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public H264Reader(SeiReader sVar, boolean z, boolean z2) {
        this.f16956d = sVar;
        this.f16957e = z;
        this.f16958f = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        NalUnitUtil.m22813a(this.f16963k);
        this.f16959g.m25397a();
        this.f16960h.m25397a();
        this.f16961i.m25397a();
        this.f16966n.m25431b();
        this.f16962j = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f16964l = dVar.m25372c();
        this.f16965m = gVar.mo24200a(dVar.m25373b(), 2);
        this.f16966n = new C2555a(this.f16965m, this.f16957e, this.f16958f);
        this.f16956d.m25382a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f16968p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        byte[] bArr = qVar.f20508a;
        this.f16962j += qVar.m22778b();
        this.f16965m.mo23961a(qVar, qVar.m22778b());
        while (true) {
            int a = NalUnitUtil.m22814a(bArr, d, c, this.f16963k);
            if (a == c) {
                m25439a(bArr, d, c);
                return;
            }
            int b = NalUnitUtil.m22812b(bArr, a);
            int i = a - d;
            if (i > 0) {
                m25439a(bArr, d, a);
            }
            int i2 = c - a;
            long j = this.f16962j - i2;
            m25441a(j, i2, i < 0 ? -i : 0, this.f16968p);
            m25440a(j, b, this.f16968p);
            d = a + 3;
        }
    }

    /* renamed from: a */
    private void m25440a(long j, int i, long j2) {
        if (!this.f16967o || this.f16966n.m25438a()) {
            this.f16959g.m25396a(i);
            this.f16960h.m25396a(i);
        }
        this.f16961i.m25396a(i);
        this.f16966n.m25435a(j, i, j2);
    }

    /* renamed from: a */
    private void m25439a(byte[] bArr, int i, int i2) {
        if (!this.f16967o || this.f16966n.m25438a()) {
            this.f16959g.m25395a(bArr, i, i2);
            this.f16960h.m25395a(bArr, i, i2);
        }
        this.f16961i.m25395a(bArr, i, i2);
        this.f16966n.m25432a(bArr, i, i2);
    }

    /* renamed from: a */
    private void m25441a(long j, int i, int i2, long j2) {
        if (!this.f16967o || this.f16966n.m25438a()) {
            this.f16959g.m25393b(i2);
            this.f16960h.m25393b(i2);
            if (!this.f16967o) {
                if (this.f16959g.m25394b() && this.f16960h.m25394b()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.f16959g.f17099a, this.f16959g.f17100b));
                    arrayList.add(Arrays.copyOf(this.f16960h.f17099a, this.f16960h.f17100b));
                    NalUnitUtil.C2861b a = NalUnitUtil.m22815a(this.f16959g.f17099a, 3, this.f16959g.f17100b);
                    NalUnitUtil.C2860a b = NalUnitUtil.m22811b(this.f16960h.f17099a, 3, this.f16960h.f17100b);
                    this.f16965m.mo23968a(Format.m26371a(this.f16964l, MimeTypes.f20460h, (String) null, -1, -1, a.f20495b, a.f20496c, -1.0f, arrayList, -1, a.f20497d, (DrmInitData) null));
                    this.f16967o = true;
                    this.f16966n.m25433a(a);
                    this.f16966n.m25434a(b);
                    this.f16959g.m25397a();
                    this.f16960h.m25397a();
                }
            } else if (this.f16959g.m25394b()) {
                this.f16966n.m25433a(NalUnitUtil.m22815a(this.f16959g.f17099a, 3, this.f16959g.f17100b));
                this.f16959g.m25397a();
            } else if (this.f16960h.m25394b()) {
                this.f16966n.m25434a(NalUnitUtil.m22811b(this.f16960h.f17099a, 3, this.f16960h.f17100b));
                this.f16960h.m25397a();
            }
        }
        if (this.f16961i.m25393b(i2)) {
            this.f16969q.m22780a(this.f16961i.f17099a, NalUnitUtil.m22816a(this.f16961i.f17099a, this.f16961i.f17100b));
            this.f16969q.m22775c(4);
            this.f16956d.m25383a(j2, this.f16969q);
        }
        this.f16966n.m25436a(j, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H264Reader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.i$a */
    /* loaded from: classes.dex */
    public static final class C2555a {

        /* renamed from: a */
        private static final int f16970a = 128;

        /* renamed from: b */
        private static final int f16971b = 1;

        /* renamed from: c */
        private static final int f16972c = 2;

        /* renamed from: d */
        private static final int f16973d = 5;

        /* renamed from: e */
        private static final int f16974e = 9;

        /* renamed from: f */
        private final TrackOutput f16975f;

        /* renamed from: g */
        private final boolean f16976g;

        /* renamed from: h */
        private final boolean f16977h;

        /* renamed from: m */
        private int f16982m;

        /* renamed from: n */
        private int f16983n;

        /* renamed from: o */
        private long f16984o;

        /* renamed from: p */
        private boolean f16985p;

        /* renamed from: q */
        private long f16986q;

        /* renamed from: t */
        private boolean f16989t;

        /* renamed from: u */
        private long f16990u;

        /* renamed from: v */
        private long f16991v;

        /* renamed from: w */
        private boolean f16992w;

        /* renamed from: i */
        private final SparseArray<NalUnitUtil.C2861b> f16978i = new SparseArray<>();

        /* renamed from: j */
        private final SparseArray<NalUnitUtil.C2860a> f16979j = new SparseArray<>();

        /* renamed from: r */
        private C2556a f16987r = new C2556a();

        /* renamed from: s */
        private C2556a f16988s = new C2556a();

        /* renamed from: l */
        private byte[] f16981l = new byte[128];

        /* renamed from: k */
        private final ParsableNalUnitBitArray f16980k = new ParsableNalUnitBitArray(this.f16981l, 0, 0);

        public C2555a(TrackOutput oVar, boolean z, boolean z2) {
            this.f16975f = oVar;
            this.f16976g = z;
            this.f16977h = z2;
            m25431b();
        }

        /* renamed from: a */
        public boolean m25438a() {
            return this.f16977h;
        }

        /* renamed from: a */
        public void m25433a(NalUnitUtil.C2861b bVar) {
            this.f16978i.append(bVar.f20494a, bVar);
        }

        /* renamed from: a */
        public void m25434a(NalUnitUtil.C2860a aVar) {
            this.f16979j.append(aVar.f20491a, aVar);
        }

        /* renamed from: b */
        public void m25431b() {
            this.f16985p = false;
            this.f16989t = false;
            this.f16988s.m25430a();
        }

        /* renamed from: a */
        public void m25435a(long j, int i, long j2) {
            this.f16983n = i;
            this.f16986q = j2;
            this.f16984o = j;
            if (!this.f16976g || this.f16983n != 1) {
                if (this.f16977h) {
                    int i2 = this.f16983n;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C2556a aVar = this.f16987r;
            this.f16987r = this.f16988s;
            this.f16988s = aVar;
            this.f16988s.m25430a();
            this.f16982m = 0;
            this.f16985p = true;
        }

        /* renamed from: a */
        public void m25432a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            if (this.f16985p) {
                int i8 = i2 - i;
                byte[] bArr2 = this.f16981l;
                int length = bArr2.length;
                int i9 = this.f16982m;
                if (length < i9 + i8) {
                    this.f16981l = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i, this.f16981l, this.f16982m, i8);
                this.f16982m += i8;
                this.f16980k.m22746a(this.f16981l, 0, this.f16982m);
                if (this.f16980k.m22744b(8)) {
                    this.f16980k.m22748a();
                    int c = this.f16980k.m22742c(2);
                    this.f16980k.m22747a(5);
                    if (this.f16980k.m22743c()) {
                        this.f16980k.m22741d();
                        if (this.f16980k.m22743c()) {
                            int d = this.f16980k.m22741d();
                            if (!this.f16977h) {
                                this.f16985p = false;
                                this.f16988s.m25429a(d);
                            } else if (this.f16980k.m22743c()) {
                                int d2 = this.f16980k.m22741d();
                                if (this.f16979j.indexOfKey(d2) < 0) {
                                    this.f16985p = false;
                                    return;
                                }
                                NalUnitUtil.C2860a aVar = this.f16979j.get(d2);
                                NalUnitUtil.C2861b bVar = this.f16978i.get(aVar.f20492b);
                                if (bVar.f20498e) {
                                    if (this.f16980k.m22744b(2)) {
                                        this.f16980k.m22747a(2);
                                    } else {
                                        return;
                                    }
                                }
                                if (this.f16980k.m22744b(bVar.f20500g)) {
                                    int c2 = this.f16980k.m22742c(bVar.f20500g);
                                    if (bVar.f20499f) {
                                        z3 = false;
                                        z2 = false;
                                        z = false;
                                    } else if (this.f16980k.m22744b(1)) {
                                        boolean b = this.f16980k.m22745b();
                                        if (!b) {
                                            z3 = b;
                                            z2 = false;
                                            z = false;
                                        } else if (this.f16980k.m22744b(1)) {
                                            z = this.f16980k.m22745b();
                                            z3 = b;
                                            z2 = true;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                    boolean z4 = this.f16983n == 5;
                                    if (!z4) {
                                        i3 = 0;
                                    } else if (this.f16980k.m22743c()) {
                                        i3 = this.f16980k.m22741d();
                                    } else {
                                        return;
                                    }
                                    if (bVar.f20501h == 0) {
                                        if (this.f16980k.m22744b(bVar.f20502i)) {
                                            int c3 = this.f16980k.m22742c(bVar.f20502i);
                                            if (!aVar.f20493c || z3) {
                                                i7 = c3;
                                                i6 = 0;
                                                i5 = 0;
                                            } else if (this.f16980k.m22743c()) {
                                                i6 = this.f16980k.m22739e();
                                                i7 = c3;
                                                i5 = 0;
                                                i4 = 0;
                                                this.f16988s.m25426a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                                this.f16985p = false;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else if (bVar.f20501h != 1 || bVar.f20503j) {
                                        i7 = 0;
                                        i6 = 0;
                                        i5 = 0;
                                    } else if (this.f16980k.m22743c()) {
                                        int e = this.f16980k.m22739e();
                                        if (!aVar.f20493c || z3) {
                                            i5 = e;
                                            i7 = 0;
                                            i6 = 0;
                                        } else if (this.f16980k.m22743c()) {
                                            i4 = this.f16980k.m22739e();
                                            i5 = e;
                                            i7 = 0;
                                            i6 = 0;
                                            this.f16988s.m25426a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                            this.f16985p = false;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                    i4 = 0;
                                    this.f16988s.m25426a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                    this.f16985p = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public void m25436a(long j, int i) {
            boolean z = false;
            if (this.f16983n == 9 || (this.f16977h && this.f16988s.m25428a(this.f16987r))) {
                if (this.f16989t) {
                    m25437a(i + ((int) (j - this.f16984o)));
                }
                this.f16990u = this.f16984o;
                this.f16991v = this.f16986q;
                this.f16992w = false;
                this.f16989t = true;
            }
            boolean z2 = this.f16992w;
            int i2 = this.f16983n;
            if (i2 == 5 || (this.f16976g && i2 == 1 && this.f16988s.m25425b())) {
                z = true;
            }
            this.f16992w = z2 | z;
        }

        /* renamed from: a */
        private void m25437a(int i) {
            boolean z = this.f16992w;
            this.f16975f.mo23972a(this.f16991v, z ? 1 : 0, (int) (this.f16984o - this.f16990u), i, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: H264Reader.java */
        /* renamed from: com.google.android.exoplayer2.extractor.ts.i$a$a */
        /* loaded from: classes.dex */
        public static final class C2556a {

            /* renamed from: a */
            private static final int f16993a = 2;

            /* renamed from: b */
            private static final int f16994b = 7;

            /* renamed from: c */
            private boolean f16995c;

            /* renamed from: d */
            private boolean f16996d;

            /* renamed from: e */
            private NalUnitUtil.C2861b f16997e;

            /* renamed from: f */
            private int f16998f;

            /* renamed from: g */
            private int f16999g;

            /* renamed from: h */
            private int f17000h;

            /* renamed from: i */
            private int f17001i;

            /* renamed from: j */
            private boolean f17002j;

            /* renamed from: k */
            private boolean f17003k;

            /* renamed from: l */
            private boolean f17004l;

            /* renamed from: m */
            private boolean f17005m;

            /* renamed from: n */
            private int f17006n;

            /* renamed from: o */
            private int f17007o;

            /* renamed from: p */
            private int f17008p;

            /* renamed from: q */
            private int f17009q;

            /* renamed from: r */
            private int f17010r;

            private C2556a() {
            }

            /* renamed from: a */
            public void m25430a() {
                this.f16996d = false;
                this.f16995c = false;
            }

            /* renamed from: a */
            public void m25429a(int i) {
                this.f16999g = i;
                this.f16996d = true;
            }

            /* renamed from: a */
            public void m25426a(NalUnitUtil.C2861b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f16997e = bVar;
                this.f16998f = i;
                this.f16999g = i2;
                this.f17000h = i3;
                this.f17001i = i4;
                this.f17002j = z;
                this.f17003k = z2;
                this.f17004l = z3;
                this.f17005m = z4;
                this.f17006n = i5;
                this.f17007o = i6;
                this.f17008p = i7;
                this.f17009q = i8;
                this.f17010r = i9;
                this.f16995c = true;
                this.f16996d = true;
            }

            /* renamed from: b */
            public boolean m25425b() {
                int i;
                return this.f16996d && ((i = this.f16999g) == 7 || i == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public boolean m25428a(C2556a aVar) {
                boolean z;
                boolean z2;
                if (this.f16995c) {
                    if (!aVar.f16995c || this.f17000h != aVar.f17000h || this.f17001i != aVar.f17001i || this.f17002j != aVar.f17002j) {
                        return true;
                    }
                    if (this.f17003k && aVar.f17003k && this.f17004l != aVar.f17004l) {
                        return true;
                    }
                    int i = this.f16998f;
                    int i2 = aVar.f16998f;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    if (this.f16997e.f20501h == 0 && aVar.f16997e.f20501h == 0 && (this.f17007o != aVar.f17007o || this.f17008p != aVar.f17008p)) {
                        return true;
                    }
                    if ((this.f16997e.f20501h == 1 && aVar.f16997e.f20501h == 1 && (this.f17009q != aVar.f17009q || this.f17010r != aVar.f17010r)) || (z = this.f17005m) != (z2 = aVar.f17005m)) {
                        return true;
                    }
                    if (z && z2 && this.f17006n != aVar.f17006n) {
                        return true;
                    }
                }
                return false;
            }
        }
    }
}
