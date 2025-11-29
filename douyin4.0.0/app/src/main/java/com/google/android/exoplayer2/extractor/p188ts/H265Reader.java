package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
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
    private static final String f17011a = "H265Reader";

    /* renamed from: b */
    private static final int f17012b = 9;

    /* renamed from: c */
    private static final int f17013c = 16;

    /* renamed from: d */
    private static final int f17014d = 21;

    /* renamed from: e */
    private static final int f17015e = 32;

    /* renamed from: f */
    private static final int f17016f = 33;

    /* renamed from: g */
    private static final int f17017g = 34;

    /* renamed from: h */
    private static final int f17018h = 39;

    /* renamed from: i */
    private static final int f17019i = 40;

    /* renamed from: j */
    private final SeiReader f17020j;

    /* renamed from: k */
    private String f17021k;

    /* renamed from: l */
    private TrackOutput f17022l;

    /* renamed from: m */
    private C2557a f17023m;

    /* renamed from: n */
    private boolean f17024n;

    /* renamed from: u */
    private long f17031u;

    /* renamed from: v */
    private long f17032v;

    /* renamed from: o */
    private final boolean[] f17025o = new boolean[3];

    /* renamed from: p */
    private final NalUnitTargetBuffer f17026p = new NalUnitTargetBuffer(32, 128);

    /* renamed from: q */
    private final NalUnitTargetBuffer f17027q = new NalUnitTargetBuffer(33, 128);

    /* renamed from: r */
    private final NalUnitTargetBuffer f17028r = new NalUnitTargetBuffer(34, 128);

    /* renamed from: s */
    private final NalUnitTargetBuffer f17029s = new NalUnitTargetBuffer(39, 128);

    /* renamed from: t */
    private final NalUnitTargetBuffer f17030t = new NalUnitTargetBuffer(40, 128);

    /* renamed from: w */
    private final ParsableByteArray f17033w = new ParsableByteArray();

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public H265Reader(SeiReader sVar) {
        this.f17020j = sVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        NalUnitUtil.m22813a(this.f17025o);
        this.f17026p.m25397a();
        this.f17027q.m25397a();
        this.f17028r.m25397a();
        this.f17029s.m25397a();
        this.f17030t.m25397a();
        this.f17023m.m25418a();
        this.f17031u = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f17021k = dVar.m25372c();
        this.f17022l = gVar.mo24200a(dVar.m25373b(), 2);
        this.f17023m = new C2557a(this.f17022l);
        this.f17020j.m25382a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f17032v = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        while (qVar.m22778b() > 0) {
            int d = qVar.m22774d();
            int c = qVar.m22776c();
            byte[] bArr = qVar.f20508a;
            this.f17031u += qVar.m22778b();
            this.f17022l.mo23961a(qVar, qVar.m22778b());
            while (d < c) {
                int a = NalUnitUtil.m22814a(bArr, d, c, this.f17025o);
                if (a == c) {
                    m25421a(bArr, d, c);
                    return;
                }
                int c2 = NalUnitUtil.m22810c(bArr, a);
                int i = a - d;
                if (i > 0) {
                    m25421a(bArr, d, a);
                }
                int i2 = c - a;
                long j = this.f17031u - i2;
                m25420b(j, i2, i < 0 ? -i : 0, this.f17032v);
                m25424a(j, i2, c2, this.f17032v);
                d = a + 3;
            }
        }
    }

    /* renamed from: a */
    private void m25424a(long j, int i, int i2, long j2) {
        if (this.f17024n) {
            this.f17023m.m25415a(j, i, i2, j2);
        } else {
            this.f17026p.m25396a(i2);
            this.f17027q.m25396a(i2);
            this.f17028r.m25396a(i2);
        }
        this.f17029s.m25396a(i2);
        this.f17030t.m25396a(i2);
    }

    /* renamed from: a */
    private void m25421a(byte[] bArr, int i, int i2) {
        if (this.f17024n) {
            this.f17023m.m25414a(bArr, i, i2);
        } else {
            this.f17026p.m25395a(bArr, i, i2);
            this.f17027q.m25395a(bArr, i, i2);
            this.f17028r.m25395a(bArr, i, i2);
        }
        this.f17029s.m25395a(bArr, i, i2);
        this.f17030t.m25395a(bArr, i, i2);
    }

    /* renamed from: b */
    private void m25420b(long j, int i, int i2, long j2) {
        if (this.f17024n) {
            this.f17023m.m25416a(j, i);
        } else {
            this.f17026p.m25393b(i2);
            this.f17027q.m25393b(i2);
            this.f17028r.m25393b(i2);
            if (this.f17026p.m25394b() && this.f17027q.m25394b() && this.f17028r.m25394b()) {
                this.f17022l.mo23968a(m25422a(this.f17021k, this.f17026p, this.f17027q, this.f17028r));
                this.f17024n = true;
            }
        }
        if (this.f17029s.m25393b(i2)) {
            this.f17033w.m22780a(this.f17029s.f17099a, NalUnitUtil.m22816a(this.f17029s.f17099a, this.f17029s.f17100b));
            this.f17033w.m22773d(5);
            this.f17020j.m25383a(j2, this.f17033w);
        }
        if (this.f17030t.m25393b(i2)) {
            this.f17033w.m22780a(this.f17030t.f17099a, NalUnitUtil.m22816a(this.f17030t.f17099a, this.f17030t.f17100b));
            this.f17033w.m22773d(5);
            this.f17020j.m25383a(j2, this.f17033w);
        }
    }

    /* renamed from: a */
    private static Format m25422a(String str, NalUnitTargetBuffer nVar, NalUnitTargetBuffer nVar2, NalUnitTargetBuffer nVar3) {
        int i;
        int i2;
        byte[] bArr = new byte[nVar.f17100b + nVar2.f17100b + nVar3.f17100b];
        System.arraycopy(nVar.f17099a, 0, bArr, 0, nVar.f17100b);
        System.arraycopy(nVar2.f17099a, 0, bArr, nVar.f17100b, nVar2.f17100b);
        System.arraycopy(nVar3.f17099a, 0, bArr, nVar.f17100b + nVar2.f17100b, nVar3.f17100b);
        ParsableNalUnitBitArray rVar = new ParsableNalUnitBitArray(nVar2.f17099a, 0, nVar2.f17100b);
        rVar.m22747a(44);
        int c = rVar.m22742c(3);
        rVar.m22748a();
        rVar.m22747a(88);
        rVar.m22747a(8);
        int i3 = 0;
        for (int i4 = 0; i4 < c; i4++) {
            if (rVar.m22745b()) {
                i3 += 89;
            }
            if (rVar.m22745b()) {
                i3 += 8;
            }
        }
        rVar.m22747a(i3);
        if (c > 0) {
            rVar.m22747a((8 - c) * 2);
        }
        rVar.m22741d();
        int d = rVar.m22741d();
        if (d == 3) {
            rVar.m22748a();
        }
        int d2 = rVar.m22741d();
        int d3 = rVar.m22741d();
        if (rVar.m22745b()) {
            int d4 = rVar.m22741d();
            int d5 = rVar.m22741d();
            int d6 = rVar.m22741d();
            int d7 = rVar.m22741d();
            i2 = d2 - (((d == 1 || d == 2) ? 2 : 1) * (d4 + d5));
            i = d3 - ((d == 1 ? 2 : 1) * (d6 + d7));
        } else {
            i2 = d2;
            i = d3;
        }
        rVar.m22741d();
        rVar.m22741d();
        int d8 = rVar.m22741d();
        for (int i5 = rVar.m22745b() ? 0 : c; i5 <= c; i5++) {
            rVar.m22741d();
            rVar.m22741d();
            rVar.m22741d();
        }
        rVar.m22741d();
        rVar.m22741d();
        rVar.m22741d();
        rVar.m22741d();
        rVar.m22741d();
        rVar.m22741d();
        if (rVar.m22745b() && rVar.m22745b()) {
            m25423a(rVar);
        }
        rVar.m22747a(2);
        if (rVar.m22745b()) {
            rVar.m22747a(8);
            rVar.m22741d();
            rVar.m22741d();
            rVar.m22748a();
        }
        m25419b(rVar);
        if (rVar.m22745b()) {
            for (int i6 = 0; i6 < rVar.m22741d(); i6++) {
                rVar.m22747a(d8 + 4 + 1);
            }
        }
        rVar.m22747a(2);
        float f = 1.0f;
        if (rVar.m22745b() && rVar.m22745b()) {
            int c2 = rVar.m22742c(8);
            if (c2 == 255) {
                int c3 = rVar.m22742c(16);
                int c4 = rVar.m22742c(16);
                if (!(c3 == 0 || c4 == 0)) {
                    f = c3 / c4;
                }
            } else if (c2 < NalUnitUtil.f20484c.length) {
                f = NalUnitUtil.f20484c[c2];
            } else {
                Log.w(f17011a, "Unexpected aspect_ratio_idc value: " + c2);
            }
            return Format.m26371a(str, MimeTypes.f20461i, (String) null, -1, -1, i2, i, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
        }
        f = 1.0f;
        return Format.m26371a(str, MimeTypes.f20461i, (String) null, -1, -1, i2, i, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
    }

    /* renamed from: a */
    private static void m25423a(ParsableNalUnitBitArray rVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!rVar.m22745b()) {
                    rVar.m22741d();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        rVar.m22739e();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        rVar.m22739e();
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
    private static void m25419b(ParsableNalUnitBitArray rVar) {
        int d = rVar.m22741d();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < d; i2++) {
            if (i2 != 0) {
                z = rVar.m22745b();
            }
            if (z) {
                rVar.m22748a();
                rVar.m22741d();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (rVar.m22745b()) {
                        rVar.m22748a();
                    }
                }
            } else {
                int d2 = rVar.m22741d();
                int d3 = rVar.m22741d();
                i = d2 + d3;
                for (int i4 = 0; i4 < d2; i4++) {
                    rVar.m22741d();
                    rVar.m22748a();
                }
                for (int i5 = 0; i5 < d3; i5++) {
                    rVar.m22741d();
                    rVar.m22748a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H265Reader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.j$a */
    /* loaded from: classes.dex */
    public static final class C2557a {

        /* renamed from: a */
        private static final int f17034a = 2;

        /* renamed from: b */
        private final TrackOutput f17035b;

        /* renamed from: c */
        private long f17036c;

        /* renamed from: d */
        private boolean f17037d;

        /* renamed from: e */
        private int f17038e;

        /* renamed from: f */
        private long f17039f;

        /* renamed from: g */
        private boolean f17040g;

        /* renamed from: h */
        private boolean f17041h;

        /* renamed from: i */
        private boolean f17042i;

        /* renamed from: j */
        private boolean f17043j;

        /* renamed from: k */
        private boolean f17044k;

        /* renamed from: l */
        private long f17045l;

        /* renamed from: m */
        private long f17046m;

        /* renamed from: n */
        private boolean f17047n;

        public C2557a(TrackOutput oVar) {
            this.f17035b = oVar;
        }

        /* renamed from: a */
        public void m25418a() {
            this.f17040g = false;
            this.f17041h = false;
            this.f17042i = false;
            this.f17043j = false;
            this.f17044k = false;
        }

        /* renamed from: a */
        public void m25415a(long j, int i, int i2, long j2) {
            this.f17041h = false;
            this.f17042i = false;
            this.f17039f = j2;
            this.f17038e = 0;
            this.f17036c = j;
            boolean z = true;
            if (i2 >= 32) {
                if (!this.f17044k && this.f17043j) {
                    m25417a(i);
                    this.f17043j = false;
                }
                if (i2 <= 34) {
                    this.f17042i = !this.f17044k;
                    this.f17044k = true;
                }
            }
            this.f17037d = i2 >= 16 && i2 <= 21;
            if (!this.f17037d && i2 > 9) {
                z = false;
            }
            this.f17040g = z;
        }

        /* renamed from: a */
        public void m25414a(byte[] bArr, int i, int i2) {
            if (this.f17040g) {
                int i3 = this.f17038e;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.f17041h = (bArr[i4] & ByteCompanionObject.MIN_VALUE) != 0;
                    this.f17040g = false;
                    return;
                }
                this.f17038e = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m25416a(long j, int i) {
            if (this.f17044k && this.f17041h) {
                this.f17047n = this.f17037d;
                this.f17044k = false;
            } else if (this.f17042i || this.f17041h) {
                if (this.f17043j) {
                    m25417a(i + ((int) (j - this.f17036c)));
                }
                this.f17045l = this.f17036c;
                this.f17046m = this.f17039f;
                this.f17043j = true;
                this.f17047n = this.f17037d;
            }
        }

        /* renamed from: a */
        private void m25417a(int i) {
            boolean z = this.f17047n;
            this.f17035b.mo23972a(this.f17046m, z ? 1 : 0, (int) (this.f17036c - this.f17045l), i, null);
        }
    }
}
