package com.google.android.exoplayer2.extractor.p188ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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
    private static final int f16794C = 9400;

    /* renamed from: D */
    private static final int f16795D = 5;

    /* renamed from: e */
    public static final int f16797e = 0;

    /* renamed from: f */
    public static final int f16798f = 1;

    /* renamed from: g */
    public static final int f16799g = 2;

    /* renamed from: h */
    public static final int f16800h = 3;

    /* renamed from: i */
    public static final int f16801i = 4;

    /* renamed from: j */
    public static final int f16802j = 15;

    /* renamed from: k */
    public static final int f16803k = 17;

    /* renamed from: l */
    public static final int f16804l = 129;

    /* renamed from: m */
    public static final int f16805m = 138;

    /* renamed from: n */
    public static final int f16806n = 130;

    /* renamed from: o */
    public static final int f16807o = 135;

    /* renamed from: p */
    public static final int f16808p = 2;

    /* renamed from: q */
    public static final int f16809q = 27;

    /* renamed from: r */
    public static final int f16810r = 36;

    /* renamed from: s */
    public static final int f16811s = 21;

    /* renamed from: t */
    public static final int f16812t = 134;

    /* renamed from: u */
    public static final int f16813u = 89;

    /* renamed from: v */
    private static final int f16814v = 188;

    /* renamed from: w */
    private static final int f16815w = 71;

    /* renamed from: x */
    private static final int f16816x = 0;

    /* renamed from: y */
    private static final int f16817y = 8192;

    /* renamed from: E */
    private final int f16819E;

    /* renamed from: F */
    private final List<TimestampAdjuster> f16820F;

    /* renamed from: G */
    private final ParsableByteArray f16821G;

    /* renamed from: H */
    private final SparseIntArray f16822H;

    /* renamed from: I */
    private final TsPayloadReader.AbstractC2562c f16823I;

    /* renamed from: J */
    private final SparseArray<TsPayloadReader> f16824J;

    /* renamed from: K */
    private final SparseBooleanArray f16825K;

    /* renamed from: L */
    private ExtractorOutput f16826L;

    /* renamed from: M */
    private int f16827M;

    /* renamed from: N */
    private boolean f16828N;

    /* renamed from: O */
    private TsPayloadReader f16829O;

    /* renamed from: P */
    private int f16830P;

    /* renamed from: d */
    public static final ExtractorsFactory f16796d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.TsExtractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new TsExtractor()};
        }
    };

    /* renamed from: z */
    private static final long f16818z = C2855ab.m22906h("AC-3");

    /* renamed from: A */
    private static final long f16792A = C2855ab.m22906h("EAC3");

    /* renamed from: B */
    private static final long f16793B = C2855ab.m22906h("HEVC");

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$Mode */
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    /* renamed from: b */
    static /* synthetic */ int m25473b(TsExtractor tsExtractor) {
        int i = tsExtractor.f16827M;
        tsExtractor.f16827M = i + 1;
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

    public TsExtractor(int i, TimestampAdjuster yVar, TsPayloadReader.AbstractC2562c cVar) {
        this.f16823I = (TsPayloadReader.AbstractC2562c) Assertions.m22991a(cVar);
        this.f16819E = i;
        if (i == 1 || i == 2) {
            this.f16820F = Collections.singletonList(yVar);
        } else {
            this.f16820F = new ArrayList();
            this.f16820F.add(yVar);
        }
        this.f16821G = new ParsableByteArray(new byte[f16794C], 0);
        this.f16825K = new SparseBooleanArray();
        this.f16824J = new SparseArray<>();
        this.f16822H = new SparseIntArray();
        m25469e();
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
    public boolean mo24292a(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r6 = this;
            com.google.android.exoplayer2.util.q r0 = r6.f16821G
            byte[] r0 = r0.f20508a
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.mo25711c(r0, r1, r2)
            r2 = 0
        L_0x000b:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L_0x0027
            r3 = 0
        L_0x0010:
            r4 = 5
            if (r3 != r4) goto L_0x0018
            r7.mo25717b(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p188ts.TsExtractor.mo24292a(com.google.android.exoplayer2.extractor.f):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16826L = gVar;
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        int size = this.f16820F.size();
        for (int i = 0; i < size; i++) {
            this.f16820F.get(i).m22701d();
        }
        this.f16821G.m22785a();
        this.f16822H.clear();
        m25469e();
        this.f16830P = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        byte[] bArr = this.f16821G.f20508a;
        if (9400 - this.f16821G.m22774d() < f16814v) {
            int b = this.f16821G.m22778b();
            if (b > 0) {
                System.arraycopy(bArr, this.f16821G.m22774d(), bArr, 0, b);
            }
            this.f16821G.m22780a(bArr, b);
        }
        while (this.f16821G.m22778b() < f16814v) {
            int c = this.f16821G.m22776c();
            int a = fVar.mo25720a(bArr, c, 9400 - c);
            if (a == -1) {
                return -1;
            }
            this.f16821G.m22777b(c + a);
        }
        int c2 = this.f16821G.m22776c();
        int d = this.f16821G.m22774d();
        int i = d;
        while (i < c2 && bArr[i] != 71) {
            i++;
        }
        this.f16821G.m22775c(i);
        int i2 = i + f16814v;
        if (i2 > c2) {
            this.f16830P += i - d;
            if (this.f16819E != 2 || this.f16830P <= 376) {
                return 0;
            }
            throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
        }
        this.f16830P = 0;
        int s = this.f16821G.m22756s();
        if ((8388608 & s) != 0) {
            this.f16821G.m22775c(i2);
            return 0;
        }
        boolean z = (4194304 & s) != 0;
        int i3 = (2096896 & s) >> 8;
        boolean z2 = (s & 32) != 0;
        TsPayloadReader uVar = (s & 16) != 0 ? this.f16824J.get(i3) : null;
        if (uVar == null) {
            this.f16821G.m22775c(i2);
            return 0;
        }
        if (this.f16819E != 2) {
            int i4 = s & 15;
            int i5 = this.f16822H.get(i3, i4 - 1);
            this.f16822H.put(i3, i4);
            if (i5 == i4) {
                this.f16821G.m22775c(i2);
                return 0;
            } else if (i4 != ((i5 + 1) & 15)) {
                uVar.mo25379a();
            }
        }
        if (z2) {
            this.f16821G.m22773d(this.f16821G.m22767h());
        }
        this.f16821G.m22777b(i2);
        uVar.mo25378a(this.f16821G, z);
        this.f16821G.m22777b(c2);
        this.f16821G.m22775c(i2);
        return 0;
    }

    /* renamed from: e */
    private void m25469e() {
        this.f16825K.clear();
        this.f16824J.clear();
        SparseArray<TsPayloadReader> a = this.f16823I.mo25376a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            this.f16824J.put(a.keyAt(i), a.valueAt(i));
        }
        this.f16824J.put(0, new SectionReader(new C2549a()));
        this.f16829O = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$a */
    /* loaded from: classes.dex */
    public class C2549a implements SectionPayloadReader {

        /* renamed from: b */
        private final ParsableBitArray f16832b = new ParsableBitArray(new byte[4]);

        @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
        /* renamed from: a */
        public void mo25380a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        }

        public C2549a() {
        }

        @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
        /* renamed from: a */
        public void mo25381a(ParsableByteArray qVar) {
            if (qVar.m22767h() == 0) {
                qVar.m22773d(7);
                int b = qVar.m22778b() / 4;
                for (int i = 0; i < b; i++) {
                    qVar.m22782a(this.f16832b, 4);
                    int c = this.f16832b.m22797c(16);
                    this.f16832b.m22800b(3);
                    if (c == 0) {
                        this.f16832b.m22800b(13);
                    } else {
                        int c2 = this.f16832b.m22797c(13);
                        TsExtractor.this.f16824J.put(c2, new SectionReader(new C2550b(c2)));
                        TsExtractor.m25473b(TsExtractor.this);
                    }
                }
                if (TsExtractor.this.f16819E != 2) {
                    TsExtractor.this.f16824J.remove(0);
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$b */
    /* loaded from: classes.dex */
    private class C2550b implements SectionPayloadReader {

        /* renamed from: b */
        private static final int f16833b = 5;

        /* renamed from: c */
        private static final int f16834c = 10;

        /* renamed from: d */
        private static final int f16835d = 106;

        /* renamed from: e */
        private static final int f16836e = 122;

        /* renamed from: f */
        private static final int f16837f = 123;

        /* renamed from: g */
        private static final int f16838g = 89;

        /* renamed from: h */
        private final ParsableBitArray f16840h = new ParsableBitArray(new byte[5]);

        /* renamed from: i */
        private final SparseArray<TsPayloadReader> f16841i = new SparseArray<>();

        /* renamed from: j */
        private final SparseIntArray f16842j = new SparseIntArray();

        /* renamed from: k */
        private final int f16843k;

        @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
        /* renamed from: a */
        public void mo25380a(TimestampAdjuster yVar, ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        }

        public C2550b(int i) {
            this.f16843k = i;
        }

        @Override // com.google.android.exoplayer2.extractor.p188ts.SectionPayloadReader
        /* renamed from: a */
        public void mo25381a(ParsableByteArray qVar) {
            TimestampAdjuster yVar;
            if (qVar.m22767h() == 2) {
                int i = 0;
                if (TsExtractor.this.f16819E == 1 || TsExtractor.this.f16819E == 2 || TsExtractor.this.f16827M == 1) {
                    yVar = (TimestampAdjuster) TsExtractor.this.f16820F.get(0);
                } else {
                    yVar = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f16820F.get(0)).m22707a());
                    TsExtractor.this.f16820F.add(yVar);
                }
                qVar.m22773d(2);
                int i2 = qVar.m22766i();
                int i3 = 5;
                qVar.m22773d(5);
                qVar.m22782a(this.f16840h, 2);
                int i4 = 4;
                this.f16840h.m22800b(4);
                qVar.m22773d(this.f16840h.m22797c(12));
                if (TsExtractor.this.f16819E == 2 && TsExtractor.this.f16829O == null) {
                    TsPayloadReader.C2561b bVar = new TsPayloadReader.C2561b(21, null, null, new byte[0]);
                    TsExtractor tsExtractor = TsExtractor.this;
                    tsExtractor.f16829O = tsExtractor.f16823I.mo25375a(21, bVar);
                    TsExtractor.this.f16829O.mo25377a(yVar, TsExtractor.this.f16826L, new TsPayloadReader.C2563d(i2, 21, 8192));
                }
                this.f16841i.clear();
                this.f16842j.clear();
                int b = qVar.m22778b();
                while (b > 0) {
                    qVar.m22782a(this.f16840h, i3);
                    int c = this.f16840h.m22797c(8);
                    this.f16840h.m22800b(3);
                    int c2 = this.f16840h.m22797c(13);
                    this.f16840h.m22800b(i4);
                    int c3 = this.f16840h.m22797c(12);
                    TsPayloadReader.C2561b a = m25462a(qVar, c3);
                    if (c == 6) {
                        c = a.f17171a;
                    }
                    b -= c3 + 5;
                    int i5 = TsExtractor.this.f16819E == 2 ? c : c2;
                    if (!TsExtractor.this.f16825K.get(i5)) {
                        TsPayloadReader a2 = (TsExtractor.this.f16819E == 2 && c == 21) ? TsExtractor.this.f16829O : TsExtractor.this.f16823I.mo25375a(c, a);
                        if (TsExtractor.this.f16819E != 2 || c2 < this.f16842j.get(i5, 8192)) {
                            this.f16842j.put(i5, c2);
                            this.f16841i.put(i5, a2);
                        }
                    }
                    i3 = 5;
                    i4 = 4;
                }
                int size = this.f16842j.size();
                for (int i6 = 0; i6 < size; i6++) {
                    int keyAt = this.f16842j.keyAt(i6);
                    TsExtractor.this.f16825K.put(keyAt, true);
                    TsPayloadReader valueAt = this.f16841i.valueAt(i6);
                    if (valueAt != null) {
                        if (valueAt != TsExtractor.this.f16829O) {
                            valueAt.mo25377a(yVar, TsExtractor.this.f16826L, new TsPayloadReader.C2563d(i2, keyAt, 8192));
                        }
                        TsExtractor.this.f16824J.put(this.f16842j.valueAt(i6), valueAt);
                    }
                }
                if (TsExtractor.this.f16819E != 2) {
                    TsExtractor.this.f16824J.remove(this.f16843k);
                    TsExtractor tsExtractor2 = TsExtractor.this;
                    if (tsExtractor2.f16819E != 1) {
                        i = TsExtractor.this.f16827M - 1;
                    }
                    tsExtractor2.f16827M = i;
                    if (TsExtractor.this.f16827M == 0) {
                        TsExtractor.this.f16826L.mo24202a();
                        TsExtractor.this.f16828N = true;
                    }
                } else if (!TsExtractor.this.f16828N) {
                    TsExtractor.this.f16826L.mo24202a();
                    TsExtractor.this.f16827M = 0;
                    TsExtractor.this.f16828N = true;
                }
            }
        }

        /* renamed from: a */
        private TsPayloadReader.C2561b m25462a(ParsableByteArray qVar, int i) {
            int d = qVar.m22774d();
            int i2 = i + d;
            String str = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (qVar.m22774d() < i2) {
                int h = qVar.m22767h();
                int d2 = qVar.m22774d() + qVar.m22767h();
                if (h == 5) {
                    long q = qVar.m22758q();
                    if (q == TsExtractor.f16818z) {
                        i3 = TsExtractor.f16804l;
                    } else if (q == TsExtractor.f16792A) {
                        i3 = TsExtractor.f16807o;
                    } else if (q == TsExtractor.f16793B) {
                        i3 = 36;
                    }
                } else if (h == 106) {
                    i3 = TsExtractor.f16804l;
                } else if (h == 122) {
                    i3 = TsExtractor.f16807o;
                } else if (h == 123) {
                    i3 = TsExtractor.f16805m;
                } else if (h == 10) {
                    str = qVar.m22771e(3).trim();
                } else if (h == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (qVar.m22774d() < d2) {
                        String trim = qVar.m22771e(3).trim();
                        int h2 = qVar.m22767h();
                        byte[] bArr = new byte[4];
                        qVar.m22779a(bArr, 0, 4);
                        arrayList2.add(new TsPayloadReader.C2560a(trim, h2, bArr));
                    }
                    arrayList = arrayList2;
                    i3 = 89;
                }
                qVar.m22773d(d2 - qVar.m22774d());
            }
            qVar.m22775c(i2);
            return new TsPayloadReader.C2561b(i3, str, arrayList, Arrays.copyOfRange(qVar.f20508a, d, i2));
        }
    }
}
