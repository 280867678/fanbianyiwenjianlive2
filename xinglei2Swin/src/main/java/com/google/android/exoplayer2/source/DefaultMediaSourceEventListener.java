package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import java.io.IOException;

public abstract class DefaultMediaSourceEventListener implements MediaSourceEventListener {
    public void onDownstreamFormatChanged(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onLoadCanceled(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onLoadCompleted(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onLoadError(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData, IOException iOException, boolean z) {
    }

    public void onLoadStarted(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onMediaPeriodCreated(int i, MediaPeriodId mediaPeriodId) {
    }

    public void onMediaPeriodReleased(int i, MediaPeriodId mediaPeriodId) {
    }

    public void onReadingStarted(int i, MediaPeriodId mediaPeriodId) {
    }

    public void onUpstreamDiscarded(int i, @Nullable MediaPeriodId mediaPeriodId, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }
}
