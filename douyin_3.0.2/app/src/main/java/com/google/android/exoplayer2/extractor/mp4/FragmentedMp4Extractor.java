package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.text.p174a.CeaUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final int f14462e = 1;

    /* renamed from: f */
    public static final int f14463f = 2;

    /* renamed from: g */
    public static final int f14464g = 4;

    /* renamed from: h */
    public static final int f14465h = 16;

    /* renamed from: i */
    private static final int f14466i = 8;

    /* renamed from: j */
    private static final String f14467j = "FragmentedMp4Extractor";

    /* renamed from: n */
    private static final int f14471n = 0;

    /* renamed from: o */
    private static final int f14472o = 1;

    /* renamed from: p */
    private static final int f14473p = 2;

    /* renamed from: q */
    private static final int f14474q = 3;

    /* renamed from: r */
    private static final int f14475r = 4;
    @Nullable

    /* renamed from: A */
    private final TimestampAdjuster f14476A;

    /* renamed from: B */
    private final ParsableByteArray f14477B;

    /* renamed from: C */
    private final byte[] f14478C;

    /* renamed from: D */
    private final ArrayDeque<Atom.C2179a> f14479D;

    /* renamed from: E */
    private final ArrayDeque<C2175a> f14480E;
    @Nullable

    /* renamed from: F */
    private final TrackOutput f14481F;

    /* renamed from: G */
    private int f14482G;

    /* renamed from: H */
    private int f14483H;

    /* renamed from: I */
    private long f14484I;

    /* renamed from: J */
    private int f14485J;

    /* renamed from: K */
    private ParsableByteArray f14486K;

    /* renamed from: L */
    private long f14487L;

    /* renamed from: M */
    private int f14488M;

    /* renamed from: N */
    private long f14489N;

    /* renamed from: O */
    private long f14490O;

    /* renamed from: P */
    private long f14491P;

    /* renamed from: Q */
    private C2176b f14492Q;

    /* renamed from: R */
    private int f14493R;

    /* renamed from: S */
    private int f14494S;

    /* renamed from: T */
    private int f14495T;

    /* renamed from: U */
    private boolean f14496U;

    /* renamed from: V */
    private ExtractorOutput f14497V;

    /* renamed from: W */
    private TrackOutput[] f14498W;

    /* renamed from: X */
    private TrackOutput[] f14499X;

    /* renamed from: Y */
    private boolean f14500Y;

    /* renamed from: s */
    private final int f14501s;
    @Nullable

    /* renamed from: t */
    private final Track f14502t;

    /* renamed from: u */
    private final List<Format> f14503u;
    @Nullable

    /* renamed from: v */
    private final DrmInitData f14504v;

    /* renamed from: w */
    private final SparseArray<C2176b> f14505w;

    /* renamed from: x */
    private final ParsableByteArray f14506x;

    /* renamed from: y */
    private final ParsableByteArray f14507y;

    /* renamed from: z */
    private final ParsableByteArray f14508z;

    /* renamed from: d */
    public static final ExtractorsFactory f14461d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new FragmentedMp4Extractor()};
        }
    };

    /* renamed from: k */
    private static final int f14468k = C2493ab.m20321h("seig");

    /* renamed from: l */
    private static final byte[] f14469l = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: m */
    private static final Format f14470m = Format.m23787a(null, MimeTypes.f18424ai, Long.MAX_VALUE);

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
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
        this.f14501s = i | (track != null ? 8 : 0);
        this.f14476A = yVar;
        this.f14502t = track;
        this.f14504v = drmInitData;
        this.f14503u = Collections.unmodifiableList(list);
        this.f14481F = oVar;
        this.f14477B = new ParsableByteArray(16);
        this.f14506x = new ParsableByteArray(NalUnitUtil.f18456a);
        this.f14507y = new ParsableByteArray(5);
        this.f14508z = new ParsableByteArray();
        this.f14478C = new byte[16];
        this.f14479D = new ArrayDeque<>();
        this.f14480E = new ArrayDeque<>();
        this.f14505w = new SparseArray<>();
        this.f14490O = C2061C.f13111b;
        this.f14489N = C2061C.f13111b;
        this.f14491P = C2061C.f13111b;
        m22998a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return C2184f.m22908a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14497V = gVar;
        Track track = this.f14502t;
        if (track != null) {
            C2176b bVar = new C2176b(gVar.mo21615a(0, track.f14555d));
            bVar.m22960a(this.f14502t, new DefaultSampleValues(0, 0, 0, 0));
            this.f14505w.put(0, bVar);
            m22979b();
            this.f14497V.mo21617a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        int size = this.f14505w.size();
        for (int i = 0; i < size; i++) {
            this.f14505w.valueAt(i).m22964a();
        }
        this.f14480E.clear();
        this.f14488M = 0;
        this.f14489N = j2;
        this.f14479D.clear();
        m22998a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f14482G) {
                case 0:
                    if (m22975b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    m22970c(fVar);
                    break;
                case 2:
                    m22967d(fVar);
                    break;
                default:
                    if (!m22965e(fVar)) {
                        break;
                    } else {
                        return 0;
                    }
            }
        }
    }

    /* renamed from: a */
    private void m22998a() {
        this.f14482G = 0;
        this.f14485J = 0;
    }

    /* renamed from: b */
    private boolean m22975b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f14485J == 0) {
            if (!fVar.mo23134a(this.f14477B.f18482a, 0, 8, true)) {
                return false;
            }
            this.f14485J = 8;
            this.f14477B.m20190c(0);
            this.f14484I = this.f14477B.m20173q();
            this.f14483H = this.f14477B.m20171s();
        }
        long j = this.f14484I;
        if (j == 1) {
            fVar.mo23130b(this.f14477B.f18482a, 8, 8);
            this.f14485J += 8;
            this.f14484I = this.f14477B.m20206A();
        } else if (j == 0) {
            long d = fVar.mo23125d();
            if (d == -1 && !this.f14479D.isEmpty()) {
                d = this.f14479D.peek().f14664aV;
            }
            if (d != -1) {
                this.f14484I = (d - fVar.mo23128c()) + this.f14485J;
            }
        }
        if (this.f14484I >= this.f14485J) {
            long c = fVar.mo23128c() - this.f14485J;
            if (this.f14483H == Atom.f14580P) {
                int size = this.f14505w.size();
                for (int i = 0; i < size; i++) {
                    TrackFragment hVar = this.f14505w.valueAt(i).f14512b;
                    hVar.f14724b = c;
                    hVar.f14726d = c;
                    hVar.f14725c = c;
                }
            }
            if (this.f14483H == Atom.f14649m) {
                this.f14492Q = null;
                this.f14487L = this.f14484I + c;
                if (!this.f14500Y) {
                    this.f14497V.mo21612a(new SeekMap.C2159b(this.f14490O, c));
                    this.f14500Y = true;
                }
                this.f14482G = 2;
                return true;
            }
            if (m22978b(this.f14483H)) {
                long c2 = (fVar.mo23128c() + this.f14484I) - 8;
                this.f14479D.push(new Atom.C2179a(this.f14483H, c2));
                if (this.f14484I == this.f14485J) {
                    m22996a(c2);
                } else {
                    m22998a();
                }
            } else if (m22997a(this.f14483H)) {
                if (this.f14485J == 8) {
                    long j2 = this.f14484I;
                    if (j2 <= 2147483647L) {
                        this.f14486K = new ParsableByteArray((int) j2);
                        System.arraycopy(this.f14477B.f18482a, 0, this.f14486K.f18482a, 0, 8);
                        this.f14482G = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f14484I <= 2147483647L) {
                this.f14486K = null;
                this.f14482G = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: c */
    private void m22970c(ExtractorInput fVar) throws IOException, InterruptedException {
        int i = ((int) this.f14484I) - this.f14485J;
        ParsableByteArray qVar = this.f14486K;
        if (qVar != null) {
            fVar.mo23130b(qVar.f18482a, 8, i);
            m22989a(new Atom.C2180b(this.f14483H, this.f14486K), fVar.mo23128c());
        } else {
            fVar.mo23132b(i);
        }
        m22996a(fVar.mo23128c());
    }

    /* renamed from: a */
    private void m22996a(long j) throws ParserException {
        while (!this.f14479D.isEmpty() && this.f14479D.peek().f14664aV == j) {
            m22992a(this.f14479D.pop());
        }
        m22998a();
    }

    /* renamed from: a */
    private void m22989a(Atom.C2180b bVar, long j) throws ParserException {
        if (!this.f14479D.isEmpty()) {
            this.f14479D.peek().m22932a(bVar);
        } else if (bVar.f14663aU == Atom.f14570F) {
            Pair<Long, ChunkIndex> a = m22985a(bVar.f14667aV, j);
            this.f14491P = ((Long) a.first).longValue();
            this.f14497V.mo21612a((SeekMap) a.second);
            this.f14500Y = true;
        } else if (bVar.f14663aU == Atom.f14603aL) {
            m22987a(bVar.f14667aV);
        }
    }

    /* renamed from: a */
    private void m22992a(Atom.C2179a aVar) throws ParserException {
        if (aVar.f14663aU == Atom.f14571G) {
            m22974b(aVar);
        } else if (aVar.f14663aU == Atom.f14580P) {
            m22969c(aVar);
        } else if (!this.f14479D.isEmpty()) {
            this.f14479D.peek().m22933a(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m22974b(Atom.C2179a aVar) throws ParserException {
        int i;
        boolean z = true;
        int i2 = 0;
        Assertions.m20399b(this.f14502t == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.f14504v;
        if (drmInitData == null) {
            drmInitData = m22980a(aVar.f14665aW);
        }
        Atom.C2179a e = aVar.m22930e(Atom.f14582R);
        SparseArray sparseArray = new SparseArray();
        long j = C2061C.f13111b;
        int size = e.f14665aW.size();
        for (int i3 = 0; i3 < size; i3++) {
            Atom.C2180b bVar = e.f14665aW.get(i3);
            if (bVar.f14663aU == Atom.f14568D) {
                Pair<Integer, DefaultSampleValues> b = m22972b(bVar.f14667aV);
                sparseArray.put(((Integer) b.first).intValue(), b.second);
            } else if (bVar.f14663aU == Atom.f14583S) {
                j = m22968c(bVar.f14667aV);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.f14666aX.size();
        int i4 = 0;
        while (i4 < size2) {
            Atom.C2179a aVar2 = aVar.f14666aX.get(i4);
            if (aVar2.f14663aU == Atom.f14573I) {
                i = i4;
                size2 = size2;
                Track a = AtomParsers.m23026a(aVar2, aVar.m22931d(Atom.f14572H), j, drmInitData, (this.f14501s & 16) != 0, false);
                if (a != null) {
                    sparseArray2.put(a.f14554c, a);
                }
            } else {
                i = i4;
                size2 = size2;
            }
            i4 = i + 1;
        }
        int size3 = sparseArray2.size();
        if (this.f14505w.size() == 0) {
            while (i2 < size3) {
                Track track = (Track) sparseArray2.valueAt(i2);
                C2176b bVar2 = new C2176b(this.f14497V.mo21615a(i2, track.f14555d));
                bVar2.m22960a(track, m22994a(sparseArray, track.f14554c));
                this.f14505w.put(track.f14554c, bVar2);
                this.f14490O = Math.max(this.f14490O, track.f14558g);
                i2++;
            }
            m22979b();
            this.f14497V.mo21617a();
            return;
        }
        if (this.f14505w.size() != size3) {
            z = false;
        }
        Assertions.m20400b(z);
        while (i2 < size3) {
            Track track2 = (Track) sparseArray2.valueAt(i2);
            this.f14505w.get(track2.f14554c).m22960a(track2, m22994a(sparseArray, track2.f14554c));
            i2++;
        }
    }

    /* renamed from: a */
    private DefaultSampleValues m22994a(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (DefaultSampleValues) Assertions.m20406a(sparseArray.get(i));
    }

    /* renamed from: c */
    private void m22969c(Atom.C2179a aVar) throws ParserException {
        m22991a(aVar, this.f14505w, this.f14501s, this.f14478C);
        DrmInitData a = this.f14504v != null ? null : m22980a(aVar.f14665aW);
        if (a != null) {
            int size = this.f14505w.size();
            for (int i = 0; i < size; i++) {
                this.f14505w.valueAt(i).m22962a(a);
            }
        }
        if (this.f14489N != C2061C.f13111b) {
            int size2 = this.f14505w.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f14505w.valueAt(i2).m22963a(this.f14489N);
            }
            this.f14489N = C2061C.f13111b;
        }
    }

    /* renamed from: b */
    private void m22979b() {
        int i;
        if (this.f14498W == null) {
            this.f14498W = new TrackOutput[2];
            TrackOutput oVar = this.f14481F;
            if (oVar != null) {
                this.f14498W[0] = oVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.f14501s & 4) != 0) {
                i++;
                this.f14498W[i] = this.f14497V.mo21615a(this.f14505w.size(), 4);
            }
            this.f14498W = (TrackOutput[]) Arrays.copyOf(this.f14498W, i);
            for (TrackOutput oVar2 : this.f14498W) {
                oVar2.mo21383a(f14470m);
            }
        }
        if (this.f14499X == null) {
            this.f14499X = new TrackOutput[this.f14503u.size()];
            for (int i2 = 0; i2 < this.f14499X.length; i2++) {
                TrackOutput a = this.f14497V.mo21615a(this.f14505w.size() + 1 + i2, 3);
                a.mo21383a(this.f14503u.get(i2));
                this.f14499X[i2] = a;
            }
        }
    }

    /* renamed from: a */
    private void m22987a(ParsableByteArray qVar) {
        TrackOutput[] oVarArr;
        TrackOutput[] oVarArr2 = this.f14498W;
        if (!(oVarArr2 == null || oVarArr2.length == 0)) {
            qVar.m20190c(12);
            int b = qVar.m20193b();
            qVar.m20203D();
            qVar.m20203D();
            long d = C2493ab.m20331d(qVar.m20173q(), 1000000L, qVar.m20173q());
            for (TrackOutput oVar : this.f14498W) {
                qVar.m20190c(12);
                oVar.mo21376a(qVar, b);
            }
            long j = this.f14491P;
            if (j != C2061C.f13111b) {
                long j2 = j + d;
                TimestampAdjuster yVar = this.f14476A;
                long c = yVar != null ? yVar.m20117c(j2) : j2;
                for (TrackOutput oVar2 : this.f14498W) {
                    oVar2.mo21387a(c, 1, b, 0, null);
                }
                return;
            }
            this.f14480E.addLast(new C2175a(d, b));
            this.f14488M += b;
        }
    }

    /* renamed from: b */
    private static Pair<Integer, DefaultSampleValues> m22972b(ParsableByteArray qVar) {
        qVar.m20190c(12);
        return Pair.create(Integer.valueOf(qVar.m20171s()), new DefaultSampleValues(qVar.m20165y() - 1, qVar.m20165y(), qVar.m20165y(), qVar.m20171s()));
    }

    /* renamed from: c */
    private static long m22968c(ParsableByteArray qVar) {
        qVar.m20190c(8);
        return Atom.m22936a(qVar.m20171s()) == 0 ? qVar.m20173q() : qVar.m20206A();
    }

    /* renamed from: a */
    private static void m22991a(Atom.C2179a aVar, SparseArray<C2176b> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = aVar.f14666aX.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.C2179a aVar2 = aVar.f14666aX.get(i2);
            if (aVar2.f14663aU == Atom.f14581Q) {
                m22973b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    /* renamed from: b */
    private static void m22973b(Atom.C2179a aVar, SparseArray<C2176b> sparseArray, int i, byte[] bArr) throws ParserException {
        C2176b a = m22984a(aVar.m22931d(Atom.f14567C).f14667aV, sparseArray);
        if (a != null) {
            TrackFragment hVar = a.f14512b;
            long j = hVar.f14741s;
            a.m22964a();
            if (aVar.m22931d(Atom.f14566B) != null && (i & 2) == 0) {
                j = m22966d(aVar.m22931d(Atom.f14566B).f14667aV);
            }
            m22990a(aVar, a, j, i);
            TrackEncryptionBox a2 = a.f14513c.m22937a(hVar.f14723a.f14668a);
            Atom.C2180b d = aVar.m22931d(Atom.f14619ah);
            if (d != null) {
                m22988a(a2, d.f14667aV, hVar);
            }
            Atom.C2180b d2 = aVar.m22931d(Atom.f14620ai);
            if (d2 != null) {
                m22983a(d2.f14667aV, hVar);
            }
            Atom.C2180b d3 = aVar.m22931d(Atom.f14624am);
            if (d3 != null) {
                m22971b(d3.f14667aV, hVar);
            }
            Atom.C2180b d4 = aVar.m22931d(Atom.f14621aj);
            Atom.C2180b d5 = aVar.m22931d(Atom.f14622ak);
            if (!(d4 == null || d5 == null)) {
                m22981a(d4.f14667aV, d5.f14667aV, a2 != null ? a2.f14719b : null, hVar);
            }
            int size = aVar.f14665aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                Atom.C2180b bVar = aVar.f14665aW.get(i2);
                if (bVar.f14663aU == Atom.f14623al) {
                    m22982a(bVar.f14667aV, hVar, bArr);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m22990a(Atom.C2179a aVar, C2176b bVar, long j, int i) {
        List<Atom.C2180b> list = aVar.f14665aW;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.C2180b bVar2 = list.get(i4);
            if (bVar2.f14663aU == Atom.f14569E) {
                ParsableByteArray qVar = bVar2.f14667aV;
                qVar.m20190c(12);
                int y = qVar.m20165y();
                if (y > 0) {
                    i3 += y;
                    i2++;
                }
            }
        }
        bVar.f14517g = 0;
        bVar.f14516f = 0;
        bVar.f14515e = 0;
        bVar.f14512b.m22902a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Atom.C2180b bVar3 = list.get(i7);
            if (bVar3.f14663aU == Atom.f14569E) {
                i5++;
                i6 = m22993a(bVar, i5, j, i, bVar3.f14667aV, i6);
            }
        }
    }

    /* renamed from: a */
    private static void m22988a(TrackEncryptionBox gVar, ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        int i;
        int i2 = gVar.f14721d;
        qVar.m20190c(8);
        boolean z = true;
        if ((Atom.m22935b(qVar.m20171s()) & 1) == 1) {
            qVar.m20188d(8);
        }
        int h = qVar.m20182h();
        int y = qVar.m20165y();
        if (y == hVar.f14728f) {
            if (h == 0) {
                boolean[] zArr = hVar.f14736n;
                i = 0;
                for (int i3 = 0; i3 < y; i3++) {
                    int h2 = qVar.m20182h();
                    i += h2;
                    zArr[i3] = h2 > i2;
                }
            } else {
                if (h <= i2) {
                    z = false;
                }
                i = (h * y) + 0;
                Arrays.fill(hVar.f14736n, 0, y, z);
            }
            hVar.m22903a(i);
            return;
        }
        throw new ParserException("Length mismatch: " + y + ", " + hVar.f14728f);
    }

    /* renamed from: a */
    private static void m22983a(ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        qVar.m20190c(8);
        int s = qVar.m20171s();
        if ((Atom.m22935b(s) & 1) == 1) {
            qVar.m20188d(8);
        }
        int y = qVar.m20165y();
        if (y == 1) {
            hVar.f14726d += Atom.m22936a(s) == 0 ? qVar.m20173q() : qVar.m20206A();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + y);
    }

    /* renamed from: a */
    private static C2176b m22984a(ParsableByteArray qVar, SparseArray<C2176b> sparseArray) {
        qVar.m20190c(8);
        int b = Atom.m22935b(qVar.m20171s());
        C2176b b2 = m22976b(sparseArray, qVar.m20171s());
        if (b2 == null) {
            return null;
        }
        if ((b & 1) != 0) {
            long A = qVar.m20206A();
            b2.f14512b.f14725c = A;
            b2.f14512b.f14726d = A;
        }
        DefaultSampleValues bVar = b2.f14514d;
        b2.f14512b.f14723a = new DefaultSampleValues((b & 2) != 0 ? qVar.m20165y() - 1 : bVar.f14668a, (b & 8) != 0 ? qVar.m20165y() : bVar.f14669b, (b & 16) != 0 ? qVar.m20165y() : bVar.f14670c, (b & 32) != 0 ? qVar.m20165y() : bVar.f14671d);
        return b2;
    }

    @Nullable
    /* renamed from: b */
    private static C2176b m22976b(SparseArray<C2176b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    /* renamed from: d */
    private static long m22966d(ParsableByteArray qVar) {
        qVar.m20190c(8);
        return Atom.m22936a(qVar.m20171s()) == 1 ? qVar.m20206A() : qVar.m20173q();
    }

    /* renamed from: a */
    private static int m22993a(C2176b bVar, int i, long j, int i2, ParsableByteArray qVar, int i3) {
        boolean[] zArr;
        long[] jArr;
        long j2;
        int i4;
        qVar.m20190c(8);
        int b = Atom.m22935b(qVar.m20171s());
        Track track = bVar.f14513c;
        TrackFragment hVar = bVar.f14512b;
        DefaultSampleValues bVar2 = hVar.f14723a;
        hVar.f14730h[i] = qVar.m20165y();
        hVar.f14729g[i] = hVar.f14725c;
        if ((b & 1) != 0) {
            long[] jArr2 = hVar.f14729g;
            jArr2[i] = jArr2[i] + qVar.m20171s();
        }
        boolean z = (b & 4) != 0;
        int i5 = bVar2.f14671d;
        if (z) {
            i5 = qVar.m20165y();
        }
        boolean z2 = (b & 256) != 0;
        boolean z3 = (b & 512) != 0;
        boolean z4 = (b & 1024) != 0;
        boolean z5 = (b & 2048) != 0;
        long j3 = 0;
        if (track.f14561j != null && track.f14561j.length == 1 && track.f14561j[0] == 0) {
            j3 = C2493ab.m20331d(track.f14562k[0], 1000L, track.f14556e);
        }
        int[] iArr = hVar.f14731i;
        int[] iArr2 = hVar.f14732j;
        long[] jArr3 = hVar.f14733k;
        boolean[] zArr2 = hVar.f14734l;
        boolean z6 = track.f14555d == 2 && (i2 & 1) != 0;
        int i6 = i3 + hVar.f14730h[i];
        long j4 = track.f14556e;
        if (i > 0) {
            zArr = zArr2;
            jArr = jArr3;
            j2 = hVar.f14741s;
        } else {
            zArr = zArr2;
            jArr = jArr3;
            j2 = j;
        }
        int i7 = i3;
        while (i7 < i6) {
            int y = z2 ? qVar.m20165y() : bVar2.f14669b;
            if (z3) {
                z2 = z2;
                i4 = qVar.m20165y();
            } else {
                z2 = z2;
                i4 = bVar2.f14670c;
            }
            if (i7 == 0 && z) {
                z = z;
            } else if (z4) {
                z = z;
                i5 = qVar.m20171s();
            } else {
                z = z;
                i5 = bVar2.f14671d;
            }
            if (z5) {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = (int) ((qVar.m20171s() * 1000) / j4);
            } else {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = 0;
            }
            jArr[i7] = C2493ab.m20331d(j2, 1000L, j4) - j3;
            iArr[i7] = i4;
            zArr[i7] = ((i5 >> 16) & 1) == 0 && (!z6 || i7 == 0);
            j2 += y;
            i7++;
            i6 = i6;
        }
        hVar.f14741s = j2;
        return i6;
    }

    /* renamed from: a */
    private static void m22982a(ParsableByteArray qVar, TrackFragment hVar, byte[] bArr) throws ParserException {
        qVar.m20190c(8);
        qVar.m20194a(bArr, 0, 16);
        if (Arrays.equals(bArr, f14469l)) {
            m22986a(qVar, 16, hVar);
        }
    }

    /* renamed from: b */
    private static void m22971b(ParsableByteArray qVar, TrackFragment hVar) throws ParserException {
        m22986a(qVar, 0, hVar);
    }

    /* renamed from: a */
    private static void m22986a(ParsableByteArray qVar, int i, TrackFragment hVar) throws ParserException {
        qVar.m20190c(i + 8);
        int b = Atom.m22935b(qVar.m20171s());
        if ((b & 1) == 0) {
            boolean z = (b & 2) != 0;
            int y = qVar.m20165y();
            if (y == hVar.f14728f) {
                Arrays.fill(hVar.f14736n, 0, y, z);
                hVar.m22903a(qVar.m20193b());
                hVar.m22900a(qVar);
                return;
            }
            throw new ParserException("Length mismatch: " + y + ", " + hVar.f14728f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* renamed from: a */
    private static void m22981a(ParsableByteArray qVar, ParsableByteArray qVar2, String str, TrackFragment hVar) throws ParserException {
        qVar.m20190c(8);
        int s = qVar.m20171s();
        if (qVar.m20171s() == f14468k) {
            if (Atom.m22936a(s) == 1) {
                qVar.m20188d(4);
            }
            if (qVar.m20171s() == 1) {
                qVar2.m20190c(8);
                int s2 = qVar2.m20171s();
                if (qVar2.m20171s() == f14468k) {
                    int a = Atom.m22936a(s2);
                    if (a == 1) {
                        if (qVar2.m20173q() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (a >= 2) {
                        qVar2.m20188d(4);
                    }
                    if (qVar2.m20173q() == 1) {
                        qVar2.m20188d(1);
                        int h = qVar2.m20182h();
                        int i = (h & PsExtractor.f15103i) >> 4;
                        int i2 = h & 15;
                        boolean z = qVar2.m20182h() == 1;
                        if (z) {
                            int h2 = qVar2.m20182h();
                            byte[] bArr = new byte[16];
                            qVar2.m20194a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && h2 == 0) {
                                int h3 = qVar2.m20182h();
                                byte[] bArr3 = new byte[h3];
                                qVar2.m20194a(bArr3, 0, h3);
                                bArr2 = bArr3;
                            }
                            hVar.f14735m = true;
                            hVar.f14737o = new TrackEncryptionBox(z, str, h2, bArr, i, i2, bArr2);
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
    private static Pair<Long, ChunkIndex> m22985a(ParsableByteArray qVar, long j) throws ParserException {
        long j2;
        long j3;
        qVar.m20190c(8);
        int a = Atom.m22936a(qVar.m20171s());
        qVar.m20188d(4);
        long q = qVar.m20173q();
        if (a == 0) {
            long q2 = qVar.m20173q();
            j2 = j + qVar.m20173q();
            j3 = q2;
        } else {
            long A = qVar.m20206A();
            j2 = j + qVar.m20206A();
            j3 = A;
        }
        long d = C2493ab.m20331d(j3, 1000000L, q);
        qVar.m20188d(2);
        int i = qVar.m20181i();
        int[] iArr = new int[i];
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        long[] jArr3 = new long[i];
        long j4 = j3;
        long j5 = d;
        int i2 = 0;
        while (i2 < i) {
            int s = qVar.m20171s();
            if ((s & Integer.MIN_VALUE) == 0) {
                long q3 = qVar.m20173q();
                iArr[i2] = s & Integer.MAX_VALUE;
                jArr[i2] = j2;
                jArr3[i2] = j5;
                j4 += q3;
                j5 = C2493ab.m20331d(j4, 1000000L, q);
                jArr2[i2] = j5 - jArr3[i2];
                qVar.m20188d(4);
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
    private void m22967d(ExtractorInput fVar) throws IOException, InterruptedException {
        int size = this.f14505w.size();
        C2176b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackFragment hVar = this.f14505w.valueAt(i).f14512b;
            if (hVar.f14740r && hVar.f14726d < j) {
                long j2 = hVar.f14726d;
                bVar = this.f14505w.valueAt(i);
                j = j2;
            }
        }
        if (bVar == null) {
            this.f14482G = 3;
            return;
        }
        int c = (int) (j - fVar.mo23128c());
        if (c >= 0) {
            fVar.mo23132b(c);
            bVar.f14512b.m22901a(fVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    /* renamed from: e */
    private boolean m22965e(ExtractorInput fVar) throws IOException, InterruptedException {
        TrackOutput.C2185a aVar;
        int i;
        int i2;
        int i3;
        int i4 = 4;
        int i5 = 1;
        int i6 = 0;
        if (this.f14482G == 3) {
            if (this.f14492Q == null) {
                C2176b a = m22995a(this.f14505w);
                if (a == null) {
                    int c = (int) (this.f14487L - fVar.mo23128c());
                    if (c >= 0) {
                        fVar.mo23132b(c);
                        m22998a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int c2 = (int) (a.f14512b.f14729g[a.f14517g] - fVar.mo23128c());
                if (c2 < 0) {
                    Log.w(f14467j, "Ignoring negative offset to sample data.");
                    c2 = 0;
                }
                fVar.mo23132b(c2);
                this.f14492Q = a;
            }
            this.f14493R = this.f14492Q.f14512b.f14731i[this.f14492Q.f14515e];
            if (this.f14492Q.f14515e < this.f14492Q.f14518h) {
                fVar.mo23132b(this.f14493R);
                this.f14492Q.m22957d();
                if (!this.f14492Q.m22959b()) {
                    this.f14492Q = null;
                }
                this.f14482G = 3;
                return true;
            }
            if (this.f14492Q.f14513c.f14560i == 1) {
                this.f14493R -= 8;
                fVar.mo23132b(8);
            }
            this.f14494S = this.f14492Q.m22958c();
            this.f14493R += this.f14494S;
            this.f14482G = 4;
            this.f14495T = 0;
        }
        TrackFragment hVar = this.f14492Q.f14512b;
        Track track = this.f14492Q.f14513c;
        TrackOutput oVar = this.f14492Q.f14511a;
        int i7 = this.f14492Q.f14515e;
        long b = hVar.m22899b(i7) * 1000;
        TimestampAdjuster yVar = this.f14476A;
        long c3 = yVar != null ? yVar.m20117c(b) : b;
        if (track.f14563l == 0) {
            while (true) {
                int i8 = this.f14494S;
                int i9 = this.f14493R;
                if (i8 >= i9) {
                    break;
                }
                this.f14494S += oVar.mo21380a(fVar, i9 - i8, false);
            }
        } else {
            byte[] bArr = this.f14507y.f18482a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i10 = track.f14563l + 1;
            int i11 = 4 - track.f14563l;
            while (this.f14494S < this.f14493R) {
                int i12 = this.f14495T;
                if (i12 == 0) {
                    fVar.mo23130b(bArr, i11, i10);
                    this.f14507y.m20190c(i6);
                    this.f14495T = this.f14507y.m20165y() - i5;
                    this.f14506x.m20190c(i6);
                    oVar.mo21376a(this.f14506x, i4);
                    oVar.mo21376a(this.f14507y, i5);
                    this.f14496U = this.f14499X.length > 0 && NalUnitUtil.m20233a(track.f14559h.f13187h, bArr[i4]);
                    this.f14494S += 5;
                    this.f14493R += i11;
                } else {
                    if (this.f14496U) {
                        this.f14508z.m20199a(i12);
                        fVar.mo23130b(this.f14508z.f18482a, i6, this.f14495T);
                        oVar.mo21376a(this.f14508z, this.f14495T);
                        i3 = this.f14495T;
                        int a2 = NalUnitUtil.m20231a(this.f14508z.f18482a, this.f14508z.m20191c());
                        this.f14508z.m20190c(MimeTypes.f18435i.equals(track.f14559h.f13187h) ? 1 : 0);
                        this.f14508z.m20192b(a2);
                        CeaUtil.m21227a(c3, this.f14508z, this.f14499X);
                    } else {
                        i3 = oVar.mo21380a(fVar, i12, false);
                    }
                    this.f14494S += i3;
                    this.f14495T -= i3;
                    i4 = 4;
                    i5 = 1;
                    i6 = 0;
                }
            }
        }
        boolean z = hVar.f14734l[i7];
        if (hVar.f14735m) {
            i = (z ? 1 : 0) | 1073741824;
            aVar = (hVar.f14737o != null ? hVar.f14737o : track.m22937a(hVar.f14723a.f14668a)).f14720c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        oVar.mo21387a(c3, i, this.f14493R, 0, aVar);
        m22977b(c3);
        if (!this.f14492Q.m22959b()) {
            this.f14492Q = null;
            i2 = 3;
        } else {
            i2 = 3;
        }
        this.f14482G = i2;
        return true;
    }

    /* renamed from: b */
    private void m22977b(long j) {
        while (!this.f14480E.isEmpty()) {
            C2175a removeFirst = this.f14480E.removeFirst();
            this.f14488M -= removeFirst.f14510b;
            long j2 = removeFirst.f14509a + j;
            TimestampAdjuster yVar = this.f14476A;
            if (yVar != null) {
                j2 = yVar.m20117c(j2);
            }
            for (TrackOutput oVar : this.f14498W) {
                oVar.mo21387a(j2, 1, removeFirst.f14510b, this.f14488M, null);
            }
        }
    }

    /* renamed from: a */
    private static C2176b m22995a(SparseArray<C2176b> sparseArray) {
        int size = sparseArray.size();
        C2176b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            C2176b valueAt = sparseArray.valueAt(i);
            if (valueAt.f14517g != valueAt.f14512b.f14727e) {
                long j2 = valueAt.f14512b.f14729g[valueAt.f14517g];
                if (j2 < j) {
                    bVar = valueAt;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    private static DrmInitData m22980a(List<Atom.C2180b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.C2180b bVar = list.get(i);
            if (bVar.f14663aU == Atom.f14590Z) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f14667aV.f18482a;
                UUID a = PsshAtomUtil.m22916a(bArr);
                if (a == null) {
                    Log.w(f14467j, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(a, MimeTypes.f18431e, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: a */
    private static boolean m22997a(int i) {
        return i == Atom.f14588X || i == Atom.f14587W || i == Atom.f14572H || i == Atom.f14570F || i == Atom.f14589Y || i == Atom.f14566B || i == Atom.f14567C || i == Atom.f14584T || i == Atom.f14568D || i == Atom.f14569E || i == Atom.f14590Z || i == Atom.f14619ah || i == Atom.f14620ai || i == Atom.f14624am || i == Atom.f14623al || i == Atom.f14621aj || i == Atom.f14622ak || i == Atom.f14586V || i == Atom.f14583S || i == Atom.f14603aL;
    }

    /* renamed from: b */
    private static boolean m22978b(int i) {
        return i == Atom.f14571G || i == Atom.f14573I || i == Atom.f14574J || i == Atom.f14575K || i == Atom.f14576L || i == Atom.f14580P || i == Atom.f14581Q || i == Atom.f14582R || i == Atom.f14585U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$a */
    /* loaded from: classes.dex */
    public static final class C2175a {

        /* renamed from: a */
        public final long f14509a;

        /* renamed from: b */
        public final int f14510b;

        public C2175a(long j, int i) {
            this.f14509a = j;
            this.f14510b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$b */
    /* loaded from: classes.dex */
    public static final class C2176b {

        /* renamed from: a */
        public final TrackOutput f14511a;

        /* renamed from: c */
        public Track f14513c;

        /* renamed from: d */
        public DefaultSampleValues f14514d;

        /* renamed from: e */
        public int f14515e;

        /* renamed from: f */
        public int f14516f;

        /* renamed from: g */
        public int f14517g;

        /* renamed from: h */
        public int f14518h;

        /* renamed from: b */
        public final TrackFragment f14512b = new TrackFragment();

        /* renamed from: i */
        private final ParsableByteArray f14519i = new ParsableByteArray(1);

        /* renamed from: j */
        private final ParsableByteArray f14520j = new ParsableByteArray();

        public C2176b(TrackOutput oVar) {
            this.f14511a = oVar;
        }

        /* renamed from: a */
        public void m22960a(Track track, DefaultSampleValues bVar) {
            this.f14513c = (Track) Assertions.m20406a(track);
            this.f14514d = (DefaultSampleValues) Assertions.m20406a(bVar);
            this.f14511a.mo21383a(track.f14559h);
            m22964a();
        }

        /* renamed from: a */
        public void m22962a(DrmInitData drmInitData) {
            TrackEncryptionBox a = this.f14513c.m22937a(this.f14512b.f14723a.f14668a);
            this.f14511a.mo21383a(this.f14513c.f14559h.m23791a(drmInitData.m23364a(a != null ? a.f14719b : null)));
        }

        /* renamed from: a */
        public void m22964a() {
            this.f14512b.m22904a();
            this.f14515e = 0;
            this.f14517g = 0;
            this.f14516f = 0;
            this.f14518h = 0;
        }

        /* renamed from: a */
        public void m22963a(long j) {
            long a = C2061C.m23806a(j);
            for (int i = this.f14515e; i < this.f14512b.f14728f && this.f14512b.m22899b(i) < a; i++) {
                if (this.f14512b.f14734l[i]) {
                    this.f14518h = i;
                }
            }
        }

        /* renamed from: b */
        public boolean m22959b() {
            this.f14515e++;
            this.f14516f++;
            int i = this.f14516f;
            int[] iArr = this.f14512b.f14730h;
            int i2 = this.f14517g;
            if (i != iArr[i2]) {
                return true;
            }
            this.f14517g = i2 + 1;
            this.f14516f = 0;
            return false;
        }

        /* renamed from: c */
        public int m22958c() {
            ParsableByteArray qVar;
            int i;
            if (!this.f14512b.f14735m) {
                return 0;
            }
            TrackEncryptionBox e = m22956e();
            if (e.f14721d != 0) {
                qVar = this.f14512b.f14739q;
                i = e.f14721d;
            } else {
                byte[] bArr = e.f14722e;
                this.f14520j.m20195a(bArr, bArr.length);
                qVar = this.f14520j;
                i = bArr.length;
            }
            boolean z = this.f14512b.f14736n[this.f14515e];
            this.f14519i.f18482a[0] = (byte) ((z ? 128 : 0) | i);
            this.f14519i.m20190c(0);
            this.f14511a.mo21376a(this.f14519i, 1);
            this.f14511a.mo21376a(qVar, i);
            if (!z) {
                return i + 1;
            }
            ParsableByteArray qVar2 = this.f14512b.f14739q;
            int i2 = qVar2.m20181i();
            qVar2.m20188d(-2);
            int i3 = (i2 * 6) + 2;
            this.f14511a.mo21376a(qVar2, i3);
            return i + 1 + i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m22957d() {
            if (this.f14512b.f14735m) {
                ParsableByteArray qVar = this.f14512b.f14739q;
                TrackEncryptionBox e = m22956e();
                if (e.f14721d != 0) {
                    qVar.m20188d(e.f14721d);
                }
                if (this.f14512b.f14736n[this.f14515e]) {
                    qVar.m20188d(qVar.m20181i() * 6);
                }
            }
        }

        /* renamed from: e */
        private TrackEncryptionBox m22956e() {
            return this.f14512b.f14737o != null ? this.f14512b.f14737o : this.f14513c.m22937a(this.f14512b.f14723a.f14668a);
        }
    }
}
