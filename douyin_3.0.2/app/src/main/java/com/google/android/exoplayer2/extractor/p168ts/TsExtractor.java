package com.google.android.exoplayer2.extractor.p168ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor */
/* loaded from: classes.dex */
public final class TsExtractor implements Extractor {

    /* renamed from: C */
    private static final int f14768C = 9400;

    /* renamed from: D */
    private static final int f14769D = 5;

    /* renamed from: e */
    public static final int f14771e = 0;

    /* renamed from: f */
    public static final int f14772f = 1;

    /* renamed from: g */
    public static final int f14773g = 2;

    /* renamed from: h */
    public static final int f14774h = 3;

    /* renamed from: i */
    public static final int f14775i = 4;

    /* renamed from: j */
    public static final int f14776j = 15;

    /* renamed from: k */
    public static final int f14777k = 17;

    /* renamed from: l */
    public static final int f14778l = 129;

    /* renamed from: m */
    public static final int f14779m = 138;

    /* renamed from: n */
    public static final int f14780n = 130;

    /* renamed from: o */
    public static final int f14781o = 135;

    /* renamed from: p */
    public static final int f14782p = 2;

    /* renamed from: q */
    public static final int f14783q = 27;

    /* renamed from: r */
    public static final int f14784r = 36;

    /* renamed from: s */
    public static final int f14785s = 21;

    /* renamed from: t */
    public static final int f14786t = 134;

    /* renamed from: u */
    public static final int f14787u = 89;

    /* renamed from: v */
    private static final int f14788v = 188;

    /* renamed from: w */
    private static final int f14789w = 71;

    /* renamed from: x */
    private static final int f14790x = 0;

    /* renamed from: y */
    private static final int f14791y = 8192;

    /* renamed from: E */
    private final int f14793E;

    /* renamed from: F */
    private final List<TimestampAdjuster> f14794F;

    /* renamed from: G */
    private final ParsableByteArray f14795G;

    /* renamed from: H */
    private final SparseIntArray f14796H;

    /* renamed from: I */
    private final TsPayloadReader.AbstractC2200c f14797I;

    /* renamed from: J */
    private final SparseArray<TsPayloadReader> f14798J;

    /* renamed from: K */
    private final SparseBooleanArray f14799K;

    /* renamed from: L */
    private ExtractorOutput f14800L;

    /* renamed from: M */
    private int f14801M;

    /* renamed from: N */
    private boolean f14802N;

    /* renamed from: O */
    private TsPayloadReader f14803O;

    /* renamed from: P */
    private int f14804P;

    /* renamed from: d */
    public static final ExtractorsFactory f14770d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.TsExtractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new TsExtractor()};
        }
    };

    /* renamed from: z */
    private static final long f14792z = C2493ab.m20321h("AC-3");

    /* renamed from: A */
    private static final long f14766A = C2493ab.m20321h("EAC3");

    /* renamed from: B */
    private static final long f14767B = C2493ab.m20321h("HEVC");

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$Mode */
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    /* renamed from: b */
    static /* synthetic */ int m22888b(TsExtractor tsExtractor) {
        int i = tsExtractor.f14801M;
        tsExtractor.f14801M = i + 1;
        return i;
    }

    public TsExtractor() {
        this(0);
    }

    public TsExtractor(int i) {
        this(1, i);
    }

    public TsExtractor(int i, int i2) {
        this(i, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(i2));
    }

    public TsExtractor(int i, TimestampAdjuster yVar, TsPayloadReader.AbstractC2200c cVar) {
        this.f14797I = (TsPayloadReader.AbstractC2200c) Assertions.m20406a(cVar);
        this.f14793E = i;
        if (i == 1 || i == 2) {
            this.f14794F = Collections.singletonList(yVar);
        } else {
            this.f14794F = new ArrayList();
            this.f14794F.add(yVar);
        }
        this.f14795G = new ParsableByteArray(new byte[f14768C], 0);
        this.f14799K = new SparseBooleanArray();
        this.f14798J = new SparseArray<>();
        this.f14796H = new SparseIntArray();
        m22884e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        r2 = r2 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo21707a(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r6 = this;
            com.google.android.exoplayer2.util.q r0 = r6.f14795G
            byte[] r0 = r0.f18482a
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.mo23126c(r0, r1, r2)
            r2 = 0
        L_0x000b:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L_0x0027
            r3 = 0
        L_0x0010:
            r4 = 5
            if (r3 != r4) goto L_0x0018
            r7.mo23132b(r2)
            r7 = 1
            return r7
        L_0x0018:
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L_0x0024
            int r2 = r2 + 1
            goto L_0x000b
        L_0x0024:
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p168ts.TsExtractor.mo21707a(com.google.android.exoplayer2.extractor.f):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14800L = gVar;
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        int size = this.f14794F.size();
        for (int i = 0; i < size; i++) {
            this.f14794F.get(i).m20116d();
        }
        this.f14795G.m20200a();
        this.f14796H.clear();
        m22884e();
        this.f14804P = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        byte[] bArr = this.f14795G.f18482a;
        if (9400 - this.f14795G.m20189d() < f14788v) {
            int b = this.f14795G.m20193b();
            if (b > 0) {
                System.arraycopy(bArr, this.f14795G.m20189d(), bArr, 0, b);
            }
            this.f14795G.m20195a(bArr, b);
        }
        while (this.f14795G.m20193b() < f14788v) {
            int c = this.f14795G.m20191c();
            int a = fVar.mo23135a(bArr, c, 9400 - c);
            if (a == -1) {
                return -1;
            }
            this.f14795G.m20192b(c + a);
        }
        int c2 = this.f14795G.m20191c();
        int d = this.f14795G.m20189d();
        int i = d;
        while (i < c2 && bArr[i] != 71) {
            i++;
        }
        this.f14795G.m20190c(i);
        int i2 = i + f14788v;
        if (i2 > c2) {
            this.f14804P += i - d;
            if (this.f14793E != 2 || this.f14804P <= 376) {
                return 0;
            }
            throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
        }
        this.f14804P = 0;
        int s = this.f14795G.m20171s();
        if ((8388608 & s) != 0) {
            this.f14795G.m20190c(i2);
            return 0;
        }
        boolean z = (4194304 & s) != 0;
        int i3 = (2096896 & s) >> 8;
        boolean z2 = (s & 32) != 0;
        TsPayloadReader uVar = (s & 16) != 0 ? this.f14798J.get(i3) : null;
        if (uVar == null) {
            this.f14795G.m20190c(i2);
            return 0;
        }
        if (this.f14793E != 2) {
            int i4 = s & 15;
            int i5 = this.f14796H.get(i3, i4 - 1);
            this.f14796H.put(i3, i4);
            if (i5 == i4) {
                this.f14795G.m20190c(i2);
                return 0;
            } else if (i4 != ((i5 + 1) & 15)) {
                uVar.mo22794a();
            }
        }
        if (z2) {
            this.f14795G.m20188d(this.f14795G.m20182h());
        }
        this.f14795G.m20192b(i2);
        uVar.mo22793a(this.f14795G, z);
        this.f14795G.m20192b(c2);
        this.f14795G.m20190c(i2);
        return 0;
    }

    /* renamed from: e */
    private void m22884e() {
        this.f14799K.clear();
        this.f14798J.clear();
        SparseArray<TsPayloadReader> a = this.f14797I.mo22791a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            this.f14798J.put(a.keyAt(i), a.valueAt(i));
        }
        this.f14798J.put(0, new SectionReader(new C2187a()));
        this.f14803O = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$a */
    /* loaded from: classes.dex */
    public class C2187a implements SectionPayloadReader {

        /* renamed from: b */
        private final ParsableBitArray f14806b = new ParsableBitArray(new byte[4]);

        @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
        /* renamed from: a */
        public void mo22795a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        }

        public C2187a() {
        }

        @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
        /* renamed from: a */
        public void mo22796a(ParsableByteArray qVar) {
            if (qVar.m20182h() == 0) {
                qVar.m20188d(7);
                int b = qVar.m20193b() / 4;
                for (int i = 0; i < b; i++) {
                    qVar.m20197a(this.f14806b, 4);
                    int c = this.f14806b.m20212c(16);
                    this.f14806b.m20215b(3);
                    if (c == 0) {
                        this.f14806b.m20215b(13);
                    } else {
                        int c2 = this.f14806b.m20212c(13);
                        TsExtractor.this.f14798J.put(c2, new SectionReader(new C2188b(c2)));
                        TsExtractor.m22888b(TsExtractor.this);
                    }
                }
                if (TsExtractor.this.f14793E != 2) {
                    TsExtractor.this.f14798J.remove(0);
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$b */
    /* loaded from: classes.dex */
    private class C2188b implements SectionPayloadReader {

        /* renamed from: b */
        private static final int f14807b = 5;

        /* renamed from: c */
        private static final int f14808c = 10;

        /* renamed from: d */
        private static final int f14809d = 106;

        /* renamed from: e */
        private static final int f14810e = 122;

        /* renamed from: f */
        private static final int f14811f = 123;

        /* renamed from: g */
        private static final int f14812g = 89;

        /* renamed from: h */
        private final ParsableBitArray f14814h = new ParsableBitArray(new byte[5]);

        /* renamed from: i */
        private final SparseArray<TsPayloadReader> f14815i = new SparseArray<>();

        /* renamed from: j */
        private final SparseIntArray f14816j = new SparseIntArray();

        /* renamed from: k */
        private final int f14817k;

        @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
        /* renamed from: a */
        public void mo22795a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        }

        public C2188b(int i) {
            this.f14817k = i;
        }

        @Override // com.google.android.exoplayer2.extractor.p168ts.SectionPayloadReader
        /* renamed from: a */
        public void mo22796a(ParsableByteArray qVar) {
            TimestampAdjuster yVar;
            if (qVar.m20182h() == 2) {
                int i = 0;
                if (TsExtractor.this.f14793E == 1 || TsExtractor.this.f14793E == 2 || TsExtractor.this.f14801M == 1) {
                    yVar = (TimestampAdjuster) TsExtractor.this.f14794F.get(0);
                } else {
                    yVar = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f14794F.get(0)).m20122a());
                    TsExtractor.this.f14794F.add(yVar);
                }
                qVar.m20188d(2);
                int i2 = qVar.m20181i();
                int i3 = 5;
                qVar.m20188d(5);
                qVar.m20197a(this.f14814h, 2);
                int i4 = 4;
                this.f14814h.m20215b(4);
                qVar.m20188d(this.f14814h.m20212c(12));
                if (TsExtractor.this.f14793E == 2 && TsExtractor.this.f14803O == null) {
                    TsPayloadReader.C2199b bVar = new TsPayloadReader.C2199b(21, null, null, new byte[0]);
                    TsExtractor tsExtractor = TsExtractor.this;
                    tsExtractor.f14803O = tsExtractor.f14797I.mo22790a(21, bVar);
                    TsExtractor.this.f14803O.mo22792a(yVar, TsExtractor.this.f14800L, new TsPayloadReader.C2201d(i2, 21, 8192));
                }
                this.f14815i.clear();
                this.f14816j.clear();
                int b = qVar.m20193b();
                while (b > 0) {
                    qVar.m20197a(this.f14814h, i3);
                    int c = this.f14814h.m20212c(8);
                    this.f14814h.m20215b(3);
                    int c2 = this.f14814h.m20212c(13);
                    this.f14814h.m20215b(i4);
                    int c3 = this.f14814h.m20212c(12);
                    TsPayloadReader.C2199b a = m22877a(qVar, c3);
                    if (c == 6) {
                        c = a.f15145a;
                    }
                    b -= c3 + 5;
                    int i5 = TsExtractor.this.f14793E == 2 ? c : c2;
                    if (!TsExtractor.this.f14799K.get(i5)) {
                        TsPayloadReader a2 = (TsExtractor.this.f14793E == 2 && c == 21) ? TsExtractor.this.f14803O : TsExtractor.this.f14797I.mo22790a(c, a);
                        if (TsExtractor.this.f14793E != 2 || c2 < this.f14816j.get(i5, 8192)) {
                            this.f14816j.put(i5, c2);
                            this.f14815i.put(i5, a2);
                        }
                    }
                    i3 = 5;
                    i4 = 4;
                }
                int size = this.f14816j.size();
                for (int i6 = 0; i6 < size; i6++) {
                    int keyAt = this.f14816j.keyAt(i6);
                    TsExtractor.this.f14799K.put(keyAt, true);
                    TsPayloadReader valueAt = this.f14815i.valueAt(i6);
                    if (valueAt != null) {
                        if (valueAt != TsExtractor.this.f14803O) {
                            valueAt.mo22792a(yVar, TsExtractor.this.f14800L, new TsPayloadReader.C2201d(i2, keyAt, 8192));
                        }
                        TsExtractor.this.f14798J.put(this.f14816j.valueAt(i6), valueAt);
                    }
                }
                if (TsExtractor.this.f14793E != 2) {
                    TsExtractor.this.f14798J.remove(this.f14817k);
                    TsExtractor tsExtractor2 = TsExtractor.this;
                    if (tsExtractor2.f14793E != 1) {
                        i = TsExtractor.this.f14801M - 1;
                    }
                    tsExtractor2.f14801M = i;
                    if (TsExtractor.this.f14801M == 0) {
                        TsExtractor.this.f14800L.mo21617a();
                        TsExtractor.this.f14802N = true;
                    }
                } else if (!TsExtractor.this.f14802N) {
                    TsExtractor.this.f14800L.mo21617a();
                    TsExtractor.this.f14801M = 0;
                    TsExtractor.this.f14802N = true;
                }
            }
        }

        /* renamed from: a */
        private TsPayloadReader.C2199b m22877a(ParsableByteArray qVar, int i) {
            int d = qVar.m20189d();
            int i2 = i + d;
            String str = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (qVar.m20189d() < i2) {
                int h = qVar.m20182h();
                int d2 = qVar.m20189d() + qVar.m20182h();
                if (h == 5) {
                    long q = qVar.m20173q();
                    if (q == TsExtractor.f14792z) {
                        i3 = TsExtractor.f14778l;
                    } else if (q == TsExtractor.f14766A) {
                        i3 = TsExtractor.f14781o;
                    } else if (q == TsExtractor.f14767B) {
                        i3 = 36;
                    }
                } else if (h == 106) {
                    i3 = TsExtractor.f14778l;
                } else if (h == 122) {
                    i3 = TsExtractor.f14781o;
                } else if (h == 123) {
                    i3 = TsExtractor.f14779m;
                } else if (h == 10) {
                    str = qVar.m20186e(3).trim();
                } else if (h == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (qVar.m20189d() < d2) {
                        String trim = qVar.m20186e(3).trim();
                        int h2 = qVar.m20182h();
                        byte[] bArr = new byte[4];
                        qVar.m20194a(bArr, 0, 4);
                        arrayList2.add(new TsPayloadReader.C2198a(trim, h2, bArr));
                    }
                    arrayList = arrayList2;
                    i3 = 89;
                }
                qVar.m20188d(d2 - qVar.m20189d());
            }
            qVar.m20190c(i2);
            return new TsPayloadReader.C2199b(i3, str, arrayList, Arrays.copyOfRange(qVar.f18482a, d, i2));
        }
    }
}
