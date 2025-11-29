package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.h */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f16930a = 0;

    /* renamed from: b */
    private static final int f16931b = 179;

    /* renamed from: c */
    private static final int f16932c = 181;

    /* renamed from: d */
    private static final int f16933d = 184;

    /* renamed from: g */
    private static final double[] f16934g = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: e */
    private String f16935e;

    /* renamed from: f */
    private TrackOutput f16936f;

    /* renamed from: h */
    private boolean f16937h;

    /* renamed from: i */
    private long f16938i;

    /* renamed from: j */
    private final boolean[] f16939j = new boolean[4];

    /* renamed from: k */
    private final C2553a f16940k = new C2553a(128);

    /* renamed from: l */
    private long f16941l;

    /* renamed from: m */
    private boolean f16942m;

    /* renamed from: n */
    private long f16943n;

    /* renamed from: o */
    private long f16944o;

    /* renamed from: p */
    private long f16945p;

    /* renamed from: q */
    private boolean f16946q;

    /* renamed from: r */
    private boolean f16947r;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        NalUnitUtil.m22813a(this.f16939j);
        this.f16940k.m25444a();
        this.f16941l = 0L;
        this.f16942m = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f16935e = dVar.m25372c();
        this.f16936f = gVar.mo24200a(dVar.m25373b(), 2);
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f16943n = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) {
        boolean z;
        int d = qVar.m22774d();
        int c = qVar.m22776c();
        byte[] bArr = qVar.f20508a;
        this.f16941l += qVar.m22778b();
        this.f16936f.mo23961a(qVar, qVar.m22778b());
        while (true) {
            int a = NalUnitUtil.m22814a(bArr, d, c, this.f16939j);
            if (a == c) {
                break;
            }
            int i = a + 3;
            int i2 = qVar.f20508a[i] & 255;
            if (!this.f16937h) {
                int i3 = a - d;
                if (i3 > 0) {
                    this.f16940k.m25442a(bArr, d, a);
                }
                if (this.f16940k.m25443a(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> a2 = m25445a(this.f16940k, this.f16935e);
                    this.f16936f.mo23968a((Format) a2.first);
                    this.f16938i = ((Long) a2.second).longValue();
                    this.f16937h = true;
                }
            }
            if (i2 == 0 || i2 == f16931b) {
                int i4 = c - a;
                if (this.f16942m && this.f16947r && this.f16937h) {
                    this.f16936f.mo23972a(this.f16945p, this.f16946q ? 1 : 0, ((int) (this.f16941l - this.f16944o)) - i4, i4, null);
                }
                if (!this.f16942m || this.f16947r) {
                    this.f16944o = this.f16941l - i4;
                    long j = this.f16943n;
                    if (j == C2423C.f15137b) {
                        j = this.f16942m ? this.f16945p + this.f16938i : 0L;
                    }
                    this.f16945p = j;
                    z = false;
                    this.f16946q = false;
                    this.f16943n = C2423C.f15137b;
                    this.f16942m = true;
                } else {
                    z = false;
                }
                if (i2 == 0) {
                    z = true;
                }
                this.f16947r = z;
            } else if (i2 == f16933d) {
                this.f16946q = true;
            }
            d = i;
        }
        if (!this.f16937h) {
            this.f16940k.m25442a(bArr, d, c);
        }
    }

    /* renamed from: a */
    private static Pair<Format, Long> m25445a(C2553a aVar, String str) {
        float f;
        int i;
        byte[] copyOf = Arrays.copyOf(aVar.f16951c, aVar.f16949a);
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
        Format a = Format.m26371a(str, MimeTypes.f20466n, (String) null, -1, -1, i3, i4, -1.0f, Collections.singletonList(copyOf), -1, f, (DrmInitData) null);
        long j = 0;
        int i5 = (copyOf[7] & 15) - 1;
        if (i5 >= 0) {
            double[] dArr = f16934g;
            if (i5 < dArr.length) {
                double d = dArr[i5];
                int i6 = aVar.f16950b + 9;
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
    public static final class C2553a {

        /* renamed from: d */
        private static final byte[] f16948d = {0, 0, 1};

        /* renamed from: a */
        public int f16949a;

        /* renamed from: b */
        public int f16950b;

        /* renamed from: c */
        public byte[] f16951c;

        /* renamed from: e */
        private boolean f16952e;

        public C2553a(int i) {
            this.f16951c = new byte[i];
        }

        /* renamed from: a */
        public void m25444a() {
            this.f16952e = false;
            this.f16949a = 0;
            this.f16950b = 0;
        }

        /* renamed from: a */
        public boolean m25443a(int i, int i2) {
            if (this.f16952e) {
                this.f16949a -= i2;
                if (this.f16950b == 0 && i == H262Reader.f16932c) {
                    this.f16950b = this.f16949a;
                } else {
                    this.f16952e = false;
                    return true;
                }
            } else if (i == H262Reader.f16931b) {
                this.f16952e = true;
            }
            byte[] bArr = f16948d;
            m25442a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m25442a(byte[] bArr, int i, int i2) {
            if (this.f16952e) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f16951c;
                int length = bArr2.length;
                int i4 = this.f16949a;
                if (length < i4 + i3) {
                    this.f16951c = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f16951c, this.f16949a, i3);
                this.f16949a += i3;
            }
        }
    }
}
