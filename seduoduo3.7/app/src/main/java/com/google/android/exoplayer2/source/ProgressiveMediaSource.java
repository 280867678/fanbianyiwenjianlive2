package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaExtractor;
import com.google.android.exoplayer2.source.ProgressiveMediaPeriod;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {

    /* renamed from: g */
    public final MediaItem f16740g;

    /* renamed from: h */
    public final MediaItem.PlaybackProperties f16741h;

    /* renamed from: i */
    public final DataSource.Factory f16742i;

    /* renamed from: j */
    public final ProgressiveMediaExtractor.Factory f16743j;

    /* renamed from: k */
    public final DrmSessionManager f16744k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f16745l;

    /* renamed from: m */
    public final int f16746m;

    /* renamed from: n */
    public boolean f16747n;

    /* renamed from: o */
    public long f16748o;

    /* renamed from: p */
    public boolean f16749p;

    /* renamed from: q */
    public boolean f16750q;
    @Nullable

    /* renamed from: r */
    public TransferListener f16751r;

    /* loaded from: classes.dex */
    public static final class Factory implements MediaSourceFactory {

        /* renamed from: a */
        public final DataSource.Factory f16752a;

        /* renamed from: b */
        public ProgressiveMediaExtractor.Factory f16753b;

        /* renamed from: c */
        public DrmSessionManagerProvider f16754c;

        /* renamed from: d */
        public LoadErrorHandlingPolicy f16755d;

        /* renamed from: e */
        public int f16756e;
        @Nullable

        /* renamed from: f */
        public String f16757f;
        @Nullable

        /* renamed from: g */
        public Object f16758g;

        public Factory(DataSource.Factory factory) {
            this(factory, new DefaultExtractorsFactory());
        }

        public Factory(DataSource.Factory factory, final ExtractorsFactory extractorsFactory) {
            this(factory, new ProgressiveMediaExtractor.Factory() { // from class: c.b.a.a.j.l
                @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
                /* renamed from: a */
                public final ProgressiveMediaExtractor mo28123a() {
                    return ProgressiveMediaSource.Factory.m28074a(ExtractorsFactory.this);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ ProgressiveMediaExtractor m28074a(ExtractorsFactory extractorsFactory) {
            return new BundledExtractorsAdapter(extractorsFactory);
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2) {
            this.f16752a = factory;
            this.f16753b = factory2;
            this.f16754c = new DefaultDrmSessionManagerProvider();
            this.f16755d = new DefaultLoadErrorHandlingPolicy();
            this.f16756e = SKWinNTUtils.MEM_TOP_DOWN;
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public ProgressiveMediaSource mo12155a(MediaItem mediaItem) {
            Assertions.m25717a(mediaItem.f13987c);
            boolean z = true;
            boolean z2 = mediaItem.f13987c.f14049h == null && this.f16758g != null;
            if (mediaItem.f13987c.f14047f != null || this.f16757f == null) {
                z = false;
            }
            if (z2 && z) {
                mediaItem = mediaItem.m30459a().m30453a(this.f16758g).m30452a(this.f16757f).m30457a();
            } else if (z2) {
                mediaItem = mediaItem.m30459a().m30453a(this.f16758g).m30457a();
            } else if (z) {
                mediaItem = mediaItem.m30459a().m30452a(this.f16757f).m30457a();
            }
            MediaItem mediaItem2 = mediaItem;
            return new ProgressiveMediaSource(mediaItem2, this.f16752a, this.f16753b, this.f16754c.mo29465a(mediaItem2), this.f16755d, this.f16756e);
        }

        @Override // com.google.android.exoplayer2.source.MediaSourceFactory
        /* renamed from: a */
        public int[] mo12157a() {
            return new int[]{4};
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16740g;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() {
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f16744k.release();
    }

    /* renamed from: i */
    public final void m28075i() {
        SinglePeriodTimeline singlePeriodTimeline = new SinglePeriodTimeline(this.f16748o, this.f16749p, false, this.f16750q, null, this.f16740g);
        m28272a(this.f16747n ? new ForwardingTimeline(this, singlePeriodTimeline) { // from class: com.google.android.exoplayer2.source.ProgressiveMediaSource.1
            @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
            /* renamed from: a */
            public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
                super.mo27151a(i, window, j);
                window.f14353p = true;
                return window;
            }

            @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
            /* renamed from: a */
            public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
                super.mo27152a(i, period, z);
                period.f14332g = true;
                return period;
            }
        } : singlePeriodTimeline);
    }

    public ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i) {
        MediaItem.PlaybackProperties playbackProperties = mediaItem.f13987c;
        Assertions.m25717a(playbackProperties);
        this.f16741h = playbackProperties;
        this.f16740g = mediaItem;
        this.f16742i = factory;
        this.f16743j = factory2;
        this.f16744k = drmSessionManager;
        this.f16745l = loadErrorHandlingPolicy;
        this.f16746m = i;
        this.f16747n = true;
        this.f16748o = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        this.f16751r = transferListener;
        this.f16744k.prepare();
        m28075i();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        DataSource createDataSource = this.f16742i.createDataSource();
        TransferListener transferListener = this.f16751r;
        if (transferListener != null) {
            createDataSource.mo25724a(transferListener);
        }
        return new ProgressiveMediaPeriod(this.f16741h.f14042a, createDataSource, this.f16743j.mo28123a(), this.f16744k, m28271a(mediaPeriodId), this.f16745l, m28269b(mediaPeriodId), this, allocator, this.f16741h.f14047f, this.f16746m);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((ProgressiveMediaPeriod) mediaPeriod).m28089s();
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener
    /* renamed from: a */
    public void mo28076a(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f16748o;
        }
        if (this.f16747n || this.f16748o != j || this.f16749p != z || this.f16750q != z2) {
            this.f16748o = j;
            this.f16749p = z;
            this.f16750q = z2;
            this.f16747n = false;
            m28075i();
        }
    }
}
