package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public class DefaultSsChunkSource implements SsChunkSource {

    /* renamed from: a */
    public final LoaderErrorThrower f17897a;

    /* renamed from: b */
    public final int f17898b;

    /* renamed from: c */
    public final ChunkExtractor[] f17899c;

    /* renamed from: d */
    public final DataSource f17900d;

    /* renamed from: e */
    public ExoTrackSelection f17901e;

    /* renamed from: f */
    public SsManifest f17902f;

    /* renamed from: g */
    public int f17903g;
    @Nullable

    /* renamed from: h */
    public IOException f17904h;

    /* loaded from: classes.dex */
    public static final class Factory implements SsChunkSource.Factory {

        /* renamed from: a */
        public final DataSource.Factory f17905a;

        public Factory(DataSource.Factory factory) {
            this.f17905a = factory;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource.Factory
        /* renamed from: a */
        public SsChunkSource mo27036a(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, @Nullable TransferListener transferListener) {
            DataSource createDataSource = this.f17905a.createDataSource();
            if (transferListener != null) {
                createDataSource.mo25724a(transferListener);
            }
            return new DefaultSsChunkSource(loaderErrorThrower, ssManifest, i, exoTrackSelection, createDataSource);
        }
    }

    /* loaded from: classes.dex */
    private static final class StreamElementIterator extends BaseMediaChunkIterator {

        /* renamed from: d */
        public final SsManifest.StreamElement f17906d;

        /* renamed from: e */
        public final int f17907e;

        public StreamElementIterator(SsManifest.StreamElement streamElement, int i, int i2) {
            super(i2, streamElement.f17972k - 1);
            this.f17906d = streamElement;
            this.f17907e = i;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: a */
        public long mo27040a() {
            m27912c();
            return this.f17906d.m27005b((int) m27911d());
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: b */
        public long mo27039b() {
            return mo27040a() + this.f17906d.m27009a((int) m27911d());
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, DataSource dataSource) {
        this.f17897a = loaderErrorThrower;
        this.f17902f = ssManifest;
        this.f17898b = i;
        this.f17901e = exoTrackSelection;
        this.f17900d = dataSource;
        SsManifest.StreamElement streamElement = ssManifest.f17956f[i];
        this.f17899c = new ChunkExtractor[exoTrackSelection.length()];
        int i2 = 0;
        while (i2 < this.f17899c.length) {
            int b = exoTrackSelection.mo26510b(i2);
            Format format = streamElement.f17971j[b];
            TrackEncryptionBox[] trackEncryptionBoxArr = null;
            if (format.f13935o != null) {
                SsManifest.ProtectionElement protectionElement = ssManifest.f17955e;
                Assertions.m25717a(protectionElement);
                trackEncryptionBoxArr = protectionElement.f17961c;
            }
            int i3 = i2;
            this.f17899c[i3] = new BundledChunkExtractor(new FragmentedMp4Extractor(3, null, new Track(b, streamElement.f17962a, streamElement.f17964c, -9223372036854775807L, ssManifest.f17957g, format, 0, trackEncryptionBoxArr, streamElement.f17962a == 2 ? 4 : 0, null, null)), streamElement.f17962a, format);
            i2 = i3 + 1;
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public long mo27046a(long j, SeekParameters seekParameters) {
        SsManifest.StreamElement streamElement = this.f17902f.f17956f[this.f17898b];
        int a = streamElement.m27007a(j);
        long b = streamElement.m27005b(a);
        return seekParameters.m30240a(j, b, (b >= j || a >= streamElement.f17972k + (-1)) ? b : streamElement.m27005b(a + 1));
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public void mo27042a(Chunk chunk) {
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void release() {
        for (ChunkExtractor chunkExtractor : this.f17899c) {
            chunkExtractor.release();
        }
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* renamed from: a */
    public void mo27038a(SsManifest ssManifest) {
        SsManifest.StreamElement[] streamElementArr = this.f17902f.f17956f;
        int i = this.f17898b;
        SsManifest.StreamElement streamElement = streamElementArr[i];
        int i2 = streamElement.f17972k;
        SsManifest.StreamElement streamElement2 = ssManifest.f17956f[i];
        if (i2 == 0 || streamElement2.f17972k == 0) {
            this.f17903g += i2;
        } else {
            int i3 = i2 - 1;
            long b = streamElement.m27005b(i3) + streamElement.m27009a(i3);
            long b2 = streamElement2.m27005b(0);
            if (b <= b2) {
                this.f17903g += i2;
            } else {
                this.f17903g += streamElement.m27007a(b2);
            }
        }
        this.f17902f = ssManifest;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource
    /* renamed from: a */
    public void mo27037a(ExoTrackSelection exoTrackSelection) {
        this.f17901e = exoTrackSelection;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public void mo27049a() throws IOException {
        IOException iOException = this.f17904h;
        if (iOException == null) {
            this.f17897a.mo25917a();
            return;
        }
        throw iOException;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public int mo27044a(long j, List<? extends MediaChunk> list) {
        if (this.f17904h != null || this.f17901e.length() < 2) {
            return list.size();
        }
        return this.f17901e.mo26539a(j, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public boolean mo27045a(long j, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.f17904h != null) {
            return false;
        }
        return this.f17901e.mo26540a(j, chunk, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public final void mo27047a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder chunkHolder) {
        int i;
        long j3 = j2;
        if (this.f17904h == null) {
            SsManifest ssManifest = this.f17902f;
            SsManifest.StreamElement streamElement = ssManifest.f17956f[this.f17898b];
            if (streamElement.f17972k == 0) {
                chunkHolder.f16958b = !ssManifest.f17954d;
                return;
            }
            if (list.isEmpty()) {
                i = streamElement.m27007a(j3);
            } else {
                i = (int) (list.get(list.size() - 1).mo27864g() - this.f17903g);
                if (i < 0) {
                    this.f17904h = new BehindLiveWindowException();
                    return;
                }
            }
            if (i >= streamElement.f17972k) {
                chunkHolder.f16958b = !this.f17902f.f17954d;
                return;
            }
            long j4 = j3 - j;
            long a = m27048a(j);
            MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[this.f17901e.length()];
            for (int i2 = 0; i2 < mediaChunkIteratorArr.length; i2++) {
                mediaChunkIteratorArr[i2] = new StreamElementIterator(streamElement, this.f17901e.mo26510b(i2), i);
            }
            this.f17901e.mo26517a(j, j4, a, list, mediaChunkIteratorArr);
            long b = streamElement.m27005b(i);
            long a2 = b + streamElement.m27009a(i);
            if (!list.isEmpty()) {
                j3 = -9223372036854775807L;
            }
            long j5 = j3;
            int i3 = i + this.f17903g;
            int a3 = this.f17901e.mo26518a();
            ChunkExtractor chunkExtractor = this.f17899c[a3];
            chunkHolder.f16957a = m27043a(this.f17901e.mo26533h(), this.f17900d, streamElement.m27008a(this.f17901e.mo26510b(a3), i), i3, b, a2, j5, this.f17901e.mo26515i(), this.f17901e.mo26516b(), chunkExtractor);
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* renamed from: a */
    public boolean mo27041a(Chunk chunk, boolean z, Exception exc, long j) {
        if (z && j != -9223372036854775807L) {
            ExoTrackSelection exoTrackSelection = this.f17901e;
            if (exoTrackSelection.mo26541a(exoTrackSelection.mo26511a(chunk.f16951d), j)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static MediaChunk m27043a(Format format, DataSource dataSource, Uri uri, int i, long j, long j2, long j3, int i2, @Nullable Object obj, ChunkExtractor chunkExtractor) {
        return new ContainerMediaChunk(dataSource, new DataSpec(uri), format, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, chunkExtractor);
    }

    /* renamed from: a */
    public final long m27048a(long j) {
        SsManifest ssManifest = this.f17902f;
        if (!ssManifest.f17954d) {
            return -9223372036854775807L;
        }
        SsManifest.StreamElement streamElement = ssManifest.f17956f[this.f17898b];
        int i = streamElement.f17972k - 1;
        return (streamElement.m27005b(i) + streamElement.m27009a(i)) - j;
    }
}
