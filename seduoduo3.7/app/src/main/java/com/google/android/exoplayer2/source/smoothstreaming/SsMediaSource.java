package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.smoothstreaming.DefaultSsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SsMediaSource extends BaseMediaSource implements Loader.Callback<ParsingLoadable<SsManifest>> {

    /* renamed from: g */
    public final boolean f17922g;

    /* renamed from: h */
    public final Uri f17923h;

    /* renamed from: i */
    public final MediaItem.PlaybackProperties f17924i;

    /* renamed from: j */
    public final MediaItem f17925j;

    /* renamed from: k */
    public final DataSource.Factory f17926k;

    /* renamed from: l */
    public final SsChunkSource.Factory f17927l;

    /* renamed from: m */
    public final CompositeSequenceableLoaderFactory f17928m;

    /* renamed from: n */
    public final DrmSessionManager f17929n;

    /* renamed from: o */
    public final LoadErrorHandlingPolicy f17930o;

    /* renamed from: p */
    public final long f17931p;

    /* renamed from: q */
    public final MediaSourceEventListener.EventDispatcher f17932q;

    /* renamed from: r */
    public final ParsingLoadable.Parser<? extends SsManifest> f17933r;

    /* renamed from: s */
    public final ArrayList<SsMediaPeriod> f17934s;

    /* renamed from: t */
    public DataSource f17935t;

    /* renamed from: u */
    public Loader f17936u;

    /* renamed from: v */
    public LoaderErrorThrower f17937v;
    @Nullable

    /* renamed from: w */
    public TransferListener f17938w;

    /* renamed from: x */
    public long f17939x;

    /* renamed from: y */
    public SsManifest f17940y;

    /* renamed from: z */
    public Handler f17941z;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final SsChunkSource.Factory f17942a;
        @Nullable

        /* renamed from: b */
        public final DataSource.Factory f17943b;

        /* renamed from: c */
        public CompositeSequenceableLoaderFactory f17944c;

        /* renamed from: d */
        public DrmSessionManagerProvider f17945d;

        /* renamed from: e */
        public LoadErrorHandlingPolicy f17946e;

        /* renamed from: f */
        public long f17947f;
        @Nullable

        /* renamed from: g */
        public ParsingLoadable.Parser<? extends SsManifest> f17948g;

        /* renamed from: h */
        public List<StreamKey> f17949h;
        @Nullable

        /* renamed from: i */
        public Object f17950i;

        public Factory(DataSource.Factory factory) {
            this(new DefaultSsChunkSource.Factory(factory), factory);
        }

        public Factory(SsChunkSource.Factory factory, @Nullable DataSource.Factory factory2) {
            Assertions.m25717a(factory);
            this.f17942a = factory;
            this.f17943b = factory2;
            this.f17945d = new DefaultDrmSessionManagerProvider();
            this.f17946e = new DefaultLoadErrorHandlingPolicy();
            this.f17947f = 30000L;
            this.f17944c = new DefaultCompositeSequenceableLoaderFactory();
            this.f17949h = Collections.emptyList();
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public SsMediaSource mo12155a(MediaItem mediaItem) {
            List<StreamKey> list;
            MediaItem mediaItem2 = mediaItem;
            Assertions.m25717a(mediaItem2.f13987c);
            ParsingLoadable.Parser parser = this.f17948g;
            if (parser == null) {
                parser = new SsManifestParser();
            }
            if (!mediaItem2.f13987c.f14046e.isEmpty()) {
                list = mediaItem2.f13987c.f14046e;
            } else {
                list = this.f17949h;
            }
            FilteringManifestParser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(parser, list) : parser;
            boolean z = true;
            boolean z2 = mediaItem2.f13987c.f14049h == null && this.f17950i != null;
            if (!mediaItem2.f13987c.f14046e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (z2 && z) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f17950i).m30442b(list).m30457a();
            } else if (z2) {
                mediaItem2 = mediaItem.m30459a().m30453a(this.f17950i).m30457a();
            } else if (z) {
                mediaItem2 = mediaItem.m30459a().m30442b(list).m30457a();
            }
            MediaItem mediaItem3 = mediaItem2;
            return new SsMediaSource(mediaItem3, null, this.f17943b, filteringManifestParser, this.f17942a, this.f17944c, this.f17945d.mo29465a(mediaItem3), this.f17946e, this.f17947f);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{1};
        }
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.smoothstreaming");
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        this.f17937v.mo25917a();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f17940y = this.f17922g ? this.f17940y : null;
        this.f17935t = null;
        this.f17939x = 0L;
        Loader loader = this.f17936u;
        if (loader != null) {
            loader.m25928f();
            this.f17936u = null;
        }
        Handler handler = this.f17941z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f17941z = null;
        }
        this.f17929n.release();
    }

    /* renamed from: i */
    public final void m27013i() {
        SsManifest.StreamElement[] streamElementArr;
        SinglePeriodTimeline singlePeriodTimeline;
        for (int i = 0; i < this.f17934s.size(); i++) {
            this.f17934s.get(i).m27027a(this.f17940y);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (SsManifest.StreamElement streamElement : this.f17940y.f17956f) {
            if (streamElement.f17972k > 0) {
                j2 = Math.min(j2, streamElement.m27005b(0));
                j = Math.max(j, streamElement.m27005b(streamElement.f17972k - 1) + streamElement.m27009a(streamElement.f17972k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            long j3 = this.f17940y.f17954d ? -9223372036854775807L : 0L;
            SsManifest ssManifest = this.f17940y;
            boolean z = ssManifest.f17954d;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, 0L, 0L, 0L, true, z, z, ssManifest, this.f17925j);
        } else {
            SsManifest ssManifest2 = this.f17940y;
            if (ssManifest2.f17954d) {
                long j4 = ssManifest2.f17958h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    j2 = Math.max(j2, j - j4);
                }
                long j5 = j2;
                long j6 = j - j5;
                long a = j6 - C2980C.m30775a(this.f17931p);
                if (a < 5000000) {
                    a = Math.min(5000000L, j6 / 2);
                }
                singlePeriodTimeline = new SinglePeriodTimeline(-9223372036854775807L, j6, j5, a, true, true, true, this.f17940y, this.f17925j);
            } else {
                long j7 = ssManifest2.f17957g;
                long j8 = j7 != -9223372036854775807L ? j7 : j - j2;
                singlePeriodTimeline = new SinglePeriodTimeline(j2 + j8, j8, j2, 0L, true, false, false, this.f17940y, this.f17925j);
            }
        }
        m28272a(singlePeriodTimeline);
    }

    /* renamed from: j */
    public final void m27012j() {
        if (this.f17940y.f17954d) {
            this.f17941z.postDelayed(new Runnable() { // from class: c.b.a.a.j.f.a
                @Override // java.lang.Runnable
                public final void run() {
                    SsMediaSource.this.m27011k();
                }
            }, Math.max(0L, (this.f17939x + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* renamed from: k */
    public final void m27011k() {
        if (!this.f17936u.m25930d()) {
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.f17935t, this.f17923h, 4, this.f17933r);
            this.f17932q.m28142c(new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, this.f17936u.m25939a(parsingLoadable, this, this.f17930o.mo25944a(parsingLoadable.f19250c))), parsingLoadable.f19250c);
        }
    }

    public SsMediaSource(MediaItem mediaItem, @Nullable SsManifest ssManifest, @Nullable DataSource.Factory factory, @Nullable ParsingLoadable.Parser<? extends SsManifest> parser, SsChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        boolean z = false;
        Assertions.m25710b(ssManifest == null || !ssManifest.f17954d);
        this.f17925j = mediaItem;
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f17924i = playbackProperties;
        this.f17940y = ssManifest;
        this.f17923h = this.f17924i.f14042a.equals(Uri.EMPTY) ? null : Util.m25350a(this.f17924i.f14042a);
        this.f17926k = factory;
        this.f17933r = parser;
        this.f17927l = factory2;
        this.f17928m = compositeSequenceableLoaderFactory;
        this.f17929n = drmSessionManager;
        this.f17930o = loadErrorHandlingPolicy;
        this.f17931p = j;
        this.f17932q = m28269b((MediaSource.MediaPeriodId) null);
        this.f17922g = ssManifest != null ? true : z;
        this.f17934s = new ArrayList<>();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f17925j;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f17938w = transferListener;
        this.f17929n.prepare();
        if (this.f17922g) {
            this.f17937v = new LoaderErrorThrower.Dummy();
            m27013i();
            return;
        }
        this.f17935t = this.f17926k.createDataSource();
        this.f17936u = new Loader("SsMediaSource");
        this.f17937v = this.f17936u;
        this.f17941z = Util.m25365a();
        m27011k();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher b = m28269b(mediaPeriodId);
        SsMediaPeriod ssMediaPeriod = new SsMediaPeriod(this.f17940y, this.f17927l, this.f17938w, this.f17928m, this.f17929n, m28271a(mediaPeriodId), this.f17930o, b, this.f17937v, allocator);
        this.f17934s.add(ssMediaPeriod);
        return ssMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((SsMediaPeriod) mediaPeriod).m27035a();
        this.f17934s.remove(mediaPeriod);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25429a(ParsingLoadable<SsManifest> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        this.f17930o.mo25943a(parsingLoadable.f19248a);
        this.f17932q.m28147b(loadEventInfo, parsingLoadable.f19250c);
        this.f17940y = parsingLoadable.m25913e();
        this.f17939x = j - j2;
        m27013i();
        m27012j();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo25427a(ParsingLoadable<SsManifest> parsingLoadable, long j, long j2, boolean z) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        this.f17930o.mo25943a(parsingLoadable.f19248a);
        this.f17932q.m28159a(loadEventInfo, parsingLoadable.f19250c);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Loader.LoadErrorAction mo25428a(ParsingLoadable<SsManifest> parsingLoadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorAction;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f19248a, parsingLoadable.f19249b, parsingLoadable.m25912f(), parsingLoadable.m25914d(), j, j2, parsingLoadable.m25915c());
        long a = this.f17930o.mo25942a(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f19250c), iOException, i));
        if (a == -9223372036854775807L) {
            loadErrorAction = Loader.f19232d;
        } else {
            loadErrorAction = Loader.m25934a(false, a);
        }
        boolean z = !loadErrorAction.m25927a();
        this.f17932q.m28156a(loadEventInfo, parsingLoadable.f19250c, iOException, z);
        if (z) {
            this.f17930o.mo25943a(parsingLoadable.f19248a);
        }
        return loadErrorAction;
    }
}
