package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.h */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f14904a = 0;

    /* renamed from: b */
    private static final int f14905b = 179;

    /* renamed from: c */
    private static final int f14906c = 181;

    /* renamed from: d */
    private static final int f14907d = 184;

    /* renamed from: g */
    private static final double[] f14908g = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: e */
    private String f14909e;

    /* renamed from: f */
    private TrackOutput f14910f;

    /* renamed from: h */
    private boolean f14911h;

    /* renamed from: i */
    private long f14912i;

    /* renamed from: j */
    private final boolean[] f14913j = new boolean[4];

    /* renamed from: k */
    private final C2191a f14914k = new C2191a(128);

    /* renamed from: l */
    private long f14915l;

    /* renamed from: m */
    private boolean f14916m;

    /* renamed from: n */
    private long f14917n;

    /* renamed from: o */
    private long f14918o;

    /* renamed from: p */
    private long f14919p;

    /* renamed from: q */
    private boolean f14920q;

    /* renamed from: r */
    private boolean f14921r;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        NalUnitUtil.m20228a(this.f14913j);
        this.f14914k.m22859a();
        this.f14915l = 0L;
        this.f14916m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f14909e = dVar.m22787c();
        this.f14910f = gVar.mo21615a(dVar.m22788b(), 2);
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f14917n = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) {
        boolean z;
        int d = qVar.m20189d();
        int c = qVar.m20191c();
        byte[] bArr = qVar.f18482a;
        this.f14915l += qVar.m20193b();
        this.f14910f.mo21376a(qVar, qVar.m20193b());
        while (true) {
            int a = NalUnitUtil.m20229a(bArr, d, c, this.f14913j);
            if (a == c) {
                break;
            }
            int i = a + 3;
            int i2 = qVar.f18482a[i] & 255;
            if (!this.f14911h) {
                int i3 = a - d;
                if (i3 > 0) {
                    this.f14914k.m22857a(bArr, d, a);
                }
                if (this.f14914k.m22858a(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> a2 = m22860a(this.f14914k, this.f14909e);
                    this.f14910f.mo21383a((Format) a2.first);
                    this.f14912i = ((Long) a2.second).longValue();
                    this.f14911h = true;
                }
            }
            if (i2 == 0 || i2 == f14905b) {
                int i4 = c - a;
                if (this.f14916m && this.f14921r && this.f14911h) {
                    this.f14910f.mo21387a(this.f14919p, this.f14920q ? 1 : 0, ((int) (this.f14915l - this.f14918o)) - i4, i4, null);
                }
                if (!this.f14916m || this.f14921r) {
                    this.f14918o = this.f14915l - i4;
                    long j = this.f14917n;
                    if (j == C2061C.f13111b) {
                        j = this.f14916m ? this.f14919p + this.f14912i : 0L;
                    }
                    this.f14919p = j;
                    z = false;
                    this.f14920q = false;
                    this.f14917n = C2061C.f13111b;
                    this.f14916m = true;
                } else {
                    z = false;
                }
                if (i2 == 0) {
                    z = true;
                }
                this.f14921r = z;
            } else if (i2 == f14907d) {
                this.f14920q = true;
            }
            d = i;
        }
        if (!this.f14911h) {
            this.f14914k.m22857a(bArr, d, c);
        }
    }

    /* renamed from: a */
    private static Pair<Format, Long> m22860a(C2191a aVar, String str) {
        float f;
        int i;
        byte[] copyOf = Arrays.copyOf(aVar.f14925c, aVar.f14923a);
        int i2 = copyOf[5] & 255;
        int i3 = ((copyOf[4] & 255) << 4) | (i2 >> 4);
        int i4 = ((i2 & 15) << 8) | (copyOf[6] & 255);
        switch ((copyOf[7] & 240) >> 4) {
            case 2:
                f = (i4 * 4) / (i3 * 3);
                break;
            case 3:
                f = (i4 * 16) / (i3 * 9);
                break;
            case 4:
                f = (i4 * 121) / (i3 * 100);
                break;
            default:
                f = 1.0f;
                break;
        }
        Format a = Format.m23786a(str, MimeTypes.f18440n, (String) null, -1, -1, i3, i4, -1.0f, Collections.singletonList(copyOf), -1, f, (DrmInitData) null);
        long j = 0;
        int i5 = (copyOf[7] & 15) - 1;
        if (i5 >= 0) {
            double[] dArr = f14908g;
            if (i5 < dArr.length) {
                double d = dArr[i5];
                int i6 = aVar.f14924b + 9;
                int i7 = (copyOf[i6] & 96) >> 5;
                if (i7 != (copyOf[i6] & 31)) {
                    d *= (i7 + 1.0d) / (i + 1);
                }
                j = (long) (1000000.0d / d);
            }
        }
        return Pair.create(a, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: H262Reader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.h$a */
    /* loaded from: classes.dex */
    public static final class C2191a {

        /* renamed from: d */
        private static final byte[] f14922d = {0, 0, 1};

        /* renamed from: a */
        public int f14923a;

        /* renamed from: b */
        public int f14924b;

        /* renamed from: c */
        public byte[] f14925c;

        /* renamed from: e */
        private boolean f14926e;

        public C2191a(int i) {
            this.f14925c = new byte[i];
        }

        /* renamed from: a */
        public void m22859a() {
            this.f14926e = false;
            this.f14923a = 0;
            this.f14924b = 0;
        }

        /* renamed from: a */
        public boolean m22858a(int i, int i2) {
            if (this.f14926e) {
                this.f14923a -= i2;
                if (this.f14924b == 0 && i == H262Reader.f14906c) {
                    this.f14924b = this.f14923a;
                } else {
                    this.f14926e = false;
                    return true;
                }
            } else if (i == H262Reader.f14905b) {
                this.f14926e = true;
            }
            byte[] bArr = f14922d;
            m22857a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m22857a(byte[] bArr, int i, int i2) {
            if (this.f14926e) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f14925c;
                int length = bArr2.length;
                int i4 = this.f14923a;
                if (length < i4 + i3) {
                    this.f14925c = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f14925c, this.f14923a, i3);
                this.f14923a += i3;
            }
        }
    }
}
