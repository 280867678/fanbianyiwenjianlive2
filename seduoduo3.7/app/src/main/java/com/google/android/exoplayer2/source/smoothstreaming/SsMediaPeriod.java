package com.google.android.exoplayer2.source.smoothstreaming;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<SsChunkSource>> {

    /* renamed from: a */
    public final SsChunkSource.Factory f17908a;
    @Nullable

    /* renamed from: b */
    public final TransferListener f17909b;

    /* renamed from: c */
    public final LoaderErrorThrower f17910c;

    /* renamed from: d */
    public final DrmSessionManager f17911d;

    /* renamed from: e */
    public final DrmSessionEventListener.EventDispatcher f17912e;

    /* renamed from: f */
    public final LoadErrorHandlingPolicy f17913f;

    /* renamed from: g */
    public final MediaSourceEventListener.EventDispatcher f17914g;

    /* renamed from: h */
    public final Allocator f17915h;

    /* renamed from: i */
    public final TrackGroupArray f17916i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f17917j;
    @Nullable

    /* renamed from: k */
    public MediaPeriod.Callback f17918k;

    /* renamed from: l */
    public SsManifest f17919l;

    /* renamed from: m */
    public ChunkSampleStream<SsChunkSource>[] f17920m = m27034a(0);

    /* renamed from: n */
    public SequenceableLoader f17921n;

    public SsMediaPeriod(SsManifest ssManifest, SsChunkSource.Factory factory, @Nullable TransferListener transferListener, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, LoaderErrorThrower loaderErrorThrower, Allocator allocator) {
        this.f17919l = ssManifest;
        this.f17908a = factory;
        this.f17909b = transferListener;
        this.f17910c = loaderErrorThrower;
        this.f17911d = drmSessionManager;
        this.f17912e = eventDispatcher;
        this.f17913f = loadErrorHandlingPolicy;
        this.f17914g = eventDispatcher2;
        this.f17915h = allocator;
        this.f17917j = compositeSequenceableLoaderFactory;
        this.f17916i = m27026a(ssManifest, drmSessionManager);
        this.f17921n = compositeSequenceableLoaderFactory.mo28216a(this.f17920m);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        return this.f17921n.mo27023b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        this.f17921n.mo27021c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        this.f17910c.mo25917a();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        return this.f17916i;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        return this.f17921n.mo27017g();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f17921n.isLoading();
    }

    /* renamed from: a */
    public void m27027a(SsManifest ssManifest) {
        this.f17919l = ssManifest;
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.f17920m) {
            chunkSampleStream.m27876i().mo27038a(ssManifest);
        }
        this.f17918k.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return this.f17921n.mo27022c();
    }

    /* renamed from: a */
    public void m27035a() {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.f17920m) {
            chunkSampleStream.m27872m();
        }
        this.f17918k = null;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f17918k = callback;
        callback.mo28136a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null) {
                ChunkSampleStream chunkSampleStream = (ChunkSampleStream) sampleStreamArr[i];
                if (exoTrackSelectionArr[i] == null || !zArr[i]) {
                    chunkSampleStream.m27872m();
                    sampleStreamArr[i] = null;
                } else {
                    ((SsChunkSource) chunkSampleStream.m27876i()).mo27037a(exoTrackSelectionArr[i]);
                    arrayList.add(chunkSampleStream);
                }
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                ChunkSampleStream<SsChunkSource> a = m27025a(exoTrackSelectionArr[i], j);
                arrayList.add(a);
                sampleStreamArr[i] = a;
                zArr2[i] = true;
            }
        }
        this.f17920m = m27034a(arrayList.size());
        arrayList.toArray(this.f17920m);
        this.f17921n = this.f17917j.mo28216a(this.f17920m);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.f17920m) {
            chunkSampleStream.m27892a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.f17920m) {
            chunkSampleStream.m27895a(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        ChunkSampleStream<SsChunkSource>[] chunkSampleStreamArr;
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.f17920m) {
            if (chunkSampleStream.f16959a == 2) {
                return chunkSampleStream.m27893a(j, seekParameters);
            }
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo27029a(ChunkSampleStream<SsChunkSource> chunkSampleStream) {
        this.f17918k.mo27029a((MediaPeriod.Callback) this);
    }

    /* renamed from: a */
    public final ChunkSampleStream<SsChunkSource> m27025a(ExoTrackSelection exoTrackSelection, long j) {
        int a = this.f17916i.m27959a(exoTrackSelection.mo26508e());
        return new ChunkSampleStream<>(this.f17919l.f17956f[a].f17962a, null, null, this.f17908a.mo27036a(this.f17910c, this.f17919l, a, exoTrackSelection, this.f17909b), this, this.f17915h, j, this.f17911d, this.f17912e, this.f17913f, this.f17914g);
    }

    /* renamed from: a */
    public static TrackGroupArray m27026a(SsManifest ssManifest, DrmSessionManager drmSessionManager) {
        TrackGroup[] trackGroupArr = new TrackGroup[ssManifest.f17956f.length];
        int i = 0;
        while (true) {
            SsManifest.StreamElement[] streamElementArr = ssManifest.f17956f;
            if (i >= streamElementArr.length) {
                return new TrackGroupArray(trackGroupArr);
            }
            Format[] formatArr = streamElementArr[i].f17971j;
            Format[] formatArr2 = new Format[formatArr.length];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                Format format = formatArr[i2];
                formatArr2[i2] = format.m30539a(drmSessionManager.mo29467a(format));
            }
            trackGroupArr[i] = new TrackGroup(formatArr2);
            i++;
        }
    }

    /* renamed from: a */
    public static ChunkSampleStream<SsChunkSource>[] m27034a(int i) {
        return new ChunkSampleStream[i];
    }
}
