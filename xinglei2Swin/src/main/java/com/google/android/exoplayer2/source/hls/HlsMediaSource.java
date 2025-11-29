package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.ads.AdsMediaSource$MediaSourceFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

public final class HlsMediaSource extends BaseMediaSource implements PrimaryPlaylistListener {
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    private final boolean allowChunklessPreparation;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final HlsDataSourceFactory dataSourceFactory;
    private final HlsExtractorFactory extractorFactory;
    private final Uri manifestUri;
    private final int minLoadableRetryCount;
    private final HlsPlaylistTracker playlistTracker;
    @Nullable
    private final Object tag;

    public static final class Factory implements AdsMediaSource$MediaSourceFactory {
        private boolean allowChunklessPreparation;
        private CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
        private HlsExtractorFactory extractorFactory;
        private final HlsDataSourceFactory hlsDataSourceFactory;
        private boolean isCreateCalled;
        private int minLoadableRetryCount;
        @Nullable
        private ParsingLoadable$Parser<HlsPlaylist> playlistParser;
        @Nullable
        private HlsPlaylistTracker playlistTracker;
        @Nullable
        private Object tag;

        public int[] getSupportedTypes() {
            return new int[]{2};
        }

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            this.hlsDataSourceFactory = (HlsDataSourceFactory) Assertions.checkNotNull(hlsDataSourceFactory);
            this.extractorFactory = HlsExtractorFactory.DEFAULT;
            this.minLoadableRetryCount = 3;
            this.compositeSequenceableLoaderFactory = new DefaultCompositeSequenceableLoaderFactory();
        }

        public Factory setTag(Object obj) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.tag = obj;
            return this;
        }

        public Factory setExtractorFactory(HlsExtractorFactory hlsExtractorFactory) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.extractorFactory = (HlsExtractorFactory) Assertions.checkNotNull(hlsExtractorFactory);
            return this;
        }

        public Factory setMinLoadableRetryCount(int i) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.minLoadableRetryCount = i;
            return this;
        }

        public Factory setPlaylistParser(ParsingLoadable$Parser<HlsPlaylist> parsingLoadable$Parser) {
            boolean z = true;
            Assertions.checkState(this.isCreateCalled ^ true);
            if (this.playlistTracker != null) {
                z = false;
            }
            Assertions.checkState(z, "A playlist tracker has already been set.");
            this.playlistParser = (ParsingLoadable$Parser) Assertions.checkNotNull(parsingLoadable$Parser);
            return this;
        }

        public Factory setPlaylistTracker(HlsPlaylistTracker hlsPlaylistTracker) {
            boolean z = true;
            Assertions.checkState(this.isCreateCalled ^ true);
            if (this.playlistParser != null) {
                z = false;
            }
            Assertions.checkState(z, "A playlist parser has already been set.");
            this.playlistTracker = (HlsPlaylistTracker) Assertions.checkNotNull(hlsPlaylistTracker);
            return this;
        }

        public Factory setCompositeSequenceableLoaderFactory(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.compositeSequenceableLoaderFactory = (CompositeSequenceableLoaderFactory) Assertions.checkNotNull(compositeSequenceableLoaderFactory);
            return this;
        }

        public Factory setAllowChunklessPreparation(boolean z) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.allowChunklessPreparation = z;
            return this;
        }

        public HlsMediaSource createMediaSource(Uri uri) {
            this.isCreateCalled = true;
            if (this.playlistTracker == null) {
                HlsDataSourceFactory hlsDataSourceFactory = this.hlsDataSourceFactory;
                int i = this.minLoadableRetryCount;
                ParsingLoadable$Parser parsingLoadable$Parser = this.playlistParser;
                if (parsingLoadable$Parser == null) {
                    parsingLoadable$Parser = new HlsPlaylistParser();
                }
                this.playlistTracker = new DefaultHlsPlaylistTracker(hlsDataSourceFactory, i, parsingLoadable$Parser);
            }
            return new HlsMediaSource(uri, this.hlsDataSourceFactory, this.extractorFactory, this.compositeSequenceableLoaderFactory, this.minLoadableRetryCount, this.playlistTracker, this.allowChunklessPreparation, this.tag);
        }

        @Deprecated
        public HlsMediaSource createMediaSource(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener mediaSourceEventListener) {
            uri = createMediaSource(uri);
            if (!(handler == null || mediaSourceEventListener == null)) {
                uri.addEventListener(handler, mediaSourceEventListener);
            }
            return uri;
        }
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.hls");
    }

    @Deprecated
    public HlsMediaSource(Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this(uri, factory, 3, handler, mediaSourceEventListener);
    }

    @Deprecated
    public HlsMediaSource(Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, int i, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this(uri, new DefaultHlsDataSourceFactory(factory), HlsExtractorFactory.DEFAULT, i, handler, mediaSourceEventListener, new HlsPlaylistParser());
    }

    @Deprecated
    public HlsMediaSource(Uri uri, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, int i, Handler handler, MediaSourceEventListener mediaSourceEventListener, ParsingLoadable$Parser<HlsPlaylist> parsingLoadable$Parser) {
        Handler handler2 = handler;
        MediaSourceEventListener mediaSourceEventListener2 = mediaSourceEventListener;
        HlsDataSourceFactory hlsDataSourceFactory2 = hlsDataSourceFactory;
        this(uri, hlsDataSourceFactory2, hlsExtractorFactory, new DefaultCompositeSequenceableLoaderFactory(), i, new DefaultHlsPlaylistTracker(hlsDataSourceFactory, i, new HlsPlaylistParser()), false, null);
        if (handler2 == null || mediaSourceEventListener2 == null) {
            HlsMediaSource hlsMediaSource = this;
            return;
        }
        hlsMediaSource = this;
        addEventListener(handler2, mediaSourceEventListener2);
    }

    private HlsMediaSource(Uri uri, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, int i, HlsPlaylistTracker hlsPlaylistTracker, boolean z, @Nullable Object obj) {
        this.manifestUri = uri;
        this.dataSourceFactory = hlsDataSourceFactory;
        this.extractorFactory = hlsExtractorFactory;
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.minLoadableRetryCount = i;
        this.playlistTracker = hlsPlaylistTracker;
        this.allowChunklessPreparation = z;
        this.tag = obj;
    }

    public void prepareSourceInternal(ExoPlayer exoPlayer, boolean z) {
        this.playlistTracker.start(this.manifestUri, createEventDispatcher(null), this);
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.playlistTracker.maybeThrowPrimaryPlaylistRefreshError();
    }

    public MediaPeriod createPeriod(MediaPeriodId mediaPeriodId, Allocator allocator) {
        Assertions.checkArgument(mediaPeriodId.periodIndex == 0);
        return new HlsMediaPeriod(this.extractorFactory, this.playlistTracker, this.dataSourceFactory, this.minLoadableRetryCount, createEventDispatcher(mediaPeriodId), allocator, this.compositeSequenceableLoaderFactory, this.allowChunklessPreparation);
    }

    public void releasePeriod(MediaPeriod mediaPeriod) {
        ((HlsMediaPeriod) mediaPeriod).release();
    }

    public void releaseSourceInternal() {
        HlsPlaylistTracker hlsPlaylistTracker = this.playlistTracker;
        if (hlsPlaylistTracker != null) {
            hlsPlaylistTracker.stop();
        }
    }

    public void onPrimaryPlaylistRefreshed(HlsMediaPlaylist hlsMediaPlaylist) {
        long j;
        long j2;
        long j3;
        long j4;
        List list;
        long j5;
        long j6;
        Timeline singlePeriodTimeline;
        BaseMediaSource baseMediaSource = this;
        HlsMediaPlaylist hlsMediaPlaylist2 = hlsMediaPlaylist;
        long usToMs = hlsMediaPlaylist2.hasProgramDateTime ? C.usToMs(hlsMediaPlaylist2.startTimeUs) : C.TIME_UNSET;
        int i = hlsMediaPlaylist2.playlistType;
        if (i != 2) {
            if (i != 1) {
                j = C.TIME_UNSET;
                j2 = hlsMediaPlaylist2.startOffsetUs;
                if (baseMediaSource.playlistTracker.isLive()) {
                    j3 = j2 != C.TIME_UNSET ? 0 : j2;
                    j4 = hlsMediaPlaylist2.durationUs;
                    Timeline singlePeriodTimeline2 = new SinglePeriodTimeline(j, usToMs, j4, j4, 0, j3, true, false, baseMediaSource.tag);
                } else {
                    j3 = hlsMediaPlaylist2.startTimeUs - baseMediaSource.playlistTracker.getInitialStartTimeUs();
                    j4 = hlsMediaPlaylist2.hasEndTag ? j3 + hlsMediaPlaylist2.durationUs : C.TIME_UNSET;
                    list = hlsMediaPlaylist2.segments;
                    if (j2 != C.TIME_UNSET) {
                        if (list.isEmpty()) {
                            j5 = ((HlsMediaPlaylist$Segment) list.get(Math.max(0, list.size() - 3))).relativeStartTimeUs;
                        } else {
                            j5 = 0;
                        }
                        j6 = j5;
                    } else {
                        j6 = j2;
                    }
                    singlePeriodTimeline = new SinglePeriodTimeline(j, usToMs, j4, hlsMediaPlaylist2.durationUs, j3, j6, true, hlsMediaPlaylist2.hasEndTag ^ 1, baseMediaSource.tag);
                }
                refreshSourceInfo(singlePeriodTimeline, new HlsManifest(baseMediaSource.playlistTracker.getMasterPlaylist(), hlsMediaPlaylist2));
            }
        }
        j = usToMs;
        j2 = hlsMediaPlaylist2.startOffsetUs;
        if (baseMediaSource.playlistTracker.isLive()) {
            if (j2 != C.TIME_UNSET) {
            }
            j4 = hlsMediaPlaylist2.durationUs;
            Timeline singlePeriodTimeline22 = new SinglePeriodTimeline(j, usToMs, j4, j4, 0, j3, true, false, baseMediaSource.tag);
        } else {
            j3 = hlsMediaPlaylist2.startTimeUs - baseMediaSource.playlistTracker.getInitialStartTimeUs();
            if (hlsMediaPlaylist2.hasEndTag) {
            }
            list = hlsMediaPlaylist2.segments;
            if (j2 != C.TIME_UNSET) {
                j6 = j2;
            } else {
                if (list.isEmpty()) {
                    j5 = ((HlsMediaPlaylist$Segment) list.get(Math.max(0, list.size() - 3))).relativeStartTimeUs;
                } else {
                    j5 = 0;
                }
                j6 = j5;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j, usToMs, j4, hlsMediaPlaylist2.durationUs, j3, j6, true, hlsMediaPlaylist2.hasEndTag ^ 1, baseMediaSource.tag);
        }
        refreshSourceInfo(singlePeriodTimeline, new HlsManifest(baseMediaSource.playlistTracker.getMasterPlaylist(), hlsMediaPlaylist2));
    }
}
