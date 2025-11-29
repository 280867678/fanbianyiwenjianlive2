package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractorWrapper;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest$StreamElement;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;

public class DefaultSsChunkSource implements SsChunkSource {
    private int currentManifestChunkOffset;
    private final DataSource dataSource;
    private final ChunkExtractorWrapper[] extractorWrappers;
    private IOException fatalError;
    private SsManifest manifest;
    private final LoaderErrorThrower manifestLoaderErrorThrower;
    private final int streamElementIndex;
    private final TrackSelection trackSelection;

    public static final class Factory implements SsChunkSource$Factory {
        private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;

        public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory factory) {
            this.dataSourceFactory = factory;
        }

        public SsChunkSource createChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, TrackSelection trackSelection, TrackEncryptionBox[] trackEncryptionBoxArr) {
            return new DefaultSsChunkSource(loaderErrorThrower, ssManifest, i, trackSelection, this.dataSourceFactory.createDataSource(), trackEncryptionBoxArr);
        }
    }

    public void onChunkLoadCompleted(Chunk chunk) {
    }

    public DefaultSsChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, TrackSelection trackSelection, DataSource dataSource, TrackEncryptionBox[] trackEncryptionBoxArr) {
        SsManifest ssManifest2 = ssManifest;
        int i2 = i;
        TrackSelection trackSelection2 = trackSelection;
        this.manifestLoaderErrorThrower = loaderErrorThrower;
        this.manifest = ssManifest2;
        this.streamElementIndex = i2;
        this.trackSelection = trackSelection2;
        this.dataSource = dataSource;
        SsManifest$StreamElement ssManifest$StreamElement = ssManifest2.streamElements[i2];
        this.extractorWrappers = new ChunkExtractorWrapper[trackSelection.length()];
        int i3 = 0;
        while (i3 < r0.extractorWrappers.length) {
            int indexInTrackGroup = trackSelection2.getIndexInTrackGroup(i3);
            Format format = ssManifest$StreamElement.formats[indexInTrackGroup];
            i = i3;
            Track track = r7;
            Track track2 = new Track(indexInTrackGroup, ssManifest$StreamElement.type, ssManifest$StreamElement.timescale, C.TIME_UNSET, ssManifest2.durationUs, format, 0, trackEncryptionBoxArr, ssManifest$StreamElement.type == 2 ? 4 : 0, null, null);
            r0.extractorWrappers[i] = new ChunkExtractorWrapper(new FragmentedMp4Extractor(3, null, track, null), ssManifest$StreamElement.type, format);
            i3 = i + 1;
        }
    }

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        SsManifest$StreamElement ssManifest$StreamElement = this.manifest.streamElements[this.streamElementIndex];
        int chunkIndex = ssManifest$StreamElement.getChunkIndex(j);
        long startTimeUs = ssManifest$StreamElement.getStartTimeUs(chunkIndex);
        long startTimeUs2 = (startTimeUs >= j || chunkIndex >= ssManifest$StreamElement.chunkCount - 1) ? startTimeUs : ssManifest$StreamElement.getStartTimeUs(chunkIndex + 1);
        return Util.resolveSeekPositionUs(j, seekParameters, startTimeUs, startTimeUs2);
    }

    public void updateManifest(SsManifest ssManifest) {
        SsManifest$StreamElement[] ssManifest$StreamElementArr = this.manifest.streamElements;
        int i = this.streamElementIndex;
        SsManifest$StreamElement ssManifest$StreamElement = ssManifest$StreamElementArr[i];
        int i2 = ssManifest$StreamElement.chunkCount;
        SsManifest$StreamElement ssManifest$StreamElement2 = ssManifest.streamElements[i];
        if (i2 != 0) {
            if (ssManifest$StreamElement2.chunkCount != 0) {
                int i3 = i2 - 1;
                long startTimeUs = ssManifest$StreamElement.getStartTimeUs(i3) + ssManifest$StreamElement.getChunkDurationUs(i3);
                long startTimeUs2 = ssManifest$StreamElement2.getStartTimeUs(0);
                if (startTimeUs <= startTimeUs2) {
                    this.currentManifestChunkOffset += i2;
                } else {
                    this.currentManifestChunkOffset += ssManifest$StreamElement.getChunkIndex(startTimeUs2);
                }
                this.manifest = ssManifest;
            }
        }
        this.currentManifestChunkOffset += i2;
        this.manifest = ssManifest;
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

    public final void getNextChunk(MediaChunk mediaChunk, long j, long j2, ChunkHolder chunkHolder) {
        long j3 = j;
        long j4 = j2;
        ChunkHolder chunkHolder2 = chunkHolder;
        if (this.fatalError == null) {
            SsManifest ssManifest = r0.manifest;
            SsManifest$StreamElement ssManifest$StreamElement = ssManifest.streamElements[r0.streamElementIndex];
            if (ssManifest$StreamElement.chunkCount == 0) {
                chunkHolder2.endOfStream = ssManifest.isLive ^ 1;
                return;
            }
            int chunkIndex;
            if (mediaChunk == null) {
                chunkIndex = ssManifest$StreamElement.getChunkIndex(j4);
            } else {
                chunkIndex = (int) (mediaChunk.getNextChunkIndex() - ((long) r0.currentManifestChunkOffset));
                if (chunkIndex < 0) {
                    r0.fatalError = new BehindLiveWindowException();
                    return;
                }
            }
            int i = chunkIndex;
            if (i >= ssManifest$StreamElement.chunkCount) {
                chunkHolder2.endOfStream = r0.manifest.isLive ^ 1;
                return;
            }
            r0.trackSelection.updateSelectedTrack(j, j4 - j3, resolveTimeToLiveEdgeUs(j3));
            long startTimeUs = ssManifest$StreamElement.getStartTimeUs(i);
            long chunkDurationUs = startTimeUs + ssManifest$StreamElement.getChunkDurationUs(i);
            long j5 = mediaChunk == null ? j4 : C.TIME_UNSET;
            int i2 = i + r0.currentManifestChunkOffset;
            chunkIndex = r0.trackSelection.getSelectedIndex();
            chunkHolder2.chunk = newMediaChunk(r0.trackSelection.getSelectedFormat(), r0.dataSource, ssManifest$StreamElement.buildRequestUri(r0.trackSelection.getIndexInTrackGroup(chunkIndex), i), null, i2, startTimeUs, chunkDurationUs, j5, r0.trackSelection.getSelectionReason(), r0.trackSelection.getSelectionData(), r0.extractorWrappers[chunkIndex]);
        }
    }

    public boolean onChunkLoadError(Chunk chunk, boolean z, Exception exception) {
        if (z) {
            z = this.trackSelection;
            if (ChunkedTrackBlacklistUtil.maybeBlacklistTrack(z, z.indexOf(chunk.trackFormat), exception) != null) {
                return true;
            }
        }
        return null;
    }

    private static MediaChunk newMediaChunk(Format format, DataSource dataSource, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, ChunkExtractorWrapper chunkExtractorWrapper) {
        Format format2 = format;
        DataSource dataSource2 = dataSource;
        long j4 = j;
        long j5 = j;
        long j6 = j2;
        long j7 = j3;
        int i3 = i2;
        Object obj2 = obj;
        ChunkExtractorWrapper chunkExtractorWrapper2 = chunkExtractorWrapper;
        DataSpec dataSpec = j;
        j = new DataSpec(uri, 0, -1, str);
        return new ContainerMediaChunk(dataSource2, dataSpec, format2, i3, obj2, j4, j6, j7, (long) i, 1, j5, chunkExtractorWrapper2);
    }

    private long resolveTimeToLiveEdgeUs(long j) {
        SsManifest ssManifest = this.manifest;
        if (!ssManifest.isLive) {
            return C.TIME_UNSET;
        }
        SsManifest$StreamElement ssManifest$StreamElement = ssManifest.streamElements[this.streamElementIndex];
        int i = ssManifest$StreamElement.chunkCount - 1;
        return (ssManifest$StreamElement.getStartTimeUs(i) + ssManifest$StreamElement.getChunkDurationUs(i)) - j;
    }
}
