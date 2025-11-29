package com.brentvatne.exoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.media.AudioManager;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.brentvatne.react.R;
import com.brentvatne.receiver.AudioBecomingNoisyReceiver;
import com.brentvatne.receiver.BecomingNoisyListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MergingMediaSource;
import com.google.android.exoplayer2.source.SingleSampleMediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.dash.DefaultDashChunkSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.DefaultSsChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Util;
import com.slzhibo.library.utils.ConstantUtils;
import com.tomato.ijk.media.player.IjkMediaMeta;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kbuild.autoconf;

/* access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
public class ReactExoplayerView extends FrameLayout implements LifecycleEventListener, ExoPlayer.EventListener, BandwidthMeter.EventListener, BecomingNoisyListener, AudioManager.OnAudioFocusChangeListener, MetadataRenderer.Output {
    private static final DefaultBandwidthMeter BANDWIDTH_METER = new DefaultBandwidthMeter();
    private static final CookieManager DEFAULT_COOKIE_MANAGER = new CookieManager();
    private static final int REPORT_BANDWIDTH = 1;
    private static final int SHOW_PROGRESS = 1;
    private static final String TAG = "ReactExoplayerView";
    private final AudioBecomingNoisyReceiver audioBecomingNoisyReceiver;
    private final AudioManager audioManager;
    private String audioTrackType;
    private Dynamic audioTrackValue;
    private ReadableArray audioTracks;
    private float audioVolume = 1.0f;
    private int bufferForPlaybackAfterRebufferMs = 5000;
    private int bufferForPlaybackMs = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
    DataSource.Factory cachedDataSourceFactory = null;
    private boolean controls;
    private boolean disableFocus;
    private final VideoEventEmitter eventEmitter;
    private Player.EventListener eventListener;
    private ExoPlayerView exoPlayerView;
    private String extension;
    private boolean isBuffering;
    private boolean isFullscreen;
    private boolean isInBackground;
    private boolean isInited = false;
    private boolean isPaused;
    private long lastTimeStamp = 0;
    private long lastTotalRxBytes = 0;
    private boolean loadVideoStarted;
    private float mProgressUpdateInterval = 250.0f;
    private boolean mReportBandwidth = false;
    private Handler mainHandler;
    private int maxBitRate = 0;
    private int maxBufferMs = DefaultLoadControl.DEFAULT_MAX_BUFFER_MS;
    private DataSource.Factory mediaDataSourceFactory;
    private int minBufferMs = 15000;
    private int minLoadRetryCount = 3;
    private boolean muted = false;
    private boolean playInBackground = false;
    private View playPauseControlContainer;
    private SimpleExoPlayer player;
    private PlayerControlView playerControlView;
    private boolean playerNeedsSource;
    private boolean preventsDisplaySleepDuringVideoPlayback = true;
    private final Handler progressHandler = new Handler() {
        /* class com.brentvatne.exoplayer.ReactExoplayerView.AnonymousClass1 */

        public void handleMessage(Message message) {
            if (message.what == 1 && ReactExoplayerView.this.player != null && ReactExoplayerView.this.player.getPlaybackState() == 3 && ReactExoplayerView.this.player.getPlayWhenReady()) {
                ReactExoplayerView.this.eventEmitter.progressChanged((double) ReactExoplayerView.this.player.getCurrentPosition(), (double) ((((long) ReactExoplayerView.this.player.getBufferedPercentage()) * ReactExoplayerView.this.player.getDuration()) / 100), (double) ReactExoplayerView.this.player.getDuration());
                sendMessageDelayed(obtainMessage(1), (long) Math.round(ReactExoplayerView.this.mProgressUpdateInterval));
            }
        }
    };
    private float rate = 1.0f;
    private boolean repeat;
    private Map<String, String> requestHeaders;
    private long resumePosition;
    private int resumeWindow;
    private ScheduledExecutorService scheduledExecutorService = null;
    private long seekTime = C.TIME_UNSET;
    private Uri srcUri;
    TimerTask task = new TimerTask() {
        /* class com.brentvatne.exoplayer.ReactExoplayerView.AnonymousClass2 */

        public void run() {
            ReactExoplayerView.this.showNetSpeed();
        }
    };
    private String textTrackType;
    private Dynamic textTrackValue;
    private ReadableArray textTracks;
    private final ThemedReactContext themedReactContext;
    private DefaultTrackSelector trackSelector;
    private String videoTrackType;
    private Dynamic videoTrackValue;

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener
    public void onBandwidthSample(int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTimelineChanged(Timeline timeline, Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    static {
        DEFAULT_COOKIE_MANAGER.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
    }

    public ReactExoplayerView(ThemedReactContext themedReactContext2) {
        super(themedReactContext2);
        this.themedReactContext = themedReactContext2;
        this.eventEmitter = new VideoEventEmitter(themedReactContext2);
        createViews();
        this.audioManager = (AudioManager) themedReactContext2.getSystemService("audio");
        this.themedReactContext.addLifecycleEventListener(this);
        this.audioBecomingNoisyReceiver = new AudioBecomingNoisyReceiver(this.themedReactContext);
        initializePlayer();
    }

    public void setId(int i) {
        super.setId(i);
        this.eventEmitter.setViewId(i);
    }

    private void createViews() {
        clearResumePosition();
        this.mediaDataSourceFactory = buildDataSourceFactory(true);
        this.mainHandler = new Handler();
        CookieHandler cookieHandler = CookieHandler.getDefault();
        CookieManager cookieManager = DEFAULT_COOKIE_MANAGER;
        if (cookieHandler != cookieManager) {
            CookieHandler.setDefault(cookieManager);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.exoPlayerView = new ExoPlayerView(getContext());
        this.exoPlayerView.setLayoutParams(layoutParams);
        addView(this.exoPlayerView, 0, layoutParams);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        initializePlayer();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        if (!this.playInBackground || !this.isInBackground) {
            setPlayWhenReady(!this.isPaused);
        }
        this.isInBackground = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.isInBackground = true;
        if (!this.playInBackground) {
            setPlayWhenReady(false);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        stopPlayback();
    }

    public void cleanUpResources() {
        stopPlayback();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private long getTotalRxBytes() {
        if (TrafficStats.getUidRxBytes(this.themedReactContext.getApplicationInfo().uid) == -1) {
            return 0;
        }
        return TrafficStats.getTotalRxBytes() * 8;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showNetSpeed() {
        long totalRxBytes = getTotalRxBytes();
        long currentTimeMillis = System.currentTimeMillis();
        long j = ((totalRxBytes - this.lastTotalRxBytes) * 1000) / (currentTimeMillis - this.lastTimeStamp);
        this.lastTimeStamp = currentTimeMillis;
        this.lastTotalRxBytes = totalRxBytes;
        if (this.mReportBandwidth) {
            this.eventEmitter.bandwidthReport((double) j);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void togglePlayerControlVisibility() {
        if (this.player != null) {
            reLayout(this.playerControlView);
            if (this.playerControlView.isVisible()) {
                this.playerControlView.hide();
            } else {
                this.playerControlView.show();
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initializePlayerControl() {
        if (this.playerControlView == null) {
            this.playerControlView = new PlayerControlView(getContext());
        }
        this.playerControlView.setPlayer(this.player);
        this.playerControlView.show();
        this.playPauseControlContainer = this.playerControlView.findViewById(R.id.exo_play_pause_container);
        this.exoPlayerView.setOnClickListener(new View.OnClickListener() {
            /* class com.brentvatne.exoplayer.ReactExoplayerView.AnonymousClass3 */

            public void onClick(View view) {
                ReactExoplayerView.this.togglePlayerControlVisibility();
            }
        });
        this.eventListener = new Player.EventListener() {
            /* class com.brentvatne.exoplayer.ReactExoplayerView.AnonymousClass4 */

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onLoadingChanged(boolean z) {
                Player.EventListener.CC.$default$onLoadingChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
                Player.EventListener.CC.$default$onPlaybackParametersChanged(this, playbackParameters);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
                Player.EventListener.CC.$default$onPlayerError(this, exoPlaybackException);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onPositionDiscontinuity(int i) {
                Player.EventListener.CC.$default$onPositionDiscontinuity(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onRepeatModeChanged(int i) {
                Player.EventListener.CC.$default$onRepeatModeChanged(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onSeekProcessed() {
                Player.EventListener.CC.$default$onSeekProcessed(this);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
                Player.EventListener.CC.$default$onShuffleModeEnabledChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i) {
                Player.EventListener.CC.$default$onTimelineChanged(this, timeline, obj, i);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
                Player.EventListener.CC.$default$onTracksChanged(this, trackGroupArray, trackSelectionArray);
            }

            @Override // com.google.android.exoplayer2.Player.EventListener
            public void onPlayerStateChanged(boolean z, int i) {
                ReactExoplayerView reactExoplayerView = ReactExoplayerView.this;
                reactExoplayerView.reLayout(reactExoplayerView.playPauseControlContainer);
                ReactExoplayerView.this.player.removeListener(ReactExoplayerView.this.eventListener);
            }
        };
        this.player.addListener(this.eventListener);
    }

    private void addPlayerControl() {
        if (this.player != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            this.playerControlView.setLayoutParams(layoutParams);
            int indexOfChild = indexOfChild(this.playerControlView);
            if (indexOfChild != -1) {
                removeViewAt(indexOfChild);
            }
            addView(this.playerControlView, 1, layoutParams);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void reLayout(View view) {
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            view.layout(view.getLeft(), view.getTop(), view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private synchronized void initializePlayer() {
        if (!this.isInited || this.playerNeedsSource) {
            this.isInited = true;
            new Handler().postDelayed(new Runnable() {
                /* class com.brentvatne.exoplayer.ReactExoplayerView.AnonymousClass5 */

                public void run() {
                    if (ReactExoplayerView.this.player == null) {
                        ReactExoplayerView.this.trackSelector = new DefaultTrackSelector(new AdaptiveTrackSelection.Factory(ReactExoplayerView.BANDWIDTH_METER));
                        ReactExoplayerView.this.trackSelector.setParameters(ReactExoplayerView.this.trackSelector.buildUponParameters().setMaxVideoBitrate(ReactExoplayerView.this.maxBitRate == 0 ? Integer.MAX_VALUE : ReactExoplayerView.this.maxBitRate));
                        DefaultLoadControl defaultLoadControl = new DefaultLoadControl(new DefaultAllocator(true, 65536), ReactExoplayerView.this.minBufferMs, ReactExoplayerView.this.maxBufferMs, ReactExoplayerView.this.bufferForPlaybackMs, ReactExoplayerView.this.bufferForPlaybackAfterRebufferMs, -1, true);
                        ReactExoplayerView reactExoplayerView = ReactExoplayerView.this;
                        reactExoplayerView.player = ExoPlayerFactory.newSimpleInstance(reactExoplayerView.getContext(), ReactExoplayerView.this.trackSelector, defaultLoadControl);
                        ReactExoplayerView.this.player.addListener(this);
                        ReactExoplayerView.this.player.setMetadataOutput(this);
                        ReactExoplayerView.this.exoPlayerView.setPlayer(ReactExoplayerView.this.player);
                        ReactExoplayerView.this.audioBecomingNoisyReceiver.setListener(this);
                        ReactExoplayerView.BANDWIDTH_METER.addEventListener(new Handler(), this);
                        ReactExoplayerView reactExoplayerView2 = ReactExoplayerView.this;
                        reactExoplayerView2.setPlayWhenReady(!reactExoplayerView2.isPaused);
                        ReactExoplayerView.this.playerNeedsSource = true;
                        ReactExoplayerView.this.player.setPlaybackParameters(new PlaybackParameters(ReactExoplayerView.this.rate, 1.0f));
                    }
                    if (ReactExoplayerView.this.playerNeedsSource && ReactExoplayerView.this.srcUri != null) {
                        ArrayList buildTextSources = ReactExoplayerView.this.buildTextSources();
                        ReactExoplayerView reactExoplayerView3 = ReactExoplayerView.this;
                        MediaSource buildMediaSource = reactExoplayerView3.buildMediaSource(reactExoplayerView3.srcUri, ReactExoplayerView.this.extension);
                        if (buildTextSources.size() != 0) {
                            buildTextSources.add(0, buildMediaSource);
                            buildMediaSource = new MergingMediaSource((MediaSource[]) buildTextSources.toArray(new MediaSource[buildTextSources.size()]));
                        }
                        boolean z = ReactExoplayerView.this.resumeWindow != -1;
                        if (z) {
                            ReactExoplayerView.this.player.seekTo(ReactExoplayerView.this.resumeWindow, ReactExoplayerView.this.resumePosition);
                        }
                        ReactExoplayerView.this.player.prepare(buildMediaSource, !z, false);
                        ReactExoplayerView.this.playerNeedsSource = false;
                        ReactExoplayerView.this.eventEmitter.loadStart();
                        ReactExoplayerView.this.loadVideoStarted = true;
                    }
                    ReactExoplayerView reactExoplayerView4 = ReactExoplayerView.this;
                    reactExoplayerView4.lastTotalRxBytes = reactExoplayerView4.getTotalRxBytes();
                    ReactExoplayerView.this.lastTimeStamp = System.currentTimeMillis();
                    if (ReactExoplayerView.this.scheduledExecutorService == null) {
                        ReactExoplayerView.this.scheduledExecutorService = new ScheduledThreadPoolExecutor(1);
                        ReactExoplayerView.this.scheduledExecutorService.scheduleAtFixedRate(ReactExoplayerView.this.task, 1, 1, TimeUnit.SECONDS);
                    }
                    ReactExoplayerView.this.initializePlayerControl();
                    ReactExoplayerView reactExoplayerView5 = ReactExoplayerView.this;
                    reactExoplayerView5.setControls(reactExoplayerView5.controls);
                    ReactExoplayerView.this.applyModifiers();
                }
            }, 1);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private MediaSource buildMediaSource(Uri uri, String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = "." + str;
        } else {
            str2 = uri.getLastPathSegment();
        }
        int inferContentType = Util.inferContentType(str2);
        if (inferContentType == 0) {
            return new DashMediaSource(uri, buildDataSourceFactory(false), new DefaultDashChunkSource.Factory(this.mediaDataSourceFactory), this.minLoadRetryCount, 30000, this.mainHandler, null);
        }
        if (inferContentType == 1) {
            return new SsMediaSource(uri, buildDataSourceFactory(false), new DefaultSsChunkSource.Factory(this.mediaDataSourceFactory), this.minLoadRetryCount, 30000, this.mainHandler, null);
        }
        if (inferContentType == 2) {
            return new HlsMediaSource(uri, this.mediaDataSourceFactory, this.minLoadRetryCount, this.mainHandler, null);
        }
        if (inferContentType == 3) {
            return new ExtractorMediaSource(uri, this.mediaDataSourceFactory, new DefaultExtractorsFactory(), this.mainHandler, null);
        }
        throw new IllegalStateException("Unsupported type: " + inferContentType);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private ArrayList<MediaSource> buildTextSources() {
        ArrayList<MediaSource> arrayList = new ArrayList<>();
        if (this.textTracks == null) {
            return arrayList;
        }
        for (int i = 0; i < this.textTracks.size(); i++) {
            ReadableMap map = this.textTracks.getMap(i);
            String string = map.getString(IjkMediaMeta.IJKM_KEY_LANGUAGE);
            MediaSource buildTextSource = buildTextSource(map.hasKey("title") ? map.getString("title") : string + ConstantUtils.PLACEHOLDER_STR_ONE + i, Uri.parse(map.getString("uri")), map.getString("type"), string);
            if (buildTextSource != null) {
                arrayList.add(buildTextSource);
            }
        }
        return arrayList;
    }

    private MediaSource buildTextSource(String str, Uri uri, String str2, String str3) {
        return new SingleSampleMediaSource(uri, this.mediaDataSourceFactory, Format.createTextSampleFormat(str, str2, -1, str3), C.TIME_UNSET);
    }

    private synchronized void releasePlayer() {
        if (this.player != null) {
            updateResumePosition();
            this.player.release();
            this.player.setMetadataOutput(null);
            this.trackSelector = null;
            this.player = null;
        }
        this.progressHandler.removeMessages(1);
        this.themedReactContext.removeLifecycleEventListener(this);
        this.audioBecomingNoisyReceiver.removeListener();
        BANDWIDTH_METER.removeEventListener(this);
        this.isInited = false;
    }

    private boolean requestAudioFocus() {
        if (this.disableFocus || this.srcUri == null || this.audioManager.requestAudioFocus(this, 3, 1) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setPlayWhenReady(boolean z) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            if (!z) {
                simpleExoPlayer.setPlayWhenReady(false);
            } else if (requestAudioFocus()) {
                this.player.setPlayWhenReady(true);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        if (r0 != 4) goto L_0x0028;
     */
    private void startPlayback() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            int playbackState = simpleExoPlayer.getPlaybackState();
            if (playbackState != 1) {
                if (playbackState == 2 || playbackState == 3) {
                    if (!this.player.getPlayWhenReady()) {
                        setPlayWhenReady(true);
                    }
                }
            }
            initializePlayer();
        } else {
            initializePlayer();
        }
        if (!this.disableFocus) {
            setKeepScreenOn(this.preventsDisplaySleepDuringVideoPlayback);
        }
    }

    private void pausePlayback() {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null && simpleExoPlayer.getPlayWhenReady()) {
            setPlayWhenReady(false);
        }
        setKeepScreenOn(false);
    }

    private void stopPlayback() {
        onStopPlayback();
        releasePlayer();
    }

    private void onStopPlayback() {
        if (this.isFullscreen) {
            setFullscreen(false);
        }
        setKeepScreenOn(false);
        this.audioManager.abandonAudioFocus(this);
    }

    private void updateResumePosition() {
        this.resumeWindow = this.player.getCurrentWindowIndex();
        this.resumePosition = this.player.isCurrentWindowSeekable() ? Math.max(0L, this.player.getCurrentPosition()) : C.TIME_UNSET;
    }

    private void clearResumePosition() {
        this.resumeWindow = -1;
        this.resumePosition = C.TIME_UNSET;
    }

    private DataSource.Factory buildDataSourceFactory(boolean z) {
        return DataSourceUtil.getDefaultDataSourceFactory(this.themedReactContext, z ? BANDWIDTH_METER : null, this.requestHeaders);
    }

    private DataSource.Factory buildCacheDataSourceFactory() {
        if (this.cachedDataSourceFactory == null) {
            this.cachedDataSourceFactory = new MyCacheDataSourceFactory(DataSourceUtil.getSimpleCache(this.themedReactContext), buildDataSourceFactory(true));
        }
        return this.cachedDataSourceFactory;
    }

    public void onAudioFocusChange(int i) {
        if (i == -1) {
            this.eventEmitter.audioFocusChanged(false);
        } else if (i == 1) {
            this.eventEmitter.audioFocusChanged(true);
        }
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer == null) {
            return;
        }
        if (i == -3) {
            if (!this.muted) {
                simpleExoPlayer.setVolume(this.audioVolume * 0.8f);
            }
        } else if (i == 1 && !this.muted) {
            simpleExoPlayer.setVolume(this.audioVolume * 1.0f);
        }
    }

    @Override // com.brentvatne.receiver.BecomingNoisyListener
    public void onAudioBecomingNoisy() {
        this.eventEmitter.audioBecomingNoisy();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean z, int i) {
        String str;
        String str2 = "onStateChanged: playWhenReady=" + z + ", playbackState=";
        if (i == 1) {
            str = str2 + "idle";
            this.eventEmitter.idle();
        } else if (i == 2) {
            str = str2 + "buffering";
            onBuffering(true);
            setKeepScreenOn(this.preventsDisplaySleepDuringVideoPlayback);
        } else if (i == 3) {
            str = str2 + "ready";
            this.eventEmitter.ready();
            onBuffering(false);
            startProgressHandler();
            videoLoaded();
            PlayerControlView playerControlView2 = this.playerControlView;
            if (playerControlView2 != null) {
                playerControlView2.show();
            }
            setKeepScreenOn(this.preventsDisplaySleepDuringVideoPlayback);
        } else if (i != 4) {
            str = str2 + "unknown";
        } else {
            str = str2 + "ended";
            this.eventEmitter.end();
            onStopPlayback();
        }
        Log.d(TAG, str);
    }

    private void startProgressHandler() {
        this.progressHandler.sendEmptyMessage(1);
    }

    private void videoLoaded() {
        if (this.loadVideoStarted) {
            this.loadVideoStarted = false;
            setSelectedAudioTrack(this.audioTrackType, this.audioTrackValue);
            setSelectedVideoTrack(this.videoTrackType, this.videoTrackValue);
            setSelectedTextTrack(this.textTrackType, this.textTrackValue);
            Format videoFormat = this.player.getVideoFormat();
            this.eventEmitter.load((double) this.player.getDuration(), (double) this.player.getCurrentPosition(), videoFormat != null ? videoFormat.width : 0, videoFormat != null ? videoFormat.height : 0, getAudioTrackInfo(), getTextTrackInfo(), getVideoTrackInfo());
        }
    }

    private WritableArray getAudioTrackInfo() {
        WritableArray createArray = Arguments.createArray();
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
        int trackRendererIndex = getTrackRendererIndex(1);
        if (!(currentMappedTrackInfo == null || trackRendererIndex == -1)) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(trackRendererIndex);
            for (int i = 0; i < trackGroups.length; i++) {
                Format format = trackGroups.get(i).getFormat(0);
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("index", i);
                String str = "";
                createMap.putString("title", format.id != null ? format.id : str);
                createMap.putString("type", format.sampleMimeType);
                createMap.putString(IjkMediaMeta.IJKM_KEY_LANGUAGE, format.language != null ? format.language : str);
                if (format.bitrate != -1) {
                    str = String.format(Locale.US, "%.2fMbps", Float.valueOf(((float) format.bitrate) / 1000000.0f));
                }
                createMap.putString(IjkMediaMeta.IJKM_KEY_BITRATE, str);
                createArray.pushMap(createMap);
            }
        }
        return createArray;
    }

    private WritableArray getVideoTrackInfo() {
        WritableArray createArray = Arguments.createArray();
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
        int trackRendererIndex = getTrackRendererIndex(2);
        if (!(currentMappedTrackInfo == null || trackRendererIndex == -1)) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(trackRendererIndex);
            for (int i = 0; i < trackGroups.length; i++) {
                TrackGroup trackGroup = trackGroups.get(i);
                for (int i2 = 0; i2 < trackGroup.length; i2++) {
                    Format format = trackGroup.getFormat(i2);
                    WritableMap createMap = Arguments.createMap();
                    createMap.putInt("width", format.width == -1 ? 0 : format.width);
                    createMap.putInt("height", format.height == -1 ? 0 : format.height);
                    createMap.putInt(IjkMediaMeta.IJKM_KEY_BITRATE, format.bitrate == -1 ? 0 : format.bitrate);
                    createMap.putString("codecs", format.codecs != null ? format.codecs : "");
                    createMap.putString("trackId", format.id == null ? String.valueOf(i2) : format.id);
                    createArray.pushMap(createMap);
                }
            }
        }
        return createArray;
    }

    private WritableArray getTextTrackInfo() {
        WritableArray createArray = Arguments.createArray();
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
        int trackRendererIndex = getTrackRendererIndex(3);
        if (!(currentMappedTrackInfo == null || trackRendererIndex == -1)) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(trackRendererIndex);
            for (int i = 0; i < trackGroups.length; i++) {
                Format format = trackGroups.get(i).getFormat(0);
                WritableMap createMap = Arguments.createMap();
                createMap.putInt("index", i);
                String str = "";
                createMap.putString("title", format.id != null ? format.id : str);
                createMap.putString("type", format.sampleMimeType);
                if (format.language != null) {
                    str = format.language;
                }
                createMap.putString(IjkMediaMeta.IJKM_KEY_LANGUAGE, str);
                createArray.pushMap(createMap);
            }
        }
        return createArray;
    }

    private void onBuffering(boolean z) {
        if (this.isBuffering != z) {
            this.isBuffering = z;
            if (z) {
                this.eventEmitter.buffering(true);
            } else {
                this.eventEmitter.buffering(false);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int i) {
        if (this.playerNeedsSource) {
            updateResumePosition();
        }
        if (i == 0 && this.player.getRepeatMode() == 1) {
            this.eventEmitter.end();
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onSeekProcessed() {
        this.eventEmitter.seek(this.player.getCurrentPosition(), this.seekTime);
        this.seekTime = C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.eventEmitter.playbackRateChange(playbackParameters.speed);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008a  */
    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        IOException iOException;
        String str;
        String str2 = null;
        if (exoPlaybackException.type == 1) {
            Exception rendererException = exoPlaybackException.getRendererException();
            if (rendererException instanceof MediaCodecRenderer.DecoderInitializationException) {
                MediaCodecRenderer.DecoderInitializationException decoderInitializationException = (MediaCodecRenderer.DecoderInitializationException) rendererException;
                if (decoderInitializationException.decoderName != null) {
                    str = getResources().getString(R.string.error_instantiating_decoder, decoderInitializationException.decoderName);
                } else if (decoderInitializationException.getCause() instanceof MediaCodecUtil.DecoderQueryException) {
                    str = getResources().getString(R.string.error_querying_decoders);
                } else if (decoderInitializationException.secureDecoderRequired) {
                    str = getResources().getString(R.string.error_no_secure_decoder, decoderInitializationException.mimeType);
                } else {
                    str = getResources().getString(R.string.error_no_decoder, decoderInitializationException.mimeType);
                }
                str2 = str;
            }
        } else if (exoPlaybackException.type == 0) {
            iOException = exoPlaybackException.getSourceException();
            str2 = getResources().getString(R.string.unrecognized_media_format);
            if (str2 != null) {
                this.eventEmitter.error(str2, iOException);
            }
            this.playerNeedsSource = true;
            if (!isBehindLiveWindow(exoPlaybackException)) {
                clearResumePosition();
                initializePlayer();
                return;
            }
            updateResumePosition();
            return;
        }
        iOException = exoPlaybackException;
        if (str2 != null) {
        }
        this.playerNeedsSource = true;
        if (!isBehindLiveWindow(exoPlaybackException)) {
        }
    }

    private static boolean isBehindLiveWindow(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.type != 0) {
            return false;
        }
        for (Throwable sourceException = exoPlaybackException.getSourceException(); sourceException != null; sourceException = sourceException.getCause()) {
            if (sourceException instanceof BehindLiveWindowException) {
                return true;
            }
        }
        return false;
    }

    public int getTrackRendererIndex(int i) {
        int rendererCount = this.player.getRendererCount();
        for (int i2 = 0; i2 < rendererCount; i2++) {
            if (this.player.getRendererType(i2) == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public void onMetadata(Metadata metadata) {
        this.eventEmitter.timedMetadata(metadata);
    }

    public void setSrc(Uri uri, String str, Map<String, String> map, boolean z) {
        if (uri != null) {
            boolean z2 = this.srcUri == null;
            boolean equals = uri.equals(this.srcUri);
            this.srcUri = uri;
            this.extension = str;
            this.requestHeaders = map;
            this.mediaDataSourceFactory = z ? buildCacheDataSourceFactory() : DataSourceUtil.getDefaultDataSourceFactory(this.themedReactContext, BANDWIDTH_METER, this.requestHeaders);
            if (!z2 && !equals) {
                reloadSource();
            }
        }
    }

    public void setProgressUpdateInterval(float f) {
        this.mProgressUpdateInterval = f;
    }

    public void setReportBandwidth(boolean z) {
        this.mReportBandwidth = z;
    }

    public void setRawSrc(Uri uri, String str) {
        if (uri != null) {
            boolean z = this.srcUri == null;
            boolean equals = uri.equals(this.srcUri);
            this.srcUri = uri;
            this.extension = str;
            this.mediaDataSourceFactory = buildDataSourceFactory(true);
            if (!z && !equals) {
                reloadSource();
            }
        }
    }

    public void setTextTracks(ReadableArray readableArray) {
        this.textTracks = readableArray;
        reloadSource();
    }

    private void reloadSource() {
        this.playerNeedsSource = true;
        initializePlayer();
    }

    public void setResizeModeModifier(int i) {
        this.exoPlayerView.setResizeMode(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void applyModifiers() {
        setRepeatModifier(this.repeat);
        setMutedModifier(this.muted);
    }

    public void setRepeatModifier(boolean z) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            if (z) {
                simpleExoPlayer.setRepeatMode(1);
            } else {
                simpleExoPlayer.setRepeatMode(0);
            }
        }
        this.repeat = z;
    }

    public void setPreventsDisplaySleepDuringVideoPlayback(boolean z) {
        this.preventsDisplaySleepDuringVideoPlayback = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:75:0x011e A[LOOP:4: B:73:0x011a->B:75:0x011e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x012c  */
    public void setSelectedTrack(int i, String str, Dynamic dynamic) {
        int trackRendererIndex;
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
        int i2;
        TrackGroup trackGroup;
        int i3;
        if (this.player != null && (trackRendererIndex = getTrackRendererIndex(i)) != -1 && (currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo()) != null) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(trackRendererIndex);
            int[] iArr = {0};
            if (TextUtils.isEmpty(str)) {
                str = autoconf.CONFIG_BUILD_CONFIG_NAME;
            }
            DefaultTrackSelector.Parameters build = this.trackSelector.getParameters().buildUpon().setRendererDisabled(trackRendererIndex, true).build();
            if (str.equals("disabled")) {
                this.trackSelector.setParameters(build);
                return;
            }
            if (str.equals(IjkMediaMeta.IJKM_KEY_LANGUAGE)) {
                i2 = 0;
                while (true) {
                    if (i2 >= trackGroups.length) {
                        break;
                    }
                    Format format = trackGroups.get(i2).getFormat(0);
                    if (format.language != null && format.language.equals(dynamic.asString())) {
                        break;
                    }
                    i2++;
                }
                if (i2 == -1 && i == 2 && trackGroups.length != 0) {
                    trackGroup = trackGroups.get(0);
                    iArr = new int[trackGroup.length];
                    for (i3 = 0; i3 < trackGroup.length; i3++) {
                        iArr[i3] = i3;
                    }
                    i2 = 0;
                }
                if (i2 != -1) {
                    this.trackSelector.setParameters(build);
                    return;
                } else {
                    this.trackSelector.setParameters(this.trackSelector.getParameters().buildUpon().setRendererDisabled(trackRendererIndex, false).setSelectionOverride(trackRendererIndex, trackGroups, new DefaultTrackSelector.SelectionOverride(i2, iArr)).build());
                    return;
                }
            } else if (str.equals("title")) {
                i2 = 0;
                while (true) {
                    if (i2 >= trackGroups.length) {
                        break;
                    }
                    Format format2 = trackGroups.get(i2).getFormat(0);
                    if (format2.id != null && format2.id.equals(dynamic.asString())) {
                        break;
                    }
                    i2++;
                }
            } else if (!str.equals("index")) {
                if (str.equals("resolution")) {
                    int asInt = dynamic.asInt();
                    int i4 = -1;
                    for (int i5 = 0; i5 < trackGroups.length; i5++) {
                        TrackGroup trackGroup2 = trackGroups.get(i5);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= trackGroup2.length) {
                                break;
                            } else if (trackGroup2.getFormat(i6).height == asInt) {
                                iArr[0] = i6;
                                i4 = i5;
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                    i2 = i4;
                } else if (trackRendererIndex == 3 && Util.SDK_INT > 18) {
                    CaptioningManager captioningManager = (CaptioningManager) this.themedReactContext.getSystemService("captioning");
                    if (captioningManager != null && captioningManager.isEnabled()) {
                        i2 = getGroupIndexForDefaultLocale(trackGroups);
                    }
                } else if (trackRendererIndex == 1) {
                    i2 = getGroupIndexForDefaultLocale(trackGroups);
                }
                trackGroup = trackGroups.get(0);
                iArr = new int[trackGroup.length];
                while (i3 < trackGroup.length) {
                }
                i2 = 0;
                if (i2 != -1) {
                }
            } else if (dynamic.asInt() < trackGroups.length) {
                i2 = dynamic.asInt();
                trackGroup = trackGroups.get(0);
                iArr = new int[trackGroup.length];
                while (i3 < trackGroup.length) {
                }
                i2 = 0;
                if (i2 != -1) {
                }
            }
            i2 = -1;
            trackGroup = trackGroups.get(0);
            iArr = new int[trackGroup.length];
            while (i3 < trackGroup.length) {
            }
            i2 = 0;
            if (i2 != -1) {
            }
        }
    }

    private int getGroupIndexForDefaultLocale(TrackGroupArray trackGroupArray) {
        if (trackGroupArray.length == 0) {
            return -1;
        }
        String language = Locale.getDefault().getLanguage();
        String iSO3Language = Locale.getDefault().getISO3Language();
        for (int i = 0; i < trackGroupArray.length; i++) {
            String str = trackGroupArray.get(i).getFormat(0).language;
            if (str != null && (str.equals(language) || str.equals(iSO3Language))) {
                return i;
            }
        }
        return 0;
    }

    public void setSelectedVideoTrack(String str, Dynamic dynamic) {
        this.videoTrackType = str;
        this.videoTrackValue = dynamic;
        setSelectedTrack(2, this.videoTrackType, this.videoTrackValue);
    }

    public void setSelectedAudioTrack(String str, Dynamic dynamic) {
        this.audioTrackType = str;
        this.audioTrackValue = dynamic;
        setSelectedTrack(1, this.audioTrackType, this.audioTrackValue);
    }

    public void setSelectedTextTrack(String str, Dynamic dynamic) {
        this.textTrackType = str;
        this.textTrackValue = dynamic;
        setSelectedTrack(3, this.textTrackType, this.textTrackValue);
    }

    public void setPausedModifier(boolean z) {
        this.isPaused = z;
        if (this.player == null) {
            return;
        }
        if (!z) {
            startPlayback();
        } else {
            pausePlayback();
        }
    }

    public void setMutedModifier(boolean z) {
        this.muted = z;
        this.audioVolume = z ? 0.0f : 1.0f;
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setVolume(this.audioVolume);
        }
    }

    public void setVolumeModifier(float f) {
        this.audioVolume = f;
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setVolume(this.audioVolume);
        }
    }

    public void seekTo(long j) {
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            this.seekTime = j;
            simpleExoPlayer.seekTo(j);
        }
    }

    public void setRateModifier(float f) {
        this.rate = f;
        if (this.player != null) {
            this.player.setPlaybackParameters(new PlaybackParameters(this.rate, 1.0f));
        }
    }

    public void setMaxBitRateModifier(int i) {
        this.maxBitRate = i;
        if (this.player != null) {
            DefaultTrackSelector defaultTrackSelector = this.trackSelector;
            DefaultTrackSelector.ParametersBuilder buildUponParameters = defaultTrackSelector.buildUponParameters();
            int i2 = this.maxBitRate;
            if (i2 == 0) {
                i2 = Integer.MAX_VALUE;
            }
            defaultTrackSelector.setParameters(buildUponParameters.setMaxVideoBitrate(i2));
        }
    }

    public void setMinLoadRetryCountModifier(int i) {
        this.minLoadRetryCount = i;
        releasePlayer();
        initializePlayer();
    }

    public void setPlayInBackground(boolean z) {
        this.playInBackground = z;
    }

    public void setDisableFocus(boolean z) {
        this.disableFocus = z;
    }

    public void setFullscreen(boolean z) {
        if (z != this.isFullscreen) {
            this.isFullscreen = z;
            Activity currentActivity = this.themedReactContext.getCurrentActivity();
            if (currentActivity != null) {
                View decorView = currentActivity.getWindow().getDecorView();
                if (this.isFullscreen) {
                    int i = Util.SDK_INT >= 19 ? 4102 : 6;
                    this.eventEmitter.fullscreenWillPresent();
                    decorView.setSystemUiVisibility(i);
                    this.eventEmitter.fullscreenDidPresent();
                    return;
                }
                this.eventEmitter.fullscreenWillDismiss();
                decorView.setSystemUiVisibility(0);
                this.eventEmitter.fullscreenDidDismiss();
            }
        }
    }

    public void setUseTextureView(boolean z) {
        this.exoPlayerView.setUseTextureView(z);
    }

    public void setHideShutterView(boolean z) {
        this.exoPlayerView.setHideShutterView(z);
    }

    public void setBufferConfig(int i, int i2, int i3, int i4) {
        this.minBufferMs = i;
        this.maxBufferMs = i2;
        this.bufferForPlaybackMs = i3;
        this.bufferForPlaybackAfterRebufferMs = i4;
        releasePlayer();
        initializePlayer();
    }

    public void setControls(boolean z) {
        this.controls = z;
        if (this.player != null && this.exoPlayerView != null) {
            if (z) {
                addPlayerControl();
                return;
            }
            int indexOfChild = indexOfChild(this.playerControlView);
            if (indexOfChild != -1) {
                removeViewAt(indexOfChild);
            }
        }
    }
}
