package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.p189a.Chunk;
import com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p189a.ChunkHolder;
import com.google.android.exoplayer2.source.p189a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p189a.ContainerMediaChunk;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b */
/* loaded from: classes.dex */
public class DefaultSsChunkSource implements SsChunkSource {

    /* renamed from: a */
    private final LoaderErrorThrower f18705a;

    /* renamed from: b */
    private final int f18706b;

    /* renamed from: c */
    private final TrackSelection f18707c;

    /* renamed from: d */
    private final ChunkExtractorWrapper[] f18708d;

    /* renamed from: e */
    private final DataSource f18709e;

    /* renamed from: f */
    private SsManifest f18710f;

    /* renamed from: g */
    private int f18711g;

    /* renamed from: h */
    private IOException f18712h;

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public void mo24104a(Chunk cVar) {
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$a */
    /* loaded from: classes.dex */
    public static final class C2733a implements SsChunkSource.AbstractC2735a {

        /* renamed from: a */
        private final DataSource.AbstractC2848a f18713a;

        public C2733a(DataSource.AbstractC2848a aVar) {
            this.f18713a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource.AbstractC2735a
        /* renamed from: a */
        public SsChunkSource mo24100a(LoaderErrorThrower rVar, SsManifest aVar, int i, TrackSelection fVar, TrackEncryptionBox[] gVarArr) {
            return new DefaultSsChunkSource(rVar, aVar, i, fVar, this.f18713a.mo23015a(), gVarArr);
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower rVar, SsManifest aVar, int i, TrackSelection fVar, DataSource hVar, TrackEncryptionBox[] gVarArr) {
        this.f18705a = rVar;
        this.f18710f = aVar;
        this.f18706b = i;
        this.f18707c = fVar;
        this.f18709e = hVar;
        SsManifest.C2744b bVar = aVar.f18836g[i];
        this.f18708d = new ChunkExtractorWrapper[fVar.mo23486g()];
        for (int i2 = 0; i2 < this.f18708d.length; i2++) {
            int b = fVar.mo23492b(i2);
            Format format = bVar.f18854j[b];
            this.f18708d[i2] = new ChunkExtractorWrapper(new FragmentedMp4Extractor(3, null, new Track(b, bVar.f18845a, bVar.f18847c, C2423C.f15137b, aVar.f18837h, format, 0, gVarArr, bVar.f18845a == 2 ? 4 : 0, null, null), null), bVar.f18845a, format);
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public long mo24107a(long j, SeekParameters aaVar) {
        SsManifest.C2744b bVar = this.f18710f.f18836g[this.f18706b];
        int a = bVar.m24041a(j);
        long a2 = bVar.m24043a(a);
        return C2855ab.m22970a(j, aaVar, a2, (a2 >= j || a >= bVar.f18855k + (-1)) ? a2 : bVar.m24043a(a + 1));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* renamed from: a */
    public void mo24101a(SsManifest aVar) {
        SsManifest.C2744b bVar = this.f18710f.f18836g[this.f18706b];
        int i = bVar.f18855k;
        SsManifest.C2744b bVar2 = aVar.f18836g[this.f18706b];
        if (i == 0 || bVar2.f18855k == 0) {
            this.f18711g += i;
        } else {
            int i2 = i - 1;
            long a = bVar2.m24043a(0);
            if (bVar.m24043a(i2) + bVar.m24039b(i2) <= a) {
                this.f18711g += i;
            } else {
                this.f18711g += bVar.m24041a(a);
            }
        }
        this.f18710f = aVar;
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public void mo24109a() throws IOException {
        IOException iOException = this.f18712h;
        if (iOException == null) {
            this.f18705a.mo23023a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public int mo24106a(long j, List<? extends MediaChunk> list) {
        if (this.f18712h != null || this.f18707c.mo23486g() < 2) {
            return list.size();
        }
        return this.f18707c.mo23495a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public final void mo24102a(MediaChunk lVar, long j, long j2, ChunkHolder eVar) {
        int i;
        if (this.f18712h == null) {
            SsManifest.C2744b bVar = this.f18710f.f18836g[this.f18706b];
            if (bVar.f18855k == 0) {
                eVar.f17815b = !this.f18710f.f18834e;
                return;
            }
            if (lVar == null) {
                i = bVar.m24041a(j2);
            } else {
                int f = (int) (lVar.mo24746f() - this.f18711g);
                if (f < 0) {
                    this.f18712h = new BehindLiveWindowException();
                    return;
                }
                i = f;
            }
            if (i >= bVar.f18855k) {
                eVar.f17815b = !this.f18710f.f18834e;
                return;
            }
            this.f18707c.mo23496a(j, j2 - j, m24108a(j));
            long a = bVar.m24043a(i);
            long b = a + bVar.m24039b(i);
            long j3 = lVar == null ? j2 : C2423C.f15137b;
            int i2 = i + this.f18711g;
            int a2 = this.f18707c.mo23500a();
            eVar.f17814a = m24105a(this.f18707c.mo23485h(), this.f18709e, bVar.m24042a(this.f18707c.mo23492b(a2), i), null, i2, a, b, j3, this.f18707c.mo23493b(), this.f18707c.mo23491c(), this.f18708d[a2]);
        }
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkSource
    /* renamed from: a */
    public boolean mo24103a(Chunk cVar, boolean z, Exception exc) {
        if (z) {
            TrackSelection fVar = this.f18707c;
            if (ChunkedTrackBlacklistUtil.m24751a(fVar, fVar.mo23494a(cVar.f17795d), exc)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static MediaChunk m24105a(Format format, DataSource hVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, ChunkExtractorWrapper dVar) {
        return new ContainerMediaChunk(hVar, new DataSpec(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, i, 1, j, dVar);
    }

    /* renamed from: a */
    private long m24108a(long j) {
        if (!this.f18710f.f18834e) {
            return C2423C.f15137b;
        }
        SsManifest.C2744b bVar = this.f18710f.f18836g[this.f18706b];
        int i = bVar.f18855k - 1;
        return (bVar.m24043a(i) + bVar.m24039b(i)) - j;
    }
}
