package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DefaultDashChunkSource implements DashChunkSource {
    private final int[] adaptationSetIndices;
    private final DataSource dataSource;
    private final long elapsedRealtimeOffsetMs;
    private IOException fatalError;
    private long liveEdgeTimeUs = C.TIME_UNSET;
    private DashManifest manifest;
    private final LoaderErrorThrower manifestLoaderErrorThrower;
    private final int maxSegmentsPerLoad;
    private boolean missingLastSegment;
    private int periodIndex;
    @Nullable
    private final PlayerEmsgHandler$PlayerTrackEmsgHandler playerTrackEmsgHandler;
    protected final DefaultDashChunkSource$RepresentationHolder[] representationHolders;
    private final TrackSelection trackSelection;
    private final int trackType;

    public static final class Factory implements DashChunkSource$Factory {
        private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
        private final int maxSegmentsPerLoad;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory factory) {
            this(factory, 1);
        }

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory factory, int i) {
            this.dataSourceFactory = factory;
            this.maxSegmentsPerLoad = i;
        }

        public DashChunkSource createDashChunkSource(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, int i, int[] iArr, TrackSelection trackSelection, int i2, long j, boolean z, boolean z2, @Nullable PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler) {
            return new DefaultDashChunkSource(loaderErrorThrower, dashManifest, i, iArr, trackSelection, i2, this.dataSourceFactory.createDataSource(), j, this.maxSegmentsPerLoad, z, z2, playerEmsgHandler$PlayerTrackEmsgHandler);
        }
    }

    public DefaultDashChunkSource(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, int i, int[] iArr, TrackSelection trackSelection, int i2, DataSource dataSource, long j, int i3, boolean z, boolean z2, @Nullable PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler) {
        TrackSelection trackSelection2 = trackSelection;
        this.manifestLoaderErrorThrower = loaderErrorThrower;
        this.manifest = dashManifest;
        this.adaptationSetIndices = iArr;
        this.trackSelection = trackSelection2;
        this.trackType = i2;
        this.dataSource = dataSource;
        this.periodIndex = i;
        this.elapsedRealtimeOffsetMs = j;
        this.maxSegmentsPerLoad = i3;
        this.playerTrackEmsgHandler = playerEmsgHandler$PlayerTrackEmsgHandler;
        long periodDurationUs = dashManifest.getPeriodDurationUs(i);
        List representations = getRepresentations();
        this.representationHolders = new DefaultDashChunkSource$RepresentationHolder[trackSelection.length()];
        for (int i4 = 0; i4 < r0.representationHolders.length; i4++) {
            r0.representationHolders[i4] = new DefaultDashChunkSource$RepresentationHolder(periodDurationUs, i2, (Representation) representations.get(trackSelection2.getIndexInTrackGroup(i4)), z, z2, playerEmsgHandler$PlayerTrackEmsgHandler);
        }
    }

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        for (DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder : this.representationHolders) {
            if (defaultDashChunkSource$RepresentationHolder.segmentIndex != null) {
                long segmentNum = defaultDashChunkSource$RepresentationHolder.getSegmentNum(j);
                long segmentStartTimeUs = defaultDashChunkSource$RepresentationHolder.getSegmentStartTimeUs(segmentNum);
                long segmentStartTimeUs2 = (segmentStartTimeUs >= j || segmentNum >= ((long) (defaultDashChunkSource$RepresentationHolder.getSegmentCount() - 1))) ? segmentStartTimeUs : defaultDashChunkSource$RepresentationHolder.getSegmentStartTimeUs(segmentNum + 1);
                return Util.resolveSeekPositionUs(j, seekParameters, segmentStartTimeUs, segmentStartTimeUs2);
            }
        }
        return j;
    }

    public void updateManifest(DashManifest dashManifest, int i) {
        try {
            this.manifest = dashManifest;
            this.periodIndex = i;
            dashManifest = this.manifest.getPeriodDurationUs(this.periodIndex);
            List representations = getRepresentations();
            for (int i2 = 0; i2 < this.representationHolders.length; i2++) {
                this.representationHolders[i2].updateRepresentation(dashManifest, (Representation) representations.get(this.trackSelection.getIndexInTrackGroup(i2)));
            }
        } catch (DashManifest dashManifest2) {
            this.fatalError = dashManifest2;
        }
    }

    public void maybeThrowError() throws IOException {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            this.manifestLoaderErrorThrower.maybeThrowError();
            return;
        }
        throw iOException;
    }

    public int getPreferredQueueSize(long j, List<? extends MediaChunk> list) {
        if (this.fatalError == null) {
            if (this.trackSelection.length() >= 2) {
                return this.trackSelection.evaluateQueueSize(j, list);
            }
        }
        return list.size();
    }

    public void getNextChunk(MediaChunk mediaChunk, long j, long j2, ChunkHolder chunkHolder) {
        long j3 = j;
        long j4 = j2;
        ChunkHolder chunkHolder2 = chunkHolder;
        if (this.fatalError == null) {
            long j5 = j4 - j3;
            long resolveTimeToLiveEdgeUs = resolveTimeToLiveEdgeUs(j3);
            long msToUs = (C.msToUs(r0.manifest.availabilityStartTimeMs) + C.msToUs(r0.manifest.getPeriod(r0.periodIndex).startMs)) + j4;
            PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler = r0.playerTrackEmsgHandler;
            if (playerEmsgHandler$PlayerTrackEmsgHandler == null || !playerEmsgHandler$PlayerTrackEmsgHandler.maybeRefreshManifestBeforeLoadingNextChunk(msToUs)) {
                r0.trackSelection.updateSelectedTrack(j, j5, resolveTimeToLiveEdgeUs);
                DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder = r0.representationHolders[r0.trackSelection.getSelectedIndex()];
                ChunkExtractorWrapper chunkExtractorWrapper = defaultDashChunkSource$RepresentationHolder.extractorWrapper;
                if (chunkExtractorWrapper != null) {
                    Representation representation = defaultDashChunkSource$RepresentationHolder.representation;
                    RangedUri initializationUri = chunkExtractorWrapper.getSampleFormats() == null ? representation.getInitializationUri() : null;
                    RangedUri indexUri = defaultDashChunkSource$RepresentationHolder.segmentIndex == null ? representation.getIndexUri() : null;
                    if (!(initializationUri == null && indexUri == null)) {
                        chunkHolder2.chunk = newInitializationChunk(defaultDashChunkSource$RepresentationHolder, r0.dataSource, r0.trackSelection.getSelectedFormat(), r0.trackSelection.getSelectionReason(), r0.trackSelection.getSelectionData(), initializationUri, indexUri);
                        return;
                    }
                }
                int segmentCount = defaultDashChunkSource$RepresentationHolder.getSegmentCount();
                DashManifest dashManifest;
                if (segmentCount == 0) {
                    boolean z;
                    dashManifest = r0.manifest;
                    if (dashManifest.dynamic) {
                        if (r0.periodIndex >= dashManifest.getPeriodCount() - 1) {
                            z = false;
                            chunkHolder2.endOfStream = z;
                            return;
                        }
                    }
                    z = true;
                    chunkHolder2.endOfStream = z;
                    return;
                }
                long j6;
                long constrainValue;
                boolean z2;
                j5 = defaultDashChunkSource$RepresentationHolder.getFirstSegmentNum();
                if (segmentCount == -1) {
                    resolveTimeToLiveEdgeUs = (getNowUnixTimeUs() - C.msToUs(r0.manifest.availabilityStartTimeMs)) - C.msToUs(r0.manifest.getPeriod(r0.periodIndex).startMs);
                    j6 = r0.manifest.timeShiftBufferDepthMs;
                    if (j6 != C.TIME_UNSET) {
                        j5 = Math.max(j5, defaultDashChunkSource$RepresentationHolder.getSegmentNum(resolveTimeToLiveEdgeUs - C.msToUs(j6)));
                    }
                    j6 = defaultDashChunkSource$RepresentationHolder.getSegmentNum(resolveTimeToLiveEdgeUs);
                } else {
                    j6 = ((long) segmentCount) + j5;
                }
                j6--;
                long j7 = j5;
                updateLiveEdgeTimeUs(defaultDashChunkSource$RepresentationHolder, j6);
                if (mediaChunk == null) {
                    constrainValue = Util.constrainValue(defaultDashChunkSource$RepresentationHolder.getSegmentNum(j4), j7, j6);
                } else {
                    constrainValue = mediaChunk.getNextChunkIndex();
                    if (constrainValue < j7) {
                        r0.fatalError = new BehindLiveWindowException();
                        return;
                    }
                }
                long j8 = constrainValue;
                if (j8 <= j6) {
                    if (!r0.missingLastSegment || j8 < j6) {
                        chunkHolder2.chunk = newMediaChunk(defaultDashChunkSource$RepresentationHolder, r0.dataSource, r0.trackType, r0.trackSelection.getSelectedFormat(), r0.trackSelection.getSelectionReason(), r0.trackSelection.getSelectionData(), j8, (int) Math.min((long) r0.maxSegmentsPerLoad, (j6 - j8) + 1), mediaChunk == null ? j4 : C.TIME_UNSET);
                        return;
                    }
                }
                dashManifest = r0.manifest;
                if (dashManifest.dynamic) {
                    z2 = true;
                    if (r0.periodIndex >= dashManifest.getPeriodCount() - 1) {
                        z2 = false;
                    }
                } else {
                    z2 = true;
                }
                chunkHolder2.endOfStream = z2;
            }
        }
    }

    public void onChunkLoadCompleted(Chunk chunk) {
        if (chunk instanceof InitializationChunk) {
            DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder = this.representationHolders[this.trackSelection.indexOf(((InitializationChunk) chunk).trackFormat)];
            if (defaultDashChunkSource$RepresentationHolder.segmentIndex == null) {
                SeekMap seekMap = defaultDashChunkSource$RepresentationHolder.extractorWrapper.getSeekMap();
                if (seekMap != null) {
                    defaultDashChunkSource$RepresentationHolder.segmentIndex = new DashWrappingSegmentIndex((ChunkIndex) seekMap, defaultDashChunkSource$RepresentationHolder.representation.presentationTimeOffsetUs);
                }
            }
        }
        PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler = this.playerTrackEmsgHandler;
        if (playerEmsgHandler$PlayerTrackEmsgHandler != null) {
            playerEmsgHandler$PlayerTrackEmsgHandler.onChunkLoadCompleted(chunk);
        }
    }

    public boolean onChunkLoadError(Chunk chunk, boolean z, Exception exception) {
        if (!z) {
            return null;
        }
        z = this.playerTrackEmsgHandler;
        if (z && z.maybeRefreshManifestOnLoadingError(chunk)) {
            return true;
        }
        if (!this.manifest.dynamic && (chunk instanceof MediaChunk) && (exception instanceof InvalidResponseCodeException) && ((InvalidResponseCodeException) exception).responseCode) {
            z = this.representationHolders[this.trackSelection.indexOf(chunk.trackFormat)];
            int segmentCount = z.getSegmentCount();
            if (!(segmentCount == -1 || segmentCount == 0)) {
                if (((MediaChunk) chunk).getNextChunkIndex() > (z.getFirstSegmentNum() + ((long) segmentCount)) - 1) {
                    this.missingLastSegment = true;
                    return true;
                }
            }
        }
        z = this.trackSelection;
        return ChunkedTrackBlacklistUtil.maybeBlacklistTrack(z, z.indexOf(chunk.trackFormat), exception);
    }

    private ArrayList<Representation> getRepresentations() {
        List list = this.manifest.getPeriod(this.periodIndex).adaptationSets;
        ArrayList<Representation> arrayList = new ArrayList();
        for (int i : this.adaptationSetIndices) {
            arrayList.addAll(((AdaptationSet) list.get(i)).representations);
        }
        return arrayList;
    }

    private void updateLiveEdgeTimeUs(DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder, long j) {
        this.liveEdgeTimeUs = this.manifest.dynamic ? defaultDashChunkSource$RepresentationHolder.getSegmentEndTimeUs(j) : 1;
    }

    private long getNowUnixTimeUs() {
        long elapsedRealtime;
        if (this.elapsedRealtimeOffsetMs != 0) {
            elapsedRealtime = SystemClock.elapsedRealtime() + this.elapsedRealtimeOffsetMs;
        } else {
            elapsedRealtime = System.currentTimeMillis();
        }
        return elapsedRealtime * 1000;
    }

    private long resolveTimeToLiveEdgeUs(long j) {
        Object obj = (!this.manifest.dynamic || this.liveEdgeTimeUs == C.TIME_UNSET) ? null : 1;
        return obj != null ? this.liveEdgeTimeUs - j : C.TIME_UNSET;
    }

    protected static Chunk newInitializationChunk(DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder, DataSource dataSource, Format format, int i, Object obj, RangedUri rangedUri, RangedUri rangedUri2) {
        String str = defaultDashChunkSource$RepresentationHolder.representation.baseUrl;
        if (rangedUri != null) {
            rangedUri2 = rangedUri.attemptMerge(rangedUri2, str);
            if (rangedUri2 == null) {
                rangedUri2 = rangedUri;
            }
        }
        return new InitializationChunk(dataSource, new DataSpec(rangedUri2.resolveUri(str), rangedUri2.start, rangedUri2.length, defaultDashChunkSource$RepresentationHolder.representation.getCacheKey()), format, i, obj, defaultDashChunkSource$RepresentationHolder.extractorWrapper);
    }

    protected static Chunk newMediaChunk(DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder, DataSource dataSource, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        DefaultDashChunkSource$RepresentationHolder defaultDashChunkSource$RepresentationHolder2 = defaultDashChunkSource$RepresentationHolder;
        long j3 = j;
        Representation representation = defaultDashChunkSource$RepresentationHolder2.representation;
        long segmentStartTimeUs = defaultDashChunkSource$RepresentationHolder2.getSegmentStartTimeUs(j3);
        RangedUri segmentUrl = defaultDashChunkSource$RepresentationHolder2.getSegmentUrl(j3);
        String str = representation.baseUrl;
        if (defaultDashChunkSource$RepresentationHolder2.extractorWrapper == null) {
            long segmentEndTimeUs = defaultDashChunkSource$RepresentationHolder2.getSegmentEndTimeUs(j3);
            Uri resolveUri = segmentUrl.resolveUri(str);
            long j4 = segmentUrl.start;
            return new SingleSampleMediaChunk(dataSource, new DataSpec(resolveUri, j4, segmentUrl.length, representation.getCacheKey()), format, i2, obj, segmentStartTimeUs, segmentEndTimeUs, j, i, format);
        }
        int i4 = 1;
        RangedUri rangedUri = segmentUrl;
        int i5 = 1;
        int i6 = i3;
        while (i4 < i6) {
            RangedUri attemptMerge = rangedUri.attemptMerge(defaultDashChunkSource$RepresentationHolder2.getSegmentUrl(((long) i4) + j3), str);
            if (attemptMerge == null) {
                break;
            }
            i5++;
            i4++;
            rangedUri = attemptMerge;
        }
        segmentEndTimeUs = defaultDashChunkSource$RepresentationHolder2.getSegmentEndTimeUs((((long) i5) + j3) - 1);
        DataSpec dataSpec = r16;
        Uri resolveUri2 = rangedUri.resolveUri(str);
        long j5 = rangedUri.start;
        DataSpec dataSpec2 = new DataSpec(resolveUri2, j5, rangedUri.length, representation.getCacheKey());
        return new ContainerMediaChunk(dataSource, dataSpec, format, i2, obj, segmentStartTimeUs, segmentEndTimeUs, j2, j, i5, -representation.presentationTimeOffsetUs, defaultDashChunkSource$RepresentationHolder2.extractorWrapper);
    }
}
