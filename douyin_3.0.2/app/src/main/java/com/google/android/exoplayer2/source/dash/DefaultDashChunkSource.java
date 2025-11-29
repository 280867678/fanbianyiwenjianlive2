package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p166c.RawCcExtractor;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.dash.DashChunkSource;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.p170a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.RangedUri;
import com.google.android.exoplayer2.source.dash.p170a.Representation;
import com.google.android.exoplayer2.source.p169a.Chunk;
import com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p169a.ChunkHolder;
import com.google.android.exoplayer2.source.p169a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p169a.ContainerMediaChunk;
import com.google.android.exoplayer2.source.p169a.InitializationChunk;
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import com.google.android.exoplayer2.source.p169a.SingleSampleMediaChunk;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.g */
/* loaded from: classes.dex */
public class DefaultDashChunkSource implements DashChunkSource {

    /* renamed from: a */
    protected final C2321b[] f16155a;

    /* renamed from: b */
    private final LoaderErrorThrower f16156b;

    /* renamed from: c */
    private final int[] f16157c;

    /* renamed from: d */
    private final TrackSelection f16158d;

    /* renamed from: e */
    private final int f16159e;

    /* renamed from: f */
    private final DataSource f16160f;

    /* renamed from: g */
    private final long f16161g;

    /* renamed from: h */
    private final int f16162h;
    @Nullable

    /* renamed from: i */
    private final PlayerEmsgHandler.C2324c f16163i;

    /* renamed from: j */
    private DashManifest f16164j;

    /* renamed from: k */
    private int f16165k;

    /* renamed from: l */
    private IOException f16166l;

    /* renamed from: m */
    private boolean f16167m;

    /* renamed from: n */
    private long f16168n = C2061C.f13111b;

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.g$a */
    /* loaded from: classes.dex */
    public static final class C2320a implements DashChunkSource.AbstractC2307a {

        /* renamed from: a */
        private final DataSource.AbstractC2486a f16169a;

        /* renamed from: b */
        private final int f16170b;

        public C2320a(DataSource.AbstractC2486a aVar) {
            this(aVar, 1);
        }

        public C2320a(DataSource.AbstractC2486a aVar, int i) {
            this.f16169a = aVar;
            this.f16170b = i;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashChunkSource.AbstractC2307a
        /* renamed from: a */
        public DashChunkSource mo21896a(LoaderErrorThrower rVar, DashManifest bVar, int i, int[] iArr, TrackSelection fVar, int i2, long j, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C2324c cVar) {
            return new DefaultDashChunkSource(rVar, bVar, i, iArr, fVar, i2, this.f16169a.mo20430a(), j, this.f16170b, z, z2, cVar);
        }
    }

    public DefaultDashChunkSource(LoaderErrorThrower rVar, DashManifest bVar, int i, int[] iArr, TrackSelection fVar, int i2, DataSource hVar, long j, int i3, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C2324c cVar) {
        this.f16156b = rVar;
        this.f16164j = bVar;
        this.f16157c = iArr;
        this.f16158d = fVar;
        this.f16159e = i2;
        this.f16160f = hVar;
        this.f16165k = i;
        this.f16161g = j;
        this.f16162h = i3;
        this.f16163i = cVar;
        long c = bVar.m22055c(i);
        ArrayList<Representation> b = m21898b();
        this.f16155a = new C2321b[fVar.mo20901g()];
        for (int i4 = 0; i4 < this.f16155a.length; i4++) {
            this.f16155a[i4] = new C2321b(c, i2, b.get(fVar.mo20907b(i4)), z, z2, cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public long mo21522a(long j, SeekParameters aaVar) {
        C2321b[] bVarArr;
        for (C2321b bVar : this.f16155a) {
            if (bVar.f16173c != null) {
                long c = bVar.m21888c(j);
                long a = bVar.m21894a(c);
                return C2493ab.m20385a(j, aaVar, a, (a >= j || c >= ((long) (bVar.m21891b() + (-1)))) ? a : bVar.m21894a(c + 1));
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* renamed from: a */
    public void mo21902a(DashManifest bVar, int i) {
        try {
            this.f16164j = bVar;
            this.f16165k = i;
            long c = this.f16164j.m22055c(this.f16165k);
            ArrayList<Representation> b = m21898b();
            for (int i2 = 0; i2 < this.f16155a.length; i2++) {
                this.f16155a[i2].m21893a(c, b.get(this.f16158d.mo20907b(i2)));
            }
        } catch (BehindLiveWindowException e) {
            this.f16166l = e;
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public void mo21524a() throws IOException {
        IOException iOException = this.f16166l;
        if (iOException == null) {
            this.f16156b.mo20438a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public int mo21521a(long j, List<? extends MediaChunk> list) {
        if (this.f16166l != null || this.f16158d.mo20901g() < 2) {
            return list.size();
        }
        return this.f16158d.mo20910a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public void mo21517a(MediaChunk lVar, long j, long j2, ChunkHolder eVar) {
        long j3;
        long j4;
        boolean z;
        if (this.f16166l == null) {
            long j5 = j2 - j;
            long a = m21903a(j);
            long b = C2061C.m23804b(this.f16164j.f15996a) + C2061C.m23804b(this.f16164j.m22059a(this.f16165k).f16029b) + j2;
            PlayerEmsgHandler.C2324c cVar = this.f16163i;
            if (cVar == null || !cVar.m21859a(b)) {
                this.f16158d.mo20911a(j, j5, a);
                C2321b bVar = this.f16155a[this.f16158d.mo20915a()];
                if (bVar.f16171a != null) {
                    Representation hVar = bVar.f16172b;
                    RangedUri c = bVar.f16171a.m22196c() == null ? hVar.m21993c() : null;
                    RangedUri d = bVar.f16173c == null ? hVar.mo21991d() : null;
                    if (!(c == null && d == null)) {
                        eVar.f15788a = m21899a(bVar, this.f16160f, this.f16158d.mo20900h(), this.f16158d.mo20908b(), this.f16158d.mo20906c(), c, d);
                        return;
                    }
                }
                int b2 = bVar.m21891b();
                if (b2 == 0) {
                    eVar.f15789b = !this.f16164j.f15999d || this.f16165k < this.f16164j.m22060a() - 1;
                    return;
                }
                long a2 = bVar.m21895a();
                if (b2 == -1) {
                    long c2 = (m21897c() - C2061C.m23804b(this.f16164j.f15996a)) - C2061C.m23804b(this.f16164j.m22059a(this.f16165k).f16029b);
                    if (this.f16164j.f16001f != C2061C.f13111b) {
                        a2 = Math.max(a2, bVar.m21888c(c2 - C2061C.m23804b(this.f16164j.f16001f)));
                    }
                    j3 = bVar.m21888c(c2) - 1;
                } else {
                    j3 = (b2 + a2) - 1;
                    a2 = a2;
                }
                m21901a(bVar, j3);
                if (lVar == null) {
                    j4 = C2493ab.m20386a(bVar.m21888c(j2), a2, j3);
                } else {
                    long f = lVar.mo22161f();
                    if (f < a2) {
                        this.f16166l = new BehindLiveWindowException();
                        return;
                    }
                    j4 = f;
                }
                int i = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
                if (i > 0 || (this.f16167m && i >= 0)) {
                    if (this.f16164j.f15999d) {
                        z = true;
                        if (this.f16165k >= this.f16164j.m22060a() - 1) {
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    eVar.f15789b = z;
                    return;
                }
                eVar.f15788a = m21900a(bVar, this.f16160f, this.f16159e, this.f16158d.mo20900h(), this.f16158d.mo20908b(), this.f16158d.mo20906c(), j4, (int) Math.min(this.f16162h, (j3 - j4) + 1), lVar == null ? j2 : -9223372036854775807L);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public void mo21519a(Chunk cVar) {
        SeekMap b;
        if (cVar instanceof InitializationChunk) {
            C2321b bVar = this.f16155a[this.f16158d.mo20909a(((InitializationChunk) cVar).f15769d)];
            if (bVar.f16173c == null && (b = bVar.f16171a.m22197b()) != null) {
                bVar.f16173c = new DashWrappingSegmentIndex((ChunkIndex) b, bVar.f16172b.f16041f);
            }
        }
        PlayerEmsgHandler.C2324c cVar2 = this.f16163i;
        if (cVar2 != null) {
            cVar2.m21856a(cVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public boolean mo21518a(Chunk cVar, boolean z, Exception exc) {
        C2321b bVar;
        int b;
        if (!z) {
            return false;
        }
        PlayerEmsgHandler.C2324c cVar2 = this.f16163i;
        if (cVar2 != null && cVar2.m21854b(cVar)) {
            return true;
        }
        if (!this.f16164j.f15999d && (cVar instanceof MediaChunk) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (b = (bVar = this.f16155a[this.f16158d.mo20909a(cVar.f15769d)]).m21891b()) != -1 && b != 0) {
            if (((MediaChunk) cVar).mo22161f() > (bVar.m21895a() + b) - 1) {
                this.f16167m = true;
                return true;
            }
        }
        TrackSelection fVar = this.f16158d;
        return ChunkedTrackBlacklistUtil.m22166a(fVar, fVar.mo20909a(cVar.f15769d), exc);
    }

    /* renamed from: b */
    private ArrayList<Representation> m21898b() {
        List<AdaptationSet> list = this.f16164j.m22059a(this.f16165k).f16030c;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.f16157c) {
            arrayList.addAll(list.get(i).f15993d);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m21901a(C2321b bVar, long j) {
        this.f16168n = this.f16164j.f15999d ? bVar.m21890b(j) : C2061C.f13111b;
    }

    /* renamed from: c */
    private long m21897c() {
        if (this.f16161g != 0) {
            return (SystemClock.elapsedRealtime() + this.f16161g) * 1000;
        }
        return System.currentTimeMillis() * 1000;
    }

    /* renamed from: a */
    private long m21903a(long j) {
        return this.f16164j.f15999d && (this.f16168n > C2061C.f13111b ? 1 : (this.f16168n == C2061C.f13111b ? 0 : -1)) != 0 ? this.f16168n - j : C2061C.f13111b;
    }

    /* renamed from: a */
    protected static Chunk m21899a(C2321b bVar, DataSource hVar, Format format, int i, Object obj, RangedUri gVar, RangedUri gVar2) {
        String str = bVar.f16172b.f16040e;
        if (gVar != null && (gVar2 = gVar.m21999a(gVar2, str)) == null) {
            gVar2 = gVar;
        }
        return new InitializationChunk(hVar, new DataSpec(gVar2.m21998a(str), gVar2.f16032a, gVar2.f16033b, bVar.f16172b.mo21989f()), format, i, obj, bVar.f16171a);
    }

    /* renamed from: a */
    protected static Chunk m21900a(C2321b bVar, DataSource hVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        Representation hVar2 = bVar.f16172b;
        long a = bVar.m21894a(j);
        RangedUri d = bVar.m21887d(j);
        String str = hVar2.f16040e;
        if (bVar.f16171a == null) {
            return new SingleSampleMediaChunk(hVar, new DataSpec(d.m21998a(str), d.f16032a, d.f16033b, hVar2.mo21989f()), format, i2, obj, a, bVar.m21890b(j), j, i, format);
        }
        int i4 = 1;
        RangedUri gVar = d;
        int i5 = 1;
        while (i4 < i3) {
            RangedUri a2 = gVar.m21999a(bVar.m21887d(i4 + j), str);
            if (a2 == null) {
                break;
            }
            i5++;
            i4++;
            gVar = a2;
        }
        return new ContainerMediaChunk(hVar, new DataSpec(gVar.m21998a(str), gVar.f16032a, gVar.f16033b, hVar2.mo21989f()), format, i2, obj, a, bVar.m21890b((i5 + j) - 1), j2, j, i5, -hVar2.f16041f, bVar.f16171a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.g$b */
    /* loaded from: classes.dex */
    public static final class C2321b {

        /* renamed from: a */
        final ChunkExtractorWrapper f16171a;

        /* renamed from: b */
        public Representation f16172b;

        /* renamed from: c */
        public DashSegmentIndex f16173c;

        /* renamed from: d */
        private long f16174d;

        /* renamed from: e */
        private long f16175e;

        C2321b(long j, int i, Representation hVar, boolean z, boolean z2, TrackOutput oVar) {
            Extractor eVar;
            List list;
            this.f16174d = j;
            this.f16172b = hVar;
            String str = hVar.f16039d.f13186g;
            if (m21889b(str)) {
                this.f16171a = null;
            } else {
                if (MimeTypes.f18419ad.equals(str)) {
                    eVar = new RawCcExtractor(hVar.f16039d);
                } else if (m21892a(str)) {
                    eVar = new MatroskaExtractor(1);
                } else {
                    int i2 = z ? 4 : 0;
                    if (z2) {
                        list = Collections.singletonList(Format.m23789a(null, MimeTypes.f18411W, 0, null));
                    } else {
                        list = Collections.emptyList();
                    }
                    eVar = new FragmentedMp4Extractor(i2, null, null, null, list, oVar);
                }
                this.f16171a = new ChunkExtractorWrapper(eVar, i, hVar.f16039d);
            }
            this.f16173c = hVar.mo21990e();
        }

        /* renamed from: a */
        void m21893a(long j, Representation hVar) throws BehindLiveWindowException {
            int c;
            DashSegmentIndex e = this.f16172b.mo21990e();
            DashSegmentIndex e2 = hVar.mo21990e();
            this.f16174d = j;
            this.f16172b = hVar;
            if (e != null) {
                this.f16173c = e2;
                if (e.mo21907b() && (c = e.mo21904c(this.f16174d)) != 0) {
                    long a = (e.mo21910a() + c) - 1;
                    long a2 = e.mo21909a(a) + e.mo21905b(a, this.f16174d);
                    long a3 = e2.mo21910a();
                    long a4 = e2.mo21909a(a3);
                    int i = (a2 > a4 ? 1 : (a2 == a4 ? 0 : -1));
                    if (i == 0) {
                        this.f16175e += (a + 1) - a3;
                    } else if (i >= 0) {
                        this.f16175e += e.mo21908a(a4, this.f16174d) - a3;
                    } else {
                        throw new BehindLiveWindowException();
                    }
                }
            }
        }

        /* renamed from: a */
        public long m21895a() {
            return this.f16173c.mo21910a() + this.f16175e;
        }

        /* renamed from: b */
        public int m21891b() {
            return this.f16173c.mo21904c(this.f16174d);
        }

        /* renamed from: a */
        public long m21894a(long j) {
            return this.f16173c.mo21909a(j - this.f16175e);
        }

        /* renamed from: b */
        public long m21890b(long j) {
            return m21894a(j) + this.f16173c.mo21905b(j - this.f16175e, this.f16174d);
        }

        /* renamed from: c */
        public long m21888c(long j) {
            return this.f16173c.mo21908a(j, this.f16174d) + this.f16175e;
        }

        /* renamed from: d */
        public RangedUri m21887d(long j) {
            return this.f16173c.mo21906b(j - this.f16175e);
        }

        /* renamed from: a */
        private static boolean m21892a(String str) {
            return str.startsWith(MimeTypes.f18432f) || str.startsWith(MimeTypes.f18445s) || str.startsWith(MimeTypes.f18406R);
        }

        /* renamed from: b */
        private static boolean m21889b(String str) {
            return MimeTypes.m20245c(str) || MimeTypes.f18414Z.equals(str);
        }
    }
}
