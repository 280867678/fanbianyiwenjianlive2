package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher;
import com.google.android.exoplayer2.source.ads.AdsMediaSource$MediaSourceFactory;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.source.dash.manifest.UtcTimingElement;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower$Dummy;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.slf4j.Marker;

public final class DashMediaSource extends BaseMediaSource {
    public static final long DEFAULT_LIVE_PRESENTATION_DELAY_FIXED_MS = 30000;
    public static final long DEFAULT_LIVE_PRESENTATION_DELAY_PREFER_MANIFEST_MS = -1;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
    private static final long MIN_LIVE_DEFAULT_START_POSITION_US = 5000000;
    private static final int NOTIFY_MANIFEST_INTERVAL_MS = 5000;
    private static final String TAG = "DashMediaSource";
    private final DashChunkSource$Factory chunkSourceFactory;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private DataSource dataSource;
    private boolean dynamicMediaPresentationEnded;
    private long elapsedRealtimeOffsetMs;
    private long expiredManifestPublishTimeUs;
    private int firstPeriodId;
    private Handler handler;
    private Uri initialManifestUri;
    private final long livePresentationDelayMs;
    private Loader loader;
    private DashManifest manifest;
    private final ManifestCallback manifestCallback;
    private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
    private final MediaSourceEventListener$EventDispatcher manifestEventDispatcher;
    private IOException manifestFatalError;
    private long manifestLoadEndTimestampMs;
    private final LoaderErrorThrower manifestLoadErrorThrower;
    private boolean manifestLoadPending;
    private long manifestLoadStartTimestampMs;
    private final ParsingLoadable$Parser<? extends DashManifest> manifestParser;
    private Uri manifestUri;
    private final Object manifestUriLock;
    private final int minLoadableRetryCount;
    private final SparseArray<DashMediaPeriod> periodsById;
    private final PlayerEmsgCallback playerEmsgCallback;
    private final Runnable refreshManifestRunnable;
    private final boolean sideloadedManifest;
    private final Runnable simulateManifestRefreshRunnable;
    private int staleManifestReloadAttempt;
    @Nullable
    private final Object tag;

    private static final class DashTimeline extends Timeline {
        private final int firstPeriodId;
        private final DashManifest manifest;
        private final long offsetInFirstPeriodUs;
        private final long presentationStartTimeMs;
        private final long windowDefaultStartPositionUs;
        private final long windowDurationUs;
        private final long windowStartTimeMs;
        @Nullable
        private final Object windowTag;

        public int getWindowCount() {
            return 1;
        }

        public DashTimeline(long j, long j2, int i, long j3, long j4, long j5, DashManifest dashManifest, @Nullable Object obj) {
            this.presentationStartTimeMs = j;
            this.windowStartTimeMs = j2;
            this.firstPeriodId = i;
            this.offsetInFirstPeriodUs = j3;
            this.windowDurationUs = j4;
            this.windowDefaultStartPositionUs = j5;
            this.manifest = dashManifest;
            this.windowTag = obj;
        }

        public int getPeriodCount() {
            return this.manifest.getPeriodCount();
        }

        public Period getPeriod(int i, Period period, boolean z) {
            Assertions.checkIndex(i, 0, this.manifest.getPeriodCount());
            Integer num = null;
            Object obj = z ? this.manifest.getPeriod(i).id : null;
            if (z) {
                num = Integer.valueOf(this.firstPeriodId + Assertions.checkIndex(i, 0, this.manifest.getPeriodCount()));
            }
            return period.set(obj, num, 0, this.manifest.getPeriodDurationUs(i), C.msToUs(this.manifest.getPeriod(i).startMs - this.manifest.getPeriod(0).startMs) - this.offsetInFirstPeriodUs);
        }

        public Window getWindow(int i, Window window, boolean z, long j) {
            Assertions.checkIndex(i, 0, 1);
            long adjustedWindowDefaultStartPositionUs = getAdjustedWindowDefaultStartPositionUs(j);
            Object obj = z ? r0.windowTag : null;
            long j2 = r0.presentationStartTimeMs;
            long j3 = r0.windowStartTimeMs;
            DashManifest dashManifest = r0.manifest;
            return window.set(obj, j2, j3, true, dashManifest.dynamic, adjustedWindowDefaultStartPositionUs, r0.windowDurationUs, 0, dashManifest.getPeriodCount() - 1, r0.offsetInFirstPeriodUs);
        }

        public int getIndexOfPeriod(Object obj) {
            int i = -1;
            if (!(obj instanceof Integer)) {
                return -1;
            }
            obj = ((Integer) obj).intValue();
            int i2 = this.firstPeriodId;
            if (obj >= i2) {
                if (obj < i2 + getPeriodCount()) {
                    i = obj - this.firstPeriodId;
                }
            }
            return i;
        }

        private long getAdjustedWindowDefaultStartPositionUs(long j) {
            long j2 = this.windowDefaultStartPositionUs;
            if (!this.manifest.dynamic) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.windowDurationUs) {
                    return C.TIME_UNSET;
                }
            }
            j = this.offsetInFirstPeriodUs + j2;
            long periodDurationUs = this.manifest.getPeriodDurationUs(0);
            long j3 = j;
            j = null;
            while (j < this.manifest.getPeriodCount() - 1 && j3 >= periodDurationUs) {
                j3 -= periodDurationUs;
                j++;
                periodDurationUs = this.manifest.getPeriodDurationUs(j);
            }
            j = this.manifest.getPeriod(j);
            int adaptationSetIndex = j.getAdaptationSetIndex(2);
            if (adaptationSetIndex == -1) {
                return j2;
            }
            j = ((Representation) ((AdaptationSet) j.adaptationSets.get(adaptationSetIndex)).representations.get(0)).getIndex();
            if (j != null) {
                if (j.getSegmentCount(periodDurationUs) != 0) {
                    j2 = (j2 + j.getTimeUs(j.getSegmentNum(j3, periodDurationUs))) - j3;
                }
            }
            return j2;
        }
    }

    private final class DefaultPlayerEmsgCallback implements PlayerEmsgCallback {
        private DefaultPlayerEmsgCallback() {
        }

        public void onDashManifestRefreshRequested() {
            DashMediaSource.this.onDashManifestRefreshRequested();
        }

        public void onDashManifestPublishTimeExpired(long j) {
            DashMediaSource.this.onDashManifestPublishTimeExpired(j);
        }

        public void onDashLiveMediaPresentationEndSignalEncountered() {
            DashMediaSource.this.onDashLiveMediaPresentationEndSignalEncountered();
        }
    }

    public static final class Factory implements AdsMediaSource$MediaSourceFactory {
        private final DashChunkSource$Factory chunkSourceFactory;
        private CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = new DefaultCompositeSequenceableLoaderFactory();
        private boolean isCreateCalled;
        private long livePresentationDelayMs = -1;
        @Nullable
        private final com.google.android.exoplayer2.upstream.DataSource.Factory manifestDataSourceFactory;
        @Nullable
        private ParsingLoadable$Parser<? extends DashManifest> manifestParser;
        private int minLoadableRetryCount = 3;
        @Nullable
        private Object tag;

        public int[] getSupportedTypes() {
            return new int[]{0};
        }

        public Factory(DashChunkSource$Factory dashChunkSource$Factory, @Nullable com.google.android.exoplayer2.upstream.DataSource.Factory factory) {
            this.chunkSourceFactory = (DashChunkSource$Factory) Assertions.checkNotNull(dashChunkSource$Factory);
            this.manifestDataSourceFactory = factory;
        }

        public Factory setTag(Object obj) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.tag = obj;
            return this;
        }

        public Factory setMinLoadableRetryCount(int i) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.minLoadableRetryCount = i;
            return this;
        }

        public Factory setLivePresentationDelayMs(long j) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.livePresentationDelayMs = j;
            return this;
        }

        public Factory setManifestParser(ParsingLoadable$Parser<? extends DashManifest> parsingLoadable$Parser) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.manifestParser = (ParsingLoadable$Parser) Assertions.checkNotNull(parsingLoadable$Parser);
            return this;
        }

        public Factory setCompositeSequenceableLoaderFactory(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory) {
            Assertions.checkState(this.isCreateCalled ^ 1);
            this.compositeSequenceableLoaderFactory = (CompositeSequenceableLoaderFactory) Assertions.checkNotNull(compositeSequenceableLoaderFactory);
            return this;
        }

        public DashMediaSource createMediaSource(DashManifest dashManifest) {
            Assertions.checkArgument(dashManifest.dynamic ^ true);
            this.isCreateCalled = true;
            return new DashMediaSource(dashManifest, null, null, null, this.chunkSourceFactory, this.compositeSequenceableLoaderFactory, this.minLoadableRetryCount, this.livePresentationDelayMs, this.tag);
        }

        @Deprecated
        public DashMediaSource createMediaSource(DashManifest dashManifest, @Nullable Handler handler, @Nullable MediaSourceEventListener mediaSourceEventListener) {
            dashManifest = createMediaSource(dashManifest);
            if (!(handler == null || mediaSourceEventListener == null)) {
                dashManifest.addEventListener(handler, mediaSourceEventListener);
            }
            return dashManifest;
        }

        public DashMediaSource createMediaSource(Uri uri) {
            this.isCreateCalled = true;
            if (this.manifestParser == null) {
                this.manifestParser = new DashManifestParser();
            }
            return new DashMediaSource(null, (Uri) Assertions.checkNotNull(uri), this.manifestDataSourceFactory, this.manifestParser, this.chunkSourceFactory, this.compositeSequenceableLoaderFactory, this.minLoadableRetryCount, this.livePresentationDelayMs, this.tag);
        }

        @Deprecated
        public DashMediaSource createMediaSource(Uri uri, @Nullable Handler handler, @Nullable MediaSourceEventListener mediaSourceEventListener) {
            uri = createMediaSource(uri);
            if (!(handler == null || mediaSourceEventListener == null)) {
                uri.addEventListener(handler, mediaSourceEventListener);
            }
            return uri;
        }
    }

    static final class Iso8601Parser implements ParsingLoadable$Parser<Long> {
        private static final Pattern TIMESTAMP_WITH_TIMEZONE_PATTERN = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        Iso8601Parser() {
        }

        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            uri = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8"))).readLine();
            try {
                inputStream = TIMESTAMP_WITH_TIMEZONE_PATTERN.matcher(uri);
                if (inputStream.matches()) {
                    uri = inputStream.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    long time = simpleDateFormat.parse(uri).getTime();
                    if ("Z".equals(inputStream.group(2)) == null) {
                        long j = Marker.ANY_NON_NULL_MARKER.equals(inputStream.group(4)) != null ? 1 : -1;
                        long parseLong = Long.parseLong(inputStream.group(5));
                        uri = inputStream.group(7);
                        time -= j * ((((parseLong * 60) + (TextUtils.isEmpty(uri) != null ? 0 : Long.parseLong(uri))) * 60) * 1000);
                    }
                    return Long.valueOf(time);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't parse timestamp: ");
                stringBuilder.append(uri);
                throw new ParserException(stringBuilder.toString());
            } catch (Uri uri2) {
                throw new ParserException(uri2);
            }
        }
    }

    private final class ManifestCallback implements Loader$Callback<ParsingLoadable<DashManifest>> {
        private ManifestCallback() {
        }

        public void onLoadCompleted(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2) {
            DashMediaSource.this.onManifestLoadCompleted(parsingLoadable, j, j2);
        }

        public void onLoadCanceled(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, boolean z) {
            DashMediaSource.this.onLoadCanceled(parsingLoadable, j, j2);
        }

        public int onLoadError(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, IOException iOException) {
            return DashMediaSource.this.onManifestLoadError(parsingLoadable, j, j2, iOException);
        }
    }

    final class ManifestLoadErrorThrower implements LoaderErrorThrower {
        ManifestLoadErrorThrower() {
        }

        public void maybeThrowError() throws IOException {
            DashMediaSource.this.loader.maybeThrowError();
            maybeThrowManifestError();
        }

        public void maybeThrowError(int i) throws IOException {
            DashMediaSource.this.loader.maybeThrowError(i);
            maybeThrowManifestError();
        }

        private void maybeThrowManifestError() throws IOException {
            if (DashMediaSource.this.manifestFatalError != null) {
                throw DashMediaSource.this.manifestFatalError;
            }
        }
    }

    private final class UtcTimestampCallback implements Loader$Callback<ParsingLoadable<Long>> {
        private UtcTimestampCallback() {
        }

        public void onLoadCompleted(ParsingLoadable<Long> parsingLoadable, long j, long j2) {
            DashMediaSource.this.onUtcTimestampLoadCompleted(parsingLoadable, j, j2);
        }

        public void onLoadCanceled(ParsingLoadable<Long> parsingLoadable, long j, long j2, boolean z) {
            DashMediaSource.this.onLoadCanceled(parsingLoadable, j, j2);
        }

        public int onLoadError(ParsingLoadable<Long> parsingLoadable, long j, long j2, IOException iOException) {
            return DashMediaSource.this.onUtcTimestampLoadError(parsingLoadable, j, j2, iOException);
        }
    }

    private static final class XsDateTimeParser implements ParsingLoadable$Parser<Long> {
        private XsDateTimeParser() {
        }

        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(Util.parseXsDateTime(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.dash");
    }

    @Deprecated
    public DashMediaSource(DashManifest dashManifest, DashChunkSource$Factory dashChunkSource$Factory, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this(dashManifest, dashChunkSource$Factory, 3, handler, mediaSourceEventListener);
    }

    @Deprecated
    public DashMediaSource(DashManifest dashManifest, DashChunkSource$Factory dashChunkSource$Factory, int i, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Handler handler2 = handler;
        MediaSourceEventListener mediaSourceEventListener2 = mediaSourceEventListener;
        this(dashManifest, null, null, null, dashChunkSource$Factory, new DefaultCompositeSequenceableLoaderFactory(), i, -1, null);
        if (handler2 == null || mediaSourceEventListener2 == null) {
            DashMediaSource dashMediaSource = this;
            return;
        }
        dashMediaSource = this;
        addEventListener(handler2, mediaSourceEventListener2);
    }

    @Deprecated
    public DashMediaSource(Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, DashChunkSource$Factory dashChunkSource$Factory, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this(uri, factory, dashChunkSource$Factory, 3, -1, handler, mediaSourceEventListener);
    }

    @Deprecated
    public DashMediaSource(Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, DashChunkSource$Factory dashChunkSource$Factory, int i, long j, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        this(uri, factory, new DashManifestParser(), dashChunkSource$Factory, i, j, handler, mediaSourceEventListener);
    }

    @Deprecated
    public DashMediaSource(Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, ParsingLoadable$Parser<? extends DashManifest> parsingLoadable$Parser, DashChunkSource$Factory dashChunkSource$Factory, int i, long j, Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Handler handler2 = handler;
        MediaSourceEventListener mediaSourceEventListener2 = mediaSourceEventListener;
        this(null, uri, factory, parsingLoadable$Parser, dashChunkSource$Factory, new DefaultCompositeSequenceableLoaderFactory(), i, j, null);
        if (handler2 == null || mediaSourceEventListener2 == null) {
            DashMediaSource dashMediaSource = this;
            return;
        }
        dashMediaSource = this;
        addEventListener(handler2, mediaSourceEventListener2);
    }

    private DashMediaSource(DashManifest dashManifest, Uri uri, com.google.android.exoplayer2.upstream.DataSource.Factory factory, ParsingLoadable$Parser<? extends DashManifest> parsingLoadable$Parser, DashChunkSource$Factory dashChunkSource$Factory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, int i, long j, @Nullable Object obj) {
        this.initialManifestUri = uri;
        this.manifest = dashManifest;
        this.manifestUri = uri;
        this.manifestDataSourceFactory = factory;
        this.manifestParser = parsingLoadable$Parser;
        this.chunkSourceFactory = dashChunkSource$Factory;
        this.minLoadableRetryCount = i;
        this.livePresentationDelayMs = j;
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.tag = obj;
        this.sideloadedManifest = dashManifest != null ? true : null;
        this.manifestEventDispatcher = createEventDispatcher(null);
        this.manifestUriLock = new Object();
        this.periodsById = new SparseArray();
        this.playerEmsgCallback = new DefaultPlayerEmsgCallback();
        this.expiredManifestPublishTimeUs = 1;
        if (this.sideloadedManifest != null) {
            Assertions.checkState(dashManifest.dynamic ^ 1);
            this.manifestCallback = null;
            this.refreshManifestRunnable = null;
            this.simulateManifestRefreshRunnable = null;
            this.manifestLoadErrorThrower = new LoaderErrorThrower$Dummy();
            return;
        }
        this.manifestCallback = new ManifestCallback();
        this.manifestLoadErrorThrower = new ManifestLoadErrorThrower();
        this.refreshManifestRunnable = new DashMediaSource$1(this);
        this.simulateManifestRefreshRunnable = new DashMediaSource$2(this);
    }

    public void replaceManifestUri(Uri uri) {
        synchronized (this.manifestUriLock) {
            this.manifestUri = uri;
            this.initialManifestUri = uri;
        }
    }

    public void prepareSourceInternal(ExoPlayer exoPlayer, boolean z) {
        if (this.sideloadedManifest != null) {
            processManifest(null);
            return;
        }
        this.dataSource = this.manifestDataSourceFactory.createDataSource();
        this.loader = new Loader("Loader:DashMediaSource");
        this.handler = new Handler();
        startLoadingManifest();
    }

    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.manifestLoadErrorThrower.maybeThrowError();
    }

    public MediaPeriod createPeriod(MediaPeriodId mediaPeriodId, Allocator allocator) {
        int i = mediaPeriodId.periodIndex;
        MediaPeriodId dashMediaPeriod = new DashMediaPeriod(this.firstPeriodId + i, this.manifest, i, this.chunkSourceFactory, this.minLoadableRetryCount, createEventDispatcher(mediaPeriodId, this.manifest.getPeriod(i).startMs), this.elapsedRealtimeOffsetMs, this.manifestLoadErrorThrower, allocator, this.compositeSequenceableLoaderFactory, this.playerEmsgCallback);
        this.periodsById.put(dashMediaPeriod.id, dashMediaPeriod);
        return dashMediaPeriod;
    }

    public void releasePeriod(MediaPeriod mediaPeriod) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) mediaPeriod;
        dashMediaPeriod.release();
        this.periodsById.remove(dashMediaPeriod.id);
    }

    public void releaseSourceInternal() {
        this.manifestLoadPending = false;
        this.dataSource = null;
        Loader loader = this.loader;
        if (loader != null) {
            loader.release();
            this.loader = null;
        }
        this.manifestLoadStartTimestampMs = 0;
        this.manifestLoadEndTimestampMs = 0;
        this.manifest = this.sideloadedManifest ? this.manifest : null;
        this.manifestUri = this.initialManifestUri;
        this.manifestFatalError = null;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.handler = null;
        }
        this.elapsedRealtimeOffsetMs = 0;
        this.staleManifestReloadAttempt = 0;
        this.expiredManifestPublishTimeUs = C.TIME_UNSET;
        this.dynamicMediaPresentationEnded = false;
        this.firstPeriodId = 0;
        this.periodsById.clear();
    }

    void onDashManifestRefreshRequested() {
        this.handler.removeCallbacks(this.simulateManifestRefreshRunnable);
        startLoadingManifest();
    }

    void onDashLiveMediaPresentationEndSignalEncountered() {
        this.dynamicMediaPresentationEnded = true;
    }

    void onDashManifestPublishTimeExpired(long j) {
        long j2 = this.expiredManifestPublishTimeUs;
        if (j2 == C.TIME_UNSET || j2 < j) {
            this.expiredManifestPublishTimeUs = j;
        }
    }

    void onManifestLoadCompleted(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2) {
        ParsingLoadable<DashManifest> parsingLoadable2 = parsingLoadable;
        long j3 = j;
        this.manifestEventDispatcher.loadCompleted(parsingLoadable2.dataSpec, parsingLoadable2.type, j, j2, parsingLoadable.bytesLoaded());
        DashManifest dashManifest = (DashManifest) parsingLoadable.getResult();
        DashManifest dashManifest2 = this.manifest;
        int periodCount = dashManifest2 == null ? 0 : dashManifest2.getPeriodCount();
        long j4 = dashManifest.getPeriod(0).startMs;
        int i = 0;
        while (i < periodCount && r1.manifest.getPeriod(i).startMs < j4) {
            i++;
        }
        if (dashManifest.dynamic) {
            Object obj;
            int i2;
            if (periodCount - i > dashManifest.getPeriodCount()) {
                Log.w(TAG, "Loaded out of sync manifest");
            } else {
                if (!r1.dynamicMediaPresentationEnded) {
                    long j5 = r1.expiredManifestPublishTimeUs;
                    if (j5 == C.TIME_UNSET || dashManifest.publishTimeMs * 1000 > j5) {
                        obj = null;
                        if (obj == null) {
                            i2 = r1.staleManifestReloadAttempt;
                            r1.staleManifestReloadAttempt = i2 + 1;
                            if (i2 >= r1.minLoadableRetryCount) {
                                scheduleManifestRefresh(getManifestLoadRetryDelayMillis());
                            } else {
                                r1.manifestFatalError = new DashManifestStaleException();
                            }
                            return;
                        }
                        r1.staleManifestReloadAttempt = 0;
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loaded stale dynamic manifest: ");
                stringBuilder.append(dashManifest.publishTimeMs);
                stringBuilder.append(", ");
                stringBuilder.append(r1.dynamicMediaPresentationEnded);
                stringBuilder.append(", ");
                stringBuilder.append(r1.expiredManifestPublishTimeUs);
                Log.w(TAG, stringBuilder.toString());
            }
            obj = 1;
            if (obj == null) {
                r1.staleManifestReloadAttempt = 0;
            } else {
                i2 = r1.staleManifestReloadAttempt;
                r1.staleManifestReloadAttempt = i2 + 1;
                if (i2 >= r1.minLoadableRetryCount) {
                    r1.manifestFatalError = new DashManifestStaleException();
                } else {
                    scheduleManifestRefresh(getManifestLoadRetryDelayMillis());
                }
                return;
            }
        }
        r1.manifest = dashManifest;
        boolean z = r1.manifestLoadPending;
        DashManifest dashManifest3 = r1.manifest;
        r1.manifestLoadPending = z & dashManifest3.dynamic;
        r1.manifestLoadStartTimestampMs = j3 - j2;
        r1.manifestLoadEndTimestampMs = j3;
        if (dashManifest3.location != null) {
            synchronized (r1.manifestUriLock) {
                if (parsingLoadable2.dataSpec.uri == r1.manifestUri) {
                    r1.manifestUri = r1.manifest.location;
                }
            }
        }
        if (periodCount == 0) {
            UtcTimingElement utcTimingElement = r1.manifest.utcTiming;
            if (utcTimingElement != null) {
                resolveUtcTimingElement(utcTimingElement);
            } else {
                processManifest(true);
            }
        } else {
            r1.firstPeriodId += i;
            processManifest(true);
        }
    }

    int onManifestLoadError(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2, IOException iOException) {
        ParsingLoadable<DashManifest> parsingLoadable2 = parsingLoadable;
        IOException iOException2 = iOException;
        boolean z = iOException2 instanceof ParserException;
        this.manifestEventDispatcher.loadError(parsingLoadable2.dataSpec, parsingLoadable2.type, j, j2, parsingLoadable.bytesLoaded(), iOException2, z);
        return z ? 3 : 0;
    }

    void onUtcTimestampLoadCompleted(ParsingLoadable<Long> parsingLoadable, long j, long j2) {
        this.manifestEventDispatcher.loadCompleted(parsingLoadable.dataSpec, parsingLoadable.type, j, j2, parsingLoadable.bytesLoaded());
        onUtcTimestampResolved(((Long) parsingLoadable.getResult()).longValue() - j);
    }

    int onUtcTimestampLoadError(ParsingLoadable<Long> parsingLoadable, long j, long j2, IOException iOException) {
        ParsingLoadable<Long> parsingLoadable2 = parsingLoadable;
        MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher = this.manifestEventDispatcher;
        DataSpec dataSpec = parsingLoadable2.dataSpec;
        int i = parsingLoadable2.type;
        mediaSourceEventListener$EventDispatcher.loadError(dataSpec, i, j, j2, parsingLoadable.bytesLoaded(), iOException, true);
        onUtcTimestampResolutionError(iOException);
        return 2;
    }

    void onLoadCanceled(ParsingLoadable<?> parsingLoadable, long j, long j2) {
        this.manifestEventDispatcher.loadCanceled(parsingLoadable.dataSpec, parsingLoadable.type, j, j2, parsingLoadable.bytesLoaded());
    }

    private void resolveUtcTimingElement(UtcTimingElement utcTimingElement) {
        String str = utcTimingElement.schemeIdUri;
        if (!Util.areEqual(str, "urn:mpeg:dash:utc:direct:2014")) {
            if (!Util.areEqual(str, "urn:mpeg:dash:utc:direct:2012")) {
                if (!Util.areEqual(str, "urn:mpeg:dash:utc:http-iso:2014")) {
                    if (!Util.areEqual(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Util.areEqual(str, "urn:mpeg:dash:utc:http-xsdate:2014")) {
                            if (!Util.areEqual(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                                onUtcTimestampResolutionError(new IOException("Unsupported UTC timing scheme"));
                                return;
                            }
                        }
                        resolveUtcTimingElementHttp(utcTimingElement, new XsDateTimeParser());
                        return;
                    }
                }
                resolveUtcTimingElementHttp(utcTimingElement, new Iso8601Parser());
                return;
            }
        }
        resolveUtcTimingElementDirect(utcTimingElement);
    }

    private void resolveUtcTimingElementDirect(UtcTimingElement utcTimingElement) {
        try {
            onUtcTimestampResolved(Util.parseXsDateTime(utcTimingElement.value) - this.manifestLoadEndTimestampMs);
        } catch (UtcTimingElement utcTimingElement2) {
            onUtcTimestampResolutionError(utcTimingElement2);
        }
    }

    private void resolveUtcTimingElementHttp(UtcTimingElement utcTimingElement, ParsingLoadable$Parser<Long> parsingLoadable$Parser) {
        startLoading(new ParsingLoadable(this.dataSource, Uri.parse(utcTimingElement.value), 5, (ParsingLoadable$Parser) parsingLoadable$Parser), new UtcTimestampCallback(), 1);
    }

    private void onUtcTimestampResolved(long j) {
        this.elapsedRealtimeOffsetMs = j;
        processManifest(1);
    }

    private void onUtcTimestampResolutionError(IOException iOException) {
        Log.e(TAG, "Failed to resolve UtcTiming element.", iOException);
        processManifest(true);
    }

    private void processManifest(boolean z) {
        int i;
        long j;
        Object obj;
        long j2;
        long j3;
        BaseMediaSource baseMediaSource = this;
        for (i = 0; i < baseMediaSource.periodsById.size(); i++) {
            int keyAt = baseMediaSource.periodsById.keyAt(i);
            if (keyAt >= baseMediaSource.firstPeriodId) {
                ((DashMediaPeriod) baseMediaSource.periodsById.valueAt(i)).updateManifest(baseMediaSource.manifest, keyAt - baseMediaSource.firstPeriodId);
            }
        }
        i = baseMediaSource.manifest.getPeriodCount() - 1;
        DashMediaSource$PeriodSeekInfo createPeriodSeekInfo = DashMediaSource$PeriodSeekInfo.createPeriodSeekInfo(baseMediaSource.manifest.getPeriod(0), baseMediaSource.manifest.getPeriodDurationUs(0));
        DashMediaSource$PeriodSeekInfo createPeriodSeekInfo2 = DashMediaSource$PeriodSeekInfo.createPeriodSeekInfo(baseMediaSource.manifest.getPeriod(i), baseMediaSource.manifest.getPeriodDurationUs(i));
        long j4 = createPeriodSeekInfo.availableStartTimeUs;
        long j5 = createPeriodSeekInfo2.availableEndTimeUs;
        if (!baseMediaSource.manifest.dynamic || createPeriodSeekInfo2.isIndexExplicit) {
            j = j4;
            obj = null;
        } else {
            j5 = Math.min((getNowUnixTimeUs() - C.msToUs(baseMediaSource.manifest.availabilityStartTimeMs)) - C.msToUs(baseMediaSource.manifest.getPeriod(i).startMs), j5);
            j2 = baseMediaSource.manifest.timeShiftBufferDepthMs;
            if (j2 != C.TIME_UNSET) {
                j2 = j5 - C.msToUs(j2);
                while (j2 < 0 && i > 0) {
                    i--;
                    j2 += baseMediaSource.manifest.getPeriodDurationUs(i);
                }
                if (i == 0) {
                    j2 = Math.max(j4, j2);
                } else {
                    j2 = baseMediaSource.manifest.getPeriodDurationUs(0);
                }
                j4 = j2;
            }
            j = j4;
            obj = 1;
        }
        long j6 = j5 - j;
        for (int i2 = 0; i2 < baseMediaSource.manifest.getPeriodCount() - 1; i2++) {
            j6 += baseMediaSource.manifest.getPeriodDurationUs(i2);
        }
        DashManifest dashManifest = baseMediaSource.manifest;
        if (dashManifest.dynamic) {
            long j7;
            j2 = baseMediaSource.livePresentationDelayMs;
            if (j2 == -1) {
                j7 = dashManifest.suggestedPresentationDelayMs;
                if (j7 == C.TIME_UNSET) {
                    j7 = 30000;
                }
                j2 = j7;
            }
            j7 = j6 - C.msToUs(j2);
            if (j7 < MIN_LIVE_DEFAULT_START_POSITION_US) {
                j7 = Math.min(MIN_LIVE_DEFAULT_START_POSITION_US, j6 / 2);
            }
            j3 = j7;
        } else {
            j3 = 0;
        }
        dashManifest = baseMediaSource.manifest;
        long usToMs = (dashManifest.availabilityStartTimeMs + dashManifest.getPeriod(0).startMs) + C.usToMs(j);
        dashManifest = baseMediaSource.manifest;
        refreshSourceInfo(new DashTimeline(dashManifest.availabilityStartTimeMs, usToMs, baseMediaSource.firstPeriodId, j, j6, j3, dashManifest, baseMediaSource.tag), baseMediaSource.manifest);
        if (!baseMediaSource.sideloadedManifest) {
            baseMediaSource.handler.removeCallbacks(baseMediaSource.simulateManifestRefreshRunnable);
            if (obj != null) {
                baseMediaSource.handler.postDelayed(baseMediaSource.simulateManifestRefreshRunnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            if (baseMediaSource.manifestLoadPending) {
                startLoadingManifest();
            } else if (z) {
                DashManifest dashManifest2 = baseMediaSource.manifest;
                if (dashManifest2.dynamic) {
                    long j8 = dashManifest2.minUpdatePeriodMs;
                    if (j8 != C.TIME_UNSET) {
                        if (j8 == 0) {
                            j8 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                        }
                        scheduleManifestRefresh(Math.max(0, (baseMediaSource.manifestLoadStartTimestampMs + j8) - SystemClock.elapsedRealtime()));
                    }
                }
            }
        }
    }

    private void scheduleManifestRefresh(long j) {
        this.handler.postDelayed(this.refreshManifestRunnable, j);
    }

    private void startLoadingManifest() {
        this.handler.removeCallbacks(this.refreshManifestRunnable);
        if (this.loader.isLoading()) {
            this.manifestLoadPending = true;
            return;
        }
        Uri uri;
        synchronized (this.manifestUriLock) {
            uri = this.manifestUri;
        }
        this.manifestLoadPending = false;
        startLoading(new ParsingLoadable(this.dataSource, uri, 4, this.manifestParser), this.manifestCallback, this.minLoadableRetryCount);
    }

    private long getManifestLoadRetryDelayMillis() {
        return (long) Math.min((this.staleManifestReloadAttempt - 1) * 1000, 5000);
    }

    private <T> void startLoading(ParsingLoadable<T> parsingLoadable, Loader$Callback<ParsingLoadable<T>> loader$Callback, int i) {
        this.manifestEventDispatcher.loadStarted(parsingLoadable.dataSpec, parsingLoadable.type, this.loader.startLoading(parsingLoadable, loader$Callback, i));
    }

    private long getNowUnixTimeUs() {
        if (this.elapsedRealtimeOffsetMs != 0) {
            return C.msToUs(SystemClock.elapsedRealtime() + this.elapsedRealtimeOffsetMs);
        }
        return C.msToUs(System.currentTimeMillis());
    }
}
