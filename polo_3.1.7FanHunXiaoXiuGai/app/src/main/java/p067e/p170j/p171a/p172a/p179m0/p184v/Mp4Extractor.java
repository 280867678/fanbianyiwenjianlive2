package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.p001v4.media.session.PlaybackStateCompat;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.GaplessInfoHolder;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p184v.Atom;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.v.i */
/* loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    /* renamed from: t */
    public static final int f14315t = C4643i0.m6238b("qt  ");

    /* renamed from: a */
    public final int f14316a;

    /* renamed from: b */
    public final ParsableByteArray f14317b;

    /* renamed from: c */
    public final ParsableByteArray f14318c;

    /* renamed from: d */
    public final ParsableByteArray f14319d;

    /* renamed from: e */
    public final ArrayDeque<Atom.C4426a> f14320e;

    /* renamed from: f */
    public int f14321f;

    /* renamed from: g */
    public int f14322g;

    /* renamed from: h */
    public long f14323h;

    /* renamed from: i */
    public int f14324i;

    /* renamed from: j */
    public ParsableByteArray f14325j;

    /* renamed from: k */
    public int f14326k;

    /* renamed from: l */
    public int f14327l;

    /* renamed from: m */
    public int f14328m;

    /* renamed from: n */
    public ExtractorOutput f14329n;

    /* renamed from: o */
    public C4438a[] f14330o;

    /* renamed from: p */
    public long[][] f14331p;

    /* renamed from: q */
    public int f14332q;

    /* renamed from: r */
    public long f14333r;

    /* renamed from: s */
    public boolean f14334s;

    /* compiled from: Mp4Extractor.java */
    /* renamed from: e.j.a.a.m0.v.i$a */
    /* loaded from: classes.dex */
    public static final class C4438a {

        /* renamed from: a */
        public final Track f14335a;

        /* renamed from: b */
        public final TrackSampleTable f14336b;

        /* renamed from: c */
        public final TrackOutput f14337c;

        /* renamed from: d */
        public int f14338d;

        public C4438a(Track lVar, TrackSampleTable oVar, TrackOutput qVar) {
            this.f14335a = lVar;
            this.f14336b = oVar;
            this.f14337c = qVar;
        }
    }

    static {
        C4425b bVar = C4425b.f14091a;
    }

    public Mp4Extractor() {
        this(0);
    }

    /* renamed from: e */
    public static /* synthetic */ Extractor[] m8067e() {
        return new Extractor[]{new Mp4Extractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return C4440k.m8057b(hVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        long j2;
        long j3;
        long j4;
        int b;
        C4438a[] aVarArr = this.f14330o;
        if (aVarArr.length == 0) {
            return new SeekMap.C4409a(SeekPoint.f13878c);
        }
        int i = this.f14332q;
        if (i != -1) {
            TrackSampleTable oVar = aVarArr[i].f14336b;
            int a = m8078a(oVar, j);
            if (a == -1) {
                return new SeekMap.C4409a(SeekPoint.f13878c);
            }
            long j5 = oVar.f14381f[a];
            j2 = oVar.f14378c[a];
            if (j5 >= j || a >= oVar.f14377b - 1 || (b = oVar.m8046b(j)) == -1 || b == a) {
                j3 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = oVar.f14381f[b];
                j3 = oVar.f14378c[b];
            }
            j = j5;
        } else {
            j2 = RecyclerView.FOREVER_NS;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C4438a[] aVarArr2 = this.f14330o;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.f14332q) {
                TrackSampleTable oVar2 = aVarArr2[i2].f14336b;
                long a2 = m8077a(oVar2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m8077a(oVar2, j4, j3);
                }
                j2 = a2;
            }
            i2++;
        }
        SeekPoint pVar = new SeekPoint(j, j2);
        if (j4 == -9223372036854775807L) {
            return new SeekMap.C4409a(pVar);
        }
        return new SeekMap.C4409a(pVar, new SeekPoint(j4, j3));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f14333r;
    }

    /* renamed from: d */
    public final void m8069d() {
        this.f14321f = 0;
        this.f14324i = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public Mp4Extractor(int i) {
        this.f14316a = i;
        this.f14319d = new ParsableByteArray(16);
        this.f14320e = new ArrayDeque<>();
        this.f14317b = new ParsableByteArray(NalUnitUtil.f16450a);
        this.f14318c = new ParsableByteArray(4);
        this.f14326k = -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14329n = iVar;
    }

    /* renamed from: c */
    public final int m8070c(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long position = hVar.getPosition();
        if (this.f14326k == -1) {
            this.f14326k = m8071c(position);
            if (this.f14326k == -1) {
                return -1;
            }
        }
        C4438a aVar = this.f14330o[this.f14326k];
        TrackOutput qVar = aVar.f14337c;
        int i = aVar.f14338d;
        TrackSampleTable oVar = aVar.f14336b;
        long j = oVar.f14378c[i];
        int i2 = oVar.f14379d[i];
        long j2 = (j - position) + this.f14327l;
        if (j2 < 0 || j2 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            nVar.f13873a = j;
            return 1;
        }
        if (aVar.f14335a.f14347g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        hVar.mo8289c((int) j2);
        int i3 = aVar.f14335a.f14350j;
        if (i3 == 0) {
            while (true) {
                int i4 = this.f14327l;
                if (i4 >= i2) {
                    break;
                }
                int a = qVar.mo7423a(hVar, i2 - i4, false);
                this.f14327l += a;
                this.f14328m -= a;
            }
        } else {
            byte[] bArr = this.f14318c.f16474a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i5 = 4 - i3;
            while (this.f14327l < i2) {
                int i6 = this.f14328m;
                if (i6 == 0) {
                    hVar.readFully(this.f14318c.f16474a, i5, i3);
                    this.f14318c.m6115e(0);
                    this.f14328m = this.f14318c.m6094y();
                    this.f14317b.m6115e(0);
                    qVar.mo7421a(this.f14317b, 4);
                    this.f14327l += 4;
                    i2 += i5;
                } else {
                    int a2 = qVar.mo7423a(hVar, i6, false);
                    this.f14327l += a2;
                    this.f14328m -= a2;
                }
            }
        }
        TrackSampleTable oVar2 = aVar.f14336b;
        qVar.mo7426a(oVar2.f14381f[i], oVar2.f14382g[i], i2, 0, null);
        aVar.f14338d++;
        this.f14326k = -1;
        this.f14327l = 0;
        this.f14328m = 0;
        return 0;
    }

    /* renamed from: e */
    public final void m8066e(long j) {
        C4438a[] aVarArr;
        for (C4438a aVar : this.f14330o) {
            TrackSampleTable oVar = aVar.f14336b;
            int a = oVar.m8047a(j);
            if (a == -1) {
                a = oVar.m8046b(j);
            }
            aVar.f14338d = a;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14320e.clear();
        this.f14324i = 0;
        this.f14326k = -1;
        this.f14327l = 0;
        this.f14328m = 0;
        if (j == 0) {
            m8069d();
        } else if (this.f14330o != null) {
            m8066e(j2);
        }
    }

    /* renamed from: d */
    public final void m8068d(long j) throws ParserException {
        while (!this.f14320e.isEmpty() && this.f14320e.peek().f14191V0 == j) {
            Atom.C4426a pop = this.f14320e.pop();
            if (pop.f14190a == Atom.f14096C) {
                m8080a(pop);
                this.f14320e.clear();
                this.f14321f = 2;
            } else if (!this.f14320e.isEmpty()) {
                this.f14320e.peek().m8170a(pop);
            }
        }
        if (this.f14321f != 2) {
            m8069d();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f14321f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m8070c(hVar, nVar);
                    }
                    throw new IllegalStateException();
                } else if (m8072b(hVar, nVar)) {
                    return 1;
                }
            } else if (!m8073b(hVar)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m8080a(Atom.C4426a aVar) throws ParserException {
        Metadata metadata;
        ArrayList arrayList = new ArrayList();
        GaplessInfoHolder kVar = new GaplessInfoHolder();
        Atom.C4427b e = aVar.m8167e(Atom.f14093A0);
        if (e != null) {
            metadata = AtomParsers.m8164a(e, this.f14334s);
            if (metadata != null) {
                kVar.m8286a(metadata);
            }
        } else {
            metadata = null;
        }
        int i = 1;
        int i2 = 0;
        ArrayList<TrackSampleTable> a = m8079a(aVar, kVar, (this.f14316a & 1) != 0);
        int size = a.size();
        int i3 = -1;
        long j = -9223372036854775807L;
        while (i2 < size) {
            TrackSampleTable oVar = a.get(i2);
            Track lVar = oVar.f14376a;
            C4438a aVar2 = new C4438a(lVar, oVar, this.f14329n.mo7098a(i2, lVar.f14342b));
            Format a2 = lVar.f14346f.m19274a(oVar.f14380e + 30);
            if (lVar.f14342b == i) {
                if (kVar.m8288a()) {
                    a2 = a2.m19273a(kVar.f13856a, kVar.f13857b);
                }
                if (metadata != null) {
                    a2 = a2.m19269a(metadata);
                }
            }
            aVar2.f14337c.mo7242a(a2);
            long j2 = lVar.f14345e;
            if (j2 == -9223372036854775807L) {
                j2 = oVar.f14383h;
            }
            j = Math.max(j, j2);
            if (lVar.f14342b == 2 && i3 == -1) {
                i3 = arrayList.size();
            }
            arrayList.add(aVar2);
            i2++;
            i = 1;
        }
        this.f14332q = i3;
        this.f14333r = j;
        this.f14330o = (C4438a[]) arrayList.toArray(new C4438a[arrayList.size()]);
        this.f14331p = m8075a(this.f14330o);
        this.f14329n.mo7100a();
        this.f14329n.mo7091a(this);
    }

    /* renamed from: b */
    public final boolean m8073b(ExtractorInput hVar) throws IOException, InterruptedException {
        if (this.f14324i == 0) {
            if (!hVar.mo8294a(this.f14319d.f16474a, 0, 8, true)) {
                return false;
            }
            this.f14324i = 8;
            this.f14319d.m6115e(0);
            this.f14323h = this.f14319d.m6096w();
            this.f14322g = this.f14319d.m6110i();
        }
        long j = this.f14323h;
        if (j == 1) {
            hVar.readFully(this.f14319d.f16474a, 8, 8);
            this.f14324i += 8;
            this.f14323h = this.f14319d.m6093z();
        } else if (j == 0) {
            long a = hVar.mo8298a();
            if (a == -1 && !this.f14320e.isEmpty()) {
                a = this.f14320e.peek().f14191V0;
            }
            if (a != -1) {
                this.f14323h = (a - hVar.getPosition()) + this.f14324i;
            }
        }
        if (this.f14323h >= this.f14324i) {
            if (m8081a(this.f14322g)) {
                long position = (hVar.getPosition() + this.f14323h) - this.f14324i;
                this.f14320e.push(new Atom.C4426a(this.f14322g, position));
                if (this.f14323h == this.f14324i) {
                    m8068d(position);
                } else {
                    m8069d();
                }
            } else if (m8074b(this.f14322g)) {
                Assertions.m6341b(this.f14324i == 8);
                Assertions.m6341b(this.f14323h <= 2147483647L);
                this.f14325j = new ParsableByteArray((int) this.f14323h);
                System.arraycopy(this.f14319d.f16474a, 0, this.f14325j.f16474a, 0, 8);
                this.f14321f = 1;
            } else {
                this.f14325j = null;
                this.f14321f = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: c */
    public final int m8071c(long j) {
        int i = 0;
        long j2 = RecyclerView.FOREVER_NS;
        boolean z = true;
        long j3 = RecyclerView.FOREVER_NS;
        int i2 = -1;
        int i3 = -1;
        boolean z2 = true;
        long j4 = RecyclerView.FOREVER_NS;
        while (true) {
            C4438a[] aVarArr = this.f14330o;
            if (i >= aVarArr.length) {
                break;
            }
            C4438a aVar = aVarArr[i];
            int i4 = aVar.f14338d;
            TrackSampleTable oVar = aVar.f14336b;
            if (i4 != oVar.f14377b) {
                long j5 = oVar.f14378c[i4];
                long j6 = this.f14331p[i][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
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
        return (j2 == RecyclerView.FOREVER_NS || !z || j3 < j2 + 10485760) ? i3 : i2;
    }

    /* renamed from: a */
    public final ArrayList<TrackSampleTable> m8079a(Atom.C4426a aVar, GaplessInfoHolder kVar, boolean z) throws ParserException {
        Track a;
        ArrayList<TrackSampleTable> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.f14193X0.size(); i++) {
            Atom.C4426a aVar2 = aVar.f14193X0.get(i);
            if (aVar2.f14190a == Atom.f14100E && (a = AtomParsers.m8165a(aVar2, aVar.m8167e(Atom.f14098D), -9223372036854775807L, (DrmInitData) null, z, this.f14334s)) != null) {
                TrackSampleTable a2 = AtomParsers.m8163a(a, aVar2.m8168d(Atom.f14102F).m8168d(Atom.f14104G).m8168d(Atom.f14106H), kVar);
                if (a2.f14377b != 0) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final boolean m8072b(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        boolean z;
        long j = this.f14323h - this.f14324i;
        long position = hVar.getPosition() + j;
        ParsableByteArray vVar = this.f14325j;
        if (vVar != null) {
            hVar.readFully(vVar.f16474a, this.f14324i, (int) j);
            if (this.f14322g == Atom.f14140b) {
                this.f14334s = m8076a(this.f14325j);
            } else if (!this.f14320e.isEmpty()) {
                this.f14320e.peek().m8169a(new Atom.C4427b(this.f14322g, this.f14325j));
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            hVar.mo8289c((int) j);
        } else {
            nVar.f13873a = hVar.getPosition() + j;
            z = true;
            m8068d(position);
            return !z && this.f14321f != 2;
        }
        z = false;
        m8068d(position);
        if (!z) {
        }
    }

    /* renamed from: a */
    public static long[][] m8075a(C4438a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].f14336b.f14377b];
            jArr2[i] = aVarArr[i].f14336b.f14381f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = RecyclerView.FOREVER_NS;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += aVarArr[i3].f14336b.f14379d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = aVarArr[i3].f14336b.f14381f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: b */
    public static boolean m8074b(int i) {
        return i == Atom.f14128S || i == Atom.f14098D || i == Atom.f14130T || i == Atom.f14132U || i == Atom.f14163m0 || i == Atom.f14165n0 || i == Atom.f14167o0 || i == Atom.f14126R || i == Atom.f14169p0 || i == Atom.f14171q0 || i == Atom.f14173r0 || i == Atom.f14175s0 || i == Atom.f14177t0 || i == Atom.f14122P || i == Atom.f14140b || i == Atom.f14093A0;
    }

    /* renamed from: a */
    public static long m8077a(TrackSampleTable oVar, long j, long j2) {
        int a = m8078a(oVar, j);
        return a == -1 ? j2 : Math.min(oVar.f14378c[a], j2);
    }

    /* renamed from: a */
    public static int m8078a(TrackSampleTable oVar, long j) {
        int a = oVar.m8047a(j);
        return a == -1 ? oVar.m8046b(j) : a;
    }

    /* renamed from: a */
    public static boolean m8076a(ParsableByteArray vVar) {
        vVar.m6115e(8);
        if (vVar.m6110i() == f14315t) {
            return true;
        }
        vVar.m6113f(4);
        while (vVar.m6129a() > 0) {
            if (vVar.m6110i() == f14315t) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m8081a(int i) {
        return i == Atom.f14096C || i == Atom.f14100E || i == Atom.f14102F || i == Atom.f14104G || i == Atom.f14106H || i == Atom.f14124Q;
    }
}
