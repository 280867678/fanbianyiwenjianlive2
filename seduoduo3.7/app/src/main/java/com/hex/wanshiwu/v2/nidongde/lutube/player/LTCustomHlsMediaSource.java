package com.hex.wanshiwu.v2.nidongde.lutube.player;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.hls.DefaultHlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.source.hls.HlsExtractorFactory;
import com.google.android.exoplayer2.source.hls.HlsMediaPeriod;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsMediaSource */
/* loaded from: classes2.dex */
public final class LTCustomHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f30674g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f30675h;

    /* renamed from: i */
    public final HlsDataSourceFactory f30676i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f30677j;

    /* renamed from: k */
    public final DrmSessionManager f30678k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f30679l;

    /* renamed from: m */
    public final boolean f30680m;

    /* renamed from: n */
    public final int f30681n;

    /* renamed from: o */
    public final boolean f30682o;

    /* renamed from: p */
    public final HlsPlaylistTracker f30683p;

    /* renamed from: q */
    public final long f30684q;

    /* renamed from: r */
    public final MediaItem f30685r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f30686s;
    @Nullable

    /* renamed from: t */
    public TransferListener f30687t;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsMediaSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f30688a;

        /* renamed from: b */
        public HlsExtractorFactory f30689b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f30690c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f30691d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f30692e;

        /* renamed from: f */
        public DrmSessionManagerProvider f30693f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f30694g;

        /* renamed from: h */
        public boolean f30695h;

        /* renamed from: i */
        public int f30696i;

        /* renamed from: j */
        public boolean f30697j;

        /* renamed from: k */
        public List<StreamKey> f30698k;
        @Nullable

        /* renamed from: l */
        public Object f30699l;

        /* renamed from: m */
        public long f30700m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f30688a = hlsDataSourceFactory;
            this.f30693f = new DefaultDrmSessionManagerProvider();
            this.f30690c = new LTCustomDefaultHlsPlaylistParserFactory();
            this.f30691d = DefaultHlsPlaylistTracker.f17460a;
            this.f30689b = HlsExtractorFactory.f17288a;
            this.f30694g = new DefaultLoadErrorHandlingPolicy();
            this.f30692e = new DefaultCompositeSequenceableLoaderFactory();
            this.f30696i = 1;
            this.f30698k = Collections.emptyList();
            this.f30700m = -9223372036854775807L;
        }

        @Deprecated
        /* renamed from: a */
        public LTCustomHlsMediaSource m12310a(Uri uri) {
            return mo12155a(new MediaItem.Builder().m30444b(uri).m30439c("application/x-mpegURL").m30457a());
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public LTCustomHlsMediaSource mo12155a(MediaItem mediaItem) {
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f30690c;
            List<StreamKey> list = mediaItem2.f13987c.f14046e.isEmpty() ? this.f30698k : mediaItem2.f13987c.f14046e;
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f30699l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30699l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30699l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f30688a;
            HlsExtractorFactory hlsExtractorFactory = this.f30689b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f30692e;
            DrmSessionManager a = this.f30693f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f30694g;
            return new LTCustomHlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f30691d.mo27365a(this.f30688a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f30700m, this.f30695h, this.f30696i, this.f30697j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.player.LTCustomHlsMediaSource$MetadataType */
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f30685r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f30683p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f30683p.stop();
        this.f30678k.release();
    }

    public LTCustomHlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f30675h = playbackProperties;
        this.f30685r = mediaItem;
        this.f30686s = mediaItem.f13988d;
        this.f30676i = hlsDataSourceFactory;
        this.f30674g = hlsExtractorFactory;
        this.f30677j = compositeSequenceableLoaderFactory;
        this.f30678k = drmSessionManager;
        this.f30679l = loadErrorHandlingPolicy;
        this.f30683p = hlsPlaylistTracker;
        this.f30684q = j;
        this.f30680m = z;
        this.f30681n = i;
        this.f30682o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f30687t = transferListener;
        this.f30678k.prepare();
        this.f30683p.mo27374a(this.f30675h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final long m12312b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f30684q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m12311b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        int size = list.size() - 1;
        long a = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f30686s.f14037c);
        while (size > 0 && list.get(size).f17539e > a) {
            size--;
        }
        return list.get(size).f17539e;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f30674g, this.f30683p, this.f30676i, this.f30687t, this.f30678k, m28271a(mediaPeriodId), this.f30679l, b, allocator, this.f30677j, this.f30680m, this.f30681n, this.f30682o);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((HlsMediaPeriod) mediaPeriod).m27557b();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    /* renamed from: a */
    public void mo12164a(HlsMediaPlaylist hlsMediaPlaylist) {
        SinglePeriodTimeline singlePeriodTimeline;
        long j;
        long j2;
        long b = hlsMediaPlaylist.f17521p ? C2980C.m30773b(hlsMediaPlaylist.f17513h) : -9223372036854775807L;
        int i = hlsMediaPlaylist.f17509d;
        long j3 = (i == 2 || i == 1) ? b : -9223372036854775807L;
        long j4 = hlsMediaPlaylist.f17510e;
        if (this.f30683p.mo27368c()) {
            long b2 = m12312b(hlsMediaPlaylist);
            long j5 = this.f30686s.f14037c;
            if (j5 != -9223372036854775807L) {
                j = C2980C.m30775a(j5);
            } else {
                j = m12313a(hlsMediaPlaylist, b2);
            }
            m12314a(Util.m25302b(j, b2, hlsMediaPlaylist.f17526u + b2));
            long a = hlsMediaPlaylist.f17513h - this.f30683p.mo27376a();
            long j6 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
            if (!hlsMediaPlaylist.f17523r.isEmpty()) {
                j2 = m12311b(hlsMediaPlaylist, b2);
            } else {
                j2 = j4 == -9223372036854775807L ? 0L : j4;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j6, hlsMediaPlaylist.f17526u, a, j2, true, !hlsMediaPlaylist.f17520o, null, this.f30685r, this.f30686s);
        } else {
            long j7 = j4 == -9223372036854775807L ? 0L : j4;
            long j8 = hlsMediaPlaylist.f17526u;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j8, j8, 0L, j7, true, false, null, this.f30685r, null);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: a */
    public final void m12314a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f30686s.f14037c) {
            this.f30686s = this.f30685r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    /* renamed from: a */
    public static long m12313a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        long j2;
        HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f17527v;
        long j3 = hlsMediaPlaylist.f17510e;
        if (j3 != -9223372036854775807L) {
            j2 = hlsMediaPlaylist.f17526u - j3;
        } else {
            long j4 = serverControl.f17549d;
            if (j4 == -9223372036854775807L || hlsMediaPlaylist.f17519n == -9223372036854775807L) {
                long j5 = serverControl.f17548c;
                j2 = j5 != -9223372036854775807L ? j5 : hlsMediaPlaylist.f17518m * 3;
            } else {
                j2 = j4;
            }
        }
        return j2 + j;
    }
}
