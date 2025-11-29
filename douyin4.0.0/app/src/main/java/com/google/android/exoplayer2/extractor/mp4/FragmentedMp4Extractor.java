package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.text.p194a.CeaUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class FragmentedMp4Extractor implements Extractor {

    /* renamed from: e */
    public static final int f16488e = 1;

    /* renamed from: f */
    public static final int f16489f = 2;

    /* renamed from: g */
    public static final int f16490g = 4;

    /* renamed from: h */
    public static final int f16491h = 16;

    /* renamed from: i */
    private static final int f16492i = 8;

    /* renamed from: j */
    private static final String f16493j = "FragmentedMp4Extractor";

    /* renamed from: n */
    private static final int f16497n = 0;

    /* renamed from: o */
    private static final int f16498o = 1;

    /* renamed from: p */
    private static final int f16499p = 2;

    /* renamed from: q */
    private static final int f16500q = 3;

    /* renamed from: r */
    private static final int f16501r = 4;
    @Nullable

    /* renamed from: A */
    private final TimestampAdjuster f16502A;

    /* renamed from: B */
    private final ParsableByteArray f16503B;

    /* renamed from: C */
    private final byte[] f16504C;

    /* renamed from: D */
    private final ArrayDeque<Atom.C2541a> f16505D;

    /* renamed from: E */
    private final ArrayDeque<C2537a> f16506E;
    @Nullable

    /* renamed from: F */
    private final TrackOutput f16507F;

    /* renamed from: G */
    private int f16508G;

    /* renamed from: H */
    private int f16509H;

    /* renamed from: I */
    private long f16510I;

    /* renamed from: J */
    private int f16511J;

    /* renamed from: K */
    private ParsableByteArray f16512K;

    /* renamed from: L */
    private long f16513L;

    /* renamed from: M */
    private int f16514M;

    /* renamed from: N */
    private long f16515N;

    /* renamed from: O */
    private long f16516O;

    /* renamed from: P */
    private long f16517P;

    /* renamed from: Q */
    private C2538b f16518Q;

    /* renamed from: R */
    private int f16519R;

    /* renamed from: S */
    private int f16520S;

    /* renamed from: T */
    private int f16521T;

    /* renamed from: U */
    private boolean f16522U;

    /* renamed from: V */
    private ExtractorOutput f16523V;

    /* renamed from: W */
    private TrackOutput[] f16524W;

    /* renamed from: X */
    private TrackOutput[] f16525X;

    /* renamed from: Y */
    private boolean f16526Y;

    /* renamed from: s */
    private final int f16527s;
    @Nullable

    /* renamed from: t */
    private final Track f16528t;

    /* renamed from: u */
    private final List<Format> f16529u;
    @Nullable

    /* renamed from: v */
    private final DrmInitData f16530v;

    /* renamed from: w */
    private final SparseArray<C2538b> f16531w;

    /* renamed from: x */
    private final ParsableByteArray f16532x;

    /* renamed from: y */
    private final ParsableByteArray f16533y;

    /* renamed from: z */
    private final ParsableByteArray f16534z;

    /* renamed from: d */
    public static final ExtractorsFactory f16487d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new FragmentedMp4Extractor()};
        }
    };

    /* renamed from: k */
    private static final int f16494k = C2855ab.m22906h("seig");

    /* renamed from: l */
    private static final byte[] f16495l = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: m */
    private static final Format f16496m = Format.m26372a(null, MimeTypes.f20450ai, Long.MAX_VALUE);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster yVar) {
        this(i, yVar, null, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster yVar, @Nullable Track track, @Nullable DrmInitData drmInitData) {
        this(i, yVar, track, drmInitData, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster yVar, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list) {
        this(i, yVar, track, drmInitData, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster yVar, @Nullable Track track, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable TrackOutput oVar) {
        this.f16527s = i | (track != null ? 8 : 0);
        this.f16502A = yVar;
        this.f16528t = track;
        this.f16530v = drmInitData;
        this.f16529u = Collections.unmodifiableList(list);
        this.f16507F = oVar;
        this.f16503B = new ParsableByteArray(16);
        this.f16532x = new ParsableByteArray(NalUnitUtil.f20482a);
        this.f16533y = new ParsableByteArray(5);
        this.f16534z = new ParsableByteArray();
        this.f16504C = new byte[16];
        this.f16505D = new ArrayDeque<>();
        this.f16506E = new ArrayDeque<>();
        this.f16531w = new SparseArray<>();
        this.f16516O = C2423C.f15137b;
        this.f16515N = C2423C.f15137b;
        this.f16517P = C2423C.f15137b;
        m25583a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return C2546f.m25493a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16523V = gVar;
        Track track = this.f16528t;
        if (track != null) {
            C2538b bVar = new C2538b(gVar.mo24200a(0, track.f16581d));
            bVar.m25545a(this.f16528t, new DefaultSampleValues(0, 0, 0, 0));
            this.f16531w.put(0, bVar);
            m25564b();
            this.f16523V.mo24202a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        int size = this.f16531w.size();
        for (int i = 0; i < size; i++) {
            this.f16531w.valueAt(i).m25549a();
        }
        this.f16506E.clear();
        this.f16514M = 0;
        this.f16515N = j2;
        this.f16505D.clear();
        m25583a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f16508G) {
                case 0:
                    if (m25560b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    m25555c(fVar);
                    break;
                case 2:
                    m25552d(fVar);
                    break;
                default:
                    if (!m25550e(fVar)) {
                        break;
                    } else {
                        return 0;
                    }
            }
        }
    }

    /* renamed from: a */
    private void m25583a() {
        this.f16508G = 0;
        this.f16511J = 0;
    }

    /* renamed from: b */
    private boolean m25560b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f16511J == 0) {
            if (!fVar.mo25719a(this.f16503B.f20508a, 0, 8, true)) {
                return false;
            }
            this.f16511J = 8;
            this.f16503B.m22775c(0);
            this.f16510I = this.f16503B.m22758q();
            this.f16509H = this.f16503B.m22756s();
        }
        long j = this.f16510I;
        if (j == 1) {
            fVar.mo25715b(this.f16503B.f20508a, 8, 8);
            this.f16511J += 8;
            this.f16510I = this.f16503B.m22791A();
        } else if (j == 0) {
            long d = fVar.mo25710d();
            if (d == -1 && !this.f16505D.isEmpty()) {
                d = this.f16505D.peek().f16690aV;
            }
            if (d != -1) {
                this.f16510I = (d - fVar.mo25713c()) + this.f16511J;
            }
        }
        if (this.f16510I >= this.f16511J) {
            long c = fVar.mo25713c() - this.f16511J;
            if (this.f16509H == Atom.f16606P) {
                int size = this.f16531w.size();
                for (int i = 0; i < size; i++) {
                    TrackFragment hVar = this.f16531w.valueAt(i).f16538b;
                    hVar.f16750b = c;
                    hVar.f16752d = c;
                    hVar.f16751c = c;
                }
            }
            if (this.f16509H == Atom.f16675m) {
                this.f16518Q = null;
                this.f16513L = this.f16510I + c;
                if (!this.f16526Y) {
                    this.f16523V.mo24197a(new SeekMap.C2521b(this.f16516O, c));
                    this.f16526Y = true;
                }
                this.f16508G = 2;
                return true;
            }
            if (m25563b(this.f16509H)) {
                long c2 = (fVar.mo25713c() + this.f16510I) - 8;
                this.f16505D.push(new Atom.C2541a(this.f16509H, c2));
                if (this.f16510I == this.f16511J) {
                    m25581a(c2);
                } else {
                    m25583a();
                }
            } else if (m25582a(this.f16509H)) {
                if (this.f16511J == 8) {
                    long j2 = this.f16510I;
                    if (j2 <= 2147483647L) {
                        this.f16512K = new ParsableByteArray((int) j2);
                        System.arraycopy(this.f16503B.f20508a, 0, this.f16512K.f20508a, 0, 8);
                        this.f16508G = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f16510I <= 2147483647L) {
                this.f16512K = null;
                this.f16508G = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: c */
    private void m25555c(ExtractorInput fVar) throws IOException, InterruptedException {
        int i = ((int) this.f16510I) - this.f16511J;
        ParsableByteArray qVar = this.f16512K;
        if (qVar != null) {
            fVar.mo25715b(qVar.f20508a, 8, i);
            m25574a(new Atom.C2542b(this.f16509H, this.f16512K), fVar.mo25713c());
        } else {
            fVar.mo25717b(i);
        }
        m25581a(fVar.mo25713c());
    }

    /* renamed from: a */
    private void m25581a(long j) throws ParserException {
        while (!this.f16505D.isEmpty() && this.f16505D.peek().f16690aV == j) {
            m25577a(this.f16505D.pop());
        }
        m25583a();
    }

    /* renamed from: a */
    private void m25574a(Atom.C2542b bVar, long j) throws ParserException {
        if (!this.f16505D.isEmpty()) {
            this.f16505D.peek().m25517a(bVar);
        } else if (bVar.f16689aU == Atom.f16596F) {
            Pair<Long, ChunkIndex> a = m25570a(bVar.f16693aV, j);
            this.f16517P = ((Long) a.first).longValue();
            this.f16523V.mo24197a((SeekMap) a.second);
            this.f16526Y = true;
        } else if (bVar.f16689aU == Atom.f16629aL) {
            m25572a(bVar.f16693aV);
        }
    }

    /* renamed from: a */
    private void m25577a(Atom.C2541a aVar) throws ParserException {
        if (aVar.f16689aU == Atom.f16597G) {
            m25559b(aVar);
        } else if (aVar.f16689aU == Atom.f16606P) {
            m25554c(aVar);
        } else if (!this.f16505D.isEmpty()) {
            this.f16505D.peek().m25518a(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m25559b(Atom.C2541a aVar) throws ParserException {
        int i;
        boolean z = true;
        int i2 = 0;
        Assertions.m22984b(this.f16528t == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.f16530v;
        if (drmInitData == null) {
            drmInitData = m25565a(aVar.f16691aW);
        }
        Atom.C2541a e = aVar.m25515e(Atom.f16608R);
        SparseArray sparseArray = new SparseArray();
        long j = C2423C.f15137b;
        int size = e.f16691aW.size();
        for (int i3 = 0; i3 < size; i3++) {
            Atom.C2542b bVar = e.f16691aW.get(i3);
            if (bVar.f16689aU == Atom.f16594D) {
                Pair<Integer, DefaultSampleValues> b = m25557b(bVar.f16693aV);
                sparseArray.put(((Integer) b.first).intValue(), b.second);
            } else if (bVar.f16689aU == Atom.f16609S) {
                j = m25553c(bVar.f16693aV);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.f16692aX.size();
        int i4 = 0;
        while (i4 < size2) {
            Atom.C2541a aVar2 = aVar.f16692aX.get(i4);
            if (aVar2.f16689aU == Atom.f16599I) {
                i = i4;
                size2 = size2;
                Track a = AtomParsers.m25611a(aVar2, aVar.m25516d(Atom.f16598H), j, drmInitData, (this.f16527s & 16) != 0, false);
                if (a != null) {
                    sparseArray2.put(a.f16580c, a);
                }
            } else {
                i = i4;
                size2 = size2;
            }
            i4 = i + 1;
        }
        int size3 = sparseArray2.size();
        if (this.f16531w.size() == 0) {
            while (i2 < size3) {
                Track track = (Track) sparseArray2.valueAt(i2);
                C2538b bVar2 = new C2538b(this.f16523V.mo24200a(i2, track.f16581d));
                bVar2.m25545a(track, m25579a(sparseArray, track.f16580c));
                this.f16531w.put(track.f16580c, bVar2);
                this.f16516O = Math.max(this.f16516O, track.f16584g);
                i2++;
            }
            m25564b();
            this.f16523V.mo24202a();
            return;
        }
        if (this.f16531w.size() != size3) {
            z = false;
        }
        Assertions.m22985b(z);
        while (i2 < size3) {
            Track track2 = (Track) sparseArray2.valueAt(i2);
            this.f16531w.get(track2.f16580c).m25545a(track2, m25579a(sparseArray, track2.f16580c));
            i2++;
        }
    }

    /* renamed from: a */
    private DefaultSampleValues m25579a(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (DefaultSampleValues) Assertions.m22991a(sparseArray.get(i));
    }

    /* renamed from: c */
    private void m25554c(Atom.C2541a aVar) throws ParserException {
        m25576a(aVar, this.f16531w, this.f16527s, this.f16504C);
        DrmInitData a = this.f16530v != null ? null : m25565a(aVar.f16691aW);
        if (a != null) {
            int size = this.f16531w.size();
            for (int i = 0; i < size; i++) {
                this.f16531w.valueAt(i).m25547a(a);
            }
        }
        if (this.f16515N != C2423C.f15137b) {
            int size2 = this.f16531w.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f16531w.valueAt(i2).m25548a(this.f16515N);
            }
            this.f16515N = C2423C.f15137b;
        }
    }

    /* renamed from: b */
    private void m25564b() {
        int i;
        if (this.f16524W == null) {
            this.f16524W = new TrackOutput[2];
            TrackOutput oVar = this.f16507F;
            if (oVar != null) {
                this.f16524W[0] = oVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.f16527s & 4) != 0) {
                i++;
                this.f16524W[i] = this.f16523V.mo24200a(this.f16531w.size(), 4);
            }
            this.f16524W = (TrackOutput[]) Arrays.copyOf(this.f16524W, i);
            for (TrackOutput oVar2 : this.f16524W) {
                oVar2.mo23968a(f16496m);
            }
        }
        if (this.f16525X == null) {
            this.f16525X = new TrackOutput[this.f16529u.size()];
            for (int i2 = 0; i2 < this.f16525X.length; i2++) {
                TrackOutput a = this.f16523V.mo24200a(this.f16531w.size() + 1 + i2, 3);
                a.mo23968a(this.f16529u.get(i2));
                this.f16525X[i2] = a;
            }
        }
    }

    /* renamed from: a */
    private void m25572a(ParsableByteArray qVar) {
        TrackOutput[] oVarArr;
        TrackOutput[] oVarArr2 = this.f16524W;
        if (!(oVarArr2 == null || oVarArr2.length == 0)) {
            qVar.m22775c(12);
            int b = qVar.m22778b();
            qVar.m22788D();
            qVar.m22788D();
            long d = C2855ab.m22916d(qVar.m22758q(), 1000000L, qVar.m22758q());
            for (TrackOutput oVar : this.f16524W) {
                qVar.m22775c(12);
                oVar.mo23961a(qVar, b);
            }
            long j = this.f16517P;
            if (j != C2423C.f15137b) {
                long j2 = j + d;
                TimestampAdjuster yVar = this.f16502A;
                long c = yVar != null ? yVar.m22702c(j2) : j2;
                for (TrackOutput oVar2 : this.f16524W) {
                    oVar2.mo23972a(c, 1, b, 0, null);
                }
                return;
            }
            this.f16506E.addLast(new C2537a(d, b));
            this.f16514M += b;
        }
    }

    /* renamed from: b */
    private static Pair<Integer, DefaultSampleValues> m25557b(ParsableByteArray qVar) {
        qVar.m22775c(12);
        return Pair.create(Integer.valueOf(qVar.m22756s()), new DefaultSampleValues(qVar.m22750y() - 1, qVar.m22750y(), qVar.m22750y(), qVar.m22756s()));
    }

    /* renamed from: c */
    private static long m25553c(ParsableByteArray qVar) {
        qVar.m22775c(8);
        return Atom.m25521a(qVar.m22756s()) == 0 ? qVar.m22758q() : qVar.m22791A();
    }

    /* renamed from: a */
    private static void m25576a(Atom.C2541a aVar, SparseArray<C2538b> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = aVar.f16692aX.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.C2541a aVar2 = aVar.f16692aX.get(i2);
            if (aVar2.f16689aU == Atom.f16607Q) {
                m25558b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    /* renamed from: b */
    private static void m25558b(Atom.C2541a aVar, SparseArray<C2538b> sparseArray, int i, byte[] bArr) throws ParserException {
        C2538b a = m25569a(aVar.m25516d(Atom.f16593C).f16693aV, sparseArray);
        if (a != null) {
            TrackFragment hVar = a.f16538b;
            long j = hVar.f16767s;
            a.m25549a();
            if (aVar.m25516d(Atom.f16592B) != null && (i & 2) == 0) {
                j = m25551d(aVar.m25516d(Atom.f16592B).f16693aV);
            }
            m25575a(aVar, a, j, i);
            TrackEncryptionBox a2 = a.f16539c.m25522a(hVar.f16749a.f16694a);
            Atom.C2542b d = aVar.m25516d(Atom.f16645ah);
            if (d != null) {
                m25573a(a2, d.f16693aV, hVar);
            }
            Atom.C2542b d2 = aVar.m25516d(Atom.f16646ai);
            if (d2 != null) {
                m25568a(d2.f16693aV, hVar);
            }
            Atom.C2542b d3 = aVar.m25516d(Atom.f16650am);
            if (d3 != null) {
                m25556b(d3.f16693aV, hVar);
            }
            Atom.C2542b d4 = aVar.m25516d(Atom.f16647aj);
            Atom.C2542b d5 = aVar.m25516d(Atom.f16648ak);
            if (!(d4 == null || d5 == null)) {
                m25566a(d4.f16693aV, d5.f16693aV, a2 != null ? a2.f16745b : null, hVar);
            }
            int size = aVar.f16691aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                Atom.C2542b bVar = aVar.f16691aW.get(i2);
                if (bVar.f16689aU == Atom.f16649al) {
                    m25567a(bVar.f16693aV, hVar, bArr);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m25575a(Atom.C2541a aVar, C2538b bVar, long j, int i) {
        List<Atom.C2542b> list = aVar.f16691aW;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.C2542b bVar2 = list.get(i4);
            if (bVar2.f16689aU == Atom.f16595E) {
                ParsableByteArray qVar = bVar2.f16693aV;
                qVar.m22775c(12);
                int y = qVar.m22750y();
                if (y > 0) {
                    i3 += y;
                    i2++;
                }
            }
        }
        bVar.f16543g = 0;
        bVar.f16542f = 0;
        bVar.f16541e = 0;
        bVar.f16538b.m25487a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Atom.C2542b bVar3 = list.get(i7);
            if (bVar3.f16689aU == Atom.f16595E) {
                i5++;
                i6 = m25578a(bVar, i5, j, i, bVar3.f16693aV, i6);
            }
        }
    }

    /* renamed from: a */
    private static void m25573a(TrackEncryptionBox gVar, ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        int i;
        int i2 = gVar.f16747d;
        qVar.m22775c(8);
        boolean z = true;
        if ((Atom.m25520b(qVar.m22756s()) & 1) == 1) {
            qVar.m22773d(8);
        }
        int h = qVar.m22767h();
        int y = qVar.m22750y();
        if (y == hVar.f16754f) {
            if (h == 0) {
                boolean[] zArr = hVar.f16762n;
                i = 0;
                for (int i3 = 0; i3 < y; i3++) {
                    int h2 = qVar.m22767h();
                    i += h2;
                    zArr[i3] = h2 > i2;
                }
            } else {
                if (h <= i2) {
                    z = false;
                }
                i = (h * y) + 0;
                Arrays.fill(hVar.f16762n, 0, y, z);
            }
            hVar.m25488a(i);
            return;
        }
        throw new ParserException("Length mismatch: " + y + ", " + hVar.f16754f);
    }

    /* renamed from: a */
    private static void m25568a(ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        qVar.m22775c(8);
        int s = qVar.m22756s();
        if ((Atom.m25520b(s) & 1) == 1) {
            qVar.m22773d(8);
        }
        int y = qVar.m22750y();
        if (y == 1) {
            hVar.f16752d += Atom.m25521a(s) == 0 ? qVar.m22758q() : qVar.m22791A();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + y);
    }

    /* renamed from: a */
    private static C2538b m25569a(ParsableByteArray qVar, SparseArray<C2538b> sparseArray) {
        qVar.m22775c(8);
        int b = Atom.m25520b(qVar.m22756s());
        C2538b b2 = m25561b(sparseArray, qVar.m22756s());
        if (b2 == null) {
            return null;
        }
        if ((b & 1) != 0) {
            long A = qVar.m22791A();
            b2.f16538b.f16751c = A;
            b2.f16538b.f16752d = A;
        }
        DefaultSampleValues bVar = b2.f16540d;
        b2.f16538b.f16749a = new DefaultSampleValues((b & 2) != 0 ? qVar.m22750y() - 1 : bVar.f16694a, (b & 8) != 0 ? qVar.m22750y() : bVar.f16695b, (b & 16) != 0 ? qVar.m22750y() : bVar.f16696c, (b & 32) != 0 ? qVar.m22750y() : bVar.f16697d);
        return b2;
    }

    @Nullable
    /* renamed from: b */
    private static C2538b m25561b(SparseArray<C2538b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    /* renamed from: d */
    private static long m25551d(ParsableByteArray qVar) {
        qVar.m22775c(8);
        return Atom.m25521a(qVar.m22756s()) == 1 ? qVar.m22791A() : qVar.m22758q();
    }

    /* renamed from: a */
    private static int m25578a(C2538b bVar, int i, long j, int i2, ParsableByteArray qVar, int i3) {
        boolean[] zArr;
        long[] jArr;
        long j2;
        int i4;
        qVar.m22775c(8);
        int b = Atom.m25520b(qVar.m22756s());
        Track track = bVar.f16539c;
        TrackFragment hVar = bVar.f16538b;
        DefaultSampleValues bVar2 = hVar.f16749a;
        hVar.f16756h[i] = qVar.m22750y();
        hVar.f16755g[i] = hVar.f16751c;
        if ((b & 1) != 0) {
            long[] jArr2 = hVar.f16755g;
            jArr2[i] = jArr2[i] + qVar.m22756s();
        }
        boolean z = (b & 4) != 0;
        int i5 = bVar2.f16697d;
        if (z) {
            i5 = qVar.m22750y();
        }
        boolean z2 = (b & 256) != 0;
        boolean z3 = (b & 512) != 0;
        boolean z4 = (b & 1024) != 0;
        boolean z5 = (b & 2048) != 0;
        long j3 = 0;
        if (track.f16587j != null && track.f16587j.length == 1 && track.f16587j[0] == 0) {
            j3 = C2855ab.m22916d(track.f16588k[0], 1000L, track.f16582e);
        }
        int[] iArr = hVar.f16757i;
        int[] iArr2 = hVar.f16758j;
        long[] jArr3 = hVar.f16759k;
        boolean[] zArr2 = hVar.f16760l;
        boolean z6 = track.f16581d == 2 && (i2 & 1) != 0;
        int i6 = i3 + hVar.f16756h[i];
        long j4 = track.f16582e;
        if (i > 0) {
            zArr = zArr2;
            jArr = jArr3;
            j2 = hVar.f16767s;
        } else {
            zArr = zArr2;
            jArr = jArr3;
            j2 = j;
        }
        int i7 = i3;
        while (i7 < i6) {
            int y = z2 ? qVar.m22750y() : bVar2.f16695b;
            if (z3) {
                z2 = z2;
                i4 = qVar.m22750y();
            } else {
                z2 = z2;
                i4 = bVar2.f16696c;
            }
            if (i7 == 0 && z) {
                z = z;
            } else if (z4) {
                z = z;
                i5 = qVar.m22756s();
            } else {
                z = z;
                i5 = bVar2.f16697d;
            }
            if (z5) {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = (int) ((qVar.m22756s() * 1000) / j4);
            } else {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = 0;
            }
            jArr[i7] = C2855ab.m22916d(j2, 1000L, j4) - j3;
            iArr[i7] = i4;
            zArr[i7] = ((i5 >> 16) & 1) == 0 && (!z6 || i7 == 0);
            j2 += y;
            i7++;
            i6 = i6;
        }
        hVar.f16767s = j2;
        return i6;
    }

    /* renamed from: a */
    private static void m25567a(ParsableByteArray qVar, TrackFragment hVar, byte[] bArr) throws ParserException {
        qVar.m22775c(8);
        qVar.m22779a(bArr, 0, 16);
        if (Arrays.equals(bArr, f16495l)) {
            m25571a(qVar, 16, hVar);
        }
    }

    /* renamed from: b */
    private static void m25556b(ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        m25571a(qVar, 0, hVar);
    }

    /* renamed from: a */
    private static void m25571a(ParsableByteArray qVar, int i, TrackFragment hVar) throws ParserException {
        qVar.m22775c(i + 8);
        int b = Atom.m25520b(qVar.m22756s());
        if ((b & 1) == 0) {
            boolean z = (b & 2) != 0;
            int y = qVar.m22750y();
            if (y == hVar.f16754f) {
                Arrays.fill(hVar.f16762n, 0, y, z);
                hVar.m25488a(qVar.m22778b());
                hVar.m25485a(qVar);
                return;
            }
            throw new ParserException("Length mismatch: " + y + ", " + hVar.f16754f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* renamed from: a */
    private static void m25566a(ParsableByteArray qVar, ParsableByteArray qVar2, String str, TrackFragment hVar) throws ParserException {
        qVar.m22775c(8);
        int s = qVar.m22756s();
        if (qVar.m22756s() == f16494k) {
            if (Atom.m25521a(s) == 1) {
                qVar.m22773d(4);
            }
            if (qVar.m22756s() == 1) {
                qVar2.m22775c(8);
                int s2 = qVar2.m22756s();
                if (qVar2.m22756s() == f16494k) {
                    int a = Atom.m25521a(s2);
                    if (a == 1) {
                        if (qVar2.m22758q() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (a >= 2) {
                        qVar2.m22773d(4);
                    }
                    if (qVar2.m22758q() == 1) {
                        qVar2.m22773d(1);
                        int h = qVar2.m22767h();
                        int i = (h & PsExtractor.f17129i) >> 4;
                        int i2 = h & 15;
                        boolean z = qVar2.m22767h() == 1;
                        if (z) {
                            int h2 = qVar2.m22767h();
                            byte[] bArr = new byte[16];
                            qVar2.m22779a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && h2 == 0) {
                                int h3 = qVar2.m22767h();
                                byte[] bArr3 = new byte[h3];
                                qVar2.m22779a(bArr3, 0, h3);
                                bArr2 = bArr3;
                            }
                            hVar.f16761m = true;
                            hVar.f16763o = new TrackEncryptionBox(z, str, h2, bArr, i, i2, bArr2);
                            return;
                        }
                        return;
                    }
                    throw new ParserException("Entry count in sgpd != 1 (unsupported).");
                }
                return;
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    /* renamed from: a */
    private static Pair<Long, ChunkIndex> m25570a(ParsableByteArray qVar, long j) throws ParserException {
        long j2;
        long j3;
        qVar.m22775c(8);
        int a = Atom.m25521a(qVar.m22756s());
        qVar.m22773d(4);
        long q = qVar.m22758q();
        if (a == 0) {
            long q2 = qVar.m22758q();
            j2 = j + qVar.m22758q();
            j3 = q2;
        } else {
            long A = qVar.m22791A();
            j2 = j + qVar.m22791A();
            j3 = A;
        }
        long d = C2855ab.m22916d(j3, 1000000L, q);
        qVar.m22773d(2);
        int i = qVar.m22766i();
        int[] iArr = new int[i];
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        long[] jArr3 = new long[i];
        long j4 = j3;
        long j5 = d;
        int i2 = 0;
        while (i2 < i) {
            int s = qVar.m22756s();
            if ((s & Integer.MIN_VALUE) == 0) {
                long q3 = qVar.m22758q();
                iArr[i2] = s & Integer.MAX_VALUE;
                jArr[i2] = j2;
                jArr3[i2] = j5;
                j4 += q3;
                j5 = C2855ab.m22916d(j4, 1000000L, q);
                jArr2[i2] = j5 - jArr3[i2];
                qVar.m22773d(4);
                j2 += iArr[i2];
                i2++;
                iArr = iArr;
                jArr3 = jArr3;
                jArr2 = jArr2;
                jArr = jArr;
                i = i;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(d), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: d */
    private void m25552d(ExtractorInput fVar) throws IOException, InterruptedException {
        int size = this.f16531w.size();
        C2538b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackFragment hVar = this.f16531w.valueAt(i).f16538b;
            if (hVar.f16766r && hVar.f16752d < j) {
                long j2 = hVar.f16752d;
                bVar = this.f16531w.valueAt(i);
                j = j2;
            }
        }
        if (bVar == null) {
            this.f16508G = 3;
            return;
        }
        int c = (int) (j - fVar.mo25713c());
        if (c >= 0) {
            fVar.mo25717b(c);
            bVar.f16538b.m25486a(fVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    /* renamed from: e */
    private boolean m25550e(ExtractorInput fVar) throws IOException, InterruptedException {
        TrackOutput.C2547a aVar;
        int i;
        int i2;
        int i3;
        int i4 = 4;
        int i5 = 1;
        int i6 = 0;
        if (this.f16508G == 3) {
            if (this.f16518Q == null) {
                C2538b a = m25580a(this.f16531w);
                if (a == null) {
                    int c = (int) (this.f16513L - fVar.mo25713c());
                    if (c >= 0) {
                        fVar.mo25717b(c);
                        m25583a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int c2 = (int) (a.f16538b.f16755g[a.f16543g] - fVar.mo25713c());
                if (c2 < 0) {
                    Log.w(f16493j, "Ignoring negative offset to sample data.");
                    c2 = 0;
                }
                fVar.mo25717b(c2);
                this.f16518Q = a;
            }
            this.f16519R = this.f16518Q.f16538b.f16757i[this.f16518Q.f16541e];
            if (this.f16518Q.f16541e < this.f16518Q.f16544h) {
                fVar.mo25717b(this.f16519R);
                this.f16518Q.m25542d();
                if (!this.f16518Q.m25544b()) {
                    this.f16518Q = null;
                }
                this.f16508G = 3;
                return true;
            }
            if (this.f16518Q.f16539c.f16586i == 1) {
                this.f16519R -= 8;
                fVar.mo25717b(8);
            }
            this.f16520S = this.f16518Q.m25543c();
            this.f16519R += this.f16520S;
            this.f16508G = 4;
            this.f16521T = 0;
        }
        TrackFragment hVar = this.f16518Q.f16538b;
        Track track = this.f16518Q.f16539c;
        TrackOutput oVar = this.f16518Q.f16537a;
        int i7 = this.f16518Q.f16541e;
        long b = hVar.m25484b(i7) * 1000;
        TimestampAdjuster yVar = this.f16502A;
        long c3 = yVar != null ? yVar.m22702c(b) : b;
        if (track.f16589l == 0) {
            while (true) {
                int i8 = this.f16520S;
                int i9 = this.f16519R;
                if (i8 >= i9) {
                    break;
                }
                this.f16520S += oVar.mo23965a(fVar, i9 - i8, false);
            }
        } else {
            byte[] bArr = this.f16533y.f20508a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i10 = track.f16589l + 1;
            int i11 = 4 - track.f16589l;
            while (this.f16520S < this.f16519R) {
                int i12 = this.f16521T;
                if (i12 == 0) {
                    fVar.mo25715b(bArr, i11, i10);
                    this.f16533y.m22775c(i6);
                    this.f16521T = this.f16533y.m22750y() - i5;
                    this.f16532x.m22775c(i6);
                    oVar.mo23961a(this.f16532x, i4);
                    oVar.mo23961a(this.f16533y, i5);
                    this.f16522U = this.f16525X.length > 0 && NalUnitUtil.m22818a(track.f16585h.f15213h, bArr[i4]);
                    this.f16520S += 5;
                    this.f16519R += i11;
                } else {
                    if (this.f16522U) {
                        this.f16534z.m22784a(i12);
                        fVar.mo25715b(this.f16534z.f20508a, i6, this.f16521T);
                        oVar.mo23961a(this.f16534z, this.f16521T);
                        i3 = this.f16521T;
                        int a2 = NalUnitUtil.m22816a(this.f16534z.f20508a, this.f16534z.m22776c());
                        this.f16534z.m22775c(MimeTypes.f20461i.equals(track.f16585h.f15213h) ? 1 : 0);
                        this.f16534z.m22777b(a2);
                        CeaUtil.m23812a(c3, this.f16534z, this.f16525X);
                    } else {
                        i3 = oVar.mo23965a(fVar, i12, false);
                    }
                    this.f16520S += i3;
                    this.f16521T -= i3;
                    i4 = 4;
                    i5 = 1;
                    i6 = 0;
                }
            }
        }
        boolean z = hVar.f16760l[i7];
        if (hVar.f16761m) {
            i = (z ? 1 : 0) | 1073741824;
            aVar = (hVar.f16763o != null ? hVar.f16763o : track.m25522a(hVar.f16749a.f16694a)).f16746c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        oVar.mo23972a(c3, i, this.f16519R, 0, aVar);
        m25562b(c3);
        if (!this.f16518Q.m25544b()) {
            this.f16518Q = null;
            i2 = 3;
        } else {
            i2 = 3;
        }
        this.f16508G = i2;
        return true;
    }

    /* renamed from: b */
    private void m25562b(long j) {
        while (!this.f16506E.isEmpty()) {
            C2537a removeFirst = this.f16506E.removeFirst();
            this.f16514M -= removeFirst.f16536b;
            long j2 = removeFirst.f16535a + j;
            TimestampAdjuster yVar = this.f16502A;
            if (yVar != null) {
                j2 = yVar.m22702c(j2);
            }
            for (TrackOutput oVar : this.f16524W) {
                oVar.mo23972a(j2, 1, removeFirst.f16536b, this.f16514M, null);
            }
        }
    }

    /* renamed from: a */
    private static C2538b m25580a(SparseArray<C2538b> sparseArray) {
        int size = sparseArray.size();
        C2538b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            C2538b valueAt = sparseArray.valueAt(i);
            if (valueAt.f16543g != valueAt.f16538b.f16753e) {
                long j2 = valueAt.f16538b.f16755g[valueAt.f16543g];
                if (j2 < j) {
                    bVar = valueAt;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    private static DrmInitData m25565a(List<Atom.C2542b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.C2542b bVar = list.get(i);
            if (bVar.f16689aU == Atom.f16616Z) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f16693aV.f20508a;
                UUID a = PsshAtomUtil.m25501a(bArr);
                if (a == null) {
                    Log.w(f16493j, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(a, MimeTypes.f20457e, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: a */
    private static boolean m25582a(int i) {
        return i == Atom.f16614X || i == Atom.f16613W || i == Atom.f16598H || i == Atom.f16596F || i == Atom.f16615Y || i == Atom.f16592B || i == Atom.f16593C || i == Atom.f16610T || i == Atom.f16594D || i == Atom.f16595E || i == Atom.f16616Z || i == Atom.f16645ah || i == Atom.f16646ai || i == Atom.f16650am || i == Atom.f16649al || i == Atom.f16647aj || i == Atom.f16648ak || i == Atom.f16612V || i == Atom.f16609S || i == Atom.f16629aL;
    }

    /* renamed from: b */
    private static boolean m25563b(int i) {
        return i == Atom.f16597G || i == Atom.f16599I || i == Atom.f16600J || i == Atom.f16601K || i == Atom.f16602L || i == Atom.f16606P || i == Atom.f16607Q || i == Atom.f16608R || i == Atom.f16611U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$a */
    /* loaded from: classes.dex */
    public static final class C2537a {

        /* renamed from: a */
        public final long f16535a;

        /* renamed from: b */
        public final int f16536b;

        public C2537a(long j, int i) {
            this.f16535a = j;
            this.f16536b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$b */
    /* loaded from: classes.dex */
    public static final class C2538b {

        /* renamed from: a */
        public final TrackOutput f16537a;

        /* renamed from: c */
        public Track f16539c;

        /* renamed from: d */
        public DefaultSampleValues f16540d;

        /* renamed from: e */
        public int f16541e;

        /* renamed from: f */
        public int f16542f;

        /* renamed from: g */
        public int f16543g;

        /* renamed from: h */
        public int f16544h;

        /* renamed from: b */
        public final TrackFragment f16538b = new TrackFragment();

        /* renamed from: i */
        private final ParsableByteArray f16545i = new ParsableByteArray(1);

        /* renamed from: j */
        private final ParsableByteArray f16546j = new ParsableByteArray();

        public C2538b(TrackOutput oVar) {
            this.f16537a = oVar;
        }

        /* renamed from: a */
        public void m25545a(Track track, DefaultSampleValues bVar) {
            this.f16539c = (Track) Assertions.m22991a(track);
            this.f16540d = (DefaultSampleValues) Assertions.m22991a(bVar);
            this.f16537a.mo23968a(track.f16585h);
            m25549a();
        }

        /* renamed from: a */
        public void m25547a(DrmInitData drmInitData) {
            TrackEncryptionBox a = this.f16539c.m25522a(this.f16538b.f16749a.f16694a);
            this.f16537a.mo23968a(this.f16539c.f16585h.m26376a(drmInitData.m25949a(a != null ? a.f16745b : null)));
        }

        /* renamed from: a */
        public void m25549a() {
            this.f16538b.m25489a();
            this.f16541e = 0;
            this.f16543g = 0;
            this.f16542f = 0;
            this.f16544h = 0;
        }

        /* renamed from: a */
        public void m25548a(long j) {
            long a = C2423C.m26391a(j);
            for (int i = this.f16541e; i < this.f16538b.f16754f && this.f16538b.m25484b(i) < a; i++) {
                if (this.f16538b.f16760l[i]) {
                    this.f16544h = i;
                }
            }
        }

        /* renamed from: b */
        public boolean m25544b() {
            this.f16541e++;
            this.f16542f++;
            int i = this.f16542f;
            int[] iArr = this.f16538b.f16756h;
            int i2 = this.f16543g;
            if (i != iArr[i2]) {
                return true;
            }
            this.f16543g = i2 + 1;
            this.f16542f = 0;
            return false;
        }

        /* renamed from: c */
        public int m25543c() {
            ParsableByteArray qVar;
            int i;
            if (!this.f16538b.f16761m) {
                return 0;
            }
            TrackEncryptionBox e = m25541e();
            if (e.f16747d != 0) {
                qVar = this.f16538b.f16765q;
                i = e.f16747d;
            } else {
                byte[] bArr = e.f16748e;
                this.f16546j.m22780a(bArr, bArr.length);
                qVar = this.f16546j;
                i = bArr.length;
            }
            boolean z = this.f16538b.f16762n[this.f16541e];
            this.f16545i.f20508a[0] = (byte) ((z ? 128 : 0) | i);
            this.f16545i.m22775c(0);
            this.f16537a.mo23961a(this.f16545i, 1);
            this.f16537a.mo23961a(qVar, i);
            if (!z) {
                return i + 1;
            }
            ParsableByteArray qVar2 = this.f16538b.f16765q;
            int i2 = qVar2.m22766i();
            qVar2.m22773d(-2);
            int i3 = (i2 * 6) + 2;
            this.f16537a.mo23961a(qVar2, i3);
            return i + 1 + i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m25542d() {
            if (this.f16538b.f16761m) {
                ParsableByteArray qVar = this.f16538b.f16765q;
                TrackEncryptionBox e = m25541e();
                if (e.f16747d != 0) {
                    qVar.m22773d(e.f16747d);
                }
                if (this.f16538b.f16762n[this.f16541e]) {
                    qVar.m22773d(qVar.m22766i() * 6);
                }
            }
        }

        /* renamed from: e */
        private TrackEncryptionBox m25541e() {
            return this.f16538b.f16763o != null ? this.f16538b.f16763o : this.f16539c.m25522a(this.f16538b.f16749a.f16694a);
        }
    }
}
