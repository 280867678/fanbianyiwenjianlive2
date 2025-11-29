package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.AtomParsers;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    /* renamed from: e */
    public static final int f14522e = 1;

    /* renamed from: f */
    private static final int f14523f = 0;

    /* renamed from: g */
    private static final int f14524g = 1;

    /* renamed from: h */
    private static final int f14525h = 2;

    /* renamed from: j */
    private static final long f14527j = 262144;

    /* renamed from: k */
    private static final long f14528k = 10485760;

    /* renamed from: A */
    private long[][] f14529A;

    /* renamed from: B */
    private int f14530B;

    /* renamed from: C */
    private long f14531C;

    /* renamed from: D */
    private boolean f14532D;

    /* renamed from: l */
    private final int f14533l;

    /* renamed from: m */
    private final ParsableByteArray f14534m;

    /* renamed from: n */
    private final ParsableByteArray f14535n;

    /* renamed from: o */
    private final ParsableByteArray f14536o;

    /* renamed from: p */
    private final ArrayDeque<Atom.C2179a> f14537p;

    /* renamed from: q */
    private int f14538q;

    /* renamed from: r */
    private int f14539r;

    /* renamed from: s */
    private long f14540s;

    /* renamed from: t */
    private int f14541t;

    /* renamed from: u */
    private ParsableByteArray f14542u;

    /* renamed from: v */
    private int f14543v;

    /* renamed from: w */
    private int f14544w;

    /* renamed from: x */
    private int f14545x;

    /* renamed from: y */
    private ExtractorOutput f14546y;

    /* renamed from: z */
    private C2178a[] f14547z;

    /* renamed from: d */
    public static final ExtractorsFactory f14521d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new Mp4Extractor()};
        }
    };

    /* renamed from: i */
    private static final int f14526i = C2493ab.m20321h("qt  ");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int i) {
        this.f14533l = i;
        this.f14536o = new ParsableByteArray(16);
        this.f14537p = new ArrayDeque<>();
        this.f14534m = new ParsableByteArray(NalUnitUtil.f18456a);
        this.f14535n = new ParsableByteArray(4);
        this.f14543v = -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return C2184f.m22906b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14546y = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14537p.clear();
        this.f14541t = 0;
        this.f14543v = -1;
        this.f14544w = 0;
        this.f14545x = 0;
        if (j == 0) {
            m22939d();
        } else if (this.f14547z != null) {
            m22938d(j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f14538q) {
                case 0:
                    if (m22943b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    if (!m22942b(fVar, lVar)) {
                        break;
                    } else {
                        return 1;
                    }
                case 2:
                    return m22940c(fVar, lVar);
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return this.f14531C;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        long j2;
        long j3;
        long j4;
        int b;
        C2178a[] aVarArr = this.f14547z;
        if (aVarArr.length == 0) {
            return new SeekMap.C2158a(SeekPoint.f14750a);
        }
        int i = this.f14530B;
        if (i != -1) {
            TrackSampleTable iVar = aVarArr[i].f14549b;
            int a = m22950a(iVar, j);
            if (a == -1) {
                return new SeekMap.C2158a(SeekPoint.f14750a);
            }
            long j5 = iVar.f14747f[a];
            j2 = iVar.f14744c[a];
            if (j5 >= j || a >= iVar.f14743b - 1 || (b = iVar.m22897b(j)) == -1 || b == a) {
                j3 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = iVar.f14747f[b];
                j3 = iVar.f14744c[b];
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C2178a[] aVarArr2 = this.f14547z;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.f14530B) {
                TrackSampleTable iVar2 = aVarArr2[i2].f14549b;
                long a2 = m22949a(iVar2, j, j2);
                if (j4 != C2061C.f13111b) {
                    j3 = m22949a(iVar2, j4, j3);
                    j2 = a2;
                } else {
                    j2 = a2;
                }
            }
            i2++;
        }
        SeekPoint nVar = new SeekPoint(j, j2);
        if (j4 == C2061C.f13111b) {
            return new SeekMap.C2158a(nVar);
        }
        return new SeekMap.C2158a(nVar, new SeekPoint(j4, j3));
    }

    /* renamed from: d */
    private void m22939d() {
        this.f14538q = 0;
        this.f14541t = 0;
    }

    /* renamed from: b */
    private boolean m22943b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f14541t == 0) {
            if (!fVar.mo23134a(this.f14536o.f18482a, 0, 8, true)) {
                return false;
            }
            this.f14541t = 8;
            this.f14536o.m20190c(0);
            this.f14540s = this.f14536o.m20173q();
            this.f14539r = this.f14536o.m20171s();
        }
        long j = this.f14540s;
        if (j == 1) {
            fVar.mo23130b(this.f14536o.f18482a, 8, 8);
            this.f14541t += 8;
            this.f14540s = this.f14536o.m20206A();
        } else if (j == 0) {
            long d = fVar.mo23125d();
            if (d == -1 && !this.f14537p.isEmpty()) {
                d = this.f14537p.peek().f14664aV;
            }
            if (d != -1) {
                this.f14540s = (d - fVar.mo23128c()) + this.f14541t;
            }
        }
        if (this.f14540s >= this.f14541t) {
            if (m22945b(this.f14539r)) {
                long c = (fVar.mo23128c() + this.f14540s) - this.f14541t;
                this.f14537p.push(new Atom.C2179a(this.f14539r, c));
                if (this.f14540s == this.f14541t) {
                    m22953a(c);
                } else {
                    m22939d();
                }
            } else if (m22954a(this.f14539r)) {
                Assertions.m20400b(this.f14541t == 8);
                Assertions.m20400b(this.f14540s <= 2147483647L);
                this.f14542u = new ParsableByteArray((int) this.f14540s);
                System.arraycopy(this.f14536o.f18482a, 0, this.f14542u.f18482a, 0, 8);
                this.f14538q = 1;
            } else {
                this.f14542u = null;
                this.f14538q = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: b */
    private boolean m22942b(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        boolean z;
        long j = this.f14540s - this.f14541t;
        long c = fVar.mo23128c() + j;
        ParsableByteArray qVar = this.f14542u;
        if (qVar != null) {
            fVar.mo23130b(qVar.f18482a, this.f14541t, (int) j);
            if (this.f14539r == Atom.f14642f) {
                this.f14532D = m22948a(this.f14542u);
            } else if (!this.f14537p.isEmpty()) {
                this.f14537p.peek().m22932a(new Atom.C2180b(this.f14539r, this.f14542u));
            }
        } else if (j < 262144) {
            fVar.mo23132b((int) j);
        } else {
            lVar.f14101a = fVar.mo23128c() + j;
            z = true;
            m22953a(c);
            return !z && this.f14538q != 2;
        }
        z = false;
        m22953a(c);
        if (!z) {
        }
    }

    /* renamed from: a */
    private void m22953a(long j) throws ParserException {
        while (!this.f14537p.isEmpty() && this.f14537p.peek().f14664aV == j) {
            Atom.C2179a pop = this.f14537p.pop();
            if (pop.f14663aU == Atom.f14571G) {
                m22952a(pop);
                this.f14537p.clear();
                this.f14538q = 2;
            } else if (!this.f14537p.isEmpty()) {
                this.f14537p.peek().m22933a(pop);
            }
        }
        if (this.f14538q != 2) {
            m22939d();
        }
    }

    /* renamed from: a */
    private void m22952a(Atom.C2179a aVar) throws ParserException {
        Metadata metadata;
        ArrayList<TrackSampleTable> arrayList;
        ArrayList arrayList2 = new ArrayList();
        GaplessInfoHolder iVar = new GaplessInfoHolder();
        Atom.C2180b d = aVar.m22931d(Atom.f14597aF);
        if (d != null) {
            metadata = AtomParsers.m23025a(d, this.f14532D);
            if (metadata != null) {
                iVar.m23102a(metadata);
            }
        } else {
            metadata = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayList = m22951a(aVar, iVar, (this.f14533l & 1) != 0);
        } catch (AtomParsers.UnhandledEditListException unused) {
            iVar = new GaplessInfoHolder();
            arrayList = m22951a(aVar, iVar, true);
        }
        int size = arrayList.size();
        int i3 = -1;
        long j = C2061C.f13111b;
        while (i2 < size) {
            TrackSampleTable iVar2 = arrayList.get(i2);
            Track track = iVar2.f14742a;
            C2178a aVar2 = new C2178a(track, iVar2, this.f14546y.mo21615a(i2, track.f14555d));
            Format a = track.f14559h.m23795a(iVar2.f14746e + 30);
            if (track.f14555d == i) {
                if (iVar.m23104a()) {
                    a = a.m23794a(iVar.f14083b, iVar.f14084c);
                }
                if (metadata != null) {
                    a = a.m23790a(metadata);
                }
            }
            aVar2.f14550c.mo21383a(a);
            j = Math.max(j, track.f14558g != C2061C.f13111b ? track.f14558g : iVar2.f14749h);
            if (track.f14555d == 2 && i3 == -1) {
                i3 = arrayList2.size();
            }
            arrayList2.add(aVar2);
            i2++;
            i = 1;
        }
        this.f14530B = i3;
        this.f14531C = j;
        this.f14547z = (C2178a[]) arrayList2.toArray(new C2178a[arrayList2.size()]);
        this.f14529A = m22947a(this.f14547z);
        this.f14546y.mo21617a();
        this.f14546y.mo21612a(this);
    }

    /* renamed from: a */
    private ArrayList<TrackSampleTable> m22951a(Atom.C2179a aVar, GaplessInfoHolder iVar, boolean z) throws ParserException {
        Track a;
        ArrayList<TrackSampleTable> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.f14666aX.size(); i++) {
            Atom.C2179a aVar2 = aVar.f14666aX.get(i);
            if (aVar2.f14663aU == Atom.f14573I && (a = AtomParsers.m23026a(aVar2, aVar.m22931d(Atom.f14572H), (long) C2061C.f13111b, (DrmInitData) null, z, this.f14532D)) != null) {
                TrackSampleTable a2 = AtomParsers.m23028a(a, aVar2.m22930e(Atom.f14574J).m22930e(Atom.f14575K).m22930e(Atom.f14576L), iVar);
                if (a2.f14743b != 0) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private int m22940c(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int i;
        long c = fVar.mo23128c();
        if (this.f14543v == -1) {
            this.f14543v = m22941c(c);
            if (this.f14543v == -1) {
                return -1;
            }
        }
        C2178a aVar = this.f14547z[this.f14543v];
        TrackOutput oVar = aVar.f14550c;
        int i2 = aVar.f14551d;
        long j = aVar.f14549b.f14744c[i2];
        int i3 = aVar.f14549b.f14745d[i2];
        long j2 = (j - c) + this.f14544w;
        if (j2 < 0 || j2 >= 262144) {
            lVar.f14101a = j;
            return 1;
        }
        if (aVar.f14548a.f14560i == 1) {
            j2 += 8;
            i3 -= 8;
        }
        fVar.mo23132b((int) j2);
        if (aVar.f14548a.f14563l != 0) {
            byte[] bArr = this.f14535n.f18482a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i4 = aVar.f14548a.f14563l;
            int i5 = 4 - aVar.f14548a.f14563l;
            while (this.f14544w < i3) {
                int i6 = this.f14545x;
                if (i6 == 0) {
                    fVar.mo23130b(this.f14535n.f18482a, i5, i4);
                    this.f14535n.m20190c(0);
                    this.f14545x = this.f14535n.m20165y();
                    this.f14534m.m20190c(0);
                    oVar.mo21376a(this.f14534m, 4);
                    this.f14544w += 4;
                    i3 += i5;
                } else {
                    int a = oVar.mo21380a(fVar, i6, false);
                    this.f14544w += a;
                    this.f14545x -= a;
                }
            }
            i = i3;
        } else {
            while (true) {
                int i7 = this.f14544w;
                if (i7 >= i3) {
                    break;
                }
                int a2 = oVar.mo21380a(fVar, i3 - i7, false);
                this.f14544w += a2;
                this.f14545x -= a2;
            }
            i = i3;
        }
        oVar.mo21387a(aVar.f14549b.f14747f[i2], aVar.f14549b.f14748g[i2], i, 0, null);
        aVar.f14551d++;
        this.f14543v = -1;
        this.f14544w = 0;
        this.f14545x = 0;
        return 0;
    }

    /* renamed from: c */
    private int m22941c(long j) {
        int i = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            C2178a[] aVarArr = this.f14547z;
            if (i >= aVarArr.length) {
                break;
            }
            C2178a aVar = aVarArr[i];
            int i4 = aVar.f14551d;
            if (i4 != aVar.f14549b.f14743b) {
                long j5 = aVar.f14549b.f14744c[i4];
                long j6 = this.f14529A[i][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    i3 = i;
                    j4 = j7;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i2 = i;
                    j2 = j6;
                }
            }
            i++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + f14528k) ? i3 : i2;
    }

    /* renamed from: d */
    private void m22938d(long j) {
        C2178a[] aVarArr;
        for (C2178a aVar : this.f14547z) {
            TrackSampleTable iVar = aVar.f14549b;
            int a = iVar.m22898a(j);
            if (a == -1) {
                a = iVar.m22897b(j);
            }
            aVar.f14551d = a;
        }
    }

    /* renamed from: a */
    private static long[][] m22947a(C2178a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].f14549b.f14743b];
            jArr2[i] = aVarArr[i].f14549b.f14747f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += aVarArr[i3].f14549b.f14745d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = aVarArr[i3].f14549b.f14747f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    private static long m22949a(TrackSampleTable iVar, long j, long j2) {
        int a = m22950a(iVar, j);
        return a == -1 ? j2 : Math.min(iVar.f14744c[a], j2);
    }

    /* renamed from: a */
    private static int m22950a(TrackSampleTable iVar, long j) {
        int a = iVar.m22898a(j);
        return a == -1 ? iVar.m22897b(j) : a;
    }

    /* renamed from: a */
    private static boolean m22948a(ParsableByteArray qVar) {
        qVar.m20190c(8);
        if (qVar.m20171s() == f14526i) {
            return true;
        }
        qVar.m20188d(4);
        while (qVar.m20193b() > 0) {
            if (qVar.m20171s() == f14526i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m22954a(int i) {
        return i == Atom.f14587W || i == Atom.f14572H || i == Atom.f14588X || i == Atom.f14589Y || i == Atom.f14629ar || i == Atom.f14630as || i == Atom.f14631at || i == Atom.f14586V || i == Atom.f14632au || i == Atom.f14633av || i == Atom.f14634aw || i == Atom.f14635ax || i == Atom.f14636ay || i == Atom.f14584T || i == Atom.f14642f || i == Atom.f14597aF;
    }

    /* renamed from: b */
    private static boolean m22945b(int i) {
        return i == Atom.f14571G || i == Atom.f14573I || i == Atom.f14574J || i == Atom.f14575K || i == Atom.f14576L || i == Atom.f14585U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$a */
    /* loaded from: classes.dex */
    public static final class C2178a {

        /* renamed from: a */
        public final Track f14548a;

        /* renamed from: b */
        public final TrackSampleTable f14549b;

        /* renamed from: c */
        public final TrackOutput f14550c;

        /* renamed from: d */
        public int f14551d;

        public C2178a(Track track, TrackSampleTable iVar, TrackOutput oVar) {
            this.f14548a = track;
            this.f14549b = iVar;
            this.f14550c = oVar;
        }
    }
}
