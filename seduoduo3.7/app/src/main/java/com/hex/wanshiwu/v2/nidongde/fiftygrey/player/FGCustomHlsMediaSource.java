package com.hex.wanshiwu.v2.nidongde.fiftygrey.player;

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

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGCustomHlsMediaSource */
/* loaded from: classes2.dex */
public final class FGCustomHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f29728g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f29729h;

    /* renamed from: i */
    public final HlsDataSourceFactory f29730i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f29731j;

    /* renamed from: k */
    public final DrmSessionManager f29732k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f29733l;

    /* renamed from: m */
    public final boolean f29734m;

    /* renamed from: n */
    public final int f29735n;

    /* renamed from: o */
    public final boolean f29736o;

    /* renamed from: p */
    public final HlsPlaylistTracker f29737p;

    /* renamed from: q */
    public final long f29738q;

    /* renamed from: r */
    public final MediaItem f29739r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f29740s;
    @Nullable

    /* renamed from: t */
    public TransferListener f29741t;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGCustomHlsMediaSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f29742a;

        /* renamed from: b */
        public HlsExtractorFactory f29743b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f29744c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f29745d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f29746e;

        /* renamed from: f */
        public DrmSessionManagerProvider f29747f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f29748g;

        /* renamed from: h */
        public boolean f29749h;

        /* renamed from: i */
        public int f29750i;

        /* renamed from: j */
        public boolean f29751j;

        /* renamed from: k */
        public List<StreamKey> f29752k;
        @Nullable

        /* renamed from: l */
        public Object f29753l;

        /* renamed from: m */
        public long f29754m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f29742a = hlsDataSourceFactory;
            this.f29747f = new DefaultDrmSessionManagerProvider();
            this.f29744c = new FGCustomDefaultHlsPlaylistParserFactory();
            this.f29745d = DefaultHlsPlaylistTracker.f17460a;
            this.f29743b = HlsExtractorFactory.f17288a;
            this.f29748g = new DefaultLoadErrorHandlingPolicy();
            this.f29746e = new DefaultCompositeSequenceableLoaderFactory();
            this.f29750i = 1;
            this.f29752k = Collections.emptyList();
            this.f29754m = -9223372036854775807L;
        }

        @Deprecated
        /* renamed from: a */
        public FGCustomHlsMediaSource m13691a(Uri uri) {
            return mo12155a(new MediaItem.Builder().m30444b(uri).m30439c("application/x-mpegURL").m30457a());
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public FGCustomHlsMediaSource mo12155a(MediaItem mediaItem) {
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f29744c;
            List<StreamKey> list = mediaItem2.f13987c.f14046e.isEmpty() ? this.f29752k : mediaItem2.f13987c.f14046e;
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f29753l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f29753l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f29753l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f29742a;
            HlsExtractorFactory hlsExtractorFactory = this.f29743b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f29746e;
            DrmSessionManager a = this.f29747f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f29748g;
            return new FGCustomHlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f29745d.mo27365a(this.f29742a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f29754m, this.f29749h, this.f29750i, this.f29751j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.player.FGCustomHlsMediaSource$MetadataType */
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f29739r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f29737p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f29737p.stop();
        this.f29732k.release();
    }

    public FGCustomHlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f29729h = playbackProperties;
        this.f29739r = mediaItem;
        this.f29740s = mediaItem.f13988d;
        this.f29730i = hlsDataSourceFactory;
        this.f29728g = hlsExtractorFactory;
        this.f29731j = compositeSequenceableLoaderFactory;
        this.f29732k = drmSessionManager;
        this.f29733l = loadErrorHandlingPolicy;
        this.f29737p = hlsPlaylistTracker;
        this.f29738q = j;
        this.f29734m = z;
        this.f29735n = i;
        this.f29736o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f29741t = transferListener;
        this.f29732k.prepare();
        this.f29737p.mo27374a(this.f29729h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final long m13693b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f29738q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m13692b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        int size = list.size() - 1;
        long a = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f29740s.f14037c);
        while (size > 0 && list.get(size).f17539e > a) {
            size--;
        }
        return list.get(size).f17539e;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f29728g, this.f29737p, this.f29730i, this.f29741t, this.f29732k, m28271a(mediaPeriodId), this.f29733l, b, allocator, this.f29731j, this.f29734m, this.f29735n, this.f29736o);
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
        if (this.f29737p.mo27368c()) {
            long b2 = m13693b(hlsMediaPlaylist);
            long j5 = this.f29740s.f14037c;
            if (j5 != -9223372036854775807L) {
                j = C2980C.m30775a(j5);
            } else {
                j = m13694a(hlsMediaPlaylist, b2);
            }
            m13695a(Util.m25302b(j, b2, hlsMediaPlaylist.f17526u + b2));
            long a = hlsMediaPlaylist.f17513h - this.f29737p.mo27376a();
            long j6 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
            if (!hlsMediaPlaylist.f17523r.isEmpty()) {
                j2 = m13692b(hlsMediaPlaylist, b2);
            } else {
                j2 = j4 == -9223372036854775807L ? 0L : j4;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j6, hlsMediaPlaylist.f17526u, a, j2, true, !hlsMediaPlaylist.f17520o, null, this.f29739r, this.f29740s);
        } else {
            long j7 = j4 == -9223372036854775807L ? 0L : j4;
            long j8 = hlsMediaPlaylist.f17526u;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j8, j8, 0L, j7, true, false, null, this.f29739r, null);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: a */
    public final void m13695a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f29740s.f14037c) {
            this.f29740s = this.f29739r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    /* renamed from: a */
    public static long m13694a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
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
