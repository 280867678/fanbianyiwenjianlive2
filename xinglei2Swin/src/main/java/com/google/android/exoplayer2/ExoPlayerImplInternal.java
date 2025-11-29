package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Handler.Callback;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlayerMessage.Sender;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSource.SourceInfoRefreshListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

final class ExoPlayerImplInternal implements Callback, MediaPeriod.Callback, InvalidationListener, SourceInfoRefreshListener, DefaultMediaClock$PlaybackParameterListener, Sender {
    private static final int IDLE_INTERVAL_MS = 1000;
    private static final int MSG_DO_SOME_WORK = 2;
    public static final int MSG_ERROR = 2;
    private static final int MSG_PERIOD_PREPARED = 9;
    public static final int MSG_PLAYBACK_INFO_CHANGED = 0;
    public static final int MSG_PLAYBACK_PARAMETERS_CHANGED = 1;
    private static final int MSG_PREPARE = 0;
    private static final int MSG_REFRESH_SOURCE_INFO = 8;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 14;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_REPEAT_MODE = 12;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 13;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 10;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 11;
    private static final int PREPARING_SOURCE_INTERVAL_MS = 10;
    private static final int RENDERING_INTERVAL_MS = 10;
    private static final String TAG = "ExoPlayerImplInternal";
    private final long backBufferDurationUs;
    private final Clock clock;
    private final TrackSelectorResult emptyTrackSelectorResult;
    private Renderer[] enabledRenderers;
    private final Handler eventHandler;
    private final HandlerWrapper handler;
    private final HandlerThread internalPlaybackThread;
    private final LoadControl loadControl;
    private final DefaultMediaClock mediaClock;
    private MediaSource mediaSource;
    private int nextPendingMessageIndex;
    private ExoPlayerImplInternal$SeekPosition pendingInitialSeekPosition;
    private final ArrayList<ExoPlayerImplInternal$PendingMessageInfo> pendingMessages;
    private int pendingPrepareCount;
    private final Period period;
    private boolean playWhenReady;
    private PlaybackInfo playbackInfo;
    private final ExoPlayerImplInternal$PlaybackInfoUpdate playbackInfoUpdate;
    private final ExoPlayer player;
    private final MediaPeriodQueue queue = new MediaPeriodQueue();
    private boolean rebuffering;
    private boolean released;
    private final RendererCapabilities[] rendererCapabilities;
    private long rendererPositionUs;
    private final Renderer[] renderers;
    private int repeatMode;
    private final boolean retainBackBufferFromKeyframe;
    private SeekParameters seekParameters;
    private boolean shuffleModeEnabled;
    private final TrackSelector trackSelector;
    private final Window window;

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, boolean z, int i, boolean z2, Handler handler, ExoPlayer exoPlayer, Clock clock) {
        Renderer[] rendererArr2 = rendererArr;
        TrackSelector trackSelector2 = trackSelector;
        Clock clock2 = clock;
        this.renderers = rendererArr2;
        this.trackSelector = trackSelector2;
        this.emptyTrackSelectorResult = trackSelectorResult;
        this.loadControl = loadControl;
        this.playWhenReady = z;
        this.repeatMode = i;
        this.shuffleModeEnabled = z2;
        this.eventHandler = handler;
        this.player = exoPlayer;
        this.clock = clock2;
        this.backBufferDurationUs = loadControl.getBackBufferDurationUs();
        this.retainBackBufferFromKeyframe = loadControl.retainBackBufferFromKeyframe();
        this.seekParameters = SeekParameters.DEFAULT;
        this.playbackInfo = new PlaybackInfo(Timeline.EMPTY, -9223372036854775807L, TrackGroupArray.EMPTY, trackSelectorResult);
        this.playbackInfoUpdate = new ExoPlayerImplInternal$PlaybackInfoUpdate(null);
        this.rendererCapabilities = new RendererCapabilities[rendererArr2.length];
        for (int i2 = 0; i2 < rendererArr2.length; i2++) {
            rendererArr2[i2].setIndex(i2);
            r0.rendererCapabilities[i2] = rendererArr2[i2].getCapabilities();
        }
        r0.mediaClock = new DefaultMediaClock(this, clock2);
        r0.pendingMessages = new ArrayList();
        r0.enabledRenderers = new Renderer[0];
        r0.window = new Window();
        r0.period = new Period();
        trackSelector.init(this);
        r0.internalPlaybackThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        r0.internalPlaybackThread.start();
        r0.handler = clock2.createHandler(r0.internalPlaybackThread.getLooper(), this);
    }

    public void prepare(MediaSource mediaSource, boolean z, boolean z2) {
        this.handler.obtainMessage(0, z, z2, mediaSource).sendToTarget();
    }

    public void setPlayWhenReady(boolean z) {
        this.handler.obtainMessage(1, z, 0).sendToTarget();
    }

    public void setRepeatMode(int i) {
        this.handler.obtainMessage(12, i, 0).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z) {
        this.handler.obtainMessage(13, z, 0).sendToTarget();
    }

    public void seekTo(Timeline timeline, int i, long j) {
        this.handler.obtainMessage(3, new ExoPlayerImplInternal$SeekPosition(timeline, i, j)).sendToTarget();
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.handler.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public void setSeekParameters(SeekParameters seekParameters) {
        this.handler.obtainMessage(5, seekParameters).sendToTarget();
    }

    public void stop(boolean z) {
        this.handler.obtainMessage(6, z, 0).sendToTarget();
    }

    public synchronized void sendMessage(PlayerMessage playerMessage) {
        if (this.released) {
            Log.w(TAG, "Ignoring messages sent after release.");
            playerMessage.markAsProcessed(false);
            return;
        }
        this.handler.obtainMessage(14, playerMessage).sendToTarget();
    }

    public synchronized void release() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        monitor-enter(r2);
        r0 = r2.released;	 Catch:{ all -> 0x0023 }
        if (r0 == 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r2);
        return;
    L_0x0007:
        r0 = r2.handler;	 Catch:{ all -> 0x0023 }
        r1 = 7;	 Catch:{ all -> 0x0023 }
        r0.sendEmptyMessage(r1);	 Catch:{ all -> 0x0023 }
        r0 = 0;	 Catch:{ all -> 0x0023 }
    L_0x000e:
        r1 = r2.released;	 Catch:{ all -> 0x0023 }
        if (r1 != 0) goto L_0x0018;
    L_0x0012:
        r2.wait();	 Catch:{ InterruptedException -> 0x0016 }
        goto L_0x000e;
    L_0x0016:
        r0 = 1;
        goto L_0x000e;
    L_0x0018:
        if (r0 == 0) goto L_0x0021;
    L_0x001a:
        r0 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0023 }
        r0.interrupt();	 Catch:{ all -> 0x0023 }
    L_0x0021:
        monitor-exit(r2);
        return;
    L_0x0023:
        r0 = move-exception;
        monitor-exit(r2);
        goto L_0x0027;
    L_0x0026:
        throw r0;
    L_0x0027:
        goto L_0x0026;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.release():void");
    }

    public Looper getPlaybackLooper() {
        return this.internalPlaybackThread.getLooper();
    }

    public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline, Object obj) {
        this.handler.obtainMessage(8, new ExoPlayerImplInternal$MediaSourceRefreshInfo(mediaSource, timeline, obj)).sendToTarget();
    }

    public void onPrepared(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(9, mediaPeriod).sendToTarget();
    }

    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(10, mediaPeriod).sendToTarget();
    }

    public void onTrackSelectionsInvalidated() {
        this.handler.sendEmptyMessage(11);
    }

    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.eventHandler.obtainMessage(1, playbackParameters).sendToTarget();
        updateTrackSelectionPlaybackSpeed(playbackParameters.speed);
    }

    public boolean handleMessage(Message message) {
        String str = TAG;
        try {
            switch (message.what) {
                case 0:
                    prepareInternal((MediaSource) message.obj, message.arg1 != 0, message.arg2 != null ? true : null);
                    break;
                case 1:
                    setPlayWhenReadyInternal(message.arg1 != null ? true : null);
                    break;
                case 2:
                    doSomeWork();
                    break;
                case 3:
                    seekToInternal((ExoPlayerImplInternal$SeekPosition) message.obj);
                    break;
                case 4:
                    setPlaybackParametersInternal((PlaybackParameters) message.obj);
                    break;
                case 5:
                    setSeekParametersInternal((SeekParameters) message.obj);
                    break;
                case 6:
                    stopInternal(message.arg1 != null ? true : null, true);
                    break;
                case 7:
                    releaseInternal();
                    return true;
                case 8:
                    handleSourceInfoRefreshed((ExoPlayerImplInternal$MediaSourceRefreshInfo) message.obj);
                    break;
                case 9:
                    handlePeriodPrepared((MediaPeriod) message.obj);
                    break;
                case 10:
                    handleContinueLoadingRequested((MediaPeriod) message.obj);
                    break;
                case 11:
                    reselectTracksInternal();
                    break;
                case 12:
                    setRepeatModeInternal(message.arg1);
                    break;
                case 13:
                    setShuffleModeEnabledInternal(message.arg1 != null ? true : null);
                    break;
                case 14:
                    sendMessageInternal((PlayerMessage) message.obj);
                    break;
                case 15:
                    sendMessageToTargetThread((PlayerMessage) message.obj);
                    break;
                default:
                    return false;
            }
            maybeNotifyPlaybackInfoChanged();
        } catch (Message message2) {
            Log.e(str, "Playback error.", message2);
            stopInternal(false, false);
            this.eventHandler.obtainMessage(2, message2).sendToTarget();
            maybeNotifyPlaybackInfoChanged();
        } catch (Message message22) {
            Log.e(str, "Source error.", message22);
            stopInternal(false, false);
            this.eventHandler.obtainMessage(2, ExoPlaybackException.createForSource(message22)).sendToTarget();
            maybeNotifyPlaybackInfoChanged();
        } catch (Message message222) {
            Log.e(str, "Internal runtime error.", message222);
            stopInternal(false, false);
            this.eventHandler.obtainMessage(2, ExoPlaybackException.createForUnexpected(message222)).sendToTarget();
            maybeNotifyPlaybackInfoChanged();
        }
        return true;
    }

    private void setState(int i) {
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playbackState != i) {
            this.playbackInfo = playbackInfo.copyWithPlaybackState(i);
        }
    }

    private void setIsLoading(boolean z) {
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.isLoading != z) {
            this.playbackInfo = playbackInfo.copyWithIsLoading(z);
        }
    }

    private void maybeNotifyPlaybackInfoChanged() {
        if (this.playbackInfoUpdate.hasPendingUpdate(this.playbackInfo)) {
            this.eventHandler.obtainMessage(0, ExoPlayerImplInternal$PlaybackInfoUpdate.access$100(this.playbackInfoUpdate), ExoPlayerImplInternal$PlaybackInfoUpdate.access$200(this.playbackInfoUpdate) ? ExoPlayerImplInternal$PlaybackInfoUpdate.access$300(this.playbackInfoUpdate) : -1, this.playbackInfo).sendToTarget();
            this.playbackInfoUpdate.reset(this.playbackInfo);
        }
    }

    private void prepareInternal(MediaSource mediaSource, boolean z, boolean z2) {
        this.pendingPrepareCount++;
        resetInternal(true, z, z2);
        this.loadControl.onPrepared();
        this.mediaSource = mediaSource;
        setState(2);
        mediaSource.prepareSource(this.player, true, this);
        this.handler.sendEmptyMessage(2);
    }

    private void setPlayWhenReadyInternal(boolean z) throws ExoPlaybackException {
        this.rebuffering = false;
        this.playWhenReady = z;
        if (z) {
            z = this.playbackInfo.playbackState;
            if (z) {
                startRenderers();
                this.handler.sendEmptyMessage(2);
                return;
            } else if (z) {
                this.handler.sendEmptyMessage(2);
                return;
            } else {
                return;
            }
        }
        stopRenderers();
        updatePlaybackPositions();
    }

    private void setRepeatModeInternal(int i) throws ExoPlaybackException {
        this.repeatMode = i;
        if (this.queue.updateRepeatMode(i) == 0) {
            seekToCurrentPosition(1);
        }
    }

    private void setShuffleModeEnabledInternal(boolean z) throws ExoPlaybackException {
        this.shuffleModeEnabled = z;
        if (!this.queue.updateShuffleModeEnabled(z)) {
            seekToCurrentPosition(true);
        }
    }

    private void seekToCurrentPosition(boolean z) throws ExoPlaybackException {
        MediaPeriodId mediaPeriodId = this.queue.getPlayingPeriod().info.id;
        long seekToPeriodPosition = seekToPeriodPosition(mediaPeriodId, this.playbackInfo.positionUs, true);
        if (seekToPeriodPosition != this.playbackInfo.positionUs) {
            PlaybackInfo playbackInfo = this.playbackInfo;
            this.playbackInfo = playbackInfo.fromNewPosition(mediaPeriodId, seekToPeriodPosition, playbackInfo.contentPositionUs);
            if (z) {
                this.playbackInfoUpdate.setPositionDiscontinuity(4);
            }
        }
    }

    private void startRenderers() throws ExoPlaybackException {
        int i = 0;
        this.rebuffering = false;
        this.mediaClock.start();
        Renderer[] rendererArr = this.enabledRenderers;
        int length = rendererArr.length;
        while (i < length) {
            rendererArr[i].start();
            i++;
        }
    }

    private void stopRenderers() throws ExoPlaybackException {
        this.mediaClock.stop();
        for (Renderer ensureStopped : this.enabledRenderers) {
            ensureStopped(ensureStopped);
        }
    }

    private void updatePlaybackPositions() throws ExoPlaybackException {
        if (this.queue.hasPlayingPeriod()) {
            long j;
            MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
            long readDiscontinuity = playingPeriod.mediaPeriod.readDiscontinuity();
            if (readDiscontinuity != C.TIME_UNSET) {
                resetRendererPosition(readDiscontinuity);
                if (readDiscontinuity != this.playbackInfo.positionUs) {
                    PlaybackInfo playbackInfo = this.playbackInfo;
                    this.playbackInfo = playbackInfo.fromNewPosition(playbackInfo.periodId, readDiscontinuity, playbackInfo.contentPositionUs);
                    this.playbackInfoUpdate.setPositionDiscontinuity(4);
                }
            } else {
                this.rendererPositionUs = this.mediaClock.syncAndGetPositionUs();
                long toPeriodTime = playingPeriod.toPeriodTime(this.rendererPositionUs);
                maybeTriggerPendingMessages(this.playbackInfo.positionUs, toPeriodTime);
                this.playbackInfo.positionUs = toPeriodTime;
            }
            PlaybackInfo playbackInfo2 = this.playbackInfo;
            if (this.enabledRenderers.length == 0) {
                j = playingPeriod.info.durationUs;
            } else {
                j = playingPeriod.getBufferedPositionUs(true);
            }
            playbackInfo2.bufferedPositionUs = j;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void doSomeWork() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
        /*
        r17 = this;
        r0 = r17;
        r1 = r0.clock;
        r1 = r1.uptimeMillis();
        r17.updatePeriods();
        r3 = r0.queue;
        r3 = r3.hasPlayingPeriod();
        r4 = 10;
        if (r3 != 0) goto L_0x001c;
    L_0x0015:
        r17.maybeThrowPeriodPrepareError();
        r0.scheduleNextWork(r1, r4);
        return;
    L_0x001c:
        r3 = r0.queue;
        r3 = r3.getPlayingPeriod();
        r6 = "doSomeWork";
        com.google.android.exoplayer2.util.TraceUtil.beginSection(r6);
        r17.updatePlaybackPositions();
        r6 = android.os.SystemClock.elapsedRealtime();
        r8 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r6 = r6 * r8;
        r10 = r3.mediaPeriod;
        r11 = r0.playbackInfo;
        r11 = r11.positionUs;
        r13 = r0.backBufferDurationUs;
        r11 = r11 - r13;
        r13 = r0.retainBackBufferFromKeyframe;
        r10.discardBuffer(r11, r13);
        r10 = r0.enabledRenderers;
        r11 = r10.length;
        r13 = 1;
        r14 = 0;
        r15 = 1;
        r16 = 1;
    L_0x0048:
        if (r14 >= r11) goto L_0x0085;
    L_0x004a:
        r12 = r10[r14];
        r8 = r0.rendererPositionUs;
        r12.render(r8, r6);
        if (r16 == 0) goto L_0x005c;
    L_0x0053:
        r8 = r12.isEnded();
        if (r8 == 0) goto L_0x005c;
    L_0x0059:
        r16 = 1;
        goto L_0x005e;
    L_0x005c:
        r16 = 0;
    L_0x005e:
        r8 = r12.isReady();
        if (r8 != 0) goto L_0x0073;
    L_0x0064:
        r8 = r12.isEnded();
        if (r8 != 0) goto L_0x0073;
    L_0x006a:
        r8 = r0.rendererWaitingForNextStream(r12);
        if (r8 == 0) goto L_0x0071;
    L_0x0070:
        goto L_0x0073;
    L_0x0071:
        r8 = 0;
        goto L_0x0074;
    L_0x0073:
        r8 = 1;
    L_0x0074:
        if (r8 != 0) goto L_0x0079;
    L_0x0076:
        r12.maybeThrowStreamError();
    L_0x0079:
        if (r15 == 0) goto L_0x007f;
    L_0x007b:
        if (r8 == 0) goto L_0x007f;
    L_0x007d:
        r15 = 1;
        goto L_0x0080;
    L_0x007f:
        r15 = 0;
    L_0x0080:
        r14 = r14 + 1;
        r8 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        goto L_0x0048;
    L_0x0085:
        if (r15 != 0) goto L_0x008a;
    L_0x0087:
        r17.maybeThrowPeriodPrepareError();
    L_0x008a:
        r6 = r3.info;
        r6 = r6.durationUs;
        r8 = 4;
        r9 = 3;
        r10 = 2;
        if (r16 == 0) goto L_0x00b1;
    L_0x0093:
        r11 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1));
        if (r13 == 0) goto L_0x00a4;
    L_0x009c:
        r11 = r0.playbackInfo;
        r11 = r11.positionUs;
        r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1));
        if (r13 > 0) goto L_0x00b1;
    L_0x00a4:
        r3 = r3.info;
        r3 = r3.isFinal;
        if (r3 == 0) goto L_0x00b1;
    L_0x00aa:
        r0.setState(r8);
        r17.stopRenderers();
        goto L_0x00e6;
    L_0x00b1:
        r3 = r0.playbackInfo;
        r3 = r3.playbackState;
        if (r3 != r10) goto L_0x00c8;
    L_0x00b7:
        r3 = r0.shouldTransitionToReadyState(r15);
        if (r3 == 0) goto L_0x00c8;
    L_0x00bd:
        r0.setState(r9);
        r3 = r0.playWhenReady;
        if (r3 == 0) goto L_0x00e6;
    L_0x00c4:
        r17.startRenderers();
        goto L_0x00e6;
    L_0x00c8:
        r3 = r0.playbackInfo;
        r3 = r3.playbackState;
        if (r3 != r9) goto L_0x00e6;
    L_0x00ce:
        r3 = r0.enabledRenderers;
        r3 = r3.length;
        if (r3 != 0) goto L_0x00da;
    L_0x00d3:
        r3 = r17.isTimelineReady();
        if (r3 == 0) goto L_0x00dc;
    L_0x00d9:
        goto L_0x00e6;
    L_0x00da:
        if (r15 != 0) goto L_0x00e6;
    L_0x00dc:
        r3 = r0.playWhenReady;
        r0.rebuffering = r3;
        r0.setState(r10);
        r17.stopRenderers();
    L_0x00e6:
        r3 = r0.playbackInfo;
        r3 = r3.playbackState;
        if (r3 != r10) goto L_0x00fa;
    L_0x00ec:
        r3 = r0.enabledRenderers;
        r6 = r3.length;
        r7 = 0;
    L_0x00f0:
        if (r7 >= r6) goto L_0x00fa;
    L_0x00f2:
        r11 = r3[r7];
        r11.maybeThrowStreamError();
        r7 = r7 + 1;
        goto L_0x00f0;
    L_0x00fa:
        r3 = r0.playWhenReady;
        if (r3 == 0) goto L_0x0104;
    L_0x00fe:
        r3 = r0.playbackInfo;
        r3 = r3.playbackState;
        if (r3 == r9) goto L_0x010a;
    L_0x0104:
        r3 = r0.playbackInfo;
        r3 = r3.playbackState;
        if (r3 != r10) goto L_0x010e;
    L_0x010a:
        r0.scheduleNextWork(r1, r4);
        goto L_0x0120;
    L_0x010e:
        r4 = r0.enabledRenderers;
        r4 = r4.length;
        if (r4 == 0) goto L_0x011b;
    L_0x0113:
        if (r3 == r8) goto L_0x011b;
    L_0x0115:
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r0.scheduleNextWork(r1, r3);
        goto L_0x0120;
    L_0x011b:
        r1 = r0.handler;
        r1.removeMessages(r10);
    L_0x0120:
        com.google.android.exoplayer2.util.TraceUtil.endSection();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.doSomeWork():void");
    }

    private void scheduleNextWork(long j, long j2) {
        this.handler.removeMessages(2);
        this.handler.sendEmptyMessageAtTime(2, j + j2);
    }

    private void seekToInternal(ExoPlayerImplInternal$SeekPosition exoPlayerImplInternal$SeekPosition) throws ExoPlaybackException {
        MediaPeriodId mediaPeriodId;
        long j;
        long j2;
        int i;
        long j3;
        long j4;
        int i2;
        ExoPlayerImplInternal$SeekPosition exoPlayerImplInternal$SeekPosition2 = exoPlayerImplInternal$SeekPosition;
        long j5 = 1;
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        Pair resolveSeekPosition = resolveSeekPosition(exoPlayerImplInternal$SeekPosition2, true);
        if (resolveSeekPosition == null) {
            mediaPeriodId = new MediaPeriodId(getFirstPeriodIndex());
            j = C.TIME_UNSET;
            j2 = j;
        } else {
            int intValue = ((Integer) resolveSeekPosition.first).intValue();
            long longValue = ((Long) resolveSeekPosition.second).longValue();
            MediaPeriodId resolveMediaPeriodIdForAds = r1.queue.resolveMediaPeriodIdForAds(intValue, longValue);
            if (resolveMediaPeriodIdForAds.isAd()) {
                j = 0;
                mediaPeriodId = resolveMediaPeriodIdForAds;
                j2 = longValue;
            } else {
                j = ((Long) resolveSeekPosition.second).longValue();
                i = exoPlayerImplInternal$SeekPosition2.windowPositionUs == C.TIME_UNSET ? 1 : 0;
                mediaPeriodId = resolveMediaPeriodIdForAds;
                j2 = longValue;
                if (r1.mediaSource != null) {
                    if (r1.pendingPrepareCount > 0) {
                        if (j != C.TIME_UNSET) {
                            setState(4);
                            resetInternal(false, true, false);
                            j3 = j;
                            r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
                            if (i != 0) {
                                r1.playbackInfoUpdate.setPositionDiscontinuity(2);
                            }
                        }
                        if (mediaPeriodId.equals(r1.playbackInfo.periodId)) {
                            j4 = j;
                        } else {
                            MediaPeriodHolder playingPeriod = r1.queue.getPlayingPeriod();
                            j4 = (playingPeriod != null || j == 0) ? j : playingPeriod.mediaPeriod.getAdjustedSeekPositionUs(j, r1.seekParameters);
                            if (C.usToMs(j4) == C.usToMs(r1.playbackInfo.positionUs)) {
                                j5 = r1.playbackInfo.positionUs;
                                return;
                            }
                        }
                        j4 = seekToPeriodPosition(mediaPeriodId, j4);
                        if (j != j4) {
                            i2 = 0;
                        }
                        i |= i2;
                        j3 = j4;
                        r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
                        if (i != 0) {
                            r1.playbackInfoUpdate.setPositionDiscontinuity(2);
                        }
                    }
                }
                r1.pendingInitialSeekPosition = exoPlayerImplInternal$SeekPosition2;
                j3 = j;
                r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
                if (i != 0) {
                    r1.playbackInfoUpdate.setPositionDiscontinuity(2);
                }
            }
        }
        i = 1;
        try {
            if (r1.mediaSource != null) {
                if (r1.pendingPrepareCount > 0) {
                    if (j != C.TIME_UNSET) {
                        if (mediaPeriodId.equals(r1.playbackInfo.periodId)) {
                            j4 = j;
                        } else {
                            MediaPeriodHolder playingPeriod2 = r1.queue.getPlayingPeriod();
                            if (playingPeriod2 != null) {
                            }
                            if (C.usToMs(j4) == C.usToMs(r1.playbackInfo.positionUs)) {
                                j5 = r1.playbackInfo.positionUs;
                                return;
                            }
                        }
                        j4 = seekToPeriodPosition(mediaPeriodId, j4);
                        if (j != j4) {
                            i2 = 0;
                        }
                        i |= i2;
                        j3 = j4;
                        r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
                        if (i != 0) {
                            r1.playbackInfoUpdate.setPositionDiscontinuity(2);
                        }
                    }
                    setState(4);
                    resetInternal(false, true, false);
                    j3 = j;
                    r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
                    if (i != 0) {
                        r1.playbackInfoUpdate.setPositionDiscontinuity(2);
                    }
                }
            }
            r1.pendingInitialSeekPosition = exoPlayerImplInternal$SeekPosition2;
            j3 = j;
            r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, j3, j2);
            if (i != 0) {
                r1.playbackInfoUpdate.setPositionDiscontinuity(2);
            }
        } finally {
            r1.playbackInfo = r1.playbackInfo.fromNewPosition(mediaPeriodId, 
/*
Method generation error in method: com.google.android.exoplayer2.ExoPlayerImplInternal.seekToInternal(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition):void
jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00e4: IPUT  (wrap: com.google.android.exoplayer2.PlaybackInfo
  0x00e0: INVOKE  (r3_5 com.google.android.exoplayer2.PlaybackInfo) = (wrap: com.google.android.exoplayer2.PlaybackInfo
  0x00dc: IGET  (r14_2 com.google.android.exoplayer2.PlaybackInfo) = (r1_0 com.google.android.exoplayer2.ExoPlayerImplInternal) com.google.android.exoplayer2.ExoPlayerImplInternal.playbackInfo com.google.android.exoplayer2.PlaybackInfo), (r15_4 'mediaPeriodId' com.google.android.exoplayer2.source.MediaSource$MediaPeriodId), (wrap: long
  ?: MERGE  (r12_7 long) = (r12_6 'j' long), (r3_4 'j5' long)), (r18_4 'j2' long) com.google.android.exoplayer2.PlaybackInfo.fromNewPosition(com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, long, long):com.google.android.exoplayer2.PlaybackInfo type: VIRTUAL), (r1_0 com.google.android.exoplayer2.ExoPlayerImplInternal) com.google.android.exoplayer2.ExoPlayerImplInternal.playbackInfo com.google.android.exoplayer2.PlaybackInfo in method: com.google.android.exoplayer2.ExoPlayerImplInternal.seekToInternal(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition):void
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:203)
	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:100)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:50)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:297)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00e0: INVOKE  (r3_5 com.google.android.exoplayer2.PlaybackInfo) = (wrap: com.google.android.exoplayer2.PlaybackInfo
  0x00dc: IGET  (r14_2 com.google.android.exoplayer2.PlaybackInfo) = (r1_0 com.google.android.exoplayer2.ExoPlayerImplInternal) com.google.android.exoplayer2.ExoPlayerImplInternal.playbackInfo com.google.android.exoplayer2.PlaybackInfo), (r15_4 'mediaPeriodId' com.google.android.exoplayer2.source.MediaSource$MediaPeriodId), (wrap: long
  ?: MERGE  (r12_7 long) = (r12_6 'j' long), (r3_4 'j5' long)), (r18_4 'j2' long) com.google.android.exoplayer2.PlaybackInfo.fromNewPosition(com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, long, long):com.google.android.exoplayer2.PlaybackInfo type: VIRTUAL in method: com.google.android.exoplayer2.ExoPlayerImplInternal.seekToInternal(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition):void
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:101)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 21 more
Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: MERGE  (r12_7 long) = (r12_6 'j' long), (r3_4 'j5' long) in method: com.google.android.exoplayer2.ExoPlayerImplInternal.seekToInternal(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition):void
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:101)
	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:679)
	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:649)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:211)
	... 24 more
Caused by: jadx.core.utils.exceptions.CodegenException: MERGE can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:211)
	... 29 more

*/

            private long seekToPeriodPosition(MediaPeriodId mediaPeriodId, long j) throws ExoPlaybackException {
                return seekToPeriodPosition(mediaPeriodId, j, this.queue.getPlayingPeriod() != this.queue.getReadingPeriod());
            }

            private long seekToPeriodPosition(MediaPeriodId mediaPeriodId, long j, boolean z) throws ExoPlaybackException {
                stopRenderers();
                this.rebuffering = false;
                setState(2);
                MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                MediaPeriodHolder mediaPeriodHolder = playingPeriod;
                while (mediaPeriodHolder != null) {
                    if (shouldKeepPeriodHolder(mediaPeriodId, j, mediaPeriodHolder)) {
                        this.queue.removeAfter(mediaPeriodHolder);
                        break;
                    }
                    mediaPeriodHolder = this.queue.advancePlayingPeriod();
                }
                if (playingPeriod != mediaPeriodHolder || z) {
                    for (Renderer disableRenderer : this.enabledRenderers) {
                        disableRenderer(disableRenderer);
                    }
                    this.enabledRenderers = new Renderer[0];
                    playingPeriod = null;
                }
                if (mediaPeriodHolder != null) {
                    updatePlayingPeriodRenderers(playingPeriod);
                    if (mediaPeriodHolder.hasEnabledTracks != null) {
                        mediaPeriodId = mediaPeriodHolder.mediaPeriod.seekToUs(j);
                        mediaPeriodHolder.mediaPeriod.discardBuffer(mediaPeriodId - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
                        j = mediaPeriodId;
                    }
                    resetRendererPosition(j);
                    maybeContinueLoading();
                } else {
                    this.queue.clear(true);
                    resetRendererPosition(j);
                }
                this.handler.sendEmptyMessage(2);
                return j;
            }

            private boolean shouldKeepPeriodHolder(MediaPeriodId mediaPeriodId, long j, MediaPeriodHolder mediaPeriodHolder) {
                if (!(mediaPeriodId.equals(mediaPeriodHolder.info.id) == null || mediaPeriodHolder.prepared == null)) {
                    this.playbackInfo.timeline.getPeriod(mediaPeriodHolder.info.id.periodIndex, this.period);
                    mediaPeriodId = this.period.getAdGroupIndexAfterPositionUs(j);
                    if (mediaPeriodId == -1 || this.period.getAdGroupTimeUs(mediaPeriodId) == mediaPeriodHolder.info.endPositionUs) {
                        return true;
                    }
                }
                return null;
            }

            private void resetRendererPosition(long j) throws ExoPlaybackException {
                if (this.queue.hasPlayingPeriod()) {
                    j = this.queue.getPlayingPeriod().toRendererTime(j);
                }
                this.rendererPositionUs = j;
                this.mediaClock.resetPosition(this.rendererPositionUs);
                for (Renderer resetPosition : this.enabledRenderers) {
                    resetPosition.resetPosition(this.rendererPositionUs);
                }
            }

            private void setPlaybackParametersInternal(PlaybackParameters playbackParameters) {
                this.mediaClock.setPlaybackParameters(playbackParameters);
            }

            private void setSeekParametersInternal(SeekParameters seekParameters) {
                this.seekParameters = seekParameters;
            }

            private void stopInternal(boolean z, boolean z2) {
                resetInternal(true, z, z);
                this.playbackInfoUpdate.incrementPendingOperationAcks(this.pendingPrepareCount + z2);
                this.pendingPrepareCount = false;
                this.loadControl.onStopped();
                setState(1);
            }

            private void releaseInternal() {
                resetInternal(true, true, true);
                this.loadControl.onReleased();
                setState(1);
                this.internalPlaybackThread.quit();
                synchronized (this) {
                    this.released = true;
                    notifyAll();
                }
            }

            private int getFirstPeriodIndex() {
                Timeline timeline = this.playbackInfo.timeline;
                if (timeline.isEmpty()) {
                    return 0;
                }
                return timeline.getWindow(timeline.getFirstWindowIndex(this.shuffleModeEnabled), this.window).firstPeriodIndex;
            }

            private void resetInternal(boolean z, boolean z2, boolean z3) {
                Throwable e;
                this.handler.removeMessages(2);
                this.rebuffering = false;
                this.mediaClock.stop();
                this.rendererPositionUs = 0;
                for (Renderer disableRenderer : this.enabledRenderers) {
                    try {
                        disableRenderer(disableRenderer);
                    } catch (ExoPlaybackException e2) {
                        e = e2;
                        Log.e(TAG, "Stop failed.", e);
                    } catch (RuntimeException e3) {
                        e = e3;
                        Log.e(TAG, "Stop failed.", e);
                    }
                }
                r1.enabledRenderers = new Renderer[0];
                r1.queue.clear(z2 ^ 1);
                setIsLoading(false);
                if (z2) {
                    r1.pendingInitialSeekPosition = null;
                }
                if (z3) {
                    r1.queue.setTimeline(Timeline.EMPTY);
                    Iterator it = r1.pendingMessages.iterator();
                    while (it.hasNext()) {
                        ((ExoPlayerImplInternal$PendingMessageInfo) it.next()).message.markAsProcessed(false);
                    }
                    r1.pendingMessages.clear();
                    r1.nextPendingMessageIndex = 0;
                }
                Timeline timeline = z3 ? Timeline.EMPTY : r1.playbackInfo.timeline;
                Object obj = z3 ? null : r1.playbackInfo.manifest;
                MediaPeriodId mediaPeriodId = z2 ? new MediaPeriodId(getFirstPeriodIndex()) : r1.playbackInfo.periodId;
                long j = C.TIME_UNSET;
                long j2 = z2 ? C.TIME_UNSET : r1.playbackInfo.positionUs;
                if (!z2) {
                    j = r1.playbackInfo.contentPositionUs;
                }
                long j3 = j;
                PlaybackInfo playbackInfo = r1.playbackInfo;
                r1.playbackInfo = new PlaybackInfo(timeline, obj, mediaPeriodId, j2, j3, playbackInfo.playbackState, false, z3 ? TrackGroupArray.EMPTY : playbackInfo.trackGroups, z3 ? r1.emptyTrackSelectorResult : r1.playbackInfo.trackSelectorResult);
                if (z) {
                    MediaSource mediaSource = r1.mediaSource;
                    if (mediaSource != null) {
                        mediaSource.releaseSource(r1);
                        r1.mediaSource = null;
                    }
                }
            }

            private void sendMessageInternal(PlayerMessage playerMessage) throws ExoPlaybackException {
                if (playerMessage.getPositionMs() == C.TIME_UNSET) {
                    sendMessageToTarget(playerMessage);
                    return;
                }
                if (this.mediaSource != null) {
                    if (this.pendingPrepareCount <= 0) {
                        ExoPlayerImplInternal$PendingMessageInfo exoPlayerImplInternal$PendingMessageInfo = new ExoPlayerImplInternal$PendingMessageInfo(playerMessage);
                        if (resolvePendingMessagePosition(exoPlayerImplInternal$PendingMessageInfo)) {
                            this.pendingMessages.add(exoPlayerImplInternal$PendingMessageInfo);
                            Collections.sort(this.pendingMessages);
                            return;
                        }
                        playerMessage.markAsProcessed(false);
                        return;
                    }
                }
                this.pendingMessages.add(new ExoPlayerImplInternal$PendingMessageInfo(playerMessage));
            }

            private void sendMessageToTarget(PlayerMessage playerMessage) throws ExoPlaybackException {
                if (playerMessage.getHandler().getLooper() == this.handler.getLooper()) {
                    deliverMessage(playerMessage);
                    playerMessage = this.playbackInfo.playbackState;
                    if (playerMessage == 3 || playerMessage == 2) {
                        this.handler.sendEmptyMessage(2);
                        return;
                    }
                    return;
                }
                this.handler.obtainMessage(15, playerMessage).sendToTarget();
            }

            private void sendMessageToTargetThread(PlayerMessage playerMessage) {
                playerMessage.getHandler().post(new ExoPlayerImplInternal$1(this, playerMessage));
            }

            private void deliverMessage(PlayerMessage playerMessage) throws ExoPlaybackException {
                if (!playerMessage.isCanceled()) {
                    try {
                        playerMessage.getTarget().handleMessage(playerMessage.getType(), playerMessage.getPayload());
                    } finally {
                        playerMessage.markAsProcessed(true);
                    }
                }
            }

            private void resolvePendingMessagePositions() {
                for (int size = this.pendingMessages.size() - 1; size >= 0; size--) {
                    if (!resolvePendingMessagePosition((ExoPlayerImplInternal$PendingMessageInfo) this.pendingMessages.get(size))) {
                        ((ExoPlayerImplInternal$PendingMessageInfo) this.pendingMessages.get(size)).message.markAsProcessed(false);
                        this.pendingMessages.remove(size);
                    }
                }
                Collections.sort(this.pendingMessages);
            }

            private boolean resolvePendingMessagePosition(ExoPlayerImplInternal$PendingMessageInfo exoPlayerImplInternal$PendingMessageInfo) {
                Object obj = exoPlayerImplInternal$PendingMessageInfo.resolvedPeriodUid;
                if (obj == null) {
                    Pair resolveSeekPosition = resolveSeekPosition(new ExoPlayerImplInternal$SeekPosition(exoPlayerImplInternal$PendingMessageInfo.message.getTimeline(), exoPlayerImplInternal$PendingMessageInfo.message.getWindowIndex(), C.msToUs(exoPlayerImplInternal$PendingMessageInfo.message.getPositionMs())), false);
                    if (resolveSeekPosition == null) {
                        return false;
                    }
                    exoPlayerImplInternal$PendingMessageInfo.setResolvedPosition(((Integer) resolveSeekPosition.first).intValue(), ((Long) resolveSeekPosition.second).longValue(), this.playbackInfo.timeline.getPeriod(((Integer) resolveSeekPosition.first).intValue(), this.period, true).uid);
                } else {
                    int indexOfPeriod = this.playbackInfo.timeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod == -1) {
                        return false;
                    }
                    exoPlayerImplInternal$PendingMessageInfo.resolvedPeriodIndex = indexOfPeriod;
                }
                return true;
            }

            private void maybeTriggerPendingMessages(long r7, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
                /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r6 = this;
                r0 = r6.pendingMessages;
                r0 = r0.isEmpty();
                if (r0 != 0) goto L_0x00eb;
            L_0x0008:
                r0 = r6.playbackInfo;
                r0 = r0.periodId;
                r0 = r0.isAd();
                if (r0 == 0) goto L_0x0014;
            L_0x0012:
                goto L_0x00eb;
            L_0x0014:
                r0 = r6.playbackInfo;
                r0 = r0.startPositionUs;
                r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
                if (r2 != 0) goto L_0x001f;
            L_0x001c:
                r0 = 1;
                r7 = r7 - r0;
            L_0x001f:
                r0 = r6.playbackInfo;
                r0 = r0.periodId;
                r0 = r0.periodIndex;
                r1 = r6.nextPendingMessageIndex;
                r2 = 0;
                if (r1 <= 0) goto L_0x0035;
            L_0x002a:
                r3 = r6.pendingMessages;
                r1 = r1 + -1;
                r1 = r3.get(r1);
                r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo) r1;
                goto L_0x0036;
            L_0x0035:
                r1 = r2;
            L_0x0036:
                if (r1 == 0) goto L_0x0059;
            L_0x0038:
                r3 = r1.resolvedPeriodIndex;
                if (r3 > r0) goto L_0x0044;
            L_0x003c:
                if (r3 != r0) goto L_0x0059;
            L_0x003e:
                r3 = r1.resolvedPeriodTimeUs;
                r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
                if (r1 <= 0) goto L_0x0059;
            L_0x0044:
                r1 = r6.nextPendingMessageIndex;
                r1 = r1 + -1;
                r6.nextPendingMessageIndex = r1;
                r1 = r6.nextPendingMessageIndex;
                if (r1 <= 0) goto L_0x0035;
            L_0x004e:
                r3 = r6.pendingMessages;
                r1 = r1 + -1;
                r1 = r3.get(r1);
                r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo) r1;
                goto L_0x0036;
            L_0x0059:
                r1 = r6.nextPendingMessageIndex;
                r3 = r6.pendingMessages;
                r3 = r3.size();
                if (r1 >= r3) goto L_0x006e;
            L_0x0063:
                r1 = r6.pendingMessages;
                r3 = r6.nextPendingMessageIndex;
                r1 = r1.get(r3);
                r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo) r1;
                goto L_0x006f;
            L_0x006e:
                r1 = r2;
            L_0x006f:
                if (r1 == 0) goto L_0x009c;
            L_0x0071:
                r3 = r1.resolvedPeriodUid;
                if (r3 == 0) goto L_0x009c;
            L_0x0075:
                r3 = r1.resolvedPeriodIndex;
                if (r3 < r0) goto L_0x0081;
            L_0x0079:
                if (r3 != r0) goto L_0x009c;
            L_0x007b:
                r3 = r1.resolvedPeriodTimeUs;
                r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
                if (r5 > 0) goto L_0x009c;
            L_0x0081:
                r1 = r6.nextPendingMessageIndex;
                r1 = r1 + 1;
                r6.nextPendingMessageIndex = r1;
                r1 = r6.nextPendingMessageIndex;
                r3 = r6.pendingMessages;
                r3 = r3.size();
                if (r1 >= r3) goto L_0x006e;
            L_0x0091:
                r1 = r6.pendingMessages;
                r3 = r6.nextPendingMessageIndex;
                r1 = r1.get(r3);
                r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo) r1;
                goto L_0x006f;
            L_0x009c:
                if (r1 == 0) goto L_0x00eb;
            L_0x009e:
                r3 = r1.resolvedPeriodUid;
                if (r3 == 0) goto L_0x00eb;
            L_0x00a2:
                r3 = r1.resolvedPeriodIndex;
                if (r3 != r0) goto L_0x00eb;
            L_0x00a6:
                r3 = r1.resolvedPeriodTimeUs;
                r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
                if (r5 <= 0) goto L_0x00eb;
            L_0x00ac:
                r5 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1));
                if (r5 > 0) goto L_0x00eb;
            L_0x00b0:
                r3 = r1.message;
                r6.sendMessageToTarget(r3);
                r3 = r1.message;
                r3 = r3.getDeleteAfterDelivery();
                if (r3 != 0) goto L_0x00cd;
            L_0x00bd:
                r1 = r1.message;
                r1 = r1.isCanceled();
                if (r1 == 0) goto L_0x00c6;
            L_0x00c5:
                goto L_0x00cd;
            L_0x00c6:
                r1 = r6.nextPendingMessageIndex;
                r1 = r1 + 1;
                r6.nextPendingMessageIndex = r1;
                goto L_0x00d4;
            L_0x00cd:
                r1 = r6.pendingMessages;
                r3 = r6.nextPendingMessageIndex;
                r1.remove(r3);
            L_0x00d4:
                r1 = r6.nextPendingMessageIndex;
                r3 = r6.pendingMessages;
                r3 = r3.size();
                if (r1 >= r3) goto L_0x00e9;
            L_0x00de:
                r1 = r6.pendingMessages;
                r3 = r6.nextPendingMessageIndex;
                r1 = r1.get(r3);
                r1 = (com.google.android.exoplayer2.ExoPlayerImplInternal$PendingMessageInfo) r1;
                goto L_0x009c;
            L_0x00e9:
                r1 = r2;
                goto L_0x009c;
            L_0x00eb:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.maybeTriggerPendingMessages(long, long):void");
            }

            private void ensureStopped(Renderer renderer) throws ExoPlaybackException {
                if (renderer.getState() == 2) {
                    renderer.stop();
                }
            }

            private void disableRenderer(Renderer renderer) throws ExoPlaybackException {
                this.mediaClock.onRendererDisabled(renderer);
                ensureStopped(renderer);
                renderer.disable();
            }

            private void reselectTracksInternal() throws ExoPlaybackException {
                if (this.queue.hasPlayingPeriod()) {
                    float f = this.mediaClock.getPlaybackParameters().speed;
                    MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                    MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
                    Object obj = 1;
                    while (playingPeriod != null) {
                        if (!playingPeriod.prepared) {
                            break;
                        } else if (playingPeriod.selectTracks(f)) {
                            if (obj != null) {
                                playingPeriod = this.queue.getPlayingPeriod();
                                boolean[] zArr = new boolean[this.renderers.length];
                                long applyTrackSelection = playingPeriod.applyTrackSelection(this.playbackInfo.positionUs, this.queue.removeAfter(playingPeriod), zArr);
                                updateLoadControlTrackSelection(playingPeriod.trackGroups, playingPeriod.trackSelectorResult);
                                PlaybackInfo playbackInfo = this.playbackInfo;
                                if (!(playbackInfo.playbackState == 4 || applyTrackSelection == playbackInfo.positionUs)) {
                                    PlaybackInfo playbackInfo2 = this.playbackInfo;
                                    this.playbackInfo = playbackInfo2.fromNewPosition(playbackInfo2.periodId, applyTrackSelection, playbackInfo2.contentPositionUs);
                                    this.playbackInfoUpdate.setPositionDiscontinuity(4);
                                    resetRendererPosition(applyTrackSelection);
                                }
                                boolean[] zArr2 = new boolean[this.renderers.length];
                                int i = 0;
                                int i2 = 0;
                                while (true) {
                                    Renderer[] rendererArr = this.renderers;
                                    if (i >= rendererArr.length) {
                                        break;
                                    }
                                    Renderer renderer = rendererArr[i];
                                    zArr2[i] = renderer.getState() != 0;
                                    SampleStream sampleStream = playingPeriod.sampleStreams[i];
                                    if (sampleStream != null) {
                                        i2++;
                                    }
                                    if (zArr2[i]) {
                                        if (sampleStream != renderer.getStream()) {
                                            disableRenderer(renderer);
                                        } else if (zArr[i]) {
                                            renderer.resetPosition(this.rendererPositionUs);
                                        }
                                    }
                                    i++;
                                }
                                this.playbackInfo = this.playbackInfo.copyWithTrackInfo(playingPeriod.trackGroups, playingPeriod.trackSelectorResult);
                                enableRenderers(zArr2, i2);
                            } else {
                                this.queue.removeAfter(playingPeriod);
                                if (playingPeriod.prepared) {
                                    playingPeriod.applyTrackSelection(Math.max(playingPeriod.info.startPositionUs, playingPeriod.toPeriodTime(this.rendererPositionUs)), false);
                                    updateLoadControlTrackSelection(playingPeriod.trackGroups, playingPeriod.trackSelectorResult);
                                }
                            }
                            if (this.playbackInfo.playbackState != 4) {
                                maybeContinueLoading();
                                updatePlaybackPositions();
                                this.handler.sendEmptyMessage(2);
                            }
                            return;
                        } else {
                            if (playingPeriod == readingPeriod) {
                                obj = null;
                            }
                            playingPeriod = playingPeriod.next;
                        }
                    }
                }
            }

            private void updateLoadControlTrackSelection(TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
                this.loadControl.onTracksSelected(this.renderers, trackGroupArray, trackSelectorResult.selections);
            }

            private void updateTrackSelectionPlaybackSpeed(float f) {
                for (MediaPeriodHolder frontPeriod = this.queue.getFrontPeriod(); frontPeriod != null; frontPeriod = frontPeriod.next) {
                    TrackSelectorResult trackSelectorResult = frontPeriod.trackSelectorResult;
                    if (trackSelectorResult != null) {
                        for (TrackSelection trackSelection : trackSelectorResult.selections.getAll()) {
                            if (trackSelection != null) {
                                trackSelection.onPlaybackSpeed(f);
                            }
                        }
                    }
                }
            }

            private boolean shouldTransitionToReadyState(boolean z) {
                if (this.enabledRenderers.length == 0) {
                    return isTimelineReady();
                }
                boolean z2 = false;
                if (!z) {
                    return false;
                }
                if (!this.playbackInfo.isLoading) {
                    return true;
                }
                z = this.queue.getLoadingPeriod();
                long bufferedPositionUs = z.getBufferedPositionUs(z.info.isFinal ^ true);
                if (bufferedPositionUs == Long.MIN_VALUE || this.loadControl.shouldStartPlayback(bufferedPositionUs - z.toPeriodTime(this.rendererPositionUs), this.mediaClock.getPlaybackParameters().speed, this.rebuffering)) {
                    z2 = true;
                }
                return z2;
            }

            private boolean isTimelineReady() {
                MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                long j = playingPeriod.info.durationUs;
                if (j != C.TIME_UNSET && this.playbackInfo.positionUs >= j) {
                    playingPeriod = playingPeriod.next;
                    if (playingPeriod != null) {
                        if (!playingPeriod.prepared) {
                            if (playingPeriod.info.id.isAd()) {
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            private void maybeThrowPeriodPrepareError() throws IOException {
                MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
                MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
                if (!(loadingPeriod == null || loadingPeriod.prepared || (readingPeriod != null && readingPeriod.next != loadingPeriod))) {
                    Renderer[] rendererArr = this.enabledRenderers;
                    int length = rendererArr.length;
                    int i = 0;
                    while (i < length) {
                        if (rendererArr[i].hasReadStreamToEnd()) {
                            i++;
                        } else {
                            return;
                        }
                    }
                    loadingPeriod.mediaPeriod.maybeThrowPrepareError();
                }
            }

            private void handleSourceInfoRefreshed(ExoPlayerImplInternal$MediaSourceRefreshInfo exoPlayerImplInternal$MediaSourceRefreshInfo) throws ExoPlaybackException {
                ExoPlayerImplInternal$MediaSourceRefreshInfo exoPlayerImplInternal$MediaSourceRefreshInfo2 = exoPlayerImplInternal$MediaSourceRefreshInfo;
                if (exoPlayerImplInternal$MediaSourceRefreshInfo2.source == this.mediaSource) {
                    Timeline timeline = r0.playbackInfo.timeline;
                    Timeline timeline2 = exoPlayerImplInternal$MediaSourceRefreshInfo2.timeline;
                    Object obj = exoPlayerImplInternal$MediaSourceRefreshInfo2.manifest;
                    r0.queue.setTimeline(timeline2);
                    r0.playbackInfo = r0.playbackInfo.copyWithTimeline(timeline2, obj);
                    resolvePendingMessagePositions();
                    int i = r0.pendingPrepareCount;
                    long j = 0;
                    int intValue;
                    if (i > 0) {
                        r0.playbackInfoUpdate.incrementPendingOperationAcks(i);
                        r0.pendingPrepareCount = 0;
                        ExoPlayerImplInternal$SeekPosition exoPlayerImplInternal$SeekPosition = r0.pendingInitialSeekPosition;
                        Pair resolveSeekPosition;
                        long longValue;
                        MediaPeriodId resolveMediaPeriodIdForAds;
                        if (exoPlayerImplInternal$SeekPosition != null) {
                            resolveSeekPosition = resolveSeekPosition(exoPlayerImplInternal$SeekPosition, true);
                            r0.pendingInitialSeekPosition = null;
                            if (resolveSeekPosition == null) {
                                handleSourceInfoRefreshEndedPlayback();
                            } else {
                                intValue = ((Integer) resolveSeekPosition.first).intValue();
                                longValue = ((Long) resolveSeekPosition.second).longValue();
                                resolveMediaPeriodIdForAds = r0.queue.resolveMediaPeriodIdForAds(intValue, longValue);
                                r0.playbackInfo = r0.playbackInfo.fromNewPosition(resolveMediaPeriodIdForAds, resolveMediaPeriodIdForAds.isAd() ? 0 : longValue, longValue);
                            }
                        } else if (r0.playbackInfo.startPositionUs == C.TIME_UNSET) {
                            if (timeline2.isEmpty()) {
                                handleSourceInfoRefreshEndedPlayback();
                            } else {
                                resolveSeekPosition = getPeriodPosition(timeline2, timeline2.getFirstWindowIndex(r0.shuffleModeEnabled), C.TIME_UNSET);
                                intValue = ((Integer) resolveSeekPosition.first).intValue();
                                longValue = ((Long) resolveSeekPosition.second).longValue();
                                resolveMediaPeriodIdForAds = r0.queue.resolveMediaPeriodIdForAds(intValue, longValue);
                                r0.playbackInfo = r0.playbackInfo.fromNewPosition(resolveMediaPeriodIdForAds, resolveMediaPeriodIdForAds.isAd() ? 0 : longValue, longValue);
                            }
                        }
                        return;
                    }
                    PlaybackInfo playbackInfo = r0.playbackInfo;
                    int i2 = playbackInfo.periodId.periodIndex;
                    long j2 = playbackInfo.contentPositionUs;
                    MediaPeriodId resolveMediaPeriodIdForAds2;
                    if (timeline.isEmpty()) {
                        if (!timeline2.isEmpty()) {
                            resolveMediaPeriodIdForAds2 = r0.queue.resolveMediaPeriodIdForAds(i2, j2);
                            PlaybackInfo playbackInfo2 = r0.playbackInfo;
                            if (!resolveMediaPeriodIdForAds2.isAd()) {
                                j = j2;
                            }
                            r0.playbackInfo = playbackInfo2.fromNewPosition(resolveMediaPeriodIdForAds2, j, j2);
                        }
                        return;
                    }
                    MediaPeriodHolder frontPeriod = r0.queue.getFrontPeriod();
                    int indexOfPeriod = timeline2.getIndexOfPeriod(frontPeriod == null ? timeline.getPeriod(i2, r0.period, true).uid : frontPeriod.uid);
                    if (indexOfPeriod == -1) {
                        intValue = resolveSubsequentPeriod(i2, timeline, timeline2);
                        if (intValue == -1) {
                            handleSourceInfoRefreshEndedPlayback();
                            return;
                        }
                        Pair periodPosition = getPeriodPosition(timeline2, timeline2.getPeriod(intValue, r0.period).windowIndex, C.TIME_UNSET);
                        int intValue2 = ((Integer) periodPosition.first).intValue();
                        long longValue2 = ((Long) periodPosition.second).longValue();
                        MediaPeriodId resolveMediaPeriodIdForAds3 = r0.queue.resolveMediaPeriodIdForAds(intValue2, longValue2);
                        timeline2.getPeriod(intValue2, r0.period, true);
                        if (frontPeriod != null) {
                            Object obj2 = r0.period.uid;
                            frontPeriod.info = frontPeriod.info.copyWithPeriodIndex(-1);
                            while (true) {
                                frontPeriod = frontPeriod.next;
                                if (frontPeriod == null) {
                                    break;
                                } else if (frontPeriod.uid.equals(obj2)) {
                                    frontPeriod.info = r0.queue.getUpdatedMediaPeriodInfo(frontPeriod.info, intValue2);
                                } else {
                                    frontPeriod.info = frontPeriod.info.copyWithPeriodIndex(-1);
                                }
                            }
                        }
                        if (!resolveMediaPeriodIdForAds3.isAd()) {
                            j = longValue2;
                        }
                        r0.playbackInfo = r0.playbackInfo.fromNewPosition(resolveMediaPeriodIdForAds3, seekToPeriodPosition(resolveMediaPeriodIdForAds3, j), longValue2);
                        return;
                    }
                    if (indexOfPeriod != i2) {
                        r0.playbackInfo = r0.playbackInfo.copyWithPeriodIndex(indexOfPeriod);
                    }
                    MediaPeriodId mediaPeriodId = r0.playbackInfo.periodId;
                    if (mediaPeriodId.isAd()) {
                        resolveMediaPeriodIdForAds2 = r0.queue.resolveMediaPeriodIdForAds(indexOfPeriod, j2);
                        if (!resolveMediaPeriodIdForAds2.equals(mediaPeriodId)) {
                            if (!resolveMediaPeriodIdForAds2.isAd()) {
                                j = j2;
                            }
                            r0.playbackInfo = r0.playbackInfo.fromNewPosition(resolveMediaPeriodIdForAds2, seekToPeriodPosition(resolveMediaPeriodIdForAds2, j), j2);
                            return;
                        }
                    }
                    if (!r0.queue.updateQueuedPeriods(mediaPeriodId, r0.rendererPositionUs)) {
                        seekToCurrentPosition(false);
                    }
                }
            }

            private void handleSourceInfoRefreshEndedPlayback() {
                setState(4);
                resetInternal(false, true, false);
            }

            private int resolveSubsequentPeriod(int i, Timeline timeline, Timeline timeline2) {
                int periodCount = timeline.getPeriodCount();
                int i2 = i;
                i = -1;
                for (int i3 = 0; i3 < periodCount && i == -1; i3++) {
                    i2 = timeline.getNextPeriodIndex(i2, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
                    if (i2 == -1) {
                        break;
                    }
                    i = timeline2.getIndexOfPeriod(timeline.getPeriod(i2, this.period, true).uid);
                }
                return i;
            }

            private android.util.Pair<java.lang.Integer, java.lang.Long> resolveSeekPosition(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition r11, boolean r12) {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r10 = this;
                r0 = r10.playbackInfo;
                r0 = r0.timeline;
                r1 = r11.timeline;
                r2 = r0.isEmpty();
                r3 = 0;
                if (r2 == 0) goto L_0x000e;
            L_0x000d:
                return r3;
            L_0x000e:
                r2 = r1.isEmpty();
                if (r2 == 0) goto L_0x0015;
            L_0x0014:
                r1 = r0;
            L_0x0015:
                r5 = r10.window;	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                r6 = r10.period;	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                r7 = r11.windowIndex;	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                r8 = r11.windowPositionUs;	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                r4 = r1;	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                r11 = r4.getPeriodPosition(r5, r6, r7, r8);	 Catch:{ IndexOutOfBoundsException -> 0x006b }
                if (r0 != r1) goto L_0x0025;
            L_0x0024:
                return r11;
            L_0x0025:
                r2 = r11.first;
                r2 = (java.lang.Integer) r2;
                r2 = r2.intValue();
                r4 = r10.period;
                r5 = 1;
                r2 = r1.getPeriod(r2, r4, r5);
                r2 = r2.uid;
                r2 = r0.getIndexOfPeriod(r2);
                r4 = -1;
                if (r2 == r4) goto L_0x0048;
            L_0x003d:
                r12 = java.lang.Integer.valueOf(r2);
                r11 = r11.second;
                r11 = android.util.Pair.create(r12, r11);
                return r11;
            L_0x0048:
                if (r12 == 0) goto L_0x006a;
            L_0x004a:
                r11 = r11.first;
                r11 = (java.lang.Integer) r11;
                r11 = r11.intValue();
                r11 = r10.resolveSubsequentPeriod(r11, r1, r0);
                if (r11 == r4) goto L_0x006a;
            L_0x0058:
                r12 = r10.period;
                r11 = r0.getPeriod(r11, r12);
                r11 = r11.windowIndex;
                r1 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
                r11 = r10.getPeriodPosition(r0, r11, r1);
                return r11;
            L_0x006a:
                return r3;
            L_0x006b:
                r12 = new com.google.android.exoplayer2.IllegalSeekPositionException;
                r1 = r11.windowIndex;
                r2 = r11.windowPositionUs;
                r12.<init>(r0, r1, r2);
                throw r12;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.resolveSeekPosition(com.google.android.exoplayer2.ExoPlayerImplInternal$SeekPosition, boolean):android.util.Pair<java.lang.Integer, java.lang.Long>");
            }

            private Pair<Integer, Long> getPeriodPosition(Timeline timeline, int i, long j) {
                return timeline.getPeriodPosition(this.window, this.period, i, j);
            }

            /* JADX WARNING: inconsistent code. */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private void updatePeriods() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
                /*
                r13 = this;
                r0 = r13.mediaSource;
                if (r0 != 0) goto L_0x0005;
            L_0x0004:
                return;
            L_0x0005:
                r1 = r13.pendingPrepareCount;
                if (r1 <= 0) goto L_0x000d;
            L_0x0009:
                r0.maybeThrowSourceInfoRefreshError();
                return;
            L_0x000d:
                r13.maybeUpdateLoadingPeriod();
                r0 = r13.queue;
                r0 = r0.getLoadingPeriod();
                r1 = 0;
                if (r0 == 0) goto L_0x002a;
            L_0x0019:
                r0 = r0.isFullyBuffered();
                if (r0 == 0) goto L_0x0020;
            L_0x001f:
                goto L_0x002a;
            L_0x0020:
                r0 = r13.playbackInfo;
                r0 = r0.isLoading;
                if (r0 != 0) goto L_0x002d;
            L_0x0026:
                r13.maybeContinueLoading();
                goto L_0x002d;
            L_0x002a:
                r13.setIsLoading(r1);
            L_0x002d:
                r0 = r13.queue;
                r0 = r0.hasPlayingPeriod();
                if (r0 != 0) goto L_0x0036;
            L_0x0035:
                return;
            L_0x0036:
                r0 = r13.queue;
                r0 = r0.getPlayingPeriod();
                r2 = r13.queue;
                r2 = r2.getReadingPeriod();
                r3 = 1;
                r4 = 0;
            L_0x0044:
                r5 = r13.playWhenReady;
                if (r5 == 0) goto L_0x0086;
            L_0x0048:
                if (r0 == r2) goto L_0x0086;
            L_0x004a:
                r5 = r13.rendererPositionUs;
                r7 = r0.next;
                r7 = r7.rendererPositionOffsetUs;
                r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
                if (r9 < 0) goto L_0x0086;
            L_0x0054:
                if (r4 == 0) goto L_0x0059;
            L_0x0056:
                r13.maybeNotifyPlaybackInfoChanged();
            L_0x0059:
                r4 = r0.info;
                r4 = r4.isLastInTimelinePeriod;
                if (r4 == 0) goto L_0x0061;
            L_0x005f:
                r4 = 0;
                goto L_0x0062;
            L_0x0061:
                r4 = 3;
            L_0x0062:
                r5 = r13.queue;
                r5 = r5.advancePlayingPeriod();
                r13.updatePlayingPeriodRenderers(r0);
                r6 = r13.playbackInfo;
                r0 = r5.info;
                r7 = r0.id;
                r8 = r0.startPositionUs;
                r10 = r0.contentPositionUs;
                r0 = r6.fromNewPosition(r7, r8, r10);
                r13.playbackInfo = r0;
                r0 = r13.playbackInfoUpdate;
                r0.setPositionDiscontinuity(r4);
                r13.updatePlaybackPositions();
                r0 = r5;
                r4 = 1;
                goto L_0x0044;
            L_0x0086:
                r0 = r2.info;
                r0 = r0.isFinal;
                if (r0 == 0) goto L_0x00ac;
            L_0x008c:
                r0 = r13.renderers;
                r3 = r0.length;
                if (r1 >= r3) goto L_0x00ab;
            L_0x0091:
                r0 = r0[r1];
                r3 = r2.sampleStreams;
                r3 = r3[r1];
                if (r3 == 0) goto L_0x00a8;
            L_0x0099:
                r4 = r0.getStream();
                if (r4 != r3) goto L_0x00a8;
            L_0x009f:
                r3 = r0.hasReadStreamToEnd();
                if (r3 == 0) goto L_0x00a8;
            L_0x00a5:
                r0.setCurrentStreamFinal();
            L_0x00a8:
                r1 = r1 + 1;
                goto L_0x008c;
            L_0x00ab:
                return;
            L_0x00ac:
                r0 = r2.next;
                if (r0 == 0) goto L_0x014c;
            L_0x00b0:
                r0 = r0.prepared;
                if (r0 != 0) goto L_0x00b6;
            L_0x00b4:
                goto L_0x014c;
            L_0x00b6:
                r0 = 0;
            L_0x00b7:
                r4 = r13.renderers;
                r5 = r4.length;
                if (r0 >= r5) goto L_0x00d5;
            L_0x00bc:
                r4 = r4[r0];
                r5 = r2.sampleStreams;
                r5 = r5[r0];
                r6 = r4.getStream();
                if (r6 != r5) goto L_0x00d4;
            L_0x00c8:
                if (r5 == 0) goto L_0x00d1;
            L_0x00ca:
                r4 = r4.hasReadStreamToEnd();
                if (r4 != 0) goto L_0x00d1;
            L_0x00d0:
                goto L_0x00d4;
            L_0x00d1:
                r0 = r0 + 1;
                goto L_0x00b7;
            L_0x00d4:
                return;
            L_0x00d5:
                r0 = r2.trackSelectorResult;
                r2 = r13.queue;
                r2 = r2.advanceReadingPeriod();
                r4 = r2.trackSelectorResult;
                r5 = r2.mediaPeriod;
                r5 = r5.readDiscontinuity();
                r7 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
                r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
                if (r9 == 0) goto L_0x00f0;
            L_0x00ee:
                r5 = 1;
                goto L_0x00f1;
            L_0x00f0:
                r5 = 0;
            L_0x00f1:
                r6 = 0;
            L_0x00f2:
                r7 = r13.renderers;
                r8 = r7.length;
                if (r6 >= r8) goto L_0x014c;
            L_0x00f7:
                r7 = r7[r6];
                r8 = r0.isRendererEnabled(r6);
                if (r8 != 0) goto L_0x0100;
            L_0x00ff:
                goto L_0x0149;
            L_0x0100:
                if (r5 == 0) goto L_0x0106;
            L_0x0102:
                r7.setCurrentStreamFinal();
                goto L_0x0149;
            L_0x0106:
                r8 = r7.isCurrentStreamFinal();
                if (r8 != 0) goto L_0x0149;
            L_0x010c:
                r8 = r4.selections;
                r8 = r8.get(r6);
                r9 = r4.isRendererEnabled(r6);
                r10 = r13.rendererCapabilities;
                r10 = r10[r6];
                r10 = r10.getTrackType();
                r11 = 5;
                if (r10 != r11) goto L_0x0123;
            L_0x0121:
                r10 = 1;
                goto L_0x0124;
            L_0x0123:
                r10 = 0;
            L_0x0124:
                r11 = r0.rendererConfigurations;
                r11 = r11[r6];
                r12 = r4.rendererConfigurations;
                r12 = r12[r6];
                if (r9 == 0) goto L_0x0146;
            L_0x012e:
                r9 = r12.equals(r11);
                if (r9 == 0) goto L_0x0146;
            L_0x0134:
                if (r10 != 0) goto L_0x0146;
            L_0x0136:
                r8 = getFormats(r8);
                r9 = r2.sampleStreams;
                r9 = r9[r6];
                r10 = r2.getRendererOffset();
                r7.replaceStream(r8, r9, r10);
                goto L_0x0149;
            L_0x0146:
                r7.setCurrentStreamFinal();
            L_0x0149:
                r6 = r6 + 1;
                goto L_0x00f2;
            L_0x014c:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.updatePeriods():void");
            }

            private void maybeUpdateLoadingPeriod() throws IOException {
                this.queue.reevaluateBuffer(this.rendererPositionUs);
                if (this.queue.shouldLoadNextMediaPeriod()) {
                    MediaPeriodInfo nextMediaPeriodInfo = this.queue.getNextMediaPeriodInfo(this.rendererPositionUs, this.playbackInfo);
                    if (nextMediaPeriodInfo == null) {
                        this.mediaSource.maybeThrowSourceInfoRefreshError();
                        return;
                    }
                    this.queue.enqueueNextMediaPeriod(this.rendererCapabilities, this.trackSelector, this.loadControl.getAllocator(), this.mediaSource, this.playbackInfo.timeline.getPeriod(nextMediaPeriodInfo.id.periodIndex, this.period, true).uid, nextMediaPeriodInfo).prepare(this, nextMediaPeriodInfo.startPositionUs);
                    setIsLoading(true);
                }
            }

            private void handlePeriodPrepared(MediaPeriod mediaPeriod) throws ExoPlaybackException {
                if (this.queue.isLoading(mediaPeriod) != null) {
                    mediaPeriod = this.queue.getLoadingPeriod();
                    mediaPeriod.handlePrepared(this.mediaClock.getPlaybackParameters().speed);
                    updateLoadControlTrackSelection(mediaPeriod.trackGroups, mediaPeriod.trackSelectorResult);
                    if (this.queue.hasPlayingPeriod() == null) {
                        resetRendererPosition(this.queue.advancePlayingPeriod().info.startPositionUs);
                        updatePlayingPeriodRenderers(null);
                    }
                    maybeContinueLoading();
                }
            }

            private void handleContinueLoadingRequested(MediaPeriod mediaPeriod) {
                if (this.queue.isLoading(mediaPeriod) != null) {
                    this.queue.reevaluateBuffer(this.rendererPositionUs);
                    maybeContinueLoading();
                }
            }

            private void maybeContinueLoading() {
                MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
                long nextLoadPositionUs = loadingPeriod.getNextLoadPositionUs();
                if (nextLoadPositionUs == Long.MIN_VALUE) {
                    setIsLoading(false);
                    return;
                }
                boolean shouldContinueLoading = this.loadControl.shouldContinueLoading(nextLoadPositionUs - loadingPeriod.toPeriodTime(this.rendererPositionUs), this.mediaClock.getPlaybackParameters().speed);
                setIsLoading(shouldContinueLoading);
                if (shouldContinueLoading) {
                    loadingPeriod.continueLoading(this.rendererPositionUs);
                }
            }

            private void updatePlayingPeriodRenderers(@Nullable MediaPeriodHolder mediaPeriodHolder) throws ExoPlaybackException {
                MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                if (playingPeriod == null) {
                    return;
                }
                if (mediaPeriodHolder != playingPeriod) {
                    boolean[] zArr = new boolean[this.renderers.length];
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.renderers;
                        if (i < rendererArr.length) {
                            Renderer renderer = rendererArr[i];
                            zArr[i] = renderer.getState() != 0;
                            if (playingPeriod.trackSelectorResult.isRendererEnabled(i)) {
                                i2++;
                            }
                            if (zArr[i] && (!playingPeriod.trackSelectorResult.isRendererEnabled(i) || (renderer.isCurrentStreamFinal() && renderer.getStream() == mediaPeriodHolder.sampleStreams[i]))) {
                                disableRenderer(renderer);
                            }
                            i++;
                        } else {
                            this.playbackInfo = this.playbackInfo.copyWithTrackInfo(playingPeriod.trackGroups, playingPeriod.trackSelectorResult);
                            enableRenderers(zArr, i2);
                            return;
                        }
                    }
                }
            }

            private void enableRenderers(boolean[] zArr, int i) throws ExoPlaybackException {
                this.enabledRenderers = new Renderer[i];
                i = this.queue.getPlayingPeriod();
                int i2 = 0;
                for (int i3 = 0; i3 < this.renderers.length; i3++) {
                    if (i.trackSelectorResult.isRendererEnabled(i3)) {
                        int i4 = i2 + 1;
                        enableRenderer(i3, zArr[i3], i2);
                        i2 = i4;
                    }
                }
            }

            private void enableRenderer(int i, boolean z, int i2) throws ExoPlaybackException {
                MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                Renderer renderer = this.renderers[i];
                this.enabledRenderers[i2] = renderer;
                if (renderer.getState() == 0) {
                    i2 = playingPeriod.trackSelectorResult;
                    RendererConfiguration rendererConfiguration = i2.rendererConfigurations[i];
                    Format[] formats = getFormats(i2.selections.get(i));
                    i2 = (this.playWhenReady == 0 || this.playbackInfo.playbackState != 3) ? 0 : 1;
                    boolean z2 = (z || i2 == 0) ? false : true;
                    renderer.enable(rendererConfiguration, formats, playingPeriod.sampleStreams[i], this.rendererPositionUs, z2, playingPeriod.getRendererOffset());
                    this.mediaClock.onRendererEnabled(renderer);
                    if (i2 != 0) {
                        renderer.start();
                    }
                }
            }

            private boolean rendererWaitingForNextStream(Renderer renderer) {
                MediaPeriodHolder mediaPeriodHolder = this.queue.getReadingPeriod().next;
                return (mediaPeriodHolder == null || !mediaPeriodHolder.prepared || renderer.hasReadStreamToEnd() == null) ? null : true;
            }

            @NonNull
            private static Format[] getFormats(TrackSelection trackSelection) {
                int length = trackSelection != null ? trackSelection.length() : 0;
                Format[] formatArr = new Format[length];
                for (int i = 0; i < length; i++) {
                    formatArr[i] = trackSelection.getFormat(i);
                }
                return formatArr;
            }
        }
