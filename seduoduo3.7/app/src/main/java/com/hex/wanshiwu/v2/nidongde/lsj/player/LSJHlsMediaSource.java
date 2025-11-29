package com.hex.wanshiwu.v2.nidongde.lsj.player;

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

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.player.LSJHlsMediaSource */
/* loaded from: classes2.dex */
public final class LSJHlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f30461g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f30462h;

    /* renamed from: i */
    public final HlsDataSourceFactory f30463i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f30464j;

    /* renamed from: k */
    public final DrmSessionManager f30465k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f30466l;

    /* renamed from: m */
    public final boolean f30467m;

    /* renamed from: n */
    public final int f30468n;

    /* renamed from: o */
    public final boolean f30469o;

    /* renamed from: p */
    public final HlsPlaylistTracker f30470p;

    /* renamed from: q */
    public final long f30471q;

    /* renamed from: r */
    public final MediaItem f30472r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f30473s;
    @Nullable

    /* renamed from: t */
    public TransferListener f30474t;

    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.player.LSJHlsMediaSource$Factory */
    /* loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f30475a;

        /* renamed from: b */
        public HlsExtractorFactory f30476b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f30477c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f30478d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f30479e;

        /* renamed from: f */
        public DrmSessionManagerProvider f30480f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f30481g;

        /* renamed from: h */
        public boolean f30482h;

        /* renamed from: i */
        public int f30483i;

        /* renamed from: j */
        public boolean f30484j;

        /* renamed from: k */
        public List<StreamKey> f30485k;
        @Nullable

        /* renamed from: l */
        public Object f30486l;

        /* renamed from: m */
        public long f30487m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f30475a = hlsDataSourceFactory;
            this.f30480f = new DefaultDrmSessionManagerProvider();
            this.f30477c = new LSJDefaultHlsPlaylistParserFactory();
            this.f30478d = DefaultHlsPlaylistTracker.f17460a;
            this.f30476b = HlsExtractorFactory.f17288a;
            this.f30481g = new DefaultLoadErrorHandlingPolicy();
            this.f30479e = new DefaultCompositeSequenceableLoaderFactory();
            this.f30483i = 1;
            this.f30485k = Collections.emptyList();
            this.f30487m = -9223372036854775807L;
        }

        @Deprecated
        /* renamed from: a */
        public LSJHlsMediaSource m12544a(Uri uri) {
            return mo12155a(new MediaItem.Builder().m30444b(uri).m30439c("application/x-mpegURL").m30457a());
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public LSJHlsMediaSource mo12155a(MediaItem mediaItem) {
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f30477c;
            List<StreamKey> list = mediaItem2.f13987c.f14046e.isEmpty() ? this.f30485k : mediaItem2.f13987c.f14046e;
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f30486l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30486l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f30486l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f30475a;
            HlsExtractorFactory hlsExtractorFactory = this.f30476b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f30479e;
            DrmSessionManager a = this.f30480f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f30481g;
            return new LSJHlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f30478d.mo27365a(this.f30475a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f30487m, this.f30482h, this.f30483i, this.f30484j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.player.LSJHlsMediaSource$MetadataType */
    /* loaded from: classes2.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f30472r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f30470p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f30470p.stop();
        this.f30465k.release();
    }

    public LSJHlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f30462h = playbackProperties;
        this.f30472r = mediaItem;
        this.f30473s = mediaItem.f13988d;
        this.f30463i = hlsDataSourceFactory;
        this.f30461g = hlsExtractorFactory;
        this.f30464j = compositeSequenceableLoaderFactory;
        this.f30465k = drmSessionManager;
        this.f30466l = loadErrorHandlingPolicy;
        this.f30470p = hlsPlaylistTracker;
        this.f30471q = j;
        this.f30467m = z;
        this.f30468n = i;
        this.f30469o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f30474t = transferListener;
        this.f30465k.prepare();
        this.f30470p.mo27374a(this.f30462h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final long m12546b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f30471q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    /* renamed from: b */
    public final long m12545b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.f17523r;
        int size = list.size() - 1;
        long a = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f30473s.f14037c);
        while (size > 0 && list.get(size).f17539e > a) {
            size--;
        }
        return list.get(size).f17539e;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f30461g, this.f30470p, this.f30463i, this.f30474t, this.f30465k, m28271a(mediaPeriodId), this.f30466l, b, allocator, this.f30464j, this.f30467m, this.f30468n, this.f30469o);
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
        if (this.f30470p.mo27368c()) {
            long b2 = m12546b(hlsMediaPlaylist);
            long j5 = this.f30473s.f14037c;
            if (j5 != -9223372036854775807L) {
                j = C2980C.m30775a(j5);
            } else {
                j = m12547a(hlsMediaPlaylist, b2);
            }
            m12548a(Util.m25302b(j, b2, hlsMediaPlaylist.f17526u + b2));
            long a = hlsMediaPlaylist.f17513h - this.f30470p.mo27376a();
            long j6 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
            if (!hlsMediaPlaylist.f17523r.isEmpty()) {
                j2 = m12545b(hlsMediaPlaylist, b2);
            } else {
                j2 = j4 == -9223372036854775807L ? 0L : j4;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j6, hlsMediaPlaylist.f17526u, a, j2, true, !hlsMediaPlaylist.f17520o, null, this.f30472r, this.f30473s);
        } else {
            long j7 = j4 == -9223372036854775807L ? 0L : j4;
            long j8 = hlsMediaPlaylist.f17526u;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, b, -9223372036854775807L, j8, j8, 0L, j7, true, false, null, this.f30472r, null);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: a */
    public final void m12548a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f30473s.f14037c) {
            this.f30473s = this.f30472r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    /* renamed from: a */
    public static long m12547a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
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
