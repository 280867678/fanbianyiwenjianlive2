package p067e.p170j.p171a.p172a.p196r0.p199j0;

import android.os.SystemClock;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p179m0.ChunkIndex;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p182t.MatroskaExtractor;
import p067e.p170j.p171a.p172a.p179m0.p184v.FragmentedMp4Extractor;
import p067e.p170j.p171a.p172a.p179m0.p186x.RawCcExtractor;
import p067e.p170j.p171a.p172a.p196r0.p198i0.BaseMediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p198i0.Chunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkExtractorWrapper;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkHolder;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ContainerMediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.InitializationChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p196r0.p198i0.SingleSampleMediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DashChunkSource;
import p067e.p170j.p171a.p172a.p196r0.p199j0.PlayerEmsgHandler;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.AdaptationSet;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.DashManifest;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.RangedUri;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.LoaderErrorThrower;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.j0.h */
/* loaded from: classes.dex */
public class DefaultDashChunkSource implements DashChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f15144a;

    /* renamed from: b */
    public final int[] f15145b;

    /* renamed from: c */
    public final AbstractC4604f f15146c;

    /* renamed from: d */
    public final int f15147d;

    /* renamed from: e */
    public final AbstractC4625j f15148e;

    /* renamed from: f */
    public final long f15149f;

    /* renamed from: g */
    public final int f15150g;
    @Nullable

    /* renamed from: h */
    public final PlayerEmsgHandler.C4526c f15151h;

    /* renamed from: i */
    public final C4522b[] f15152i;

    /* renamed from: j */
    public DashManifest f15153j;

    /* renamed from: k */
    public int f15154k;

    /* renamed from: l */
    public IOException f15155l;

    /* renamed from: m */
    public boolean f15156m;

    /* renamed from: n */
    public long f15157n = -9223372036854775807L;

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: e.j.a.a.r0.j0.h$a */
    /* loaded from: classes.dex */
    public static final class C4521a implements DashChunkSource.AbstractC4509a {

        /* renamed from: a */
        public final AbstractC4625j.AbstractC4626a f15158a;

        /* renamed from: b */
        public final int f15159b;

        public C4521a(AbstractC4625j.AbstractC4626a aVar) {
            this(aVar, 1);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashChunkSource.AbstractC4509a
        /* renamed from: a */
        public DashChunkSource mo7464a(LoaderErrorThrower wVar, DashManifest bVar, int i, int[] iArr, AbstractC4604f fVar, int i2, long j, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C4526c cVar, @Nullable AbstractC4617a0 a0Var) {
            AbstractC4625j a = this.f15158a.mo6417a();
            if (a0Var != null) {
                a.mo6399a(a0Var);
            }
            return new DefaultDashChunkSource(wVar, bVar, i, iArr, fVar, i2, a, j, this.f15159b, z, z2, cVar);
        }

        public C4521a(AbstractC4625j.AbstractC4626a aVar, int i) {
            this.f15158a = aVar;
            this.f15159b = i;
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: e.j.a.a.r0.j0.h$b */
    /* loaded from: classes.dex */
    public static final class C4522b {
        @Nullable

        /* renamed from: a */
        public final ChunkExtractorWrapper f15160a;

        /* renamed from: b */
        public final Representation f15161b;
        @Nullable

        /* renamed from: c */
        public final DashSegmentIndex f15162c;

        /* renamed from: d */
        public final long f15163d;

        /* renamed from: e */
        public final long f15164e;

        public C4522b(long j, int i, Representation iVar, boolean z, boolean z2, TrackOutput qVar) {
            this(j, iVar, m7462a(i, iVar, z, z2, qVar), 0L, iVar.mo7349d());
        }

        /* renamed from: b */
        public int m7455b() {
            return this.f15162c.mo7331c(this.f15163d);
        }

        /* renamed from: c */
        public long m7451c(long j) {
            return this.f15162c.mo7336a(j - this.f15164e);
        }

        /* renamed from: d */
        public RangedUri m7450d(long j) {
            return this.f15162c.mo7333b(j - this.f15164e);
        }

        @CheckResult
        /* renamed from: a */
        public C4522b m7460a(long j, Representation iVar) throws BehindLiveWindowException {
            long b;
            DashSegmentIndex d = this.f15161b.mo7349d();
            DashSegmentIndex d2 = iVar.mo7349d();
            if (d == null) {
                return new C4522b(j, iVar, this.f15160a, this.f15164e, d);
            }
            if (!d.mo7337a()) {
                return new C4522b(j, iVar, this.f15160a, this.f15164e, d2);
            }
            int c = d.mo7331c(j);
            if (c == 0) {
                return new C4522b(j, iVar, this.f15160a, this.f15164e, d2);
            }
            long b2 = (d.mo7334b() + c) - 1;
            long a = d.mo7336a(b2) + d.mo7335a(b2, j);
            long b3 = d2.mo7334b();
            long a2 = d2.mo7336a(b3);
            long j2 = this.f15164e;
            if (a == a2) {
                b = b2 + 1;
            } else if (a >= a2) {
                b = d.mo7332b(a2, j);
            } else {
                throw new BehindLiveWindowException();
            }
            return new C4522b(j, iVar, this.f15160a, j2 + (b - b3), d2);
        }

        /* renamed from: b */
        public long m7454b(long j) {
            return this.f15162c.mo7332b(j, this.f15163d) + this.f15164e;
        }

        /* renamed from: b */
        public long m7453b(DashManifest bVar, int i, long j) {
            long a;
            int b = m7455b();
            if (b == -1) {
                a = m7454b((j - C.m8807a(bVar.f15195a)) - C.m8807a(bVar.m7416a(i).f15228b));
            } else {
                a = m7463a() + b;
            }
            return a - 1;
        }

        public C4522b(long j, Representation iVar, @Nullable ChunkExtractorWrapper eVar, long j2, @Nullable DashSegmentIndex fVar) {
            this.f15163d = j;
            this.f15161b = iVar;
            this.f15164e = j2;
            this.f15160a = eVar;
            this.f15162c = fVar;
        }

        /* renamed from: b */
        public static boolean m7452b(String str) {
            return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm");
        }

        @CheckResult
        /* renamed from: a */
        public C4522b m7459a(DashSegmentIndex fVar) {
            return new C4522b(this.f15163d, this.f15161b, this.f15160a, this.f15164e, fVar);
        }

        /* renamed from: a */
        public long m7463a() {
            return this.f15162c.mo7334b() + this.f15164e;
        }

        /* renamed from: a */
        public long m7461a(long j) {
            return m7451c(j) + this.f15162c.mo7335a(j - this.f15164e, this.f15163d);
        }

        /* renamed from: a */
        public long m7457a(DashManifest bVar, int i, long j) {
            if (m7455b() != -1 || bVar.f15200f == -9223372036854775807L) {
                return m7463a();
            }
            return Math.max(m7463a(), m7454b(((j - C.m8807a(bVar.f15195a)) - C.m8807a(bVar.m7416a(i).f15228b)) - C.m8807a(bVar.f15200f)));
        }

        /* renamed from: a */
        public static boolean m7456a(String str) {
            return MimeTypes.m6163k(str) || "application/ttml+xml".equals(str);
        }

        @Nullable
        /* renamed from: a */
        public static ChunkExtractorWrapper m7462a(int i, Representation iVar, boolean z, boolean z2, TrackOutput qVar) {
            Extractor gVar;
            List list;
            String str = iVar.f15240a.f3249g;
            if (m7456a(str)) {
                return null;
            }
            if ("application/x-rawcc".equals(str)) {
                gVar = new RawCcExtractor(iVar.f15240a);
            } else if (m7452b(str)) {
                gVar = new MatroskaExtractor(1);
            } else {
                int i2 = z ? 4 : 0;
                if (z2) {
                    list = Collections.singletonList(Format.m19268a(null, "application/cea-608", 0, null));
                } else {
                    list = Collections.emptyList();
                }
                gVar = new FragmentedMp4Extractor(i2, null, null, null, list, qVar);
            }
            return new ChunkExtractorWrapper(gVar, i, iVar.f15240a);
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: e.j.a.a.r0.j0.h$c */
    /* loaded from: classes.dex */
    public static final class C4523c extends BaseMediaChunkIterator {
        public C4523c(C4522b bVar, long j, long j2) {
            super(j, j2);
        }
    }

    public DefaultDashChunkSource(LoaderErrorThrower wVar, DashManifest bVar, int i, int[] iArr, AbstractC4604f fVar, int i2, AbstractC4625j jVar, long j, int i3, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C4526c cVar) {
        this.f15144a = wVar;
        this.f15153j = bVar;
        this.f15145b = iArr;
        this.f15146c = fVar;
        this.f15147d = i2;
        this.f15148e = jVar;
        this.f15154k = i;
        this.f15149f = j;
        this.f15150g = i3;
        this.f15151h = cVar;
        long c = bVar.m7413c(i);
        ArrayList<Representation> c2 = m7465c();
        this.f15152i = new C4522b[fVar.length()];
        for (int i4 = 0; i4 < this.f15152i.length; i4++) {
            this.f15152i[i4] = new C4522b(c, i2, c2.get(fVar.mo6645b(i4)), z, z2, cVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public long mo7152a(long j, SeekParameters e0Var) {
        C4522b[] bVarArr;
        for (C4522b bVar : this.f15152i) {
            if (bVar.f15162c != null) {
                long b = bVar.m7454b(j);
                long c = bVar.m7451c(b);
                return C4643i0.m6279a(j, e0Var, c, (c >= j || b >= ((long) (bVar.m7455b() + (-1)))) ? c : bVar.m7451c(b + 1));
            }
        }
        return j;
    }

    /* renamed from: b */
    public final long m7466b() {
        long currentTimeMillis;
        if (this.f15149f != 0) {
            currentTimeMillis = SystemClock.elapsedRealtime() + this.f15149f;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return currentTimeMillis * 1000;
    }

    /* renamed from: c */
    public final ArrayList<Representation> m7465c() {
        List<AdaptationSet> list = this.f15153j.m7416a(this.f15154k).f15229c;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.f15145b) {
            arrayList.addAll(list.get(i).f15192c);
        }
        return arrayList;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashChunkSource
    /* renamed from: a */
    public void mo7467a(DashManifest bVar, int i) {
        try {
            this.f15153j = bVar;
            this.f15154k = i;
            long c = this.f15153j.m7413c(this.f15154k);
            ArrayList<Representation> c2 = m7465c();
            for (int i2 = 0; i2 < this.f15152i.length; i2++) {
                this.f15152i[i2] = this.f15152i[i2].m7460a(c, c2.get(this.f15146c.mo6645b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.f15155l = e;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public void mo7155a() throws IOException {
        IOException iOException = this.f15155l;
        if (iOException == null) {
            this.f15144a.mo6412a();
            return;
        }
        throw iOException;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public int mo7151a(long j, List<? extends MediaChunk> list) {
        if (this.f15155l != null || this.f15146c.length() < 2) {
            return list.size();
        }
        return this.f15146c.mo6648a(j, list);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public void mo7153a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder fVar) {
        int i;
        if (this.f15155l == null) {
            long j3 = j2 - j;
            long a = m7472a(j);
            long a2 = C.m8807a(this.f15153j.f15195a) + C.m8807a(this.f15153j.m7416a(this.f15154k).f15228b) + j2;
            PlayerEmsgHandler.C4526c cVar = this.f15151h;
            if (cVar == null || !cVar.m7427a(a2)) {
                long b = m7466b();
                MediaChunk lVar = list.isEmpty() ? null : (MediaChunk) list.get(list.size() - 1);
                MediaChunkIterator[] mVarArr = new MediaChunkIterator[this.f15146c.length()];
                int i2 = 0;
                while (i2 < mVarArr.length) {
                    C4522b bVar = this.f15152i[i2];
                    if (bVar.f15162c == null) {
                        mVarArr[i2] = MediaChunkIterator.f15047a;
                        mVarArr = mVarArr;
                        i = i2;
                        b = b;
                    } else {
                        long a3 = bVar.m7457a(this.f15153j, this.f15154k, b);
                        long b2 = bVar.m7453b(this.f15153j, this.f15154k, b);
                        mVarArr = mVarArr;
                        i = i2;
                        b = b;
                        long a4 = m7470a(bVar, lVar, j2, a3, b2);
                        if (a4 < a3) {
                            mVarArr[i] = MediaChunkIterator.f15047a;
                        } else {
                            mVarArr[i] = new C4523c(bVar, a4, b2);
                        }
                    }
                    i2 = i + 1;
                }
                this.f15146c.mo6649a(j, j3, a, list, mVarArr);
                C4522b bVar2 = this.f15152i[this.f15146c.mo6646b()];
                ChunkExtractorWrapper eVar = bVar2.f15160a;
                if (eVar != null) {
                    Representation iVar = bVar2.f15161b;
                    RangedUri f = eVar.m7560b() == null ? iVar.m7351f() : null;
                    RangedUri e = bVar2.f15162c == null ? iVar.mo7348e() : null;
                    if (!(f == null && e == null)) {
                        fVar.f15004a = m7468a(bVar2, this.f15148e, this.f15146c.mo6640f(), this.f15146c.mo6639g(), this.f15146c.mo6638h(), f, e);
                        return;
                    }
                }
                long j4 = bVar2.f15163d;
                long j5 = -9223372036854775807L;
                boolean z = j4 != -9223372036854775807L;
                if (bVar2.m7455b() == 0) {
                    fVar.f15005b = z;
                    return;
                }
                long a5 = bVar2.m7457a(this.f15153j, this.f15154k, b);
                long b3 = bVar2.m7453b(this.f15153j, this.f15154k, b);
                m7471a(bVar2, b3);
                long a6 = m7470a(bVar2, lVar, j2, a5, b3);
                if (a6 < a5) {
                    this.f15155l = new BehindLiveWindowException();
                } else if (a6 > b3 || (this.f15156m && a6 >= b3)) {
                    fVar.f15005b = z;
                } else if (!z || bVar2.m7451c(a6) < j4) {
                    int min = (int) Math.min(this.f15150g, (b3 - a6) + 1);
                    if (j4 != -9223372036854775807L) {
                        while (min > 1 && bVar2.m7451c((min + a6) - 1) >= j4) {
                            min--;
                        }
                    }
                    if (list.isEmpty()) {
                        j5 = j2;
                    }
                    fVar.f15004a = m7469a(bVar2, this.f15148e, this.f15147d, this.f15146c.mo6640f(), this.f15146c.mo6639g(), this.f15146c.mo6638h(), a6, min, j5);
                } else {
                    fVar.f15005b = true;
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public void mo7149a(Chunk dVar) {
        SeekMap c;
        if (dVar instanceof InitializationChunk) {
            int a = this.f15146c.mo6647a(((InitializationChunk) dVar).f14982c);
            C4522b bVar = this.f15152i[a];
            if (bVar.f15162c == null && (c = bVar.f15160a.m7559c()) != null) {
                this.f15152i[a] = bVar.m7459a(new DashWrappingSegmentIndex((ChunkIndex) c, bVar.f15161b.f15242c));
            }
        }
        PlayerEmsgHandler.C4526c cVar = this.f15151h;
        if (cVar != null) {
            cVar.m7419b(dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkSource
    /* renamed from: a */
    public boolean mo7148a(Chunk dVar, boolean z, Exception exc, long j) {
        C4522b bVar;
        int b;
        if (!z) {
            return false;
        }
        PlayerEmsgHandler.C4526c cVar = this.f15151h;
        if (cVar != null && cVar.m7422a(dVar)) {
            return true;
        }
        if (!this.f15153j.f15198d && (dVar instanceof MediaChunk) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b = (bVar = this.f15152i[this.f15146c.mo6647a(dVar.f14982c)]).m7455b()) != -1 && b != 0) {
            if (((MediaChunk) dVar).mo7527g() > (bVar.m7463a() + b) - 1) {
                this.f15156m = true;
                return true;
            }
        }
        if (j == -9223372036854775807L) {
            return false;
        }
        AbstractC4604f fVar = this.f15146c;
        return fVar.mo6651a(fVar.mo6647a(dVar.f14982c), j);
    }

    /* renamed from: a */
    public final long m7470a(C4522b bVar, @Nullable MediaChunk lVar, long j, long j2, long j3) {
        if (lVar != null) {
            return lVar.mo7527g();
        }
        return C4643i0.m6241b(bVar.m7454b(j), j2, j3);
    }

    /* renamed from: a */
    public final void m7471a(C4522b bVar, long j) {
        this.f15157n = this.f15153j.f15198d ? bVar.m7461a(j) : -9223372036854775807L;
    }

    /* renamed from: a */
    public final long m7472a(long j) {
        if (this.f15153j.f15198d && this.f15157n != -9223372036854775807L) {
            return this.f15157n - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public Chunk m7468a(C4522b bVar, AbstractC4625j jVar, Format format, int i, Object obj, RangedUri hVar, RangedUri hVar2) {
        String str = bVar.f15161b.f15241b;
        if (hVar != null && (hVar2 = hVar.m7356a(hVar2, str)) == null) {
            hVar2 = hVar;
        }
        return new InitializationChunk(jVar, new DataSpec(hVar2.m7355a(str), hVar2.f15236a, hVar2.f15237b, bVar.f15161b.mo7350c()), format, i, obj, bVar.f15160a);
    }

    /* renamed from: a */
    public Chunk m7469a(C4522b bVar, AbstractC4625j jVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        Representation iVar = bVar.f15161b;
        long c = bVar.m7451c(j);
        RangedUri d = bVar.m7450d(j);
        String str = iVar.f15241b;
        if (bVar.f15160a == null) {
            return new SingleSampleMediaChunk(jVar, new DataSpec(d.m7355a(str), d.f15236a, d.f15237b, iVar.mo7350c()), format, i2, obj, c, bVar.m7461a(j), j, i, format);
        }
        int i4 = 1;
        RangedUri hVar = d;
        int i5 = 1;
        while (i4 < i3) {
            RangedUri a = hVar.m7356a(bVar.m7450d(i4 + j), str);
            if (a == null) {
                break;
            }
            i5++;
            i4++;
            hVar = a;
        }
        long a2 = bVar.m7461a((i5 + j) - 1);
        long j3 = bVar.f15163d;
        return new ContainerMediaChunk(jVar, new DataSpec(hVar.m7355a(str), hVar.f15236a, hVar.f15237b, iVar.mo7350c()), format, i2, obj, c, a2, j2, (j3 == -9223372036854775807L || j3 > a2) ? -9223372036854775807L : j3, j, i5, -iVar.f15242c, bVar.f15160a);
    }
}
