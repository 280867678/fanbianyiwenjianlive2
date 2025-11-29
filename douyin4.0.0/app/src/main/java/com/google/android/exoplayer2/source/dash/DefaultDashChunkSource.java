package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p186c.RawCcExtractor;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.p190a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.dash.p190a.RangedUri;
import com.google.android.exoplayer2.source.dash.p190a.Representation;
import com.google.android.exoplayer2.source.p189a.Chunk;
import com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p189a.ChunkHolder;
import com.google.android.exoplayer2.source.p189a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p189a.ContainerMediaChunk;
import com.google.android.exoplayer2.source.p189a.InitializationChunk;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import com.google.android.exoplayer2.source.p189a.SingleSampleMediaChunk;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.g */
/* loaded from: classes.dex */
public class DefaultDashChunkSource implements DashChunkSource {

    /* renamed from: a */
    protected final C2683b[] f18181a;

    /* renamed from: b */
    private final LoaderErrorThrower f18182b;

    /* renamed from: c */
    private final int[] f18183c;

    /* renamed from: d */
    private final TrackSelection f18184d;

    /* renamed from: e */
    private final int f18185e;

    /* renamed from: f */
    private final DataSource f18186f;

    /* renamed from: g */
    private final long f18187g;

    /* renamed from: h */
    private final int f18188h;
    @Nullable

    /* renamed from: i */
    private final PlayerEmsgHandler.C2686c f18189i;

    /* renamed from: j */
    private DashManifest f18190j;

    /* renamed from: k */
    private int f18191k;

    /* renamed from: l */
    private IOException f18192l;

    /* renamed from: m */
    private boolean f18193m;

    /* renamed from: n */
    private long f18194n = C2423C.f15137b;

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.g$a */
    /* loaded from: classes.dex */
    public static final class C2682a implements DashChunkSource.AbstractC2669a {

        /* renamed from: a */
        private final DataSource.AbstractC2848a f18195a;

        /* renamed from: b */
        private final int f18196b;

        public C2682a(DataSource.AbstractC2848a aVar) {
            this(aVar, 1);
        }

        public C2682a(DataSource.AbstractC2848a aVar, int i) {
            this.f18195a = aVar;
            this.f18196b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashChunkSource.AbstractC2669a
        /* renamed from: a */
        public DashChunkSource mo24481a(LoaderErrorThrower rVar, DashManifest bVar, int i, int[] iArr, TrackSelection fVar, int i2, long j, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C2686c cVar) {
            return new DefaultDashChunkSource(rVar, bVar, i, iArr, fVar, i2, this.f18195a.mo23015a(), j, this.f18196b, z, z2, cVar);
        }
    }

    public DefaultDashChunkSource(LoaderErrorThrower rVar, DashManifest bVar, int i, int[] iArr, TrackSelection fVar, int i2, DataSource hVar, long j, int i3, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C2686c cVar) {
        this.f18182b = rVar;
        this.f18190j = bVar;
        this.f18183c = iArr;
        this.f18184d = fVar;
        this.f18185e = i2;
        this.f18186f = hVar;
        this.f18191k = i;
        this.f18187g = j;
        this.f18188h = i3;
        this.f18189i = cVar;
        long c = bVar.m24640c(i);
        ArrayList<Representation> b = m24483b();
        this.f18181a = new C2683b[fVar.mo23486g()];
        for (int i4 = 0; i4 < this.f18181a.length; i4++) {
            this.f18181a[i4] = new C2683b(c, i2, b.get(fVar.mo23492b(i4)), z, z2, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public long mo24107a(long j, SeekParameters aaVar) {
        C2683b[] bVarArr;
        for (C2683b bVar : this.f18181a) {
            if (bVar.f18199c != null) {
                long c = bVar.m24473c(j);
                long a = bVar.m24479a(c);
                return C2855ab.m22970a(j, aaVar, a, (a >= j || c >= ((long) (bVar.m24476b() + (-1)))) ? a : bVar.m24479a(c + 1));
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* renamed from: a */
    public void mo24487a(DashManifest bVar, int i) {
        try {
            this.f18190j = bVar;
            this.f18191k = i;
            long c = this.f18190j.m24640c(this.f18191k);
            ArrayList<Representation> b = m24483b();
            for (int i2 = 0; i2 < this.f18181a.length; i2++) {
                this.f18181a[i2].m24478a(c, b.get(this.f18184d.mo23492b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.f18192l = e;
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public void mo24109a() throws IOException {
        IOException iOException = this.f18192l;
        if (iOException == null) {
            this.f18182b.mo23023a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public int mo24106a(long j, List<? extends MediaChunk> list) {
        if (this.f18192l != null || this.f18184d.mo23486g() < 2) {
            return list.size();
        }
        return this.f18184d.mo23495a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public void mo24102a(MediaChunk lVar, long j, long j2, ChunkHolder eVar) {
        long j3;
        long j4;
        boolean z;
        if (this.f18192l == null) {
            long j5 = j2 - j;
            long a = m24488a(j);
            long b = C2423C.m26389b(this.f18190j.f18022a) + C2423C.m26389b(this.f18190j.m24644a(this.f18191k).f18055b) + j2;
            PlayerEmsgHandler.C2686c cVar = this.f18189i;
            if (cVar == null || !cVar.m24444a(b)) {
                this.f18184d.mo23496a(j, j5, a);
                C2683b bVar = this.f18181a[this.f18184d.mo23500a()];
                if (bVar.f18197a != null) {
                    Representation hVar = bVar.f18198b;
                    RangedUri c = bVar.f18197a.m24781c() == null ? hVar.m24578c() : null;
                    RangedUri d = bVar.f18199c == null ? hVar.mo24576d() : null;
                    if (!(c == null && d == null)) {
                        eVar.f17814a = m24484a(bVar, this.f18186f, this.f18184d.mo23485h(), this.f18184d.mo23493b(), this.f18184d.mo23491c(), c, d);
                        return;
                    }
                }
                int b2 = bVar.m24476b();
                if (b2 == 0) {
                    eVar.f17815b = !this.f18190j.f18025d || this.f18191k < this.f18190j.m24645a() - 1;
                    return;
                }
                long a2 = bVar.m24480a();
                if (b2 == -1) {
                    long c2 = (m24482c() - C2423C.m26389b(this.f18190j.f18022a)) - C2423C.m26389b(this.f18190j.m24644a(this.f18191k).f18055b);
                    if (this.f18190j.f18027f != C2423C.f15137b) {
                        a2 = Math.max(a2, bVar.m24473c(c2 - C2423C.m26389b(this.f18190j.f18027f)));
                    }
                    j3 = bVar.m24473c(c2) - 1;
                } else {
                    j3 = (b2 + a2) - 1;
                    a2 = a2;
                }
                m24486a(bVar, j3);
                if (lVar == null) {
                    j4 = C2855ab.m22971a(bVar.m24473c(j2), a2, j3);
                } else {
                    long f = lVar.mo24746f();
                    if (f < a2) {
                        this.f18192l = new BehindLiveWindowException();
                        return;
                    }
                    j4 = f;
                }
                int i = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
                if (i > 0 || (this.f18193m && i >= 0)) {
                    if (this.f18190j.f18025d) {
                        z = true;
                        if (this.f18191k >= this.f18190j.m24645a() - 1) {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    eVar.f17815b = z;
                    return;
                }
                eVar.f17814a = m24485a(bVar, this.f18186f, this.f18185e, this.f18184d.mo23485h(), this.f18184d.mo23493b(), this.f18184d.mo23491c(), j4, (int) Math.min(this.f18188h, (j3 - j4) + 1), lVar == null ? j2 : -9223372036854775807L);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public void mo24104a(Chunk cVar) {
        SeekMap b;
        if (cVar instanceof InitializationChunk) {
            C2683b bVar = this.f18181a[this.f18184d.mo23494a(((InitializationChunk) cVar).f17795d)];
            if (bVar.f18199c == null && (b = bVar.f18197a.m24782b()) != null) {
                bVar.f18199c = new DashWrappingSegmentIndex((ChunkIndex) b, bVar.f18198b.f18067f);
            }
        }
        PlayerEmsgHandler.C2686c cVar2 = this.f18189i;
        if (cVar2 != null) {
            cVar2.m24441a(cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public boolean mo24103a(Chunk cVar, boolean z, Exception exc) {
        C2683b bVar;
        int b;
        if (!z) {
            return false;
        }
        PlayerEmsgHandler.C2686c cVar2 = this.f18189i;
        if (cVar2 != null && cVar2.m24439b(cVar)) {
            return true;
        }
        if (!this.f18190j.f18025d && (cVar instanceof MediaChunk) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b = (bVar = this.f18181a[this.f18184d.mo23494a(cVar.f17795d)]).m24476b()) != -1 && b != 0) {
            if (((MediaChunk) cVar).mo24746f() > (bVar.m24480a() + b) - 1) {
                this.f18193m = true;
                return true;
            }
        }
        TrackSelection fVar = this.f18184d;
        return ChunkedTrackBlacklistUtil.m24751a(fVar, fVar.mo23494a(cVar.f17795d), exc);
    }

    /* renamed from: b */
    private ArrayList<Representation> m24483b() {
        List<AdaptationSet> list = this.f18190j.m24644a(this.f18191k).f18056c;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.f18183c) {
            arrayList.addAll(list.get(i).f18019d);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m24486a(C2683b bVar, long j) {
        this.f18194n = this.f18190j.f18025d ? bVar.m24475b(j) : C2423C.f15137b;
    }

    /* renamed from: c */
    private long m24482c() {
        if (this.f18187g != 0) {
            return (SystemClock.elapsedRealtime() + this.f18187g) * 1000;
        }
        return System.currentTimeMillis() * 1000;
    }

    /* renamed from: a */
    private long m24488a(long j) {
        return this.f18190j.f18025d && (this.f18194n > C2423C.f15137b ? 1 : (this.f18194n == C2423C.f15137b ? 0 : -1)) != 0 ? this.f18194n - j : C2423C.f15137b;
    }

    /* renamed from: a */
    protected static Chunk m24484a(C2683b bVar, DataSource hVar, Format format, int i, Object obj, RangedUri gVar, RangedUri gVar2) {
        String str = bVar.f18198b.f18066e;
        if (gVar != null && (gVar2 = gVar.m24584a(gVar2, str)) == null) {
            gVar2 = gVar;
        }
        return new InitializationChunk(hVar, new DataSpec(gVar2.m24583a(str), gVar2.f18058a, gVar2.f18059b, bVar.f18198b.mo24574f()), format, i, obj, bVar.f18197a);
    }

    /* renamed from: a */
    protected static Chunk m24485a(C2683b bVar, DataSource hVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        Representation hVar2 = bVar.f18198b;
        long a = bVar.m24479a(j);
        RangedUri d = bVar.m24472d(j);
        String str = hVar2.f18066e;
        if (bVar.f18197a == null) {
            return new SingleSampleMediaChunk(hVar, new DataSpec(d.m24583a(str), d.f18058a, d.f18059b, hVar2.mo24574f()), format, i2, obj, a, bVar.m24475b(j), j, i, format);
        }
        int i4 = 1;
        RangedUri gVar = d;
        int i5 = 1;
        while (i4 < i3) {
            RangedUri a2 = gVar.m24584a(bVar.m24472d(i4 + j), str);
            if (a2 == null) {
                break;
            }
            i5++;
            i4++;
            gVar = a2;
        }
        return new ContainerMediaChunk(hVar, new DataSpec(gVar.m24583a(str), gVar.f18058a, gVar.f18059b, hVar2.mo24574f()), format, i2, obj, a, bVar.m24475b((i5 + j) - 1), j2, j, i5, -hVar2.f18067f, bVar.f18197a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.g$b */
    /* loaded from: classes.dex */
    public static final class C2683b {

        /* renamed from: a */
        final ChunkExtractorWrapper f18197a;

        /* renamed from: b */
        public Representation f18198b;

        /* renamed from: c */
        public DashSegmentIndex f18199c;

        /* renamed from: d */
        private long f18200d;

        /* renamed from: e */
        private long f18201e;

        C2683b(long j, int i, Representation hVar, boolean z, boolean z2, TrackOutput oVar) {
            Extractor eVar;
            List list;
            this.f18200d = j;
            this.f18198b = hVar;
            String str = hVar.f18065d.f15212g;
            if (m24474b(str)) {
                this.f18197a = null;
            } else {
                if (MimeTypes.f20445ad.equals(str)) {
                    eVar = new RawCcExtractor(hVar.f18065d);
                } else if (m24477a(str)) {
                    eVar = new MatroskaExtractor(1);
                } else {
                    int i2 = z ? 4 : 0;
                    if (z2) {
                        list = Collections.singletonList(Format.m26374a(null, MimeTypes.f20437W, 0, null));
                    } else {
                        list = Collections.emptyList();
                    }
                    eVar = new FragmentedMp4Extractor(i2, null, null, null, list, oVar);
                }
                this.f18197a = new ChunkExtractorWrapper(eVar, i, hVar.f18065d);
            }
            this.f18199c = hVar.mo24575e();
        }

        /* renamed from: a */
        void m24478a(long j, Representation hVar) throws BehindLiveWindowException {
            int c;
            DashSegmentIndex e = this.f18198b.mo24575e();
            DashSegmentIndex e2 = hVar.mo24575e();
            this.f18200d = j;
            this.f18198b = hVar;
            if (e != null) {
                this.f18199c = e2;
                if (e.mo24492b() && (c = e.mo24489c(this.f18200d)) != 0) {
                    long a = (e.mo24495a() + c) - 1;
                    long a2 = e.mo24494a(a) + e.mo24490b(a, this.f18200d);
                    long a3 = e2.mo24495a();
                    long a4 = e2.mo24494a(a3);
                    int i = (a2 > a4 ? 1 : (a2 == a4 ? 0 : -1));
                    if (i == 0) {
                        this.f18201e += (a + 1) - a3;
                    } else if (i >= 0) {
                        this.f18201e += e.mo24493a(a4, this.f18200d) - a3;
                    } else {
                        throw new BehindLiveWindowException();
                    }
                }
            }
        }

        /* renamed from: a */
        public long m24480a() {
            return this.f18199c.mo24495a() + this.f18201e;
        }

        /* renamed from: b */
        public int m24476b() {
            return this.f18199c.mo24489c(this.f18200d);
        }

        /* renamed from: a */
        public long m24479a(long j) {
            return this.f18199c.mo24494a(j - this.f18201e);
        }

        /* renamed from: b */
        public long m24475b(long j) {
            return m24479a(j) + this.f18199c.mo24490b(j - this.f18201e, this.f18200d);
        }

        /* renamed from: c */
        public long m24473c(long j) {
            return this.f18199c.mo24493a(j, this.f18200d) + this.f18201e;
        }

        /* renamed from: d */
        public RangedUri m24472d(long j) {
            return this.f18199c.mo24491b(j - this.f18201e);
        }

        /* renamed from: a */
        private static boolean m24477a(String str) {
            return str.startsWith(MimeTypes.f20458f) || str.startsWith(MimeTypes.f20471s) || str.startsWith(MimeTypes.f20432R);
        }

        /* renamed from: b */
        private static boolean m24474b(String str) {
            return MimeTypes.m22830c(str) || MimeTypes.f20440Z.equals(str);
        }
    }
}
