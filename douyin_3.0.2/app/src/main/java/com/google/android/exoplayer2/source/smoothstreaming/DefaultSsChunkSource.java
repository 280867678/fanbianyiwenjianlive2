package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.p169a.Chunk;
import com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.p169a.ChunkHolder;
import com.google.android.exoplayer2.source.p169a.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.p169a.ContainerMediaChunk;
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b */
/* loaded from: classes.dex */
public class DefaultSsChunkSource implements SsChunkSource {

    /* renamed from: a */
    private final LoaderErrorThrower f16679a;

    /* renamed from: b */
    private final int f16680b;

    /* renamed from: c */
    private final TrackSelection f16681c;

    /* renamed from: d */
    private final ChunkExtractorWrapper[] f16682d;

    /* renamed from: e */
    private final DataSource f16683e;

    /* renamed from: f */
    private SsManifest f16684f;

    /* renamed from: g */
    private int f16685g;

    /* renamed from: h */
    private IOException f16686h;

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public void mo21519a(Chunk cVar) {
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.b$a */
    /* loaded from: classes.dex */
    public static final class C2371a implements SsChunkSource.AbstractC2373a {

        /* renamed from: a */
        private final DataSource.AbstractC2486a f16687a;

        public C2371a(DataSource.AbstractC2486a aVar) {
            this.f16687a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource.AbstractC2373a
        /* renamed from: a */
        public SsChunkSource mo21515a(LoaderErrorThrower rVar, SsManifest aVar, int i, TrackSelection fVar, TrackEncryptionBox[] gVarArr) {
            return new DefaultSsChunkSource(rVar, aVar, i, fVar, this.f16687a.mo20430a(), gVarArr);
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower rVar, SsManifest aVar, int i, TrackSelection fVar, DataSource hVar, TrackEncryptionBox[] gVarArr) {
        this.f16679a = rVar;
        this.f16684f = aVar;
        this.f16680b = i;
        this.f16681c = fVar;
        this.f16683e = hVar;
        SsManifest.C2382b bVar = aVar.f16810g[i];
        this.f16682d = new ChunkExtractorWrapper[fVar.mo20901g()];
        for (int i2 = 0; i2 < this.f16682d.length; i2++) {
            int b = fVar.mo20907b(i2);
            Format format = bVar.f16828j[b];
            this.f16682d[i2] = new ChunkExtractorWrapper(new FragmentedMp4Extractor(3, null, new Track(b, bVar.f16819a, bVar.f16821c, C2061C.f13111b, aVar.f16811h, format, 0, gVarArr, bVar.f16819a == 2 ? 4 : 0, null, null), null), bVar.f16819a, format);
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public long mo21522a(long j, SeekParameters aaVar) {
        SsManifest.C2382b bVar = this.f16684f.f16810g[this.f16680b];
        int a = bVar.m21456a(j);
        long a2 = bVar.m21458a(a);
        return C2493ab.m20385a(j, aaVar, a2, (a2 >= j || a >= bVar.f16829k + (-1)) ? a2 : bVar.m21458a(a + 1));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* renamed from: a */
    public void mo21516a(SsManifest aVar) {
        SsManifest.C2382b bVar = this.f16684f.f16810g[this.f16680b];
        int i = bVar.f16829k;
        SsManifest.C2382b bVar2 = aVar.f16810g[this.f16680b];
        if (i == 0 || bVar2.f16829k == 0) {
            this.f16685g += i;
        } else {
            int i2 = i - 1;
            long a = bVar2.m21458a(0);
            if (bVar.m21458a(i2) + bVar.m21454b(i2) <= a) {
                this.f16685g += i;
            } else {
                this.f16685g += bVar.m21456a(a);
            }
        }
        this.f16684f = aVar;
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public void mo21524a() throws IOException {
        IOException iOException = this.f16686h;
        if (iOException == null) {
            this.f16679a.mo20438a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public int mo21521a(long j, List<? extends MediaChunk> list) {
        if (this.f16686h != null || this.f16681c.mo20901g() < 2) {
            return list.size();
        }
        return this.f16681c.mo20910a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public final void mo21517a(MediaChunk lVar, long j, long j2, ChunkHolder eVar) {
        int i;
        if (this.f16686h == null) {
            SsManifest.C2382b bVar = this.f16684f.f16810g[this.f16680b];
            if (bVar.f16829k == 0) {
                eVar.f15789b = !this.f16684f.f16808e;
                return;
            }
            if (lVar == null) {
                i = bVar.m21456a(j2);
            } else {
                int f = (int) (lVar.mo22161f() - this.f16685g);
                if (f < 0) {
                    this.f16686h = new BehindLiveWindowException();
                    return;
                }
                i = f;
            }
            if (i >= bVar.f16829k) {
                eVar.f15789b = !this.f16684f.f16808e;
                return;
            }
            this.f16681c.mo20911a(j, j2 - j, m21523a(j));
            long a = bVar.m21458a(i);
            long b = a + bVar.m21454b(i);
            long j3 = lVar == null ? j2 : C2061C.f13111b;
            int i2 = i + this.f16685g;
            int a2 = this.f16681c.mo20915a();
            eVar.f15788a = m21520a(this.f16681c.mo20900h(), this.f16683e, bVar.m21457a(this.f16681c.mo20907b(a2), i), null, i2, a, b, j3, this.f16681c.mo20908b(), this.f16681c.mo20906c(), this.f16682d[a2]);
        }
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkSource
    /* renamed from: a */
    public boolean mo21518a(Chunk cVar, boolean z, Exception exc) {
        if (z) {
            TrackSelection fVar = this.f16681c;
            if (ChunkedTrackBlacklistUtil.m22166a(fVar, fVar.mo20909a(cVar.f15769d), exc)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static MediaChunk m21520a(Format format, DataSource hVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, ChunkExtractorWrapper dVar) {
        return new ContainerMediaChunk(hVar, new DataSpec(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, i, 1, j, dVar);
    }

    /* renamed from: a */
    private long m21523a(long j) {
        if (!this.f16684f.f16808e) {
            return C2061C.f13111b;
        }
        SsManifest.C2382b bVar = this.f16684f.f16810g[this.f16680b];
        int i = bVar.f16829k - 1;
        return (bVar.m21458a(i) + bVar.m21454b(i)) - j;
    }
}
