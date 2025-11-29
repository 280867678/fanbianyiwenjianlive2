package com.google.android.exoplayer2.util;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo;
import com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.utils.ConstantUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import okhttp3.HttpUrl;

public class EventLogger implements AnalyticsListener {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT = NumberFormat.getInstance(Locale.US);
    private final Period period = new Period();
    private final long startTimeMs = SystemClock.elapsedRealtime();
    @Nullable
    private final MappingTrackSelector trackSelector;
    private final Window window = new Window();

    private static String getAdaptiveSupportString(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    private static String getDiscontinuityReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "INTERNAL" : "AD_INSERTION" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    private static String getFormatSupportString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    private static String getRepeatModeString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private static String getStateString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    private static String getTimelineChangeReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "DYNAMIC" : "RESET" : "PREPARED";
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    public void onBandwidthEstimate(EventTime eventTime, int i, long j, long j2) {
    }

    public void onLoadCanceled(EventTime eventTime, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onLoadCompleted(EventTime eventTime, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    public void onLoadStarted(EventTime eventTime, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
    }

    static {
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
        TIME_FORMAT.setGroupingUsed(false);
    }

    public EventLogger(@Nullable MappingTrackSelector mappingTrackSelector) {
        this.trackSelector = mappingTrackSelector;
    }

    public void onLoadingChanged(EventTime eventTime, boolean z) {
        logd(eventTime, PlayRecord.FLOW_TAG_LOADING, Boolean.toString(z));
    }

    public void onPlayerStateChanged(EventTime eventTime, boolean z, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(z);
        stringBuilder.append(", ");
        stringBuilder.append(getStateString(i));
        logd(eventTime, TransferTable.COLUMN_STATE, stringBuilder.toString());
    }

    public void onRepeatModeChanged(EventTime eventTime, int i) {
        logd(eventTime, "repeatMode", getRepeatModeString(i));
    }

    public void onShuffleModeChanged(EventTime eventTime, boolean z) {
        logd(eventTime, "shuffleModeEnabled", Boolean.toString(z));
    }

    public void onPositionDiscontinuity(EventTime eventTime, int i) {
        logd(eventTime, "positionDiscontinuity", getDiscontinuityReasonString(i));
    }

    public void onSeekStarted(EventTime eventTime) {
        logd(eventTime, "seekStarted");
    }

    public void onPlaybackParametersChanged(EventTime eventTime, PlaybackParameters playbackParameters) {
        logd(eventTime, "playbackParameters", Util.formatInvariant("speed=%.2f, pitch=%.2f, skipSilence=%s", new Object[]{Float.valueOf(playbackParameters.speed), Float.valueOf(playbackParameters.pitch), Boolean.valueOf(playbackParameters.skipSilence)}));
    }

    public void onTimelineChanged(EventTime eventTime, int i) {
        String str;
        int periodCount = eventTime.timeline.getPeriodCount();
        int windowCount = eventTime.timeline.getWindowCount();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("timelineChanged [");
        stringBuilder.append(getEventTimeString(eventTime));
        stringBuilder.append(", periodCount=");
        stringBuilder.append(periodCount);
        stringBuilder.append(", windowCount=");
        stringBuilder.append(windowCount);
        stringBuilder.append(", reason=");
        stringBuilder.append(getTimelineChangeReasonString(i));
        logd(stringBuilder.toString());
        i = 0;
        int i2 = 0;
        while (true) {
            str = "]";
            if (i2 >= Math.min(periodCount, 3)) {
                break;
            }
            eventTime.timeline.getPeriod(i2, this.period);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("  period [");
            stringBuilder2.append(getTimeString(this.period.getDurationMs()));
            stringBuilder2.append(str);
            logd(stringBuilder2.toString());
            i2++;
        }
        String str2 = "  ...";
        if (periodCount > 3) {
            logd(str2);
        }
        while (i < Math.min(windowCount, 3)) {
            eventTime.timeline.getWindow(i, this.window);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("  window [");
            stringBuilder3.append(getTimeString(this.window.getDurationMs()));
            String str3 = ", ";
            stringBuilder3.append(str3);
            stringBuilder3.append(this.window.isSeekable);
            stringBuilder3.append(str3);
            stringBuilder3.append(this.window.isDynamic);
            stringBuilder3.append(str);
            logd(stringBuilder3.toString());
            i++;
        }
        if (windowCount > 3) {
            logd(str2);
        }
        logd(str);
    }

    public void onPlayerError(EventTime eventTime, ExoPlaybackException exoPlaybackException) {
        loge(eventTime, "playerFailed", exoPlaybackException);
    }

    public void onTracksChanged(EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        MappingTrackSelector mappingTrackSelector = this.trackSelector;
        MappingTrackSelector$MappedTrackInfo currentMappedTrackInfo = mappingTrackSelector != null ? mappingTrackSelector.getCurrentMappedTrackInfo() : null;
        if (currentMappedTrackInfo == null) {
            logd(eventTime, "tracksChanged", HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        String str;
        String str2;
        String str3;
        EventTime eventTime2 = eventTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tracksChanged [");
        stringBuilder.append(getEventTimeString(eventTime));
        String str4 = ", ";
        stringBuilder.append(str4);
        logd(stringBuilder.toString());
        int rendererCount = currentMappedTrackInfo.getRendererCount();
        int i = 0;
        while (true) {
            String str5 = ", supported=";
            String str6 = " Track:";
            String str7 = "    Group:";
            str = "  ]";
            String str8 = "      ";
            String str9 = "    ]";
            str2 = " [";
            if (i >= rendererCount) {
                break;
            }
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i);
            TrackSelection trackSelection = trackSelectionArray.get(i);
            if (trackGroups.length > 0) {
                String str10;
                StringBuilder stringBuilder2 = new StringBuilder();
                trackGroupArray = rendererCount;
                stringBuilder2.append("  Renderer:");
                stringBuilder2.append(i);
                stringBuilder2.append(str2);
                logd(stringBuilder2.toString());
                rendererCount = 0;
                while (rendererCount < trackGroups.length) {
                    TrackGroup trackGroup = trackGroups.get(rendererCount);
                    TrackGroupArray trackGroupArray2 = trackGroups;
                    str10 = str;
                    str = getAdaptiveSupportString(trackGroup.length, currentMappedTrackInfo.getAdaptiveSupport(i, rendererCount, false));
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str7);
                    stringBuilder3.append(rendererCount);
                    stringBuilder3.append(", adaptive_supported=");
                    stringBuilder3.append(str);
                    stringBuilder3.append(str2);
                    logd(stringBuilder3.toString());
                    int i2 = 0;
                    while (i2 < trackGroup.length) {
                        String trackStatusString = getTrackStatusString(trackSelection, trackGroup, i2);
                        String formatSupportString = getFormatSupportString(currentMappedTrackInfo.getTrackSupport(i, rendererCount, i2));
                        str3 = str2;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(str8);
                        stringBuilder4.append(trackStatusString);
                        stringBuilder4.append(str6);
                        stringBuilder4.append(i2);
                        stringBuilder4.append(str4);
                        stringBuilder4.append(Format.toLogString(trackGroup.getFormat(i2)));
                        stringBuilder4.append(str5);
                        stringBuilder4.append(formatSupportString);
                        logd(stringBuilder4.toString());
                        i2++;
                        str2 = str3;
                    }
                    str3 = str2;
                    logd(str9);
                    rendererCount++;
                    TrackSelectionArray trackSelectionArray2 = trackSelectionArray;
                    trackGroups = trackGroupArray2;
                    str = str10;
                }
                str10 = str;
                if (trackSelection != null) {
                    for (rendererCount = 0; rendererCount < trackSelection.length(); rendererCount++) {
                        Metadata metadata = trackSelection.getFormat(rendererCount).metadata;
                        if (metadata != null) {
                            logd("    Metadata [");
                            printMetadata(metadata, str8);
                            logd(str9);
                            break;
                        }
                    }
                }
                logd(str10);
            } else {
                trackGroupArray = rendererCount;
            }
            i++;
            rendererCount = trackGroupArray;
        }
        String str11 = str;
        str3 = str2;
        TrackGroupArray unmappedTrackGroups = currentMappedTrackInfo.getUnmappedTrackGroups();
        if (unmappedTrackGroups.length > 0) {
            logd("  Renderer:None [");
            int i3 = 0;
            while (i3 < unmappedTrackGroups.length) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append(str7);
                stringBuilder5.append(i3);
                str = str3;
                stringBuilder5.append(str);
                logd(stringBuilder5.toString());
                TrackGroup trackGroup2 = unmappedTrackGroups.get(i3);
                for (int i4 = 0; i4 < trackGroup2.length; i4++) {
                    formatSupportString = getTrackStatusString(false);
                    String formatSupportString2 = getFormatSupportString(0);
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str8);
                    stringBuilder3.append(formatSupportString);
                    stringBuilder3.append(str6);
                    stringBuilder3.append(i4);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(Format.toLogString(trackGroup2.getFormat(i4)));
                    stringBuilder3.append(str5);
                    stringBuilder3.append(formatSupportString2);
                    logd(stringBuilder3.toString());
                }
                logd(str9);
                i3++;
                str3 = str;
            }
            logd(str11);
        }
        logd("]");
    }

    public void onSeekProcessed(EventTime eventTime) {
        logd(eventTime, "seekProcessed");
    }

    public void onMetadata(EventTime eventTime, Metadata metadata) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("metadata [");
        stringBuilder.append(getEventTimeString(eventTime));
        stringBuilder.append(", ");
        logd(stringBuilder.toString());
        printMetadata(metadata, ConstantUtils.PLACEHOLDER_STR_TWO);
        logd("]");
    }

    public void onDecoderEnabled(EventTime eventTime, int i, DecoderCounters decoderCounters) {
        logd(eventTime, "decoderEnabled", getTrackTypeString(i));
    }

    public void onAudioSessionId(EventTime eventTime, int i) {
        logd(eventTime, "audioSessionId", Integer.toString(i));
    }

    public void onDecoderInitialized(EventTime eventTime, int i, String str, long j) {
        j = new StringBuilder();
        j.append(getTrackTypeString(i));
        j.append(", ");
        j.append(str);
        logd(eventTime, "decoderInitialized", j.toString());
    }

    public void onDecoderInputFormatChanged(EventTime eventTime, int i, Format format) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getTrackTypeString(i));
        stringBuilder.append(", ");
        stringBuilder.append(Format.toLogString(format));
        logd(eventTime, "decoderInputFormatChanged", stringBuilder.toString());
    }

    public void onDecoderDisabled(EventTime eventTime, int i, DecoderCounters decoderCounters) {
        logd(eventTime, "decoderDisabled", getTrackTypeString(i));
    }

    public void onAudioUnderrun(EventTime eventTime, int i, long j, long j2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        i = ", ";
        stringBuilder.append(i);
        stringBuilder.append(j);
        stringBuilder.append(i);
        stringBuilder.append(j2);
        stringBuilder.append("]");
        loge(eventTime, "audioTrackUnderrun", stringBuilder.toString(), null);
    }

    public void onDroppedVideoFrames(EventTime eventTime, int i, long j) {
        logd(eventTime, "droppedFrames", Integer.toString(i));
    }

    public void onVideoSizeChanged(EventTime eventTime, int i, int i2, int i3, float f) {
        i3 = new StringBuilder();
        i3.append(i);
        i3.append(", ");
        i3.append(i2);
        logd(eventTime, "videoSizeChanged", i3.toString());
    }

    public void onRenderedFirstFrame(EventTime eventTime, Surface surface) {
        logd(eventTime, "renderedFirstFrame", surface.toString());
    }

    public void onMediaPeriodCreated(EventTime eventTime) {
        logd(eventTime, "mediaPeriodCreated");
    }

    public void onMediaPeriodReleased(EventTime eventTime) {
        logd(eventTime, "mediaPeriodReleased");
    }

    public void onLoadError(EventTime eventTime, MediaSourceEventListener$LoadEventInfo mediaSourceEventListener$LoadEventInfo, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData, IOException iOException, boolean z) {
        printInternalError(eventTime, "loadError", iOException);
    }

    public void onReadingStarted(EventTime eventTime) {
        logd(eventTime, "mediaPeriodReadingStarted");
    }

    public void onViewportSizeChange(EventTime eventTime, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append(", ");
        stringBuilder.append(i2);
        logd(eventTime, "viewportSizeChanged", stringBuilder.toString());
    }

    public void onNetworkTypeChanged(EventTime eventTime, @Nullable NetworkInfo networkInfo) {
        logd(eventTime, "networkTypeChanged", networkInfo == null ? SchedulerSupport.NONE : networkInfo.toString());
    }

    public void onUpstreamDiscarded(EventTime eventTime, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
        logd(eventTime, "upstreamDiscarded", Format.toLogString(mediaSourceEventListener$MediaLoadData.trackFormat));
    }

    public void onDownstreamFormatChanged(EventTime eventTime, MediaSourceEventListener$MediaLoadData mediaSourceEventListener$MediaLoadData) {
        logd(eventTime, "downstreamFormatChanged", Format.toLogString(mediaSourceEventListener$MediaLoadData.trackFormat));
    }

    public void onDrmSessionManagerError(EventTime eventTime, Exception exception) {
        printInternalError(eventTime, "drmSessionManagerError", exception);
    }

    public void onDrmKeysRestored(EventTime eventTime) {
        logd(eventTime, "drmKeysRestored");
    }

    public void onDrmKeysRemoved(EventTime eventTime) {
        logd(eventTime, "drmKeysRemoved");
    }

    public void onDrmKeysLoaded(EventTime eventTime) {
        logd(eventTime, "drmKeysLoaded");
    }

    protected void logd(String str) {
        Log.d(TAG, str);
    }

    protected void loge(String str, Throwable th) {
        Log.e(TAG, str, th);
    }

    private void logd(EventTime eventTime, String str) {
        logd(getEventString(eventTime, str));
    }

    private void logd(EventTime eventTime, String str, String str2) {
        logd(getEventString(eventTime, str, str2));
    }

    private void loge(EventTime eventTime, String str, Throwable th) {
        loge(getEventString(eventTime, str), th);
    }

    private void loge(EventTime eventTime, String str, String str2, Throwable th) {
        loge(getEventString(eventTime, str, str2), th);
    }

    private void printInternalError(EventTime eventTime, String str, Exception exception) {
        loge(eventTime, "internalError", str, exception);
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i = 0; i < metadata.length(); i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(metadata.get(i));
            logd(stringBuilder.toString());
        }
    }

    private String getEventString(EventTime eventTime, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" [");
        stringBuilder.append(getEventTimeString(eventTime));
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String getEventString(EventTime eventTime, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" [");
        stringBuilder.append(getEventTimeString(eventTime));
        stringBuilder.append(", ");
        stringBuilder.append(str2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private String getEventTimeString(EventTime eventTime) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("window=");
        stringBuilder2.append(eventTime.windowIndex);
        String stringBuilder3 = stringBuilder2.toString();
        if (eventTime.mediaPeriodId != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder3);
            stringBuilder.append(", period=");
            stringBuilder.append(eventTime.mediaPeriodId.periodIndex);
            stringBuilder3 = stringBuilder.toString();
            if (eventTime.mediaPeriodId.isAd()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder3);
                stringBuilder.append(", adGroup=");
                stringBuilder.append(eventTime.mediaPeriodId.adGroupIndex);
                stringBuilder3 = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder3);
                stringBuilder.append(", ad=");
                stringBuilder.append(eventTime.mediaPeriodId.adIndexInAdGroup);
                stringBuilder3 = stringBuilder.toString();
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(getTimeString(eventTime.realtimeMs - this.startTimeMs));
        String str = ", ";
        stringBuilder.append(str);
        stringBuilder.append(getTimeString(eventTime.currentPlaybackPositionMs));
        stringBuilder.append(str);
        stringBuilder.append(stringBuilder3);
        return stringBuilder.toString();
    }

    private static String getTimeString(long j) {
        return j == C.TIME_UNSET ? "?" : TIME_FORMAT.format((double) (((float) j) / 1000.0f));
    }

    private static String getTrackStatusString(TrackSelection trackSelection, TrackGroup trackGroup, int i) {
        trackSelection = (trackSelection == null || trackSelection.getTrackGroup() != trackGroup || trackSelection.indexOf(i) == -1) ? null : true;
        return getTrackStatusString(trackSelection);
    }

    private static String getTrackTypeString(int i) {
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 4) {
            return TtmlNode.TAG_METADATA;
        }
        if (i == 5) {
            return SchedulerSupport.NONE;
        }
        if (i >= 10000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("custom (");
            stringBuilder.append(i);
            stringBuilder.append(")");
            i = stringBuilder.toString();
        } else {
            i = "?";
        }
        return i;
    }
}
