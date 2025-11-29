package com.hex.wanshiwu.v2.nidongde.p358kh.player;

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

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsMediaSource */
/* loaded from: classes2.dex */
public final class KHCustomHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f30051g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f30052h;

    /* renamed from: i */
    public final HlsDataSourceFactory f30053i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f30054j;

    /* renamed from: k */
    public final DrmSessionManager f30055k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f30056l;

    /* renamed from: m */
    public final boolean f30057m;

    /* renamed from: n */
    public final int f30058n;

    /* renamed from: o */
    public final boolean f30059o;

    /* renamed from: p */
    public final HlsPlaylistTracker f30060p;

    /* renamed from: q */
    public final long f30061q;

    /* renamed from: r */
    public final MediaItem f30062r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f30063s;
    @Nullable

    /* renamed from: t */
    public TransferListener f30064t;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsMediaSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f30065a;

        /* renamed from: b */
        public HlsExtractorFactory f30066b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f30067c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f30068d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f30069e;

        /* renamed from: f */
        public DrmSessionManagerProvider f30070f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f30071g;

        /* renamed from: h */
        public boolean f30072h;

        /* renamed from: i */
        public int f30073i;

        /* renamed from: j */
        public boolean f30074j;

        /* renamed from: k */
        public List<StreamKey> f30075k;
        @Nullable

        /* renamed from: l */
        public Object f30076l;

        /* renamed from: m */
        public long f30077m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f30065a = hlsDataSourceFactory;
            this.f30070f = new DefaultDrmSessionManagerProvider();
            this.f30067c = new KHCustomDefaultHlsPlaylistParserFactory();
            this.f30068d = DefaultHlsPlaylistTracker.f17460a;
            this.f30066b = HlsExtractorFactory.f17288a;
            this.f30071g = new DefaultLoadErrorHandlingPolicy();
            this.f30069e = new DefaultCompositeSequenceableLoaderFactory();
            this.f30073i = 1;
            this.f30075k = Collections.emptyList();
            this.f30077m = -9223372036854775807L;
        }

        @Deprecated
        /* renamed from: a */
        public KHCustomHlsMediaSource m13156a(Uri uri) {
            return mo12155a(new MediaItem.Builder().m30444b(uri).m30439c("application/x-mpegURL").m30457a());
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public KHCustomHlsMediaSource mo12155a(MediaItem mediaItem) {
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f30067c;
            List<StreamKey> list = mediaItem2.f13987c.f14046e.isEmpty() ? this.f30075k : mediaItem2.f13987c.f14046e;
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f30076l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30076l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30076l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f30065a;
            HlsExtractorFactory hlsExtractorFactory = this.f30066b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f30069e;
            DrmSessionManager a = this.f30070f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f30071g;
            return new KHCustomHlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f30068d.mo27365a(this.f30065a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f30077m, this.f30072h, this.f30073i, this.f30074j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.player.KHCustomHlsMediaSource$MetadataType */
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f30062r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f30060p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f30060p.stop();
        this.f30055k.release();
    }

    public KHCustomHlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f30052h = playbackProperties;
        this.f30062r = mediaItem;
        this.f30063s = mediaItem.f13988d;
        this.f30053i = hlsDataSourceFactory;
        this.f30051g = hlsExtractorFactory;
        this.f30054j = compositeSequenceableLoaderFactory;
        this.f30055k = drmSessionManager;
        this.f30056l = loadErrorHandlingPolicy;
        this.f30060p = hlsPlaylistTracker;
        this.f30061q = j;
        this.f30057m = z;
        this.f30058n = i;
        this.f30059o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f30064t = transferListener;
        this.f30055k.prepare();
        this.f30060p.mo27374a(this.f30052h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final long m13158b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f30061q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m13157b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        int size = list.size() - 1;
        long a = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f30063s.f14037c);
        while (size > 0 && list.get(size).f17539e > a) {
            size--;
        }
        return list.get(size).f17539e;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f30051g, this.f30060p, this.f30053i, this.f30064t, this.f30055k, m28271a(mediaPeriodId), this.f30056l, b, allocator, this.f30054j, this.f30057m, this.f30058n, this.f30059o);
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
        if (this.f30060p.mo27368c()) {
            long b2 = m13158b(hlsMediaPlaylist);
            long j5 = this.f30063s.f14037c;
            if (j5 != -9223372036854775807L) {
                j = C2980C.m30775a(j5);
            } else {
                j = m13159a(hlsMediaPlaylist, b2);
            }
            m13160a(Util.m25302b(j, b2, hlsMediaPlaylist.f17526u + b2));
            long a = hlsMediaPlaylist.f17513h - this.f30060p.mo27376a();
            long j6 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
            if (!hlsMediaPlaylist.f17523r.isEmpty()) {
                j2 = m13157b(hlsMediaPlaylist, b2);
            } else {
                j2 = j4 == -9223372036854775807L ? 0L : j4;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j6, hlsMediaPlaylist.f17526u, a, j2, true, !hlsMediaPlaylist.f17520o, null, this.f30062r, this.f30063s);
        } else {
            long j7 = j4 == -9223372036854775807L ? 0L : j4;
            long j8 = hlsMediaPlaylist.f17526u;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j8, j8, 0L, j7, true, false, null, this.f30062r, null);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: a */
    public final void m13160a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f30063s.f14037c) {
            this.f30063s = this.f30062r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    /* renamed from: a */
    public static long m13159a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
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
