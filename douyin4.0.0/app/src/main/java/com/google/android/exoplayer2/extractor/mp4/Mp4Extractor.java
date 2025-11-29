package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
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
    public static final int f16548e = 1;

    /* renamed from: f */
    private static final int f16549f = 0;

    /* renamed from: g */
    private static final int f16550g = 1;

    /* renamed from: h */
    private static final int f16551h = 2;

    /* renamed from: j */
    private static final long f16553j = 262144;

    /* renamed from: k */
    private static final long f16554k = 10485760;

    /* renamed from: A */
    private long[][] f16555A;

    /* renamed from: B */
    private int f16556B;

    /* renamed from: C */
    private long f16557C;

    /* renamed from: D */
    private boolean f16558D;

    /* renamed from: l */
    private final int f16559l;

    /* renamed from: m */
    private final ParsableByteArray f16560m;

    /* renamed from: n */
    private final ParsableByteArray f16561n;

    /* renamed from: o */
    private final ParsableByteArray f16562o;

    /* renamed from: p */
    private final ArrayDeque<Atom.C2541a> f16563p;

    /* renamed from: q */
    private int f16564q;

    /* renamed from: r */
    private int f16565r;

    /* renamed from: s */
    private long f16566s;

    /* renamed from: t */
    private int f16567t;

    /* renamed from: u */
    private ParsableByteArray f16568u;

    /* renamed from: v */
    private int f16569v;

    /* renamed from: w */
    private int f16570w;

    /* renamed from: x */
    private int f16571x;

    /* renamed from: y */
    private ExtractorOutput f16572y;

    /* renamed from: z */
    private C2540a[] f16573z;

    /* renamed from: d */
    public static final ExtractorsFactory f16547d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new Mp4Extractor()};
        }
    };

    /* renamed from: i */
    private static final int f16552i = C2855ab.m22906h("qt  ");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public Mp4Extractor() {
        this(0);
    }

    public Mp4Extractor(int i) {
        this.f16559l = i;
        this.f16562o = new ParsableByteArray(16);
        this.f16563p = new ArrayDeque<>();
        this.f16560m = new ParsableByteArray(NalUnitUtil.f20482a);
        this.f16561n = new ParsableByteArray(4);
        this.f16569v = -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return C2546f.m25491b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16572y = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16563p.clear();
        this.f16567t = 0;
        this.f16569v = -1;
        this.f16570w = 0;
        this.f16571x = 0;
        if (j == 0) {
            m25524d();
        } else if (this.f16573z != null) {
            m25523d(j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f16564q) {
                case 0:
                    if (m25528b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 1:
                    if (!m25527b(fVar, lVar)) {
                        break;
                    } else {
                        return 1;
                    }
                case 2:
                    return m25525c(fVar, lVar);
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return this.f16557C;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        long j2;
        long j3;
        long j4;
        int b;
        C2540a[] aVarArr = this.f16573z;
        if (aVarArr.length == 0) {
            return new SeekMap.C2520a(SeekPoint.f16776a);
        }
        int i = this.f16556B;
        if (i != -1) {
            TrackSampleTable iVar = aVarArr[i].f16575b;
            int a = m25535a(iVar, j);
            if (a == -1) {
                return new SeekMap.C2520a(SeekPoint.f16776a);
            }
            long j5 = iVar.f16773f[a];
            j2 = iVar.f16770c[a];
            if (j5 >= j || a >= iVar.f16769b - 1 || (b = iVar.m25482b(j)) == -1 || b == a) {
                j3 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = iVar.f16773f[b];
                j3 = iVar.f16770c[b];
            }
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C2540a[] aVarArr2 = this.f16573z;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.f16556B) {
                TrackSampleTable iVar2 = aVarArr2[i2].f16575b;
                long a2 = m25534a(iVar2, j, j2);
                if (j4 != C2423C.f15137b) {
                    j3 = m25534a(iVar2, j4, j3);
                    j2 = a2;
                } else {
                    j2 = a2;
                }
            }
            i2++;
        }
        SeekPoint nVar = new SeekPoint(j, j2);
        if (j4 == C2423C.f15137b) {
            return new SeekMap.C2520a(nVar);
        }
        return new SeekMap.C2520a(nVar, new SeekPoint(j4, j3));
    }

    /* renamed from: d */
    private void m25524d() {
        this.f16564q = 0;
        this.f16567t = 0;
    }

    /* renamed from: b */
    private boolean m25528b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f16567t == 0) {
            if (!fVar.mo25719a(this.f16562o.f20508a, 0, 8, true)) {
                return false;
            }
            this.f16567t = 8;
            this.f16562o.m22775c(0);
            this.f16566s = this.f16562o.m22758q();
            this.f16565r = this.f16562o.m22756s();
        }
        long j = this.f16566s;
        if (j == 1) {
            fVar.mo25715b(this.f16562o.f20508a, 8, 8);
            this.f16567t += 8;
            this.f16566s = this.f16562o.m22791A();
        } else if (j == 0) {
            long d = fVar.mo25710d();
            if (d == -1 && !this.f16563p.isEmpty()) {
                d = this.f16563p.peek().f16690aV;
            }
            if (d != -1) {
                this.f16566s = (d - fVar.mo25713c()) + this.f16567t;
            }
        }
        if (this.f16566s >= this.f16567t) {
            if (m25530b(this.f16565r)) {
                long c = (fVar.mo25713c() + this.f16566s) - this.f16567t;
                this.f16563p.push(new Atom.C2541a(this.f16565r, c));
                if (this.f16566s == this.f16567t) {
                    m25538a(c);
                } else {
                    m25524d();
                }
            } else if (m25539a(this.f16565r)) {
                Assertions.m22985b(this.f16567t == 8);
                Assertions.m22985b(this.f16566s <= 2147483647L);
                this.f16568u = new ParsableByteArray((int) this.f16566s);
                System.arraycopy(this.f16562o.f20508a, 0, this.f16568u.f20508a, 0, 8);
                this.f16564q = 1;
            } else {
                this.f16568u = null;
                this.f16564q = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: b */
    private boolean m25527b(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        boolean z;
        long j = this.f16566s - this.f16567t;
        long c = fVar.mo25713c() + j;
        ParsableByteArray qVar = this.f16568u;
        if (qVar != null) {
            fVar.mo25715b(qVar.f20508a, this.f16567t, (int) j);
            if (this.f16565r == Atom.f16668f) {
                this.f16558D = m25533a(this.f16568u);
            } else if (!this.f16563p.isEmpty()) {
                this.f16563p.peek().m25517a(new Atom.C2542b(this.f16565r, this.f16568u));
            }
        } else if (j < 262144) {
            fVar.mo25717b((int) j);
        } else {
            lVar.f16127a = fVar.mo25713c() + j;
            z = true;
            m25538a(c);
            return !z && this.f16564q != 2;
        }
        z = false;
        m25538a(c);
        if (!z) {
        }
    }

    /* renamed from: a */
    private void m25538a(long j) throws ParserException {
        while (!this.f16563p.isEmpty() && this.f16563p.peek().f16690aV == j) {
            Atom.C2541a pop = this.f16563p.pop();
            if (pop.f16689aU == Atom.f16597G) {
                m25537a(pop);
                this.f16563p.clear();
                this.f16564q = 2;
            } else if (!this.f16563p.isEmpty()) {
                this.f16563p.peek().m25518a(pop);
            }
        }
        if (this.f16564q != 2) {
            m25524d();
        }
    }

    /* renamed from: a */
    private void m25537a(Atom.C2541a aVar) throws ParserException {
        Metadata metadata;
        ArrayList<TrackSampleTable> arrayList;
        ArrayList arrayList2 = new ArrayList();
        GaplessInfoHolder iVar = new GaplessInfoHolder();
        Atom.C2542b d = aVar.m25516d(Atom.f16623aF);
        if (d != null) {
            metadata = AtomParsers.m25610a(d, this.f16558D);
            if (metadata != null) {
                iVar.m25687a(metadata);
            }
        } else {
            metadata = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayList = m25536a(aVar, iVar, (this.f16559l & 1) != 0);
        } catch (AtomParsers.UnhandledEditListException unused) {
            iVar = new GaplessInfoHolder();
            arrayList = m25536a(aVar, iVar, true);
        }
        int size = arrayList.size();
        int i3 = -1;
        long j = C2423C.f15137b;
        while (i2 < size) {
            TrackSampleTable iVar2 = arrayList.get(i2);
            Track track = iVar2.f16768a;
            C2540a aVar2 = new C2540a(track, iVar2, this.f16572y.mo24200a(i2, track.f16581d));
            Format a = track.f16585h.m26380a(iVar2.f16772e + 30);
            if (track.f16581d == i) {
                if (iVar.m25689a()) {
                    a = a.m26379a(iVar.f16109b, iVar.f16110c);
                }
                if (metadata != null) {
                    a = a.m26375a(metadata);
                }
            }
            aVar2.f16576c.mo23968a(a);
            j = Math.max(j, track.f16584g != C2423C.f15137b ? track.f16584g : iVar2.f16775h);
            if (track.f16581d == 2 && i3 == -1) {
                i3 = arrayList2.size();
            }
            arrayList2.add(aVar2);
            i2++;
            i = 1;
        }
        this.f16556B = i3;
        this.f16557C = j;
        this.f16573z = (C2540a[]) arrayList2.toArray(new C2540a[arrayList2.size()]);
        this.f16555A = m25532a(this.f16573z);
        this.f16572y.mo24202a();
        this.f16572y.mo24197a(this);
    }

    /* renamed from: a */
    private ArrayList<TrackSampleTable> m25536a(Atom.C2541a aVar, GaplessInfoHolder iVar, boolean z) throws ParserException {
        Track a;
        ArrayList<TrackSampleTable> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.f16692aX.size(); i++) {
            Atom.C2541a aVar2 = aVar.f16692aX.get(i);
            if (aVar2.f16689aU == Atom.f16599I && (a = AtomParsers.m25611a(aVar2, aVar.m25516d(Atom.f16598H), (long) C2423C.f15137b, (DrmInitData) null, z, this.f16558D)) != null) {
                TrackSampleTable a2 = AtomParsers.m25613a(a, aVar2.m25515e(Atom.f16600J).m25515e(Atom.f16601K).m25515e(Atom.f16602L), iVar);
                if (a2.f16769b != 0) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private int m25525c(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        int i;
        long c = fVar.mo25713c();
        if (this.f16569v == -1) {
            this.f16569v = m25526c(c);
            if (this.f16569v == -1) {
                return -1;
            }
        }
        C2540a aVar = this.f16573z[this.f16569v];
        TrackOutput oVar = aVar.f16576c;
        int i2 = aVar.f16577d;
        long j = aVar.f16575b.f16770c[i2];
        int i3 = aVar.f16575b.f16771d[i2];
        long j2 = (j - c) + this.f16570w;
        if (j2 < 0 || j2 >= 262144) {
            lVar.f16127a = j;
            return 1;
        }
        if (aVar.f16574a.f16586i == 1) {
            j2 += 8;
            i3 -= 8;
        }
        fVar.mo25717b((int) j2);
        if (aVar.f16574a.f16589l != 0) {
            byte[] bArr = this.f16561n.f20508a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i4 = aVar.f16574a.f16589l;
            int i5 = 4 - aVar.f16574a.f16589l;
            while (this.f16570w < i3) {
                int i6 = this.f16571x;
                if (i6 == 0) {
                    fVar.mo25715b(this.f16561n.f20508a, i5, i4);
                    this.f16561n.m22775c(0);
                    this.f16571x = this.f16561n.m22750y();
                    this.f16560m.m22775c(0);
                    oVar.mo23961a(this.f16560m, 4);
                    this.f16570w += 4;
                    i3 += i5;
                } else {
                    int a = oVar.mo23965a(fVar, i6, false);
                    this.f16570w += a;
                    this.f16571x -= a;
                }
            }
            i = i3;
        } else {
            while (true) {
                int i7 = this.f16570w;
                if (i7 >= i3) {
                    break;
                }
                int a2 = oVar.mo23965a(fVar, i3 - i7, false);
                this.f16570w += a2;
                this.f16571x -= a2;
            }
            i = i3;
        }
        oVar.mo23972a(aVar.f16575b.f16773f[i2], aVar.f16575b.f16774g[i2], i, 0, null);
        aVar.f16577d++;
        this.f16569v = -1;
        this.f16570w = 0;
        this.f16571x = 0;
        return 0;
    }

    /* renamed from: c */
    private int m25526c(long j) {
        int i = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            C2540a[] aVarArr = this.f16573z;
            if (i >= aVarArr.length) {
                break;
            }
            C2540a aVar = aVarArr[i];
            int i4 = aVar.f16577d;
            if (i4 != aVar.f16575b.f16769b) {
                long j5 = aVar.f16575b.f16770c[i4];
                long j6 = this.f16555A[i][i4];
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
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + f16554k) ? i3 : i2;
    }

    /* renamed from: d */
    private void m25523d(long j) {
        C2540a[] aVarArr;
        for (C2540a aVar : this.f16573z) {
            TrackSampleTable iVar = aVar.f16575b;
            int a = iVar.m25483a(j);
            if (a == -1) {
                a = iVar.m25482b(j);
            }
            aVar.f16577d = a;
        }
    }

    /* renamed from: a */
    private static long[][] m25532a(C2540a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].f16575b.f16769b];
            jArr2[i] = aVarArr[i].f16575b.f16773f[0];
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
            j += aVarArr[i3].f16575b.f16771d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = aVarArr[i3].f16575b.f16773f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    private static long m25534a(TrackSampleTable iVar, long j, long j2) {
        int a = m25535a(iVar, j);
        return a == -1 ? j2 : Math.min(iVar.f16770c[a], j2);
    }

    /* renamed from: a */
    private static int m25535a(TrackSampleTable iVar, long j) {
        int a = iVar.m25483a(j);
        return a == -1 ? iVar.m25482b(j) : a;
    }

    /* renamed from: a */
    private static boolean m25533a(ParsableByteArray qVar) {
        qVar.m22775c(8);
        if (qVar.m22756s() == f16552i) {
            return true;
        }
        qVar.m22773d(4);
        while (qVar.m22778b() > 0) {
            if (qVar.m22756s() == f16552i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m25539a(int i) {
        return i == Atom.f16613W || i == Atom.f16598H || i == Atom.f16614X || i == Atom.f16615Y || i == Atom.f16655ar || i == Atom.f16656as || i == Atom.f16657at || i == Atom.f16612V || i == Atom.f16658au || i == Atom.f16659av || i == Atom.f16660aw || i == Atom.f16661ax || i == Atom.f16662ay || i == Atom.f16610T || i == Atom.f16668f || i == Atom.f16623aF;
    }

    /* renamed from: b */
    private static boolean m25530b(int i) {
        return i == Atom.f16597G || i == Atom.f16599I || i == Atom.f16600J || i == Atom.f16601K || i == Atom.f16602L || i == Atom.f16611U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.Mp4Extractor$a */
    /* loaded from: classes.dex */
    public static final class C2540a {

        /* renamed from: a */
        public final Track f16574a;

        /* renamed from: b */
        public final TrackSampleTable f16575b;

        /* renamed from: c */
        public final TrackOutput f16576c;

        /* renamed from: d */
        public int f16577d;

        public C2540a(Track track, TrackSampleTable iVar, TrackOutput oVar) {
            this.f16574a = track;
            this.f16575b = iVar;
            this.f16576c = oVar;
        }
    }
}
