package com.google.android.exoplayer2.extractor.p168ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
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
    private static final int f14927a = 6;

    /* renamed from: b */
    private static final int f14928b = 7;

    /* renamed from: c */
    private static final int f14929c = 8;

    /* renamed from: d */
    private final SeiReader f14930d;

    /* renamed from: e */
    private final boolean f14931e;

    /* renamed from: f */
    private final boolean f14932f;

    /* renamed from: j */
    private long f14936j;

    /* renamed from: l */
    private String f14938l;

    /* renamed from: m */
    private TrackOutput f14939m;

    /* renamed from: n */
    private C2193a f14940n;

    /* renamed from: o */
    private boolean f14941o;

    /* renamed from: p */
    private long f14942p;

    /* renamed from: k */
    private final boolean[] f14937k = new boolean[3];

    /* renamed from: g */
    private final NalUnitTargetBuffer f14933g = new NalUnitTargetBuffer(7, 128);

    /* renamed from: h */
    private final NalUnitTargetBuffer f14934h = new NalUnitTargetBuffer(8, 128);

    /* renamed from: i */
    private final NalUnitTargetBuffer f14935i = new NalUnitTargetBuffer(6, 128);

    /* renamed from: q */
    private final ParsableByteArray f14943q = new ParsableByteArray();

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public H264Reader(SeiReader sVar, boolean z, boolean z2) {
        this.f14930d = sVar;
        this.f14931e = z;
        this.f14932f = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        NalUnitUtil.m20228a(this.f14937k);
        this.f14933g.m22812a();
        this.f14934h.m22812a();
        this.f14935i.m22812a();
        this.f14940n.m22846b();
        this.f14936j = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14938l = dVar.m22787c();
        this.f14939m = gVar.mo21615a(dVar.m22788b(), 2);
        this.f14940n = new C2193a(this.f14939m, this.f14931e, this.f14932f);
        this.f14930d.m22797a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f14942p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        byte[] bArr = qVar.f18482a;
        this.f14936j += qVar.m20193b();
        this.f14939m.mo21376a(qVar, qVar.m20193b());
        while (true) {
            int a = NalUnitUtil.m20229a(bArr, d, c, this.f14937k);
            if (a == c) {
                m22854a(bArr, d, c);
                return;
            }
            int b = NalUnitUtil.m20227b(bArr, a);
            int i = a - d;
            if (i > 0) {
                m22854a(bArr, d, a);
            }
            int i2 = c - a;
            long j = this.f14936j - i2;
            m22856a(j, i2, i < 0 ? -i : 0, this.f14942p);
            m22855a(j, b, this.f14942p);
            d = a + 3;
        }
    }

    /* renamed from: a */
    private void m22855a(long j, int i, long j2) {
        if (!this.f14941o || this.f14940n.m22853a()) {
            this.f14933g.m22811a(i);
            this.f14934h.m22811a(i);
        }
        this.f14935i.m22811a(i);
        this.f14940n.m22850a(j, i, j2);
    }

    /* renamed from: a */
    private void m22854a(byte[] bArr, int i, int i2) {
        if (!this.f14941o || this.f14940n.m22853a()) {
            this.f14933g.m22810a(bArr, i, i2);
            this.f14934h.m22810a(bArr, i, i2);
        }
        this.f14935i.m22810a(bArr, i, i2);
        this.f14940n.m22847a(bArr, i, i2);
    }

    /* renamed from: a */
    private void m22856a(long j, int i, int i2, long j2) {
        if (!this.f14941o || this.f14940n.m22853a()) {
            this.f14933g.m22808b(i2);
            this.f14934h.m22808b(i2);
            if (!this.f14941o) {
                if (this.f14933g.m22809b() && this.f14934h.m22809b()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.f14933g.f15073a, this.f14933g.f15074b));
                    arrayList.add(Arrays.copyOf(this.f14934h.f15073a, this.f14934h.f15074b));
                    NalUnitUtil.C2499b a = NalUnitUtil.m20230a(this.f14933g.f15073a, 3, this.f14933g.f15074b);
                    NalUnitUtil.C2498a b = NalUnitUtil.m20226b(this.f14934h.f15073a, 3, this.f14934h.f15074b);
                    this.f14939m.mo21383a(Format.m23786a(this.f14938l, MimeTypes.f18434h, (String) null, -1, -1, a.f18469b, a.f18470c, -1.0f, arrayList, -1, a.f18471d, (DrmInitData) null));
                    this.f14941o = true;
                    this.f14940n.m22848a(a);
                    this.f14940n.m22849a(b);
                    this.f14933g.m22812a();
                    this.f14934h.m22812a();
                }
            } else if (this.f14933g.m22809b()) {
                this.f14940n.m22848a(NalUnitUtil.m20230a(this.f14933g.f15073a, 3, this.f14933g.f15074b));
                this.f14933g.m22812a();
            } else if (this.f14934h.m22809b()) {
                this.f14940n.m22849a(NalUnitUtil.m20226b(this.f14934h.f15073a, 3, this.f14934h.f15074b));
                this.f14934h.m22812a();
            }
        }
        if (this.f14935i.m22808b(i2)) {
            this.f14943q.m20195a(this.f14935i.f15073a, NalUnitUtil.m20231a(this.f14935i.f15073a, this.f14935i.f15074b));
            this.f14943q.m20190c(4);
            this.f14930d.m22798a(j2, this.f14943q);
        }
        this.f14940n.m22851a(j, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H264Reader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.i$a */
    /* loaded from: classes.dex */
    public static final class C2193a {

        /* renamed from: a */
        private static final int f14944a = 128;

        /* renamed from: b */
        private static final int f14945b = 1;

        /* renamed from: c */
        private static final int f14946c = 2;

        /* renamed from: d */
        private static final int f14947d = 5;

        /* renamed from: e */
        private static final int f14948e = 9;

        /* renamed from: f */
        private final TrackOutput f14949f;

        /* renamed from: g */
        private final boolean f14950g;

        /* renamed from: h */
        private final boolean f14951h;

        /* renamed from: m */
        private int f14956m;

        /* renamed from: n */
        private int f14957n;

        /* renamed from: o */
        private long f14958o;

        /* renamed from: p */
        private boolean f14959p;

        /* renamed from: q */
        private long f14960q;

        /* renamed from: t */
        private boolean f14963t;

        /* renamed from: u */
        private long f14964u;

        /* renamed from: v */
        private long f14965v;

        /* renamed from: w */
        private boolean f14966w;

        /* renamed from: i */
        private final SparseArray<NalUnitUtil.C2499b> f14952i = new SparseArray<>();

        /* renamed from: j */
        private final SparseArray<NalUnitUtil.C2498a> f14953j = new SparseArray<>();

        /* renamed from: r */
        private C2194a f14961r = new C2194a();

        /* renamed from: s */
        private C2194a f14962s = new C2194a();

        /* renamed from: l */
        private byte[] f14955l = new byte[128];

        /* renamed from: k */
        private final ParsableNalUnitBitArray f14954k = new ParsableNalUnitBitArray(this.f14955l, 0, 0);

        public C2193a(TrackOutput oVar, boolean z, boolean z2) {
            this.f14949f = oVar;
            this.f14950g = z;
            this.f14951h = z2;
            m22846b();
        }

        /* renamed from: a */
        public boolean m22853a() {
            return this.f14951h;
        }

        /* renamed from: a */
        public void m22848a(NalUnitUtil.C2499b bVar) {
            this.f14952i.append(bVar.f18468a, bVar);
        }

        /* renamed from: a */
        public void m22849a(NalUnitUtil.C2498a aVar) {
            this.f14953j.append(aVar.f18465a, aVar);
        }

        /* renamed from: b */
        public void m22846b() {
            this.f14959p = false;
            this.f14963t = false;
            this.f14962s.m22845a();
        }

        /* renamed from: a */
        public void m22850a(long j, int i, long j2) {
            this.f14957n = i;
            this.f14960q = j2;
            this.f14958o = j;
            if (!this.f14950g || this.f14957n != 1) {
                if (this.f14951h) {
                    int i2 = this.f14957n;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C2194a aVar = this.f14961r;
            this.f14961r = this.f14962s;
            this.f14962s = aVar;
            this.f14962s.m22845a();
            this.f14956m = 0;
            this.f14959p = true;
        }

        /* renamed from: a */
        public void m22847a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            if (this.f14959p) {
                int i8 = i2 - i;
                byte[] bArr2 = this.f14955l;
                int length = bArr2.length;
                int i9 = this.f14956m;
                if (length < i9 + i8) {
                    this.f14955l = Arrays.copyOf(bArr2, (i9 + i8) * 2);
                }
                System.arraycopy(bArr, i, this.f14955l, this.f14956m, i8);
                this.f14956m += i8;
                this.f14954k.m20161a(this.f14955l, 0, this.f14956m);
                if (this.f14954k.m20159b(8)) {
                    this.f14954k.m20163a();
                    int c = this.f14954k.m20157c(2);
                    this.f14954k.m20162a(5);
                    if (this.f14954k.m20158c()) {
                        this.f14954k.m20156d();
                        if (this.f14954k.m20158c()) {
                            int d = this.f14954k.m20156d();
                            if (!this.f14951h) {
                                this.f14959p = false;
                                this.f14962s.m22844a(d);
                            } else if (this.f14954k.m20158c()) {
                                int d2 = this.f14954k.m20156d();
                                if (this.f14953j.indexOfKey(d2) < 0) {
                                    this.f14959p = false;
                                    return;
                                }
                                NalUnitUtil.C2498a aVar = this.f14953j.get(d2);
                                NalUnitUtil.C2499b bVar = this.f14952i.get(aVar.f18466b);
                                if (bVar.f18472e) {
                                    if (this.f14954k.m20159b(2)) {
                                        this.f14954k.m20162a(2);
                                    } else {
                                        return;
                                    }
                                }
                                if (this.f14954k.m20159b(bVar.f18474g)) {
                                    int c2 = this.f14954k.m20157c(bVar.f18474g);
                                    if (bVar.f18473f) {
                                        z3 = false;
                                        z2 = false;
                                        z = false;
                                    } else if (this.f14954k.m20159b(1)) {
                                        boolean b = this.f14954k.m20160b();
                                        if (!b) {
                                            z3 = b;
                                            z2 = false;
                                            z = false;
                                        } else if (this.f14954k.m20159b(1)) {
                                            z = this.f14954k.m20160b();
                                            z3 = b;
                                            z2 = true;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                    boolean z4 = this.f14957n == 5;
                                    if (!z4) {
                                        i3 = 0;
                                    } else if (this.f14954k.m20158c()) {
                                        i3 = this.f14954k.m20156d();
                                    } else {
                                        return;
                                    }
                                    if (bVar.f18475h == 0) {
                                        if (this.f14954k.m20159b(bVar.f18476i)) {
                                            int c3 = this.f14954k.m20157c(bVar.f18476i);
                                            if (!aVar.f18467c || z3) {
                                                i7 = c3;
                                                i6 = 0;
                                                i5 = 0;
                                            } else if (this.f14954k.m20158c()) {
                                                i6 = this.f14954k.m20154e();
                                                i7 = c3;
                                                i5 = 0;
                                                i4 = 0;
                                                this.f14962s.m22841a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                                this.f14959p = false;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else if (bVar.f18475h != 1 || bVar.f18477j) {
                                        i7 = 0;
                                        i6 = 0;
                                        i5 = 0;
                                    } else if (this.f14954k.m20158c()) {
                                        int e = this.f14954k.m20154e();
                                        if (!aVar.f18467c || z3) {
                                            i5 = e;
                                            i7 = 0;
                                            i6 = 0;
                                        } else if (this.f14954k.m20158c()) {
                                            i4 = this.f14954k.m20154e();
                                            i5 = e;
                                            i7 = 0;
                                            i6 = 0;
                                            this.f14962s.m22841a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                            this.f14959p = false;
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                    i4 = 0;
                                    this.f14962s.m22841a(bVar, c, d, c2, d2, z3, z2, z, z4, i3, i7, i6, i5, i4);
                                    this.f14959p = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public void m22851a(long j, int i) {
            boolean z = false;
            if (this.f14957n == 9 || (this.f14951h && this.f14962s.m22843a(this.f14961r))) {
                if (this.f14963t) {
                    m22852a(i + ((int) (j - this.f14958o)));
                }
                this.f14964u = this.f14958o;
                this.f14965v = this.f14960q;
                this.f14966w = false;
                this.f14963t = true;
            }
            boolean z2 = this.f14966w;
            int i2 = this.f14957n;
            if (i2 == 5 || (this.f14950g && i2 == 1 && this.f14962s.m22840b())) {
                z = true;
            }
            this.f14966w = z2 | z;
        }

        /* renamed from: a */
        private void m22852a(int i) {
            boolean z = this.f14966w;
            this.f14949f.mo21387a(this.f14965v, z ? 1 : 0, (int) (this.f14958o - this.f14964u), i, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: H264Reader.java */
        /* renamed from: com.google.android.exoplayer2.extractor.ts.i$a$a */
        /* loaded from: classes.dex */
        public static final class C2194a {

            /* renamed from: a */
            private static final int f14967a = 2;

            /* renamed from: b */
            private static final int f14968b = 7;

            /* renamed from: c */
            private boolean f14969c;

            /* renamed from: d */
            private boolean f14970d;

            /* renamed from: e */
            private NalUnitUtil.C2499b f14971e;

            /* renamed from: f */
            private int f14972f;

            /* renamed from: g */
            private int f14973g;

            /* renamed from: h */
            private int f14974h;

            /* renamed from: i */
            private int f14975i;

            /* renamed from: j */
            private boolean f14976j;

            /* renamed from: k */
            private boolean f14977k;

            /* renamed from: l */
            private boolean f14978l;

            /* renamed from: m */
            private boolean f14979m;

            /* renamed from: n */
            private int f14980n;

            /* renamed from: o */
            private int f14981o;

            /* renamed from: p */
            private int f14982p;

            /* renamed from: q */
            private int f14983q;

            /* renamed from: r */
            private int f14984r;

            private C2194a() {
            }

            /* renamed from: a */
            public void m22845a() {
                this.f14970d = false;
                this.f14969c = false;
            }

            /* renamed from: a */
            public void m22844a(int i) {
                this.f14973g = i;
                this.f14970d = true;
            }

            /* renamed from: a */
            public void m22841a(NalUnitUtil.C2499b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f14971e = bVar;
                this.f14972f = i;
                this.f14973g = i2;
                this.f14974h = i3;
                this.f14975i = i4;
                this.f14976j = z;
                this.f14977k = z2;
                this.f14978l = z3;
                this.f14979m = z4;
                this.f14980n = i5;
                this.f14981o = i6;
                this.f14982p = i7;
                this.f14983q = i8;
                this.f14984r = i9;
                this.f14969c = true;
                this.f14970d = true;
            }

            /* renamed from: b */
            public boolean m22840b() {
                int i;
                return this.f14970d && ((i = this.f14973g) == 7 || i == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public boolean m22843a(C2194a aVar) {
                boolean z;
                boolean z2;
                if (this.f14969c) {
                    if (!aVar.f14969c || this.f14974h != aVar.f14974h || this.f14975i != aVar.f14975i || this.f14976j != aVar.f14976j) {
                        return true;
                    }
                    if (this.f14977k && aVar.f14977k && this.f14978l != aVar.f14978l) {
                        return true;
                    }
                    int i = this.f14972f;
                    int i2 = aVar.f14972f;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    if (this.f14971e.f18475h == 0 && aVar.f14971e.f18475h == 0 && (this.f14981o != aVar.f14981o || this.f14982p != aVar.f14982p)) {
                        return true;
                    }
                    if ((this.f14971e.f18475h == 1 && aVar.f14971e.f18475h == 1 && (this.f14983q != aVar.f14983q || this.f14984r != aVar.f14984r)) || (z = this.f14979m) != (z2 = aVar.f14979m)) {
                        return true;
                    }
                    if (z && z2 && this.f14980n != aVar.f14980n) {
                        return true;
                    }
                }
                return false;
            }
        }
    }
}
