package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Player.TextComponent;
import com.google.android.exoplayer2.Player.VideoComponent;
import com.google.android.exoplayer2.PlayerMessage.Target;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

final class ExoPlayerImpl implements ExoPlayer {
    private static final String TAG = "ExoPlayerImpl";
    private final TrackSelectorResult emptyTrackSelectorResult;
    private final Handler eventHandler;
    private boolean hasPendingPrepare;
    private boolean hasPendingSeek;
    private final ExoPlayerImplInternal internalPlayer;
    private final Handler internalPlayerHandler;
    private final CopyOnWriteArraySet<Player$EventListener> listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    private int pendingOperationAcks;
    private final ArrayDeque<ExoPlayerImpl$PlaybackInfoUpdate> pendingPlaybackInfoUpdates;
    private final Period period;
    private boolean playWhenReady;
    @Nullable
    private ExoPlaybackException playbackError;
    private PlaybackInfo playbackInfo;
    private PlaybackParameters playbackParameters;
    private final Renderer[] renderers;
    private int repeatMode;
    private boolean shuffleModeEnabled;
    private final TrackSelector trackSelector;
    private final Window window;

    public TextComponent getTextComponent() {
        return null;
    }

    public VideoComponent getVideoComponent() {
        return null;
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] rendererArr, TrackSelector trackSelector, LoadControl loadControl, Clock clock) {
        ExoPlayerImpl exoPlayerImpl = this;
        Renderer[] rendererArr2 = rendererArr;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Init ");
        stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder.append(" [");
        stringBuilder.append(ExoPlayerLibraryInfo.VERSION_SLASHY);
        stringBuilder.append("] [");
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append("]");
        Log.i(TAG, stringBuilder.toString());
        Assertions.checkState(rendererArr2.length > 0);
        exoPlayerImpl.renderers = (Renderer[]) Assertions.checkNotNull(rendererArr);
        exoPlayerImpl.trackSelector = (TrackSelector) Assertions.checkNotNull(trackSelector);
        exoPlayerImpl.playWhenReady = false;
        exoPlayerImpl.repeatMode = 0;
        exoPlayerImpl.shuffleModeEnabled = false;
        exoPlayerImpl.listeners = new CopyOnWriteArraySet();
        exoPlayerImpl.emptyTrackSelectorResult = new TrackSelectorResult(new RendererConfiguration[rendererArr2.length], new TrackSelection[rendererArr2.length], null);
        exoPlayerImpl.window = new Window();
        exoPlayerImpl.period = new Period();
        exoPlayerImpl.playbackParameters = PlaybackParameters.DEFAULT;
        exoPlayerImpl.eventHandler = new ExoPlayerImpl$1(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        exoPlayerImpl.playbackInfo = new PlaybackInfo(Timeline.EMPTY, 0, TrackGroupArray.EMPTY, exoPlayerImpl.emptyTrackSelectorResult);
        exoPlayerImpl.pendingPlaybackInfoUpdates = new ArrayDeque();
        exoPlayerImpl.internalPlayer = new ExoPlayerImplInternal(rendererArr, trackSelector, exoPlayerImpl.emptyTrackSelectorResult, loadControl, exoPlayerImpl.playWhenReady, exoPlayerImpl.repeatMode, exoPlayerImpl.shuffleModeEnabled, exoPlayerImpl.eventHandler, this, clock);
        exoPlayerImpl.internalPlayerHandler = new Handler(exoPlayerImpl.internalPlayer.getPlaybackLooper());
    }

    public Looper getPlaybackLooper() {
        return this.internalPlayer.getPlaybackLooper();
    }

    public void addListener(Player$EventListener player$EventListener) {
        this.listeners.add(player$EventListener);
    }

    public void removeListener(Player$EventListener player$EventListener) {
        this.listeners.remove(player$EventListener);
    }

    public int getPlaybackState() {
        return this.playbackInfo.playbackState;
    }

    @Nullable
    public ExoPlaybackException getPlaybackError() {
        return this.playbackError;
    }

    public void prepare(MediaSource mediaSource) {
        prepare(mediaSource, true, true);
    }

    public void prepare(MediaSource mediaSource, boolean z, boolean z2) {
        this.playbackError = null;
        PlaybackInfo resetPlaybackInfo = getResetPlaybackInfo(z, z2, 2);
        this.hasPendingPrepare = true;
        this.pendingOperationAcks++;
        this.internalPlayer.prepare(mediaSource, z, z2);
        updatePlaybackInfo(resetPlaybackInfo, false, 4, 1, false, false);
    }

    public void setPlayWhenReady(boolean z) {
        if (this.playWhenReady != z) {
            this.playWhenReady = z;
            this.internalPlayer.setPlayWhenReady(z);
            updatePlaybackInfo(this.playbackInfo, false, 4, 1, false, true);
        }
    }

    public boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public void setRepeatMode(int i) {
        if (this.repeatMode != i) {
            this.repeatMode = i;
            this.internalPlayer.setRepeatMode(i);
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                ((Player$EventListener) it.next()).onRepeatModeChanged(i);
            }
        }
    }

    public int getRepeatMode() {
        return this.repeatMode;
    }

    public void setShuffleModeEnabled(boolean z) {
        if (this.shuffleModeEnabled != z) {
            this.shuffleModeEnabled = z;
            this.internalPlayer.setShuffleModeEnabled(z);
            Iterator it = this.listeners.iterator();
            while (it.hasNext()) {
                ((Player$EventListener) it.next()).onShuffleModeEnabledChanged(z);
            }
        }
    }

    public boolean getShuffleModeEnabled() {
        return this.shuffleModeEnabled;
    }

    public boolean isLoading() {
        return this.playbackInfo.isLoading;
    }

    public void seekToDefaultPosition() {
        seekToDefaultPosition(getCurrentWindowIndex());
    }

    public void seekToDefaultPosition(int i) {
        seekTo(i, C.TIME_UNSET);
    }

    public void seekTo(long j) {
        seekTo(getCurrentWindowIndex(), j);
    }

    public void seekTo(int i, long j) {
        Timeline timeline = this.playbackInfo.timeline;
        if (i < 0 || (!timeline.isEmpty() && i >= timeline.getWindowCount())) {
            throw new IllegalSeekPositionException(timeline, i, j);
        }
        this.hasPendingSeek = true;
        this.pendingOperationAcks++;
        if (isPlayingAd()) {
            Log.w(TAG, "seekTo ignored because an ad is playing");
            this.eventHandler.obtainMessage(0, 1, -1, this.playbackInfo).sendToTarget();
            return;
        }
        this.maskingWindowIndex = i;
        if (timeline.isEmpty()) {
            this.maskingWindowPositionMs = j == C.TIME_UNSET ? 0 : j;
            this.maskingPeriodIndex = 0;
        } else {
            long defaultPositionUs = j == C.TIME_UNSET ? timeline.getWindow(i, this.window).getDefaultPositionUs() : C.msToUs(j);
            Pair periodPosition = timeline.getPeriodPosition(this.window, this.period, i, defaultPositionUs);
            this.maskingWindowPositionMs = C.usToMs(defaultPositionUs);
            this.maskingPeriodIndex = ((Integer) periodPosition.first).intValue();
        }
        this.internalPlayer.seekTo(timeline, i, C.msToUs(j));
        i = this.listeners.iterator();
        while (i.hasNext() != null) {
            ((Player$EventListener) i.next()).onPositionDiscontinuity(1);
        }
    }

    public void setPlaybackParameters(@Nullable PlaybackParameters playbackParameters) {
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.DEFAULT;
        }
        this.internalPlayer.setPlaybackParameters(playbackParameters);
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    public void setSeekParameters(@Nullable SeekParameters seekParameters) {
        if (seekParameters == null) {
            seekParameters = SeekParameters.DEFAULT;
        }
        this.internalPlayer.setSeekParameters(seekParameters);
    }

    @Nullable
    public Object getCurrentTag() {
        int currentWindowIndex = getCurrentWindowIndex();
        if (currentWindowIndex > this.playbackInfo.timeline.getWindowCount()) {
            return null;
        }
        return this.playbackInfo.timeline.getWindow(currentWindowIndex, this.window, true).tag;
    }

    public void stop() {
        stop(false);
    }

    public void stop(boolean z) {
        if (z) {
            this.playbackError = null;
        }
        PlaybackInfo resetPlaybackInfo = getResetPlaybackInfo(z, z, 1);
        this.pendingOperationAcks++;
        this.internalPlayer.stop(z);
        updatePlaybackInfo(resetPlaybackInfo, false, 4, 1, false, false);
    }

    public void release() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Release ");
        stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder.append(" [");
        stringBuilder.append(ExoPlayerLibraryInfo.VERSION_SLASHY);
        String str = "] [";
        stringBuilder.append(str);
        stringBuilder.append(Util.DEVICE_DEBUG_INFO);
        stringBuilder.append(str);
        stringBuilder.append(ExoPlayerLibraryInfo.registeredModules());
        stringBuilder.append("]");
        Log.i(TAG, stringBuilder.toString());
        this.internalPlayer.release();
        this.eventHandler.removeCallbacksAndMessages(null);
    }

    public void sendMessages(ExoPlayer$ExoPlayerMessage... exoPlayer$ExoPlayerMessageArr) {
        for (ExoPlayer$ExoPlayerMessage exoPlayer$ExoPlayerMessage : exoPlayer$ExoPlayerMessageArr) {
            createMessage(exoPlayer$ExoPlayerMessage.target).setType(exoPlayer$ExoPlayerMessage.messageType).setPayload(exoPlayer$ExoPlayerMessage.message).send();
        }
    }

    public PlayerMessage createMessage(Target target) {
        return new PlayerMessage(this.internalPlayer, target, this.playbackInfo.timeline, getCurrentWindowIndex(), this.internalPlayerHandler);
    }

    public void blockingSendMessages(com.google.android.exoplayer2.ExoPlayer$ExoPlayerMessage... r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r8.length;
        r2 = 0;
        r3 = 0;
    L_0x0008:
        if (r3 >= r1) goto L_0x0028;
    L_0x000a:
        r4 = r8[r3];
        r5 = r4.target;
        r5 = r7.createMessage(r5);
        r6 = r4.messageType;
        r5 = r5.setType(r6);
        r4 = r4.message;
        r4 = r5.setPayload(r4);
        r4 = r4.send();
        r0.add(r4);
        r3 = r3 + 1;
        goto L_0x0008;
    L_0x0028:
        r8 = r0.iterator();
        r0 = 0;
    L_0x002d:
        r1 = r8.hasNext();
        if (r1 == 0) goto L_0x0047;
    L_0x0033:
        r1 = r8.next();
        r1 = (com.google.android.exoplayer2.PlayerMessage) r1;
        r3 = 1;
        r4 = r0;
        r0 = 1;
    L_0x003c:
        if (r0 == 0) goto L_0x0045;
    L_0x003e:
        r1.blockUntilDelivered();	 Catch:{ InterruptedException -> 0x0043 }
        r0 = 0;
        goto L_0x003c;
    L_0x0043:
        r4 = 1;
        goto L_0x003c;
    L_0x0045:
        r0 = r4;
        goto L_0x002d;
    L_0x0047:
        if (r0 == 0) goto L_0x0050;
    L_0x0049:
        r8 = java.lang.Thread.currentThread();
        r8.interrupt();
    L_0x0050:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImpl.blockingSendMessages(com.google.android.exoplayer2.ExoPlayer$ExoPlayerMessage[]):void");
    }

    public int getCurrentPeriodIndex() {
        if (shouldMaskPosition()) {
            return this.maskingPeriodIndex;
        }
        return this.playbackInfo.periodId.periodIndex;
    }

    public int getCurrentWindowIndex() {
        if (shouldMaskPosition()) {
            return this.maskingWindowIndex;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        return playbackInfo.timeline.getPeriod(playbackInfo.periodId.periodIndex, this.period).windowIndex;
    }

    public int getNextWindowIndex() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return -1;
        }
        return timeline.getNextWindowIndex(getCurrentWindowIndex(), this.repeatMode, this.shuffleModeEnabled);
    }

    public int getPreviousWindowIndex() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return -1;
        }
        return timeline.getPreviousWindowIndex(getCurrentWindowIndex(), this.repeatMode, this.shuffleModeEnabled);
    }

    public long getDuration() {
        Timeline timeline = this.playbackInfo.timeline;
        if (timeline.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (!isPlayingAd()) {
            return timeline.getWindow(getCurrentWindowIndex(), this.window).getDurationMs();
        }
        MediaPeriodId mediaPeriodId = this.playbackInfo.periodId;
        timeline.getPeriod(mediaPeriodId.periodIndex, this.period);
        return C.usToMs(this.period.getAdDurationUs(mediaPeriodId.adGroupIndex, mediaPeriodId.adIndexInAdGroup));
    }

    public long getCurrentPosition() {
        if (shouldMaskPosition()) {
            return this.maskingWindowPositionMs;
        }
        return playbackInfoPositionUsToWindowPositionMs(this.playbackInfo.positionUs);
    }

    public long getBufferedPosition() {
        if (shouldMaskPosition()) {
            return this.maskingWindowPositionMs;
        }
        return playbackInfoPositionUsToWindowPositionMs(this.playbackInfo.bufferedPositionUs);
    }

    public int getBufferedPercentage() {
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition != C.TIME_UNSET) {
            if (duration != C.TIME_UNSET) {
                if (duration == 0) {
                    return 100;
                }
                return Util.constrainValue((int) ((bufferedPosition * 100) / duration), 0, 100);
            }
        }
        return 0;
    }

    public boolean isCurrentWindowDynamic() {
        Timeline timeline = this.playbackInfo.timeline;
        return !timeline.isEmpty() && timeline.getWindow(getCurrentWindowIndex(), this.window).isDynamic;
    }

    public boolean isCurrentWindowSeekable() {
        Timeline timeline = this.playbackInfo.timeline;
        return !timeline.isEmpty() && timeline.getWindow(getCurrentWindowIndex(), this.window).isSeekable;
    }

    public boolean isPlayingAd() {
        return !shouldMaskPosition() && this.playbackInfo.periodId.isAd();
    }

    public int getCurrentAdGroupIndex() {
        return isPlayingAd() ? this.playbackInfo.periodId.adGroupIndex : -1;
    }

    public int getCurrentAdIndexInAdGroup() {
        return isPlayingAd() ? this.playbackInfo.periodId.adIndexInAdGroup : -1;
    }

    public long getContentPosition() {
        if (!isPlayingAd()) {
            return getCurrentPosition();
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        playbackInfo.timeline.getPeriod(playbackInfo.periodId.periodIndex, this.period);
        return this.period.getPositionInWindowMs() + C.usToMs(this.playbackInfo.contentPositionUs);
    }

    public int getRendererCount() {
        return this.renderers.length;
    }

    public int getRendererType(int i) {
        return this.renderers[i].getTrackType();
    }

    public TrackGroupArray getCurrentTrackGroups() {
        return this.playbackInfo.trackGroups;
    }

    public TrackSelectionArray getCurrentTrackSelections() {
        return this.playbackInfo.trackSelectorResult.selections;
    }

    public Timeline getCurrentTimeline() {
        return this.playbackInfo.timeline;
    }

    public Object getCurrentManifest() {
        return this.playbackInfo.manifest;
    }

    void handleEvent(Message message) {
        int i = message.what;
        boolean z = true;
        if (i == 0) {
            PlaybackInfo playbackInfo = (PlaybackInfo) message.obj;
            int i2 = message.arg1;
            if (message.arg2 == -1) {
                z = false;
            }
            handlePlaybackInfo(playbackInfo, i2, z, message.arg2);
        } else if (i == 1) {
            PlaybackParameters playbackParameters = (PlaybackParameters) message.obj;
            if (!this.playbackParameters.equals(playbackParameters)) {
                this.playbackParameters = playbackParameters;
                r0 = this.listeners.iterator();
                while (r0.hasNext()) {
                    ((Player$EventListener) r0.next()).onPlaybackParametersChanged(playbackParameters);
                }
            }
        } else if (i == 2) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
            this.playbackError = exoPlaybackException;
            r0 = this.listeners.iterator();
            while (r0.hasNext()) {
                ((Player$EventListener) r0.next()).onPlayerError(exoPlaybackException);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    private void handlePlaybackInfo(PlaybackInfo playbackInfo, int i, boolean z, int i2) {
        this.pendingOperationAcks -= i;
        if (this.pendingOperationAcks == 0) {
            if (playbackInfo.startPositionUs == C.TIME_UNSET) {
                playbackInfo = playbackInfo.fromNewPosition(playbackInfo.periodId, 0, playbackInfo.contentPositionUs);
            }
            PlaybackInfo playbackInfo2 = playbackInfo;
            if ((this.playbackInfo.timeline.isEmpty() == null || this.hasPendingPrepare != null) && playbackInfo2.timeline.isEmpty() != null) {
                this.maskingPeriodIndex = 0;
                this.maskingWindowIndex = 0;
                this.maskingWindowPositionMs = 0;
            }
            int i3 = this.hasPendingPrepare != null ? 0 : 2;
            boolean z2 = this.hasPendingSeek;
            this.hasPendingPrepare = false;
            this.hasPendingSeek = false;
            updatePlaybackInfo(playbackInfo2, z, i2, i3, z2, false);
        }
    }

    private PlaybackInfo getResetPlaybackInfo(boolean z, boolean z2, int i) {
        ExoPlayerImpl exoPlayerImpl = this;
        if (z) {
            exoPlayerImpl.maskingWindowIndex = 0;
            exoPlayerImpl.maskingPeriodIndex = 0;
            exoPlayerImpl.maskingWindowPositionMs = 0;
        } else {
            exoPlayerImpl.maskingWindowIndex = getCurrentWindowIndex();
            exoPlayerImpl.maskingPeriodIndex = getCurrentPeriodIndex();
            exoPlayerImpl.maskingWindowPositionMs = getCurrentPosition();
        }
        Timeline timeline = z2 ? Timeline.EMPTY : exoPlayerImpl.playbackInfo.timeline;
        Object obj = z2 ? null : exoPlayerImpl.playbackInfo.manifest;
        PlaybackInfo playbackInfo = exoPlayerImpl.playbackInfo;
        return new PlaybackInfo(timeline, obj, playbackInfo.periodId, playbackInfo.startPositionUs, playbackInfo.contentPositionUs, i, false, z2 ? TrackGroupArray.EMPTY : playbackInfo.trackGroups, z2 ? exoPlayerImpl.emptyTrackSelectorResult : exoPlayerImpl.playbackInfo.trackSelectorResult);
    }

    private void updatePlaybackInfo(PlaybackInfo playbackInfo, boolean z, int i, int i2, boolean z2, boolean z3) {
        int isEmpty = this.pendingPlaybackInfoUpdates.isEmpty() ^ 1;
        this.pendingPlaybackInfoUpdates.addLast(new ExoPlayerImpl$PlaybackInfoUpdate(playbackInfo, this.playbackInfo, this.listeners, this.trackSelector, z, i, i2, z2, this.playWhenReady, z3));
        this.playbackInfo = playbackInfo;
        if (isEmpty == 0) {
            while (!r0.pendingPlaybackInfoUpdates.isEmpty()) {
                ((ExoPlayerImpl$PlaybackInfoUpdate) r0.pendingPlaybackInfoUpdates.peekFirst()).notifyListeners();
                r0.pendingPlaybackInfoUpdates.removeFirst();
            }
        }
    }

    private long playbackInfoPositionUsToWindowPositionMs(long j) {
        j = C.usToMs(j);
        if (this.playbackInfo.periodId.isAd()) {
            return j;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        playbackInfo.timeline.getPeriod(playbackInfo.periodId.periodIndex, this.period);
        return j + this.period.getPositionInWindowMs();
    }

    private boolean shouldMaskPosition() {
        if (!this.playbackInfo.timeline.isEmpty()) {
            if (this.pendingOperationAcks <= 0) {
                return false;
            }
        }
        return true;
    }
}
