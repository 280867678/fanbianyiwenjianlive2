package com.google.android.exoplayer2.source.hls;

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
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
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

/* loaded from: classes.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* renamed from: g */
    public final HlsExtractorFactory f17342g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f17343h;

    /* renamed from: i */
    public final HlsDataSourceFactory f17344i;

    /* renamed from: j */
    public final CompositeSequenceableLoaderFactory f17345j;

    /* renamed from: k */
    public final DrmSessionManager f17346k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f17347l;

    /* renamed from: m */
    public final boolean f17348m;

    /* renamed from: n */
    public final int f17349n;

    /* renamed from: o */
    public final boolean f17350o;

    /* renamed from: p */
    public final HlsPlaylistTracker f17351p;

    /* renamed from: q */
    public final long f17352q;

    /* renamed from: r */
    public final MediaItem f17353r;

    /* renamed from: s */
    public MediaItem.LiveConfiguration f17354s;
    @Nullable

    /* renamed from: t */
    public TransferListener f17355t;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final HlsDataSourceFactory f17356a;

        /* renamed from: b */
        public HlsExtractorFactory f17357b;

        /* renamed from: c */
        public HlsPlaylistParserFactory f17358c;

        /* renamed from: d */
        public HlsPlaylistTracker.Factory f17359d;

        /* renamed from: e */
        public CompositeSequenceableLoaderFactory f17360e;

        /* renamed from: f */
        public DrmSessionManagerProvider f17361f;

        /* renamed from: g */
        public LoadErrorHandlingPolicy f17362g;

        /* renamed from: h */
        public boolean f17363h;

        /* renamed from: i */
        public int f17364i;

        /* renamed from: j */
        public boolean f17365j;

        /* renamed from: k */
        public List<StreamKey> f17366k;
        @Nullable

        /* renamed from: l */
        public Object f17367l;

        /* renamed from: m */
        public long f17368m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            Assertions.m25717a(hlsDataSourceFactory);
            this.f17356a = hlsDataSourceFactory;
            this.f17361f = new DefaultDrmSessionManagerProvider();
            this.f17358c = new DefaultHlsPlaylistParserFactory();
            this.f17359d = DefaultHlsPlaylistTracker.f17460a;
            this.f17357b = HlsExtractorFactory.f17288a;
            this.f17362g = new DefaultLoadErrorHandlingPolicy();
            this.f17360e = new DefaultCompositeSequenceableLoaderFactory();
            this.f17364i = 1;
            this.f17366k = Collections.emptyList();
            this.f17368m = -9223372036854775807L;
        }

        /* renamed from: a */
        public Factory m27547a(boolean z) {
            this.f17363h = z;
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public HlsMediaSource mo12155a(MediaItem mediaItem) {
            List<StreamKey> list;
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f17358c;
            if (mediaItem2.f13987c.f14046e.isEmpty()) {
                list = this.f17366k;
            } else {
                list = mediaItem2.f13987c.f14046e;
            }
            if (!list.isEmpty()) {
                hlsPlaylistParserFactory = new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list);
            }
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f17367l != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f17367l).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f17367l).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            HlsDataSourceFactory hlsDataSourceFactory = this.f17356a;
            HlsExtractorFactory hlsExtractorFactory = this.f17357b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f17360e;
            DrmSessionManager a = this.f17361f.mo29465a(mediaItem3);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f17362g;
            return new HlsMediaSource(mediaItem3, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, a, loadErrorHandlingPolicy, this.f17359d.mo27365a(this.f17356a, loadErrorHandlingPolicy, hlsPlaylistParserFactory), this.f17368m, this.f17363h, this.f17364i, this.f17365j);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{2};
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.hls");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f17353r;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f17351p.mo27366d();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f17351p.stop();
        this.f17346k.release();
    }

    public HlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f17343h = playbackProperties;
        this.f17353r = mediaItem;
        this.f17354s = mediaItem.f13988d;
        this.f17344i = hlsDataSourceFactory;
        this.f17342g = hlsExtractorFactory;
        this.f17345j = compositeSequenceableLoaderFactory;
        this.f17346k = drmSessionManager;
        this.f17347l = loadErrorHandlingPolicy;
        this.f17351p = hlsPlaylistTracker;
        this.f17352q = j;
        this.f17348m = z;
        this.f17349n = i;
        this.f17350o = z2;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f17355t = transferListener;
        this.f17346k.prepare();
        this.f17351p.mo27374a(this.f17343h.f14042a, m28269b((MediaSource.MediaPeriodId) null), this);
    }

    /* renamed from: b */
    public final SinglePeriodTimeline m27549b(HlsMediaPlaylist hlsMediaPlaylist, long j, long j2, HlsManifest hlsManifest) {
        long j3;
        if (hlsMediaPlaylist.f17510e == -9223372036854775807L || hlsMediaPlaylist.f17523r.isEmpty()) {
            j3 = 0;
        } else {
            if (!hlsMediaPlaylist.f17512g) {
                long j4 = hlsMediaPlaylist.f17510e;
                if (j4 != hlsMediaPlaylist.f17526u) {
                    j3 = m27548b(hlsMediaPlaylist.f17523r, j4).f17539e;
                }
            }
            j3 = hlsMediaPlaylist.f17510e;
        }
        long j5 = hlsMediaPlaylist.f17526u;
        return new SinglePeriodTimeline(j, j2, -9223372036854775807L, j5, j5, 0L, j3, true, false, true, hlsManifest, this.f17353r, null);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        return new HlsMediaPeriod(this.f17342g, this.f17351p, this.f17344i, this.f17355t, this.f17346k, m28271a(mediaPeriodId), this.f17347l, b, allocator, this.f17345j, this.f17348m, this.f17349n, this.f17350o);
    }

    /* renamed from: b */
    public final long m27551b(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f17521p) {
            return C2980C.m30775a(Util.m25360a(this.f17352q)) - hlsMediaPlaylist.m27408b();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((HlsMediaPeriod) mediaPeriod).m27557b();
    }

    /* renamed from: b */
    public static long m27550b(HlsMediaPlaylist hlsMediaPlaylist, long j) {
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

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    /* renamed from: a */
    public void mo12164a(HlsMediaPlaylist hlsMediaPlaylist) {
        SinglePeriodTimeline singlePeriodTimeline;
        long b = hlsMediaPlaylist.f17521p ? C2980C.m30773b(hlsMediaPlaylist.f17513h) : -9223372036854775807L;
        int i = hlsMediaPlaylist.f17509d;
        long j = (i == 2 || i == 1) ? b : -9223372036854775807L;
        HlsMasterPlaylist b2 = this.f17351p.mo27371b();
        Assertions.m25717a(b2);
        HlsManifest hlsManifest = new HlsManifest(b2, hlsMediaPlaylist);
        if (this.f17351p.mo27368c()) {
            singlePeriodTimeline = m27553a(hlsMediaPlaylist, j, b, hlsManifest);
        } else {
            singlePeriodTimeline = m27549b(hlsMediaPlaylist, j, b, hlsManifest);
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: b */
    public static HlsMediaPlaylist.Segment m27548b(List<HlsMediaPlaylist.Segment> list, long j) {
        return list.get(Util.m25292b((List<? extends Comparable<? super Long>>) list, Long.valueOf(j), true, true));
    }

    /* renamed from: a */
    public final SinglePeriodTimeline m27553a(HlsMediaPlaylist hlsMediaPlaylist, long j, long j2, HlsManifest hlsManifest) {
        long j3;
        long a = hlsMediaPlaylist.f17513h - this.f17351p.mo27376a();
        long j4 = hlsMediaPlaylist.f17520o ? a + hlsMediaPlaylist.f17526u : -9223372036854775807L;
        long b = m27551b(hlsMediaPlaylist);
        long j5 = this.f17354s.f14037c;
        if (j5 != -9223372036854775807L) {
            j3 = C2980C.m30775a(j5);
        } else {
            j3 = m27550b(hlsMediaPlaylist, b);
        }
        m27555a(Util.m25302b(j3, b, hlsMediaPlaylist.f17526u + b));
        return new SinglePeriodTimeline(j, j2, -9223372036854775807L, j4, hlsMediaPlaylist.f17526u, a, m27554a(hlsMediaPlaylist, b), true, !hlsMediaPlaylist.f17520o, hlsMediaPlaylist.f17509d == 2 && hlsMediaPlaylist.f17511f, hlsManifest, this.f17353r, this.f17354s);
    }

    /* renamed from: a */
    public final long m27554a(HlsMediaPlaylist hlsMediaPlaylist, long j) {
        long j2 = hlsMediaPlaylist.f17510e;
        if (j2 == -9223372036854775807L) {
            j2 = (hlsMediaPlaylist.f17526u + j) - C2980C.m30775a(this.f17354s.f14037c);
        }
        if (hlsMediaPlaylist.f17512g) {
            return j2;
        }
        HlsMediaPlaylist.Part a = m27552a(hlsMediaPlaylist.f17524s, j2);
        if (a != null) {
            return a.f17539e;
        }
        if (hlsMediaPlaylist.f17523r.isEmpty()) {
            return 0L;
        }
        HlsMediaPlaylist.Segment b = m27548b(hlsMediaPlaylist.f17523r, j2);
        HlsMediaPlaylist.Part a2 = m27552a(b.f17534m, j2);
        if (a2 != null) {
            return a2.f17539e;
        }
        return b.f17539e;
    }

    /* renamed from: a */
    public final void m27555a(long j) {
        long b = C2980C.m30773b(j);
        if (b != this.f17354s.f14037c) {
            this.f17354s = this.f17353r.m30459a().m30440c(b).m30457a().f13988d;
        }
    }

    @Nullable
    /* renamed from: a */
    public static HlsMediaPlaylist.Part m27552a(List<HlsMediaPlaylist.Part> list, long j) {
        HlsMediaPlaylist.Part part = null;
        for (int i = 0; i < list.size(); i++) {
            HlsMediaPlaylist.Part part2 = list.get(i);
            if (part2.f17539e <= j && part2.f17528l) {
                part = part2;
            } else if (part2.f17539e > j) {
                break;
            }
        }
        return part;
    }
}
