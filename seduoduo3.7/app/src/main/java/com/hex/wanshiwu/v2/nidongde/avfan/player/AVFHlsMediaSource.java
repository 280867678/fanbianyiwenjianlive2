package com.hex.wanshiwu.v2.nidongde.avfan.player;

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

/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.player.AVFHlsMediaSource */
/* loaded from: classes2.dex */
public final class AVFHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f29339g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f29340h;

    /* renamed from: i */
    public final HlsDataSourceFactory f29341i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f29342j;

    /* renamed from: k */
    public final DrmSessionManager f29343k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f29344l;

    /* renamed from: m */
    public final boolean f29345m;

    /* renamed from: n */
    public final int f29346n;

    /* renamed from: o */
    public final boolean f29347o;

    /* renamed from: p */
    public final HlsPlaylistTracker f29348p;

    /* renamed from: q */
    public final long f29349q;

    /* renamed from: r */
    public final MediaItem f29350r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f29351s;
    @Nullable

    /* renamed from: t */
    public TransferListener f29352t;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.player.AVFHlsMediaSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f29353a;

        /* renamed from: b */
        public HlsExtractorFactory f29354b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f29355c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f29356d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f29357e;

        /* renamed from: f */
        public DrmSessionManagerProvider f29358f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f29359g;

        /* renamed from: h */
        public boolean f29360h;

        /* renamed from: i */
        public int f29361i;

        /* renamed from: j */
        public boolean f29362j;

        /* renamed from: k */
        public List<StreamKey> f29363k;
        @Nullable

        /* renamed from: l */
        public Object f29364l;

        /* renamed from: m */
        public long f29365m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f29353a = hlsDataSourceFactory;
            this.f29358f = new DefaultDrmSessionManagerProvider();
            this.f29355c = new AVFHlsPlaylistParserFactory();
            this.f29356d = DefaultHlsPlaylistTracker.f17460a;
            this.f29354b = HlsExtractorFactory.f17288a;
            this.f29359g = new DefaultLoadErrorHandlingPolicy();
            this.f29357e = new DefaultCompositeSequenceableLoaderFactory();
            this.f29361i = 1;
            this.f29363k = Collections.emptyList();
            this.f29365m = -9223372036854775807L;
        }

        @Deprecated
        /* renamed from: a */
        public AVFHlsMediaSource m14176a(Uri uri) {
            return mo12155a(new MediaItem.Builder().m30444b(uri).m30439c("application/x-mpegURL").m30457a());
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public AVFHlsMediaSource mo12155a(MediaItem mediaItem) {
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f29355c;
            List<StreamKey> list = mediaItem2.f13987c.f14046e.isEmpty() ? this.f29363k : mediaItem2.f13987c.f14046e;
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f29364l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f29364l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f29364l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f29353a;
            HlsExtractorFactory hlsExtractorFactory = this.f29354b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f29357e;
            DrmSessionManager a = this.f29358f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f29359g;
            return new AVFHlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f29356d.mo27365a(this.f29353a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f29365m, this.f29360h, this.f29361i, this.f29362j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.player.AVFHlsMediaSource$MetadataType */
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f29350r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f29348p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f29348p.stop();
        this.f29343k.release();
    }

    public AVFHlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f29340h = playbackProperties;
        this.f29350r = mediaItem;
        this.f29351s = mediaItem.f13988d;
        this.f29341i = hlsDataSourceFactory;
        this.f29339g = hlsExtractorFactory;
        this.f29342j = compositeSequenceableLoaderFactory;
        this.f29343k = drmSessionManager;
        this.f29344l = loadErrorHandlingPolicy;
        this.f29348p = hlsPlaylistTracker;
        this.f29349q = j;
        this.f29345m = z;
        this.f29346n = i;
        this.f29347o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f29352t = transferListener;
        this.f29343k.prepare();
        this.f29348p.mo27374a(this.f29340h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final long m14178b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f29349q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m14177b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        int size = list.size() - 1;
        long a = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f29351s.f14037c);
        while (size > 0 && list.get(size).f17539e > a) {
            size--;
        }
        return list.get(size).f17539e;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f29339g, this.f29348p, this.f29341i, this.f29352t, this.f29343k, m28271a(mediaPeriodId), this.f29344l, b, allocator, this.f29342j, this.f29345m, this.f29346n, this.f29347o);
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
        if (this.f29348p.mo27368c()) {
            long b2 = m14178b(hlsMediaPlaylist);
            long j5 = this.f29351s.f14037c;
            if (j5 != -9223372036854775807L) {
                j = C2980C.m30775a(j5);
            } else {
                j = m14179a(hlsMediaPlaylist, b2);
            }
            m14180a(Util.m25302b(j, b2, hlsMediaPlaylist.f17526u + b2));
            long a = hlsMediaPlaylist.f17513h - this.f29348p.mo27376a();
            long j6 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
            if (!hlsMediaPlaylist.f17523r.isEmpty()) {
                j2 = m14177b(hlsMediaPlaylist, b2);
            } else {
                j2 = j4 == -9223372036854775807L ? 0L : j4;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j6, hlsMediaPlaylist.f17526u, a, j2, true, !hlsMediaPlaylist.f17520o, null, this.f29350r, this.f29351s);
        } else {
            long j7 = j4 == -9223372036854775807L ? 0L : j4;
            long j8 = hlsMediaPlaylist.f17526u;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j8, j8, 0L, j7, true, false, null, this.f29350r, null);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: a */
    public final void m14180a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f29351s.f14037c) {
            this.f29351s = this.f29350r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    /* renamed from: a */
    public static long m14179a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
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
