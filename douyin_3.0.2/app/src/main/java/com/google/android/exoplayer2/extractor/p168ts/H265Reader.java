package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.ParsableNalUnitBitArray;
import java.util.Collections;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.android.exoplayer2.extractor.ts.j */
/* loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final String f14985a = "H265Reader";

    /* renamed from: b */
    private static final int f14986b = 9;

    /* renamed from: c */
    private static final int f14987c = 16;

    /* renamed from: d */
    private static final int f14988d = 21;

    /* renamed from: e */
    private static final int f14989e = 32;

    /* renamed from: f */
    private static final int f14990f = 33;

    /* renamed from: g */
    private static final int f14991g = 34;

    /* renamed from: h */
    private static final int f14992h = 39;

    /* renamed from: i */
    private static final int f14993i = 40;

    /* renamed from: j */
    private final SeiReader f14994j;

    /* renamed from: k */
    private String f14995k;

    /* renamed from: l */
    private TrackOutput f14996l;

    /* renamed from: m */
    private C2195a f14997m;

    /* renamed from: n */
    private boolean f14998n;

    /* renamed from: u */
    private long f15005u;

    /* renamed from: v */
    private long f15006v;

    /* renamed from: o */
    private final boolean[] f14999o = new boolean[3];

    /* renamed from: p */
    private final NalUnitTargetBuffer f15000p = new NalUnitTargetBuffer(32, 128);

    /* renamed from: q */
    private final NalUnitTargetBuffer f15001q = new NalUnitTargetBuffer(33, 128);

    /* renamed from: r */
    private final NalUnitTargetBuffer f15002r = new NalUnitTargetBuffer(34, 128);

    /* renamed from: s */
    private final NalUnitTargetBuffer f15003s = new NalUnitTargetBuffer(39, 128);

    /* renamed from: t */
    private final NalUnitTargetBuffer f15004t = new NalUnitTargetBuffer(40, 128);

    /* renamed from: w */
    private final ParsableByteArray f15007w = new ParsableByteArray();

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public H265Reader(SeiReader sVar) {
        this.f14994j = sVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        NalUnitUtil.m20228a(this.f14999o);
        this.f15000p.m22812a();
        this.f15001q.m22812a();
        this.f15002r.m22812a();
        this.f15003s.m22812a();
        this.f15004t.m22812a();
        this.f14997m.m22833a();
        this.f15005u = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14995k = dVar.m22787c();
        this.f14996l = gVar.mo21615a(dVar.m22788b(), 2);
        this.f14997m = new C2195a(this.f14996l);
        this.f14994j.m22797a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f15006v = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        while (qVar.m20193b() > 0) {
            int d = qVar.m20189d();
            int c = qVar.m20191c();
            byte[] bArr = qVar.f18482a;
            this.f15005u += qVar.m20193b();
            this.f14996l.mo21376a(qVar, qVar.m20193b());
            while (d < c) {
                int a = NalUnitUtil.m20229a(bArr, d, c, this.f14999o);
                if (a == c) {
                    m22836a(bArr, d, c);
                    return;
                }
                int c2 = NalUnitUtil.m20225c(bArr, a);
                int i = a - d;
                if (i > 0) {
                    m22836a(bArr, d, a);
                }
                int i2 = c - a;
                long j = this.f15005u - i2;
                m22835b(j, i2, i < 0 ? -i : 0, this.f15006v);
                m22839a(j, i2, c2, this.f15006v);
                d = a + 3;
            }
        }
    }

    /* renamed from: a */
    private void m22839a(long j, int i, int i2, long j2) {
        if (this.f14998n) {
            this.f14997m.m22830a(j, i, i2, j2);
        } else {
            this.f15000p.m22811a(i2);
            this.f15001q.m22811a(i2);
            this.f15002r.m22811a(i2);
        }
        this.f15003s.m22811a(i2);
        this.f15004t.m22811a(i2);
    }

    /* renamed from: a */
    private void m22836a(byte[] bArr, int i, int i2) {
        if (this.f14998n) {
            this.f14997m.m22829a(bArr, i, i2);
        } else {
            this.f15000p.m22810a(bArr, i, i2);
            this.f15001q.m22810a(bArr, i, i2);
            this.f15002r.m22810a(bArr, i, i2);
        }
        this.f15003s.m22810a(bArr, i, i2);
        this.f15004t.m22810a(bArr, i, i2);
    }

    /* renamed from: b */
    private void m22835b(long j, int i, int i2, long j2) {
        if (this.f14998n) {
            this.f14997m.m22831a(j, i);
        } else {
            this.f15000p.m22808b(i2);
            this.f15001q.m22808b(i2);
            this.f15002r.m22808b(i2);
            if (this.f15000p.m22809b() && this.f15001q.m22809b() && this.f15002r.m22809b()) {
                this.f14996l.mo21383a(m22837a(this.f14995k, this.f15000p, this.f15001q, this.f15002r));
                this.f14998n = true;
            }
        }
        if (this.f15003s.m22808b(i2)) {
            this.f15007w.m20195a(this.f15003s.f15073a, NalUnitUtil.m20231a(this.f15003s.f15073a, this.f15003s.f15074b));
            this.f15007w.m20188d(5);
            this.f14994j.m22798a(j2, this.f15007w);
        }
        if (this.f15004t.m22808b(i2)) {
            this.f15007w.m20195a(this.f15004t.f15073a, NalUnitUtil.m20231a(this.f15004t.f15073a, this.f15004t.f15074b));
            this.f15007w.m20188d(5);
            this.f14994j.m22798a(j2, this.f15007w);
        }
    }

    /* renamed from: a */
    private static Format m22837a(String str, NalUnitTargetBuffer nVar, NalUnitTargetBuffer nVar2, NalUnitTargetBuffer nVar3) {
        int i;
        int i2;
        byte[] bArr = new byte[nVar.f15074b + nVar2.f15074b + nVar3.f15074b];
        System.arraycopy(nVar.f15073a, 0, bArr, 0, nVar.f15074b);
        System.arraycopy(nVar2.f15073a, 0, bArr, nVar.f15074b, nVar2.f15074b);
        System.arraycopy(nVar3.f15073a, 0, bArr, nVar.f15074b + nVar2.f15074b, nVar3.f15074b);
        ParsableNalUnitBitArray rVar = new ParsableNalUnitBitArray(nVar2.f15073a, 0, nVar2.f15074b);
        rVar.m20162a(44);
        int c = rVar.m20157c(3);
        rVar.m20163a();
        rVar.m20162a(88);
        rVar.m20162a(8);
        int i3 = 0;
        for (int i4 = 0; i4 < c; i4++) {
            if (rVar.m20160b()) {
                i3 += 89;
            }
            if (rVar.m20160b()) {
                i3 += 8;
            }
        }
        rVar.m20162a(i3);
        if (c > 0) {
            rVar.m20162a((8 - c) * 2);
        }
        rVar.m20156d();
        int d = rVar.m20156d();
        if (d == 3) {
            rVar.m20163a();
        }
        int d2 = rVar.m20156d();
        int d3 = rVar.m20156d();
        if (rVar.m20160b()) {
            int d4 = rVar.m20156d();
            int d5 = rVar.m20156d();
            int d6 = rVar.m20156d();
            int d7 = rVar.m20156d();
            i2 = d2 - (((d == 1 || d == 2) ? 2 : 1) * (d4 + d5));
            i = d3 - ((d == 1 ? 2 : 1) * (d6 + d7));
        } else {
            i2 = d2;
            i = d3;
        }
        rVar.m20156d();
        rVar.m20156d();
        int d8 = rVar.m20156d();
        for (int i5 = rVar.m20160b() ? 0 : c; i5 <= c; i5++) {
            rVar.m20156d();
            rVar.m20156d();
            rVar.m20156d();
        }
        rVar.m20156d();
        rVar.m20156d();
        rVar.m20156d();
        rVar.m20156d();
        rVar.m20156d();
        rVar.m20156d();
        if (rVar.m20160b() && rVar.m20160b()) {
            m22838a(rVar);
        }
        rVar.m20162a(2);
        if (rVar.m20160b()) {
            rVar.m20162a(8);
            rVar.m20156d();
            rVar.m20156d();
            rVar.m20163a();
        }
        m22834b(rVar);
        if (rVar.m20160b()) {
            for (int i6 = 0; i6 < rVar.m20156d(); i6++) {
                rVar.m20162a(d8 + 4 + 1);
            }
        }
        rVar.m20162a(2);
        float f = 1.0f;
        if (rVar.m20160b() && rVar.m20160b()) {
            int c2 = rVar.m20157c(8);
            if (c2 == 255) {
                int c3 = rVar.m20157c(16);
                int c4 = rVar.m20157c(16);
                if (!(c3 == 0 || c4 == 0)) {
                    f = c3 / c4;
                }
            } else if (c2 < NalUnitUtil.f18458c.length) {
                f = NalUnitUtil.f18458c[c2];
            } else {
                Log.w(f14985a, "Unexpected aspect_ratio_idc value: " + c2);
            }
            return Format.m23786a(str, MimeTypes.f18435i, (String) null, -1, -1, i2, i, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
        }
        f = 1.0f;
        return Format.m23786a(str, MimeTypes.f18435i, (String) null, -1, -1, i2, i, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
    }

    /* renamed from: a */
    private static void m22838a(ParsableNalUnitBitArray rVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!rVar.m20160b()) {
                    rVar.m20156d();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        rVar.m20154e();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        rVar.m20154e();
                    }
                }
                int i4 = 3;
                if (i != 3) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
    }

    /* renamed from: b */
    private static void m22834b(ParsableNalUnitBitArray rVar) {
        int d = rVar.m20156d();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < d; i2++) {
            if (i2 != 0) {
                z = rVar.m20160b();
            }
            if (z) {
                rVar.m20163a();
                rVar.m20156d();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (rVar.m20160b()) {
                        rVar.m20163a();
                    }
                }
            } else {
                int d2 = rVar.m20156d();
                int d3 = rVar.m20156d();
                i = d2 + d3;
                for (int i4 = 0; i4 < d2; i4++) {
                    rVar.m20156d();
                    rVar.m20163a();
                }
                for (int i5 = 0; i5 < d3; i5++) {
                    rVar.m20156d();
                    rVar.m20163a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H265Reader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.j$a */
    /* loaded from: classes.dex */
    public static final class C2195a {

        /* renamed from: a */
        private static final int f15008a = 2;

        /* renamed from: b */
        private final TrackOutput f15009b;

        /* renamed from: c */
        private long f15010c;

        /* renamed from: d */
        private boolean f15011d;

        /* renamed from: e */
        private int f15012e;

        /* renamed from: f */
        private long f15013f;

        /* renamed from: g */
        private boolean f15014g;

        /* renamed from: h */
        private boolean f15015h;

        /* renamed from: i */
        private boolean f15016i;

        /* renamed from: j */
        private boolean f15017j;

        /* renamed from: k */
        private boolean f15018k;

        /* renamed from: l */
        private long f15019l;

        /* renamed from: m */
        private long f15020m;

        /* renamed from: n */
        private boolean f15021n;

        public C2195a(TrackOutput oVar) {
            this.f15009b = oVar;
        }

        /* renamed from: a */
        public void m22833a() {
            this.f15014g = false;
            this.f15015h = false;
            this.f15016i = false;
            this.f15017j = false;
            this.f15018k = false;
        }

        /* renamed from: a */
        public void m22830a(long j, int i, int i2, long j2) {
            this.f15015h = false;
            this.f15016i = false;
            this.f15013f = j2;
            this.f15012e = 0;
            this.f15010c = j;
            boolean z = true;
            if (i2 >= 32) {
                if (!this.f15018k && this.f15017j) {
                    m22832a(i);
                    this.f15017j = false;
                }
                if (i2 <= 34) {
                    this.f15016i = !this.f15018k;
                    this.f15018k = true;
                }
            }
            this.f15011d = i2 >= 16 && i2 <= 21;
            if (!this.f15011d && i2 > 9) {
                z = false;
            }
            this.f15014g = z;
        }

        /* renamed from: a */
        public void m22829a(byte[] bArr, int i, int i2) {
            if (this.f15014g) {
                int i3 = this.f15012e;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.f15015h = (bArr[i4] & ByteCompanionObject.MIN_VALUE) != 0;
                    this.f15014g = false;
                    return;
                }
                this.f15012e = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m22831a(long j, int i) {
            if (this.f15018k && this.f15015h) {
                this.f15021n = this.f15011d;
                this.f15018k = false;
            } else if (this.f15016i || this.f15015h) {
                if (this.f15017j) {
                    m22832a(i + ((int) (j - this.f15010c)));
                }
                this.f15019l = this.f15010c;
                this.f15020m = this.f15013f;
                this.f15017j = true;
                this.f15021n = this.f15011d;
            }
        }

        /* renamed from: a */
        private void m22832a(int i) {
            boolean z = this.f15021n;
            this.f15009b.mo21387a(this.f15020m, z ? 1 : 0, (int) (this.f15010c - this.f15019l), i, null);
        }
    }
}
