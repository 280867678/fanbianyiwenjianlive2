package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.k */
/* loaded from: classes.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.AbstractC2349b {

    /* renamed from: a */
    public static final int f16357a = 3;

    /* renamed from: b */
    private final HlsExtractorFactory f16358b;

    /* renamed from: c */
    private final Uri f16359c;

    /* renamed from: d */
    private final HlsDataSourceFactory f16360d;

    /* renamed from: e */
    private final CompositeSequenceableLoaderFactory f16361e;

    /* renamed from: f */
    private final int f16362f;

    /* renamed from: g */
    private final boolean f16363g;

    /* renamed from: h */
    private final HlsPlaylistTracker f16364h;
    @Nullable

    /* renamed from: i */
    private final Object f16365i;

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.hls");
    }

    /* compiled from: HlsMediaSource.java */
    /* renamed from: com.google.android.exoplayer2.source.hls.k$a */
    /* loaded from: classes.dex */
    public static final class C2342a implements AdsMediaSource.AbstractC2294d {

        /* renamed from: a */
        private final HlsDataSourceFactory f16366a;

        /* renamed from: b */
        private HlsExtractorFactory f16367b;
        @Nullable

        /* renamed from: c */
        private ParsingLoadable.AbstractC2491a<HlsPlaylist> f16368c;
        @Nullable

        /* renamed from: d */
        private HlsPlaylistTracker f16369d;

        /* renamed from: e */
        private CompositeSequenceableLoaderFactory f16370e;

        /* renamed from: f */
        private int f16371f;

        /* renamed from: g */
        private boolean f16372g;

        /* renamed from: h */
        private boolean f16373h;
        @Nullable

        /* renamed from: i */
        private Object f16374i;

        public C2342a(DataSource.AbstractC2486a aVar) {
            this(new DefaultHlsDataSourceFactory(aVar));
        }

        public C2342a(HlsDataSourceFactory fVar) {
            this.f16366a = (HlsDataSourceFactory) Assertions.m20406a(fVar);
            this.f16367b = HlsExtractorFactory.f16313j;
            this.f16371f = 3;
            this.f16370e = new DefaultCompositeSequenceableLoaderFactory();
        }

        /* renamed from: a */
        public C2342a m21756a(Object obj) {
            Assertions.m20400b(!this.f16373h);
            this.f16374i = obj;
            return this;
        }

        /* renamed from: a */
        public C2342a m21759a(HlsExtractorFactory gVar) {
            Assertions.m20400b(!this.f16373h);
            this.f16367b = (HlsExtractorFactory) Assertions.m20406a(gVar);
            return this;
        }

        /* renamed from: a */
        public C2342a m21763a(int i) {
            Assertions.m20400b(!this.f16373h);
            this.f16371f = i;
            return this;
        }

        /* renamed from: a */
        public C2342a m21757a(ParsingLoadable.AbstractC2491a<HlsPlaylist> aVar) {
            boolean z = true;
            Assertions.m20400b(!this.f16373h);
            if (this.f16369d != null) {
                z = false;
            }
            Assertions.m20399b(z, "A playlist tracker has already been set.");
            this.f16368c = (ParsingLoadable.AbstractC2491a) Assertions.m20406a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2342a m21758a(HlsPlaylistTracker hlsPlaylistTracker) {
            boolean z = true;
            Assertions.m20400b(!this.f16373h);
            if (this.f16368c != null) {
                z = false;
            }
            Assertions.m20399b(z, "A playlist parser has already been set.");
            this.f16369d = (HlsPlaylistTracker) Assertions.m20406a(hlsPlaylistTracker);
            return this;
        }

        /* renamed from: a */
        public C2342a m21760a(CompositeSequenceableLoaderFactory gVar) {
            Assertions.m20400b(!this.f16373h);
            this.f16370e = (CompositeSequenceableLoaderFactory) Assertions.m20406a(gVar);
            return this;
        }

        /* renamed from: a */
        public C2342a m21755a(boolean z) {
            Assertions.m20400b(!this.f16373h);
            this.f16372g = z;
            return this;
        }

        /* renamed from: a */
        public HlsMediaSource mo21484b(Uri uri) {
            this.f16373h = true;
            if (this.f16369d == null) {
                HlsDataSourceFactory fVar = this.f16366a;
                int i = this.f16371f;
                ParsingLoadable.AbstractC2491a aVar = this.f16368c;
                if (aVar == null) {
                    aVar = new HlsPlaylistParser();
                }
                this.f16369d = new DefaultHlsPlaylistTracker(fVar, i, aVar);
            }
            return new HlsMediaSource(uri, this.f16366a, this.f16367b, this.f16370e, this.f16371f, this.f16369d, this.f16372g, this.f16374i);
        }

        @Deprecated
        /* renamed from: a */
        public HlsMediaSource m21761a(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener tVar) {
            HlsMediaSource a = mo21484b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo21551a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC2294d
        /* renamed from: a */
        public int[] mo21494a() {
            return new int[]{2};
        }
    }

    @Deprecated
    public HlsMediaSource(Uri uri, DataSource.AbstractC2486a aVar, Handler handler, MediaSourceEventListener tVar) {
        this(uri, aVar, 3, handler, tVar);
    }

    @Deprecated
    public HlsMediaSource(Uri uri, DataSource.AbstractC2486a aVar, int i, Handler handler, MediaSourceEventListener tVar) {
        this(uri, new DefaultHlsDataSourceFactory(aVar), HlsExtractorFactory.f16313j, i, handler, tVar, new HlsPlaylistParser());
    }

    @Deprecated
    public HlsMediaSource(Uri uri, HlsDataSourceFactory fVar, HlsExtractorFactory gVar, int i, Handler handler, MediaSourceEventListener tVar, ParsingLoadable.AbstractC2491a<HlsPlaylist> aVar) {
        this(uri, fVar, gVar, new DefaultCompositeSequenceableLoaderFactory(), i, new DefaultHlsPlaylistTracker(fVar, i, new HlsPlaylistParser()), false, null);
        if (handler != null && tVar != null) {
            mo21551a(handler, tVar);
        }
    }

    private HlsMediaSource(Uri uri, HlsDataSourceFactory fVar, HlsExtractorFactory gVar, CompositeSequenceableLoaderFactory gVar2, int i, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.f16359c = uri;
        this.f16360d = fVar;
        this.f16358b = gVar;
        this.f16361e = gVar2;
        this.f16362f = i;
        this.f16364h = hlsPlaylistTracker;
        this.f16363g = z;
        this.f16365i = obj;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21505a(ExoPlayer hVar, boolean z) {
        this.f16364h.mo21692a(this.f16359c, m22091a((MediaSource.C2367a) null), this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo21498b() throws IOException {
        this.f16364h.mo21669d();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo21503a(MediaSource.C2367a aVar, Allocator bVar) {
        Assertions.m20402a(aVar.f16663a == 0);
        return new HlsMediaPeriod(this.f16358b, this.f16364h, this.f16360d, this.f16362f, m22091a(aVar), bVar, this.f16361e, this.f16363g);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo21504a(MediaPeriod rVar) {
        ((HlsMediaPeriod) rVar).m21764f();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo21506a() {
        HlsPlaylistTracker hlsPlaylistTracker = this.f16364h;
        if (hlsPlaylistTracker != null) {
            hlsPlaylistTracker.mo21693a();
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.AbstractC2349b
    /* renamed from: a */
    public void mo21695a(HlsMediaPlaylist hlsMediaPlaylist) {
        SinglePeriodTimeline aaVar;
        long j;
        long a = hlsMediaPlaylist.f16450n ? C2061C.m23806a(hlsMediaPlaylist.f16442f) : -9223372036854775807L;
        long j2 = (hlsMediaPlaylist.f16440d == 2 || hlsMediaPlaylist.f16440d == 1) ? a : -9223372036854775807L;
        long j3 = hlsMediaPlaylist.f16441e;
        if (this.f16364h.mo21665e()) {
            long c = hlsMediaPlaylist.f16442f - this.f16364h.mo21673c();
            long j4 = hlsMediaPlaylist.f16449m ? c + hlsMediaPlaylist.f16453q : -9223372036854775807L;
            List<HlsMediaPlaylist.C2347a> list = hlsMediaPlaylist.f16452p;
            if (j3 == C2061C.f13111b) {
                j = list.isEmpty() ? 0L : list.get(Math.max(0, list.size() - 3)).f16458e;
            } else {
                j = j3;
            }
            aaVar = new SinglePeriodTimeline(j2, a, j4, hlsMediaPlaylist.f16453q, c, j, true, !hlsMediaPlaylist.f16449m, this.f16365i);
        } else {
            aaVar = new SinglePeriodTimeline(j2, a, hlsMediaPlaylist.f16453q, hlsMediaPlaylist.f16453q, 0L, j3 == C2061C.f13111b ? 0L : j3, true, false, this.f16365i);
        }
        m22092a(aaVar, new HlsManifest(this.f16364h.mo21678b(), hlsMediaPlaylist));
    }
}
