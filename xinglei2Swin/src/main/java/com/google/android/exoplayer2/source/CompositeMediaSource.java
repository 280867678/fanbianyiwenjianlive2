package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSource.SourceInfoRefreshListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.HashMap;

public abstract class CompositeMediaSource<T> extends BaseMediaSource {
    private final HashMap<T, CompositeMediaSource$MediaSourceAndListener> childSources = new HashMap();
    private Handler eventHandler;
    private ExoPlayer player;

    private final class ForwardingEventListener implements MediaSourceEventListener {
        private MediaSourceEventListener$EventDispatcher eventDispatcher;
        @Nullable
        private final T id;

        public ForwardingEventListener(@Nullable T t) {
            this.eventDispatcher = CompositeMediaSource.this.createEventDispatcher(null);
            this.id = t;
        }

        public void onMediaPeriodCreated(int i, MediaPeriodId mediaPeriodId) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.mediaPeriodCreated();
            }
        }

        public void onMediaPeriodReleased(int i, MediaPeriodId mediaPeriodId) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.mediaPeriodReleased();
            }
        }

        public void onLoadStarted(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.loadStarted(mediaSourceEventListener$LoadEventInfo, maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData));
            }
        }

        public void onLoadCompleted(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.loadCompleted(mediaSourceEventListener$LoadEventInfo, maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData));
            }
        }

        public void onLoadCanceled(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.loadCanceled(mediaSourceEventListener$LoadEventInfo, maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData));
            }
        }

        public void onLoadError(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData, IOException iOException, boolean z) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.loadError(mediaSourceEventListener$LoadEventInfo, maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData), iOException, z);
            }
        }

        public void onReadingStarted(int i, MediaPeriodId mediaPeriodId) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.readingStarted();
            }
        }

        public void onUpstreamDiscarded(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.upstreamDiscarded(maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData));
            }
        }

        public void onDownstreamFormatChanged(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            if (maybeUpdateEventDispatcher(i, mediaPeriodId) != 0) {
                this.eventDispatcher.downstreamFormatChanged(maybeUpdateMediaLoadData(mediaSourceEventListener$MediaLoadData));
            }
        }

        private boolean maybeUpdateEventDispatcher(int i, @Nullable MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId != null) {
                mediaPeriodId = CompositeMediaSource.this.getMediaPeriodIdForChildMediaPeriodId(this.id, mediaPeriodId);
                if (mediaPeriodId == null) {
                    return false;
                }
            }
            mediaPeriodId = null;
            i = CompositeMediaSource.this.getWindowIndexForChildWindowIndex(this.id, i);
            MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher = this.eventDispatcher;
            if (!(mediaSourceEventListener$EventDispatcher.windowIndex == i && Util.areEqual(mediaSourceEventListener$EventDispatcher.mediaPeriodId, mediaPeriodId))) {
                this.eventDispatcher = CompositeMediaSource.this.createEventDispatcher(i, mediaPeriodId, 0);
            }
            return true;
        }

        private MediaSourceEventListener$MediaLoadData maybeUpdateMediaLoadData(MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
            long mediaTimeForChildMediaTime = CompositeMediaSource.this.getMediaTimeForChildMediaTime(this.id, mediaSourceEventListener$MediaLoadData.mediaStartTimeMs);
            long mediaTimeForChildMediaTime2 = CompositeMediaSource.this.getMediaTimeForChildMediaTime(this.id, mediaSourceEventListener$MediaLoadData.mediaEndTimeMs);
            if (mediaTimeForChildMediaTime == mediaSourceEventListener$MediaLoadData.mediaStartTimeMs && mediaTimeForChildMediaTime2 == mediaSourceEventListener$MediaLoadData.mediaEndTimeMs) {
                return mediaSourceEventListener$MediaLoadData;
            }
            return new MediaSourceEventListener$MediaLoadData(mediaSourceEventListener$MediaLoadData.dataType, mediaSourceEventListener$MediaLoadData.trackType, mediaSourceEventListener$MediaLoadData.trackFormat, mediaSourceEventListener$MediaLoadData.trackSelectionReason, mediaSourceEventListener$MediaLoadData.trackSelectionData, mediaTimeForChildMediaTime, mediaTimeForChildMediaTime2);
        }
    }

    @Nullable
    protected MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(@Nullable T t, MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    protected long getMediaTimeForChildMediaTime(@Nullable T t, long j) {
        return j;
    }

    protected int getWindowIndexForChildWindowIndex(@Nullable T t, int i) {
        return i;
    }

    protected abstract void onChildSourceInfoRefreshed(@Nullable T t, MediaSource mediaSource, Timeline timeline, @Nullable Object obj);

    protected CompositeMediaSource() {
    }

    @CallSuper
    public void prepareSourceInternal(ExoPlayer exoPlayer, boolean z) {
        this.player = exoPlayer;
        this.eventHandler = new Handler();
    }

    @CallSuper
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        for (CompositeMediaSource$MediaSourceAndListener compositeMediaSource$MediaSourceAndListener : this.childSources.values()) {
            compositeMediaSource$MediaSourceAndListener.mediaSource.maybeThrowSourceInfoRefreshError();
        }
    }

    @CallSuper
    public void releaseSourceInternal() {
        for (CompositeMediaSource$MediaSourceAndListener compositeMediaSource$MediaSourceAndListener : this.childSources.values()) {
            compositeMediaSource$MediaSourceAndListener.mediaSource.releaseSource(compositeMediaSource$MediaSourceAndListener.listener);
            compositeMediaSource$MediaSourceAndListener.mediaSource.removeEventListener(compositeMediaSource$MediaSourceAndListener.eventListener);
        }
        this.childSources.clear();
        this.player = null;
    }

    protected final void prepareChildSource(@Nullable final T t, MediaSource mediaSource) {
        Assertions.checkArgument(this.childSources.containsKey(t) ^ 1);
        SourceInfoRefreshListener anonymousClass1 = new SourceInfoRefreshListener() {
            public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline, @Nullable Object obj) {
                CompositeMediaSource.this.onChildSourceInfoRefreshed(t, mediaSource, timeline, obj);
            }
        };
        MediaSourceEventListener forwardingEventListener = new ForwardingEventListener(t);
        this.childSources.put(t, new CompositeMediaSource$MediaSourceAndListener(mediaSource, anonymousClass1, forwardingEventListener));
        mediaSource.addEventListener(this.eventHandler, forwardingEventListener);
        mediaSource.prepareSource(this.player, false, anonymousClass1);
    }

    protected final void releaseChildSource(@Nullable T t) {
        CompositeMediaSource$MediaSourceAndListener compositeMediaSource$MediaSourceAndListener = (CompositeMediaSource$MediaSourceAndListener) this.childSources.remove(t);
        compositeMediaSource$MediaSourceAndListener.mediaSource.releaseSource(compositeMediaSource$MediaSourceAndListener.listener);
        compositeMediaSource$MediaSourceAndListener.mediaSource.removeEventListener(compositeMediaSource$MediaSourceAndListener.eventListener);
    }
}
