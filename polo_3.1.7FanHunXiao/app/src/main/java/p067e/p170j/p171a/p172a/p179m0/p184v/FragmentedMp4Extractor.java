package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p179m0.ChunkIndex;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p184v.Atom;
import p067e.p170j.p171a.p172a.p205s0.p206l.CeaUtil;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.v.g */
/* loaded from: classes.dex */
public final class FragmentedMp4Extractor implements Extractor {

    /* renamed from: H */
    public static final int f14237H = C4643i0.m6238b("seig");

    /* renamed from: I */
    public static final byte[] f14238I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: J */
    public static final Format f14239J = Format.m19266a(null, "application/x-emsg", RecyclerView.FOREVER_NS);

    /* renamed from: A */
    public int f14240A;

    /* renamed from: B */
    public int f14241B;

    /* renamed from: C */
    public boolean f14242C;

    /* renamed from: D */
    public ExtractorOutput f14243D;

    /* renamed from: E */
    public TrackOutput[] f14244E;

    /* renamed from: F */
    public TrackOutput[] f14245F;

    /* renamed from: G */
    public boolean f14246G;

    /* renamed from: a */
    public final int f14247a;
    @Nullable

    /* renamed from: b */
    public final Track f14248b;

    /* renamed from: c */
    public final List<Format> f14249c;
    @Nullable

    /* renamed from: d */
    public final DrmInitData f14250d;

    /* renamed from: e */
    public final SparseArray<C4437b> f14251e;

    /* renamed from: f */
    public final ParsableByteArray f14252f;

    /* renamed from: g */
    public final ParsableByteArray f14253g;

    /* renamed from: h */
    public final ParsableByteArray f14254h;
    @Nullable

    /* renamed from: i */
    public final TimestampAdjuster f14255i;

    /* renamed from: j */
    public final ParsableByteArray f14256j;

    /* renamed from: k */
    public final byte[] f14257k;

    /* renamed from: l */
    public final ArrayDeque<Atom.C4426a> f14258l;

    /* renamed from: m */
    public final ArrayDeque<C4436a> f14259m;
    @Nullable

    /* renamed from: n */
    public final TrackOutput f14260n;

    /* renamed from: o */
    public int f14261o;

    /* renamed from: p */
    public int f14262p;

    /* renamed from: q */
    public long f14263q;

    /* renamed from: r */
    public int f14264r;

    /* renamed from: s */
    public ParsableByteArray f14265s;

    /* renamed from: t */
    public long f14266t;

    /* renamed from: u */
    public int f14267u;

    /* renamed from: v */
    public long f14268v;

    /* renamed from: w */
    public long f14269w;

    /* renamed from: x */
    public long f14270x;

    /* renamed from: y */
    public C4437b f14271y;

    /* renamed from: z */
    public int f14272z;

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: e.j.a.a.m0.v.g$a */
    /* loaded from: classes.dex */
    public static final class C4436a {

        /* renamed from: a */
        public final long f14273a;

        /* renamed from: b */
        public final int f14274b;

        public C4436a(long j, int i) {
            this.f14273a = j;
            this.f14274b = i;
        }
    }

    /* compiled from: FragmentedMp4Extractor.java */
    /* renamed from: e.j.a.a.m0.v.g$b */
    /* loaded from: classes.dex */
    public static final class C4437b {

        /* renamed from: a */
        public final TrackOutput f14275a;

        /* renamed from: c */
        public Track f14277c;

        /* renamed from: d */
        public DefaultSampleValues f14278d;

        /* renamed from: e */
        public int f14279e;

        /* renamed from: f */
        public int f14280f;

        /* renamed from: g */
        public int f14281g;

        /* renamed from: h */
        public int f14282h;

        /* renamed from: b */
        public final TrackFragment f14276b = new TrackFragment();

        /* renamed from: i */
        public final ParsableByteArray f14283i = new ParsableByteArray(1);

        /* renamed from: j */
        public final ParsableByteArray f14284j = new ParsableByteArray();

        public C4437b(TrackOutput qVar) {
            this.f14275a = qVar;
        }

        /* renamed from: c */
        public int m8093c() {
            ParsableByteArray vVar;
            int i;
            TrackEncryptionBox a = m8100a();
            if (a == null) {
                return 0;
            }
            int i2 = a.f14355d;
            if (i2 != 0) {
                vVar = this.f14276b.f14373q;
                i = i2;
            } else {
                byte[] bArr = a.f14356e;
                this.f14284j.m6124a(bArr, bArr.length);
                vVar = this.f14284j;
                i = bArr.length;
            }
            boolean c = this.f14276b.m8048c(this.f14279e);
            this.f14283i.f16474a[0] = (byte) ((c ? 128 : 0) | i);
            this.f14283i.m6115e(0);
            this.f14275a.mo7421a(this.f14283i, 1);
            this.f14275a.mo7421a(vVar, i);
            if (!c) {
                return i + 1;
            }
            ParsableByteArray vVar2 = this.f14276b.f14373q;
            int A = vVar2.m6132A();
            vVar2.m6113f(-2);
            int i3 = (A * 6) + 2;
            this.f14275a.mo7421a(vVar2, i3);
            return i + 1 + i3;
        }

        /* renamed from: d */
        public void m8092d() {
            this.f14276b.m8054a();
            this.f14279e = 0;
            this.f14281g = 0;
            this.f14280f = 0;
            this.f14282h = 0;
        }

        /* renamed from: e */
        public final void m8091e() {
            TrackEncryptionBox a = m8100a();
            if (a != null) {
                ParsableByteArray vVar = this.f14276b.f14373q;
                int i = a.f14355d;
                if (i != 0) {
                    vVar.m6113f(i);
                }
                if (this.f14276b.m8048c(this.f14279e)) {
                    vVar.m6113f(vVar.m6132A() * 6);
                }
            }
        }

        /* renamed from: a */
        public void m8096a(Track lVar, DefaultSampleValues eVar) {
            Assertions.m6345a(lVar);
            this.f14277c = lVar;
            Assertions.m6345a(eVar);
            this.f14278d = eVar;
            this.f14275a.mo7242a(lVar.f14346f);
            m8092d();
        }

        /* renamed from: b */
        public boolean m8095b() {
            this.f14279e++;
            this.f14280f++;
            int i = this.f14280f;
            int[] iArr = this.f14276b.f14364h;
            int i2 = this.f14281g;
            if (i != iArr[i2]) {
                return true;
            }
            this.f14281g = i2 + 1;
            this.f14280f = 0;
            return false;
        }

        /* renamed from: a */
        public void m8098a(DrmInitData drmInitData) {
            TrackEncryptionBox a = this.f14277c.m8056a(this.f14276b.f14357a.f14227a);
            this.f14275a.mo7242a(this.f14277c.f14346f.m19270a(drmInitData.m19184a(a != null ? a.f14353b : null)));
        }

        /* renamed from: a */
        public void m8099a(long j) {
            long b = C.m8806b(j);
            int i = this.f14279e;
            while (true) {
                TrackFragment nVar = this.f14276b;
                if (i < nVar.f14362f && nVar.m8053a(i) < b) {
                    if (this.f14276b.f14368l[i]) {
                        this.f14282h = i;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public final TrackEncryptionBox m8100a() {
            TrackFragment nVar = this.f14276b;
            int i = nVar.f14357a.f14227a;
            TrackEncryptionBox mVar = nVar.f14371o;
            if (mVar == null) {
                mVar = this.f14277c.m8056a(i);
            }
            if (mVar == null || !mVar.f14352a) {
                return null;
            }
            return mVar;
        }
    }

    static {
        C4424a aVar = C4424a.f14090a;
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    /* renamed from: c */
    public static /* synthetic */ Extractor[] m8107c() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    /* renamed from: d */
    public static Pair<Integer, DefaultSampleValues> m8102d(ParsableByteArray vVar) {
        vVar.m6115e(12);
        return Pair.create(Integer.valueOf(vVar.m6110i()), new DefaultSampleValues(vVar.m6094y() - 1, vVar.m6094y(), vVar.m6094y(), vVar.m6110i()));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        return C4440k.m8059a(hVar);
    }

    /* renamed from: b */
    public final boolean m8112b(ExtractorInput hVar) throws IOException, InterruptedException {
        if (this.f14264r == 0) {
            if (!hVar.mo8294a(this.f14256j.f16474a, 0, 8, true)) {
                return false;
            }
            this.f14264r = 8;
            this.f14256j.m6115e(0);
            this.f14263q = this.f14256j.m6096w();
            this.f14262p = this.f14256j.m6110i();
        }
        long j = this.f14263q;
        if (j == 1) {
            hVar.readFully(this.f14256j.f16474a, 8, 8);
            this.f14264r += 8;
            this.f14263q = this.f14256j.m6093z();
        } else if (j == 0) {
            long a = hVar.mo8298a();
            if (a == -1 && !this.f14258l.isEmpty()) {
                a = this.f14258l.peek().f14191V0;
            }
            if (a != -1) {
                this.f14263q = (a - hVar.getPosition()) + this.f14264r;
            }
        }
        if (this.f14263q >= this.f14264r) {
            long position = hVar.getPosition() - this.f14264r;
            if (this.f14262p == Atom.f14114L) {
                int size = this.f14251e.size();
                for (int i = 0; i < size; i++) {
                    TrackFragment nVar = this.f14251e.valueAt(i).f14276b;
                    nVar.f14358b = position;
                    nVar.f14360d = position;
                    nVar.f14359c = position;
                }
            }
            int i2 = this.f14262p;
            if (i2 == Atom.f14154i) {
                this.f14271y = null;
                this.f14266t = this.f14263q + position;
                if (!this.f14246G) {
                    this.f14243D.mo7091a(new SeekMap.C4410b(this.f14269w, position));
                    this.f14246G = true;
                }
                this.f14261o = 2;
                return true;
            }
            if (m8134a(i2)) {
                long position2 = (hVar.getPosition() + this.f14263q) - 8;
                this.f14258l.push(new Atom.C4426a(this.f14262p, position2));
                if (this.f14263q == this.f14264r) {
                    m8114b(position2);
                } else {
                    m8135a();
                }
            } else if (m8115b(this.f14262p)) {
                if (this.f14264r == 8) {
                    long j2 = this.f14263q;
                    if (j2 <= 2147483647L) {
                        this.f14265s = new ParsableByteArray((int) j2);
                        System.arraycopy(this.f14256j.f16474a, 0, this.f14265s.f16474a, 0, 8);
                        this.f14261o = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f14263q <= 2147483647L) {
                this.f14265s = null;
                this.f14261o = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: e */
    public final boolean m8101e(ExtractorInput hVar) throws IOException, InterruptedException {
        TrackOutput.C4411a aVar;
        int i;
        int i2;
        int i3 = 4;
        int i4 = 1;
        int i5 = 0;
        if (this.f14261o == 3) {
            if (this.f14271y == null) {
                C4437b a = m8132a(this.f14251e);
                if (a == null) {
                    int position = (int) (this.f14266t - hVar.getPosition());
                    if (position >= 0) {
                        hVar.mo8289c(position);
                        m8135a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int position2 = (int) (a.f14276b.f14363g[a.f14281g] - hVar.getPosition());
                if (position2 < 0) {
                    C4646o.m6182d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                hVar.mo8289c(position2);
                this.f14271y = a;
            }
            C4437b bVar = this.f14271y;
            int[] iArr = bVar.f14276b.f14365i;
            int i6 = bVar.f14279e;
            this.f14272z = iArr[i6];
            if (i6 < bVar.f14282h) {
                hVar.mo8289c(this.f14272z);
                this.f14271y.m8091e();
                if (!this.f14271y.m8095b()) {
                    this.f14271y = null;
                }
                this.f14261o = 3;
                return true;
            }
            if (bVar.f14277c.f14347g == 1) {
                this.f14272z -= 8;
                hVar.mo8289c(8);
            }
            this.f14240A = this.f14271y.m8093c();
            this.f14272z += this.f14240A;
            this.f14261o = 4;
            this.f14241B = 0;
        }
        C4437b bVar2 = this.f14271y;
        TrackFragment nVar = bVar2.f14276b;
        Track lVar = bVar2.f14277c;
        TrackOutput qVar = bVar2.f14275a;
        int i7 = bVar2.f14279e;
        long a2 = nVar.m8053a(i7) * 1000;
        TimestampAdjuster f0Var = this.f14255i;
        if (f0Var != null) {
            a2 = f0Var.m6324a(a2);
        }
        int i8 = lVar.f14350j;
        if (i8 == 0) {
            while (true) {
                int i9 = this.f14240A;
                int i10 = this.f14272z;
                if (i9 >= i10) {
                    break;
                }
                this.f14240A += qVar.mo7423a(hVar, i10 - i9, false);
            }
        } else {
            byte[] bArr = this.f14253g.f16474a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i11 = i8 + 1;
            int i12 = 4 - i8;
            while (this.f14240A < this.f14272z) {
                int i13 = this.f14241B;
                if (i13 == 0) {
                    hVar.readFully(bArr, i12, i11);
                    this.f14253g.m6115e(i5);
                    this.f14241B = this.f14253g.m6094y() - i4;
                    this.f14252f.m6115e(i5);
                    qVar.mo7421a(this.f14252f, i3);
                    qVar.mo7421a(this.f14253g, i4);
                    this.f14242C = this.f14245F.length > 0 && NalUnitUtil.m6160a(lVar.f14346f.f3250h, bArr[i3]);
                    this.f14240A += 5;
                    this.f14272z += i12;
                } else {
                    if (this.f14242C) {
                        this.f14254h.m6119c(i13);
                        hVar.readFully(this.f14254h.f16474a, i5, this.f14241B);
                        qVar.mo7421a(this.f14254h, this.f14241B);
                        i2 = this.f14241B;
                        ParsableByteArray vVar = this.f14254h;
                        int c = NalUnitUtil.m6152c(vVar.f16474a, vVar.m6118d());
                        this.f14254h.m6115e("video/hevc".equals(lVar.f14346f.f3250h) ? 1 : 0);
                        this.f14254h.m6117d(c);
                        CeaUtil.m6871a(a2, this.f14254h, this.f14245F);
                    } else {
                        i2 = qVar.mo7423a(hVar, i13, false);
                    }
                    this.f14240A += i2;
                    this.f14241B -= i2;
                    i3 = 4;
                    i4 = 1;
                    i5 = 0;
                }
            }
        }
        boolean z = nVar.f14368l[i7];
        TrackEncryptionBox a3 = this.f14271y.m8100a();
        if (a3 != null) {
            i = (z ? 1 : 0) | AntiCollisionHashMap.MAXIMUM_CAPACITY;
            aVar = a3.f14354c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        qVar.mo7426a(a2, i, this.f14272z, 0, aVar);
        m8133a(a2);
        if (!this.f14271y.m8095b()) {
            this.f14271y = null;
        }
        this.f14261o = 3;
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14243D = iVar;
        Track lVar = this.f14248b;
        if (lVar != null) {
            C4437b bVar = new C4437b(iVar.mo7098a(0, lVar.f14342b));
            bVar.m8096a(this.f14248b, new DefaultSampleValues(0, 0, 0, 0));
            this.f14251e.put(0, bVar);
            m8116b();
            this.f14243D.mo7100a();
        }
    }

    /* renamed from: c */
    public final void m8106c(ExtractorInput hVar) throws IOException, InterruptedException {
        int i = ((int) this.f14263q) - this.f14264r;
        ParsableByteArray vVar = this.f14265s;
        if (vVar != null) {
            hVar.readFully(vVar.f16474a, 8, i);
            m8127a(new Atom.C4427b(this.f14262p, this.f14265s), hVar.getPosition());
        } else {
            hVar.mo8289c(i);
        }
        m8114b(hVar.getPosition());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster f0Var) {
        this(i, f0Var, null, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster f0Var, @Nullable Track lVar, @Nullable DrmInitData drmInitData) {
        this(i, f0Var, lVar, drmInitData, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster f0Var, @Nullable Track lVar, @Nullable DrmInitData drmInitData, List<Format> list) {
        this(i, f0Var, lVar, drmInitData, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster f0Var, @Nullable Track lVar, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable TrackOutput qVar) {
        this.f14247a = i | (lVar != null ? 8 : 0);
        this.f14255i = f0Var;
        this.f14248b = lVar;
        this.f14250d = drmInitData;
        this.f14249c = Collections.unmodifiableList(list);
        this.f14260n = qVar;
        this.f14256j = new ParsableByteArray(16);
        this.f14252f = new ParsableByteArray(NalUnitUtil.f16450a);
        this.f14253g = new ParsableByteArray(5);
        this.f14254h = new ParsableByteArray();
        this.f14257k = new byte[16];
        this.f14258l = new ArrayDeque<>();
        this.f14259m = new ArrayDeque<>();
        this.f14251e = new SparseArray<>();
        this.f14269w = -9223372036854775807L;
        this.f14268v = -9223372036854775807L;
        this.f14270x = -9223372036854775807L;
        m8135a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m8105c(Atom.C4426a aVar) throws ParserException {
        int i;
        boolean z = true;
        int i2 = 0;
        Assertions.m6340b(this.f14248b == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.f14250d;
        if (drmInitData == null) {
            drmInitData = m8117a(aVar.f14192W0);
        }
        Atom.C4426a d = aVar.m8168d(Atom.f14118N);
        SparseArray sparseArray = new SparseArray();
        long j = -9223372036854775807L;
        int size = d.f14192W0.size();
        for (int i3 = 0; i3 < size; i3++) {
            Atom.C4427b bVar = d.f14192W0.get(i3);
            int i4 = bVar.f14190a;
            if (i4 == Atom.f14188z) {
                Pair<Integer, DefaultSampleValues> d2 = m8102d(bVar.f14194V0);
                sparseArray.put(((Integer) d2.first).intValue(), d2.second);
            } else if (i4 == Atom.f14120O) {
                j = m8109b(bVar.f14194V0);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.f14193X0.size();
        int i5 = 0;
        while (i5 < size2) {
            Atom.C4426a aVar2 = aVar.f14193X0.get(i5);
            if (aVar2.f14190a == Atom.f14100E) {
                i = i5;
                size2 = size2;
                Track a = AtomParsers.m8165a(aVar2, aVar.m8167e(Atom.f14098D), j, drmInitData, (this.f14247a & 16) != 0, false);
                if (a != null) {
                    sparseArray2.put(a.f14341a, a);
                }
            } else {
                i = i5;
                size2 = size2;
            }
            i5 = i + 1;
        }
        int size3 = sparseArray2.size();
        if (this.f14251e.size() == 0) {
            while (i2 < size3) {
                Track lVar = (Track) sparseArray2.valueAt(i2);
                C4437b bVar2 = new C4437b(this.f14243D.mo7098a(i2, lVar.f14342b));
                bVar2.m8096a(lVar, m8131a(sparseArray, lVar.f14341a));
                this.f14251e.put(lVar.f14341a, bVar2);
                this.f14269w = Math.max(this.f14269w, lVar.f14345e);
                i2++;
            }
            m8116b();
            this.f14243D.mo7100a();
            return;
        }
        if (this.f14251e.size() != size3) {
            z = false;
        }
        Assertions.m6341b(z);
        while (i2 < size3) {
            Track lVar2 = (Track) sparseArray2.valueAt(i2);
            this.f14251e.get(lVar2.f14341a).m8096a(lVar2, m8131a(sparseArray, lVar2.f14341a));
            i2++;
        }
    }

    /* renamed from: d */
    public final void m8103d(ExtractorInput hVar) throws IOException, InterruptedException {
        int size = this.f14251e.size();
        C4437b bVar = null;
        long j = RecyclerView.FOREVER_NS;
        for (int i = 0; i < size; i++) {
            TrackFragment nVar = this.f14251e.valueAt(i).f14276b;
            if (nVar.f14374r) {
                long j2 = nVar.f14360d;
                if (j2 < j) {
                    bVar = this.f14251e.valueAt(i);
                    j = j2;
                }
            }
        }
        if (bVar == null) {
            this.f14261o = 3;
            return;
        }
        int position = (int) (j - hVar.getPosition());
        if (position >= 0) {
            hVar.mo8289c(position);
            bVar.f14276b.m8051a(hVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        int size = this.f14251e.size();
        for (int i = 0; i < size; i++) {
            this.f14251e.valueAt(i).m8092d();
        }
        this.f14259m.clear();
        this.f14267u = 0;
        this.f14268v = j2;
        this.f14258l.clear();
        m8135a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f14261o;
            if (i != 0) {
                if (i == 1) {
                    m8106c(hVar);
                } else if (i == 2) {
                    m8103d(hVar);
                } else if (m8101e(hVar)) {
                    return 0;
                }
            } else if (!m8112b(hVar)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m8135a() {
        this.f14261o = 0;
        this.f14264r = 0;
    }

    /* renamed from: a */
    public final void m8127a(Atom.C4427b bVar, long j) throws ParserException {
        if (!this.f14258l.isEmpty()) {
            this.f14258l.peek().m8169a(bVar);
            return;
        }
        int i = bVar.f14190a;
        if (i == Atom.f14094B) {
            Pair<Long, ChunkIndex> a = m8122a(bVar.f14194V0, j);
            this.f14270x = ((Long) a.first).longValue();
            this.f14243D.mo7091a((SeekMap) a.second);
            this.f14246G = true;
        } else if (i == Atom.f14105G0) {
            m8124a(bVar.f14194V0);
        }
    }

    /* renamed from: a */
    public final void m8130a(Atom.C4426a aVar) throws ParserException {
        int i = aVar.f14190a;
        if (i == Atom.f14096C) {
            m8105c(aVar);
        } else if (i == Atom.f14114L) {
            m8111b(aVar);
        } else if (!this.f14258l.isEmpty()) {
            this.f14258l.peek().m8170a(aVar);
        }
    }

    /* renamed from: a */
    public final DefaultSampleValues m8131a(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        DefaultSampleValues eVar = sparseArray.get(i);
        Assertions.m6345a(eVar);
        return eVar;
    }

    /* renamed from: c */
    public static long m8104c(ParsableByteArray vVar) {
        vVar.m6115e(8);
        return Atom.m8171c(vVar.m6110i()) == 1 ? vVar.m6093z() : vVar.m6096w();
    }

    /* renamed from: a */
    public final void m8124a(ParsableByteArray vVar) {
        TrackOutput[] qVarArr;
        TrackOutput[] qVarArr2 = this.f14244E;
        if (!(qVarArr2 == null || qVarArr2.length == 0)) {
            vVar.m6115e(12);
            int a = vVar.m6129a();
            vVar.m6101r();
            vVar.m6101r();
            long c = C4643i0.m6232c(vVar.m6096w(), 1000000L, vVar.m6096w());
            for (TrackOutput qVar : this.f14244E) {
                vVar.m6115e(12);
                qVar.mo7421a(vVar, a);
            }
            long j = this.f14270x;
            if (j != -9223372036854775807L) {
                long j2 = j + c;
                TimestampAdjuster f0Var = this.f14255i;
                long a2 = f0Var != null ? f0Var.m6324a(j2) : j2;
                for (TrackOutput qVar2 : this.f14244E) {
                    qVar2.mo7426a(a2, 1, a, 0, null);
                }
                return;
            }
            this.f14259m.addLast(new C4436a(c, a));
            this.f14267u += a;
        }
    }

    /* renamed from: b */
    public final void m8114b(long j) throws ParserException {
        while (!this.f14258l.isEmpty() && this.f14258l.peek().f14191V0 == j) {
            m8130a(this.f14258l.pop());
        }
        m8135a();
    }

    /* renamed from: b */
    public final void m8111b(Atom.C4426a aVar) throws ParserException {
        m8129a(aVar, this.f14251e, this.f14247a, this.f14257k);
        DrmInitData a = this.f14250d != null ? null : m8117a(aVar.f14192W0);
        if (a != null) {
            int size = this.f14251e.size();
            for (int i = 0; i < size; i++) {
                this.f14251e.valueAt(i).m8098a(a);
            }
        }
        if (this.f14268v != -9223372036854775807L) {
            int size2 = this.f14251e.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f14251e.valueAt(i2).m8099a(this.f14268v);
            }
            this.f14268v = -9223372036854775807L;
        }
    }

    /* renamed from: a */
    public static void m8129a(Atom.C4426a aVar, SparseArray<C4437b> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = aVar.f14193X0.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.C4426a aVar2 = aVar.f14193X0.get(i2);
            if (aVar2.f14190a == Atom.f14116M) {
                m8110b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    /* renamed from: b */
    public final void m8116b() {
        int i;
        if (this.f14244E == null) {
            this.f14244E = new TrackOutput[2];
            TrackOutput qVar = this.f14260n;
            if (qVar != null) {
                this.f14244E[0] = qVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.f14247a & 4) != 0) {
                i++;
                this.f14244E[i] = this.f14243D.mo7098a(this.f14251e.size(), 4);
            }
            this.f14244E = (TrackOutput[]) Arrays.copyOf(this.f14244E, i);
            for (TrackOutput qVar2 : this.f14244E) {
                qVar2.mo7242a(f14239J);
            }
        }
        if (this.f14245F == null) {
            this.f14245F = new TrackOutput[this.f14249c.size()];
            for (int i2 = 0; i2 < this.f14245F.length; i2++) {
                TrackOutput a = this.f14243D.mo7098a(this.f14251e.size() + 1 + i2, 3);
                a.mo7242a(this.f14249c.get(i2));
                this.f14245F[i2] = a;
            }
        }
    }

    /* renamed from: a */
    public static void m8128a(Atom.C4426a aVar, C4437b bVar, long j, int i) {
        List<Atom.C4427b> list = aVar.f14192W0;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.C4427b bVar2 = list.get(i4);
            if (bVar2.f14190a == Atom.f14092A) {
                ParsableByteArray vVar = bVar2.f14194V0;
                vVar.m6115e(12);
                int y = vVar.m6094y();
                if (y > 0) {
                    i3 += y;
                    i2++;
                }
            }
        }
        bVar.f14281g = 0;
        bVar.f14280f = 0;
        bVar.f14279e = 0;
        bVar.f14276b.m8052a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Atom.C4427b bVar3 = list.get(i7);
            if (bVar3.f14190a == Atom.f14092A) {
                i5++;
                i6 = m8126a(bVar, i5, j, i, bVar3.f14194V0, i6);
            }
        }
    }

    /* renamed from: a */
    public static void m8125a(TrackEncryptionBox mVar, ParsableByteArray vVar, TrackFragment nVar) throws ParserException {
        int i;
        int i2 = mVar.f14355d;
        vVar.m6115e(8);
        boolean z = true;
        if ((Atom.m8172b(vVar.m6110i()) & 1) == 1) {
            vVar.m6113f(8);
        }
        int u = vVar.m6098u();
        int y = vVar.m6094y();
        if (y == nVar.f14362f) {
            if (u == 0) {
                boolean[] zArr = nVar.f14370n;
                i = 0;
                for (int i3 = 0; i3 < y; i3++) {
                    int u2 = vVar.m6098u();
                    i += u2;
                    zArr[i3] = u2 > i2;
                }
            } else {
                if (u <= i2) {
                    z = false;
                }
                i = (u * y) + 0;
                Arrays.fill(nVar.f14370n, 0, y, z);
            }
            nVar.m8049b(i);
            return;
        }
        throw new ParserException("Length mismatch: " + y + ", " + nVar.f14362f);
    }

    /* renamed from: b */
    public static long m8109b(ParsableByteArray vVar) {
        vVar.m6115e(8);
        return Atom.m8171c(vVar.m6110i()) == 0 ? vVar.m6096w() : vVar.m6093z();
    }

    /* renamed from: b */
    public static void m8110b(Atom.C4426a aVar, SparseArray<C4437b> sparseArray, int i, byte[] bArr) throws ParserException {
        C4437b a = m8121a(aVar.m8167e(Atom.f14186y).f14194V0, sparseArray);
        if (a != null) {
            TrackFragment nVar = a.f14276b;
            long j = nVar.f14375s;
            a.m8092d();
            if (aVar.m8167e(Atom.f14184x) != null && (i & 2) == 0) {
                j = m8104c(aVar.m8167e(Atom.f14184x).f14194V0);
            }
            m8128a(aVar, a, j, i);
            TrackEncryptionBox a2 = a.f14277c.m8056a(nVar.f14357a.f14227a);
            Atom.C4427b e = aVar.m8167e(Atom.f14145d0);
            if (e != null) {
                m8125a(a2, e.f14194V0, nVar);
            }
            Atom.C4427b e2 = aVar.m8167e(Atom.f14147e0);
            if (e2 != null) {
                m8120a(e2.f14194V0, nVar);
            }
            Atom.C4427b e3 = aVar.m8167e(Atom.f14155i0);
            if (e3 != null) {
                m8108b(e3.f14194V0, nVar);
            }
            Atom.C4427b e4 = aVar.m8167e(Atom.f14149f0);
            Atom.C4427b e5 = aVar.m8167e(Atom.f14151g0);
            if (!(e4 == null || e5 == null)) {
                m8118a(e4.f14194V0, e5.f14194V0, a2 != null ? a2.f14353b : null, nVar);
            }
            int size = aVar.f14192W0.size();
            for (int i2 = 0; i2 < size; i2++) {
                Atom.C4427b bVar = aVar.f14192W0.get(i2);
                if (bVar.f14190a == Atom.f14153h0) {
                    m8119a(bVar.f14194V0, nVar, bArr);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m8120a(ParsableByteArray vVar, TrackFragment nVar) throws ParserException {
        vVar.m6115e(8);
        int i = vVar.m6110i();
        if ((Atom.m8172b(i) & 1) == 1) {
            vVar.m6113f(8);
        }
        int y = vVar.m6094y();
        if (y == 1) {
            nVar.f14360d += Atom.m8171c(i) == 0 ? vVar.m6096w() : vVar.m6093z();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + y);
    }

    /* renamed from: a */
    public static C4437b m8121a(ParsableByteArray vVar, SparseArray<C4437b> sparseArray) {
        vVar.m6115e(8);
        int b = Atom.m8172b(vVar.m6110i());
        C4437b b2 = m8113b(sparseArray, vVar.m6110i());
        if (b2 == null) {
            return null;
        }
        if ((b & 1) != 0) {
            long z = vVar.m6093z();
            TrackFragment nVar = b2.f14276b;
            nVar.f14359c = z;
            nVar.f14360d = z;
        }
        DefaultSampleValues eVar = b2.f14278d;
        b2.f14276b.f14357a = new DefaultSampleValues((b & 2) != 0 ? vVar.m6094y() - 1 : eVar.f14227a, (b & 8) != 0 ? vVar.m6094y() : eVar.f14228b, (b & 16) != 0 ? vVar.m6094y() : eVar.f14229c, (b & 32) != 0 ? vVar.m6094y() : eVar.f14230d);
        return b2;
    }

    @Nullable
    /* renamed from: b */
    public static C4437b m8113b(SparseArray<C4437b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    /* renamed from: b */
    public static void m8108b(ParsableByteArray vVar, TrackFragment nVar) throws ParserException {
        m8123a(vVar, 0, nVar);
    }

    /* renamed from: b */
    public static boolean m8115b(int i) {
        return i == Atom.f14130T || i == Atom.f14128S || i == Atom.f14098D || i == Atom.f14094B || i == Atom.f14132U || i == Atom.f14184x || i == Atom.f14186y || i == Atom.f14122P || i == Atom.f14188z || i == Atom.f14092A || i == Atom.f14134V || i == Atom.f14145d0 || i == Atom.f14147e0 || i == Atom.f14155i0 || i == Atom.f14153h0 || i == Atom.f14149f0 || i == Atom.f14151g0 || i == Atom.f14126R || i == Atom.f14120O || i == Atom.f14105G0;
    }

    /* renamed from: a */
    public static int m8126a(C4437b bVar, int i, long j, int i2, ParsableByteArray vVar, int i3) {
        int i4;
        vVar.m6115e(8);
        int b = Atom.m8172b(vVar.m6110i());
        Track lVar = bVar.f14277c;
        TrackFragment nVar = bVar.f14276b;
        DefaultSampleValues eVar = nVar.f14357a;
        nVar.f14364h[i] = vVar.m6094y();
        long[] jArr = nVar.f14363g;
        jArr[i] = nVar.f14359c;
        if ((b & 1) != 0) {
            jArr[i] = jArr[i] + vVar.m6110i();
        }
        boolean z = (b & 4) != 0;
        int i5 = eVar.f14230d;
        if (z) {
            i5 = vVar.m6094y();
        }
        boolean z2 = (b & 256) != 0;
        boolean z3 = (b & 512) != 0;
        boolean z4 = (b & 1024) != 0;
        boolean z5 = (b & 2048) != 0;
        long[] jArr2 = lVar.f14348h;
        long j2 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            j2 = C4643i0.m6232c(lVar.f14349i[0], 1000L, lVar.f14343c);
        }
        int[] iArr = nVar.f14365i;
        int[] iArr2 = nVar.f14366j;
        long[] jArr3 = nVar.f14367k;
        boolean[] zArr = nVar.f14368l;
        boolean z6 = lVar.f14342b == 2 && (i2 & 1) != 0;
        int i6 = i3 + nVar.f14364h[i];
        long j3 = lVar.f14343c;
        long j4 = i > 0 ? nVar.f14375s : j;
        int i7 = i3;
        while (i7 < i6) {
            int y = z2 ? vVar.m6094y() : eVar.f14228b;
            if (z3) {
                z2 = z2;
                i4 = vVar.m6094y();
            } else {
                z2 = z2;
                i4 = eVar.f14229c;
            }
            if (i7 == 0 && z) {
                z = z;
            } else if (z4) {
                z = z;
                i5 = vVar.m6110i();
            } else {
                z = z;
                i5 = eVar.f14230d;
            }
            if (z5) {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = (int) ((vVar.m6110i() * 1000) / j3);
            } else {
                z5 = z5;
                z3 = z3;
                z4 = z4;
                iArr2[i7] = 0;
            }
            jArr3[i7] = C4643i0.m6232c(j4, 1000L, j3) - j2;
            iArr[i7] = i4;
            zArr[i7] = ((i5 >> 16) & 1) == 0 && (!z6 || i7 == 0);
            j4 += y;
            i7++;
            i6 = i6;
        }
        nVar.f14375s = j4;
        return i6;
    }

    /* renamed from: a */
    public static void m8119a(ParsableByteArray vVar, TrackFragment nVar, byte[] bArr) throws ParserException {
        vVar.m6115e(8);
        vVar.m6123a(bArr, 0, 16);
        if (Arrays.equals(bArr, f14238I)) {
            m8123a(vVar, 16, nVar);
        }
    }

    /* renamed from: a */
    public static void m8123a(ParsableByteArray vVar, int i, TrackFragment nVar) throws ParserException {
        vVar.m6115e(i + 8);
        int b = Atom.m8172b(vVar.m6110i());
        if ((b & 1) == 0) {
            boolean z = (b & 2) != 0;
            int y = vVar.m6094y();
            if (y == nVar.f14362f) {
                Arrays.fill(nVar.f14370n, 0, y, z);
                nVar.m8049b(vVar.m6129a());
                nVar.m8050a(vVar);
                return;
            }
            throw new ParserException("Length mismatch: " + y + ", " + nVar.f14362f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* renamed from: a */
    public static void m8118a(ParsableByteArray vVar, ParsableByteArray vVar2, String str, TrackFragment nVar) throws ParserException {
        vVar.m6115e(8);
        int i = vVar.m6110i();
        if (vVar.m6110i() == f14237H) {
            if (Atom.m8171c(i) == 1) {
                vVar.m6113f(4);
            }
            if (vVar.m6110i() == 1) {
                vVar2.m6115e(8);
                int i2 = vVar2.m6110i();
                if (vVar2.m6110i() == f14237H) {
                    int c = Atom.m8171c(i2);
                    if (c == 1) {
                        if (vVar2.m6096w() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (c >= 2) {
                        vVar2.m6113f(4);
                    }
                    if (vVar2.m6096w() == 1) {
                        vVar2.m6113f(1);
                        int u = vVar2.m6098u();
                        int i3 = (u & 240) >> 4;
                        int i4 = u & 15;
                        boolean z = vVar2.m6098u() == 1;
                        if (z) {
                            int u2 = vVar2.m6098u();
                            byte[] bArr = new byte[16];
                            vVar2.m6123a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && u2 == 0) {
                                int u3 = vVar2.m6098u();
                                byte[] bArr3 = new byte[u3];
                                vVar2.m6123a(bArr3, 0, u3);
                                bArr2 = bArr3;
                            }
                            nVar.f14369m = true;
                            nVar.f14371o = new TrackEncryptionBox(z, str, u2, bArr, i3, i4, bArr2);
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
    public static Pair<Long, ChunkIndex> m8122a(ParsableByteArray vVar, long j) throws ParserException {
        long j2;
        long j3;
        vVar.m6115e(8);
        int c = Atom.m8171c(vVar.m6110i());
        vVar.m6113f(4);
        long w = vVar.m6096w();
        if (c == 0) {
            j3 = vVar.m6096w();
            j2 = vVar.m6096w();
        } else {
            j3 = vVar.m6093z();
            j2 = vVar.m6093z();
        }
        long j4 = j + j2;
        long c2 = C4643i0.m6232c(j3, 1000000L, w);
        vVar.m6113f(2);
        int A = vVar.m6132A();
        int[] iArr = new int[A];
        long[] jArr = new long[A];
        long[] jArr2 = new long[A];
        long[] jArr3 = new long[A];
        long j5 = j3;
        long j6 = c2;
        int i = 0;
        while (i < A) {
            int i2 = vVar.m6110i();
            if ((i2 & Integer.MIN_VALUE) == 0) {
                long w2 = vVar.m6096w();
                iArr[i] = i2 & Integer.MAX_VALUE;
                jArr[i] = j4;
                jArr3[i] = j6;
                j5 += w2;
                j6 = C4643i0.m6232c(j5, 1000000L, w);
                jArr2[i] = j6 - jArr3[i];
                vVar.m6113f(4);
                j4 += iArr[i];
                i++;
                iArr = iArr;
                jArr3 = jArr3;
                jArr2 = jArr2;
                jArr = jArr;
                A = A;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(c2), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: a */
    public final void m8133a(long j) {
        while (!this.f14259m.isEmpty()) {
            C4436a removeFirst = this.f14259m.removeFirst();
            this.f14267u -= removeFirst.f14274b;
            long j2 = removeFirst.f14273a + j;
            TimestampAdjuster f0Var = this.f14255i;
            if (f0Var != null) {
                j2 = f0Var.m6324a(j2);
            }
            for (TrackOutput qVar : this.f14244E) {
                qVar.mo7426a(j2, 1, removeFirst.f14274b, this.f14267u, null);
            }
        }
    }

    /* renamed from: a */
    public static C4437b m8132a(SparseArray<C4437b> sparseArray) {
        int size = sparseArray.size();
        C4437b bVar = null;
        long j = RecyclerView.FOREVER_NS;
        for (int i = 0; i < size; i++) {
            C4437b valueAt = sparseArray.valueAt(i);
            int i2 = valueAt.f14281g;
            TrackFragment nVar = valueAt.f14276b;
            if (i2 != nVar.f14361e) {
                long j2 = nVar.f14363g[i2];
                if (j2 < j) {
                    bVar = valueAt;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    /* renamed from: a */
    public static DrmInitData m8117a(List<Atom.C4427b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.C4427b bVar = list.get(i);
            if (bVar.f14190a == Atom.f14134V) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f14194V0.f16474a;
                UUID b = PsshAtomUtil.m8062b(bArr);
                if (b == null) {
                    C4646o.m6182d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(b, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: a */
    public static boolean m8134a(int i) {
        return i == Atom.f14096C || i == Atom.f14100E || i == Atom.f14102F || i == Atom.f14104G || i == Atom.f14106H || i == Atom.f14114L || i == Atom.f14116M || i == Atom.f14118N || i == Atom.f14124Q;
    }
}
