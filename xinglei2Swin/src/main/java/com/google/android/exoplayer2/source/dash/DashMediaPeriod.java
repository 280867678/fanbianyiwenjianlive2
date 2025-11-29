package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.SequenceableLoader.Callback;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream$ReleaseCallback;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream.EmbeddedSampleStream;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.Descriptor;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;

final class DashMediaPeriod implements MediaPeriod, Callback<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream$ReleaseCallback<DashChunkSource> {
    private final Allocator allocator;
    @Nullable
    private MediaPeriod.Callback callback;
    private final DashChunkSource$Factory chunkSourceFactory;
    private SequenceableLoader compositeSequenceableLoader;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final long elapsedRealtimeOffset;
    private MediaSourceEventListener$EventDispatcher eventDispatcher;
    private EventSampleStream[] eventSampleStreams = new EventSampleStream[0];
    private List<EventStream> eventStreams;
    final int id;
    private DashManifest manifest;
    private final LoaderErrorThrower manifestLoaderErrorThrower;
    private final int minLoadableRetryCount;
    private boolean notifiedReadingStarted;
    private int periodIndex;
    private final PlayerEmsgHandler playerEmsgHandler;
    private ChunkSampleStream<DashChunkSource>[] sampleStreams = newSampleStreamArray(0);
    private final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler$PlayerTrackEmsgHandler> trackEmsgHandlerBySampleStream = new IdentityHashMap();
    private final DashMediaPeriod$TrackGroupInfo[] trackGroupInfos;
    private final TrackGroupArray trackGroups;

    public DashMediaPeriod(int i, DashManifest dashManifest, int i2, DashChunkSource$Factory dashChunkSource$Factory, int i3, MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher, long j, LoaderErrorThrower loaderErrorThrower, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, PlayerEmsgCallback playerEmsgCallback) {
        this.id = i;
        this.manifest = dashManifest;
        this.periodIndex = i2;
        this.chunkSourceFactory = dashChunkSource$Factory;
        this.minLoadableRetryCount = i3;
        this.eventDispatcher = mediaSourceEventListener$EventDispatcher;
        this.elapsedRealtimeOffset = j;
        this.manifestLoaderErrorThrower = loaderErrorThrower;
        this.allocator = allocator;
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.playerEmsgHandler = new PlayerEmsgHandler(dashManifest, playerEmsgCallback, allocator);
        this.compositeSequenceableLoader = compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.sampleStreams);
        i = dashManifest.getPeriod(i2);
        this.eventStreams = i.eventStreams;
        i = buildTrackGroups(i.adaptationSets, this.eventStreams);
        this.trackGroups = (TrackGroupArray) i.first;
        this.trackGroupInfos = (DashMediaPeriod$TrackGroupInfo[]) i.second;
        mediaSourceEventListener$EventDispatcher.mediaPeriodCreated();
    }

    public void updateManifest(DashManifest dashManifest, int i) {
        this.manifest = dashManifest;
        if (this.periodIndex != i) {
            MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher = this.eventDispatcher;
            this.eventDispatcher = mediaSourceEventListener$EventDispatcher.withParameters(0, mediaSourceEventListener$EventDispatcher.mediaPeriodId.copyWithPeriodIndex(i), dashManifest.getPeriod(i).startMs);
        }
        this.periodIndex = i;
        this.playerEmsgHandler.updateManifest(dashManifest);
        ChunkSampleStream[] chunkSampleStreamArr = this.sampleStreams;
        if (chunkSampleStreamArr != null) {
            for (ChunkSampleStream chunkSource : chunkSampleStreamArr) {
                ((DashChunkSource) chunkSource.getChunkSource()).updateManifest(dashManifest, i);
            }
            this.callback.onContinueLoadingRequested(this);
        }
        this.eventStreams = dashManifest.getPeriod(i).eventStreams;
        for (EventSampleStream eventSampleStream : this.eventSampleStreams) {
            for (EventStream eventStream : this.eventStreams) {
                if (eventStream.id().equals(eventSampleStream.eventStreamId())) {
                    boolean z = true;
                    int periodCount = dashManifest.getPeriodCount() - 1;
                    if (!dashManifest.dynamic || i != periodCount) {
                        z = false;
                    }
                    eventSampleStream.updateEventStream(eventStream, z);
                }
            }
        }
    }

    public void release() {
        this.playerEmsgHandler.release();
        for (ChunkSampleStream release : this.sampleStreams) {
            release.release(this);
        }
        this.callback = null;
        this.eventDispatcher.mediaPeriodReleased();
    }

    public synchronized void onSampleStreamReleased(ChunkSampleStream<DashChunkSource> chunkSampleStream) {
        PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler = (PlayerEmsgHandler$PlayerTrackEmsgHandler) this.trackEmsgHandlerBySampleStream.remove(chunkSampleStream);
        if (playerEmsgHandler$PlayerTrackEmsgHandler != null) {
            playerEmsgHandler$PlayerTrackEmsgHandler.release();
        }
    }

    public void prepare(MediaPeriod.Callback callback, long j) {
        this.callback = callback;
        callback.onPrepared(this);
    }

    public void maybeThrowPrepareError() throws IOException {
        this.manifestLoaderErrorThrower.maybeThrowError();
    }

    public TrackGroupArray getTrackGroups() {
        return this.trackGroups;
    }

    public long selectTracks(TrackSelection[] trackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int[] streamIndexToTrackGroupIndex = getStreamIndexToTrackGroupIndex(trackSelectionArr);
        releaseDisabledStreams(trackSelectionArr, zArr, sampleStreamArr);
        releaseOrphanEmbeddedStreams(trackSelectionArr, sampleStreamArr, streamIndexToTrackGroupIndex);
        selectNewStreams(trackSelectionArr, sampleStreamArr, zArr2, j, streamIndexToTrackGroupIndex);
        trackSelectionArr = new ArrayList();
        zArr = new ArrayList();
        for (SampleStream sampleStream : sampleStreamArr) {
            if (sampleStream instanceof ChunkSampleStream) {
                trackSelectionArr.add((ChunkSampleStream) sampleStream);
            } else if (sampleStream instanceof EventSampleStream) {
                zArr.add((EventSampleStream) sampleStream);
            }
        }
        this.sampleStreams = newSampleStreamArray(trackSelectionArr.size());
        trackSelectionArr.toArray(this.sampleStreams);
        this.eventSampleStreams = new EventSampleStream[zArr.size()];
        zArr.toArray(this.eventSampleStreams);
        this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.sampleStreams);
        return j;
    }

    public void discardBuffer(long j, boolean z) {
        for (ChunkSampleStream discardBuffer : this.sampleStreams) {
            discardBuffer.discardBuffer(j, z);
        }
    }

    public void reevaluateBuffer(long j) {
        this.compositeSequenceableLoader.reevaluateBuffer(j);
    }

    public boolean continueLoading(long j) {
        return this.compositeSequenceableLoader.continueLoading(j);
    }

    public long getNextLoadPositionUs() {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    public long readDiscontinuity() {
        if (!this.notifiedReadingStarted) {
            this.eventDispatcher.readingStarted();
            this.notifiedReadingStarted = true;
        }
        return C.TIME_UNSET;
    }

    public long getBufferedPositionUs() {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    public long seekToUs(long j) {
        for (ChunkSampleStream seekToUs : this.sampleStreams) {
            seekToUs.seekToUs(j);
        }
        for (EventSampleStream seekToUs2 : this.eventSampleStreams) {
            seekToUs2.seekToUs(j);
        }
        return j;
    }

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        for (ChunkSampleStream chunkSampleStream : this.sampleStreams) {
            if (chunkSampleStream.primaryTrackType == 2) {
                return chunkSampleStream.getAdjustedSeekPositionUs(j, seekParameters);
            }
        }
        return j;
    }

    public void onContinueLoadingRequested(ChunkSampleStream<DashChunkSource> chunkSampleStream) {
        this.callback.onContinueLoadingRequested(this);
    }

    private int[] getStreamIndexToTrackGroupIndex(TrackSelection[] trackSelectionArr) {
        int[] iArr = new int[trackSelectionArr.length];
        for (int i = 0; i < trackSelectionArr.length; i++) {
            if (trackSelectionArr[i] != null) {
                iArr[i] = this.trackGroups.indexOf(trackSelectionArr[i].getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    private void releaseDisabledStreams(TrackSelection[] trackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr) {
        int i = 0;
        while (i < trackSelectionArr.length) {
            if (trackSelectionArr[i] == null || !zArr[i]) {
                if (sampleStreamArr[i] instanceof ChunkSampleStream) {
                    ((ChunkSampleStream) sampleStreamArr[i]).release(this);
                } else if (sampleStreamArr[i] instanceof EmbeddedSampleStream) {
                    ((EmbeddedSampleStream) sampleStreamArr[i]).release();
                }
                sampleStreamArr[i] = null;
            }
            i++;
        }
    }

    private void releaseOrphanEmbeddedStreams(TrackSelection[] trackSelectionArr, SampleStream[] sampleStreamArr, int[] iArr) {
        int i = 0;
        while (i < trackSelectionArr.length) {
            if ((sampleStreamArr[i] instanceof EmptySampleStream) || (sampleStreamArr[i] instanceof EmbeddedSampleStream)) {
                int primaryStreamIndex = getPrimaryStreamIndex(i, iArr);
                boolean z = primaryStreamIndex == -1 ? sampleStreamArr[i] instanceof EmptySampleStream : (sampleStreamArr[i] instanceof EmbeddedSampleStream) && ((EmbeddedSampleStream) sampleStreamArr[i]).parent == sampleStreamArr[primaryStreamIndex];
                if (!z) {
                    if (sampleStreamArr[i] instanceof EmbeddedSampleStream) {
                        ((EmbeddedSampleStream) sampleStreamArr[i]).release();
                    }
                    sampleStreamArr[i] = null;
                }
            }
            i++;
        }
    }

    private void selectNewStreams(TrackSelection[] trackSelectionArr, SampleStream[] sampleStreamArr, boolean[] zArr, long j, int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (i2 < trackSelectionArr.length) {
            if (sampleStreamArr[i2] == null && trackSelectionArr[i2] != null) {
                zArr[i2] = true;
                DashMediaPeriod$TrackGroupInfo dashMediaPeriod$TrackGroupInfo = this.trackGroupInfos[iArr[i2]];
                int i3 = dashMediaPeriod$TrackGroupInfo.trackGroupCategory;
                if (i3 == 0) {
                    sampleStreamArr[i2] = buildSampleStream(dashMediaPeriod$TrackGroupInfo, trackSelectionArr[i2], j);
                } else if (i3 == 2) {
                    sampleStreamArr[i2] = new EventSampleStream((EventStream) this.eventStreams.get(dashMediaPeriod$TrackGroupInfo.eventStreamGroupIndex), trackSelectionArr[i2].getTrackGroup().getFormat(0), this.manifest.dynamic);
                }
            }
            i2++;
        }
        while (i < trackSelectionArr.length) {
            if (sampleStreamArr[i] == null && trackSelectionArr[i] != null) {
                zArr = this.trackGroupInfos[iArr[i]];
                if (zArr.trackGroupCategory == 1) {
                    i2 = getPrimaryStreamIndex(i, iArr);
                    if (i2 == -1) {
                        sampleStreamArr[i] = new EmptySampleStream();
                    } else {
                        sampleStreamArr[i] = ((ChunkSampleStream) sampleStreamArr[i2]).selectEmbeddedTrack(j, zArr.trackType);
                    }
                }
            }
            i++;
        }
    }

    private int getPrimaryStreamIndex(int i, int[] iArr) {
        i = iArr[i];
        if (i == -1) {
            return -1;
        }
        i = this.trackGroupInfos[i].primaryTrackGroupIndex;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 == i && this.trackGroupInfos[i3].trackGroupCategory == 0) {
                return i2;
            }
        }
        return -1;
    }

    private static Pair<TrackGroupArray, DashMediaPeriod$TrackGroupInfo[]> buildTrackGroups(List<AdaptationSet> list, List<EventStream> list2) {
        int[][] groupedAdaptationSetIndices = getGroupedAdaptationSetIndices(list);
        int length = groupedAdaptationSetIndices.length;
        boolean[] zArr = new boolean[length];
        boolean[] zArr2 = new boolean[length];
        int identifyEmbeddedTracks = (identifyEmbeddedTracks(length, list, groupedAdaptationSetIndices, zArr, zArr2) + length) + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[identifyEmbeddedTracks];
        Object obj = new DashMediaPeriod$TrackGroupInfo[identifyEmbeddedTracks];
        buildManifestEventTrackGroupInfos(list2, trackGroupArr, obj, buildPrimaryAndEmbeddedTrackGroupInfos(list, groupedAdaptationSetIndices, length, zArr, zArr2, trackGroupArr, obj));
        return Pair.create(new TrackGroupArray(trackGroupArr), obj);
    }

    private static int[][] getGroupedAdaptationSetIndices(List<AdaptationSet> list) {
        int size = list.size();
        SparseIntArray sparseIntArray = new SparseIntArray(size);
        for (int i = 0; i < size; i++) {
            sparseIntArray.put(((AdaptationSet) list.get(i)).id, i);
        }
        int[][] iArr = new int[size][];
        boolean[] zArr = new boolean[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            if (!zArr[i3]) {
                zArr[i3] = true;
                Descriptor findAdaptationSetSwitchingProperty = findAdaptationSetSwitchingProperty(((AdaptationSet) list.get(i3)).supplementalProperties);
                if (findAdaptationSetSwitchingProperty == null) {
                    int i4 = i2 + 1;
                    iArr[i2] = new int[]{i3};
                    i2 = i4;
                } else {
                    String[] split = findAdaptationSetSwitchingProperty.value.split(",");
                    int[] iArr2 = new int[(split.length + 1)];
                    iArr2[0] = i3;
                    int i5 = 0;
                    while (i5 < split.length) {
                        int i6 = sparseIntArray.get(Integer.parseInt(split[i5]));
                        zArr[i6] = true;
                        i5++;
                        iArr2[i5] = i6;
                    }
                    int i7 = i2 + 1;
                    iArr[i2] = iArr2;
                    i2 = i7;
                }
            }
        }
        return i2 < size ? (int[][]) Arrays.copyOf(iArr, i2) : iArr;
    }

    private static int identifyEmbeddedTracks(int i, List<AdaptationSet> list, int[][] iArr, boolean[] zArr, boolean[] zArr2) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (hasEventMessageTrack(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            if (hasCea608Track(list, iArr[i3])) {
                zArr2[i3] = true;
                i2++;
            }
        }
        return i2;
    }

    private static int buildPrimaryAndEmbeddedTrackGroupInfos(List<AdaptationSet> list, int[][] iArr, int i, boolean[] zArr, boolean[] zArr2, TrackGroup[] trackGroupArr, DashMediaPeriod$TrackGroupInfo[] dashMediaPeriod$TrackGroupInfoArr) {
        List<AdaptationSet> list2 = list;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5;
            int i6;
            int i7;
            int[] iArr2 = iArr[i3];
            List arrayList = new ArrayList();
            for (int i62 : iArr2) {
                arrayList.addAll(((AdaptationSet) list2.get(i62)).representations);
            }
            Format[] formatArr = new Format[arrayList.size()];
            for (i5 = 0; i5 < formatArr.length; i5++) {
                formatArr[i5] = ((Representation) arrayList.get(i5)).format;
            }
            AdaptationSet adaptationSet = (AdaptationSet) list2.get(iArr2[0]);
            i5 = i4 + 1;
            if (zArr[i3]) {
                i62 = i5 + 1;
            } else {
                i62 = i5;
                i5 = -1;
            }
            if (zArr2[i3]) {
                i7 = i62 + 1;
            } else {
                i7 = i62;
                i62 = -1;
            }
            trackGroupArr[i4] = new TrackGroup(formatArr);
            dashMediaPeriod$TrackGroupInfoArr[i4] = DashMediaPeriod$TrackGroupInfo.primaryTrack(adaptationSet.type, iArr2, i4, i5, i62);
            if (i5 != -1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(adaptationSet.id);
                stringBuilder.append(":emsg");
                trackGroupArr[i5] = new TrackGroup(new Format[]{Format.createSampleFormat(stringBuilder.toString(), MimeTypes.APPLICATION_EMSG, null, -1, null)});
                dashMediaPeriod$TrackGroupInfoArr[i5] = DashMediaPeriod$TrackGroupInfo.embeddedEmsgTrack(iArr2, i4);
            }
            if (i62 != -1) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(adaptationSet.id);
                stringBuilder2.append(":cea608");
                Format createTextSampleFormat = Format.createTextSampleFormat(stringBuilder2.toString(), MimeTypes.APPLICATION_CEA608, 0, null);
                trackGroupArr[i62] = new TrackGroup(new Format[]{createTextSampleFormat});
                dashMediaPeriod$TrackGroupInfoArr[i62] = DashMediaPeriod$TrackGroupInfo.embeddedCea608Track(iArr2, i4);
            }
            i3++;
            i4 = i7;
        }
        return i4;
    }

    private static void buildManifestEventTrackGroupInfos(List<EventStream> list, TrackGroup[] trackGroupArr, DashMediaPeriod$TrackGroupInfo[] dashMediaPeriod$TrackGroupInfoArr, int i) {
        int i2 = i;
        i = 0;
        while (i < list.size()) {
            trackGroupArr[i2] = new TrackGroup(new Format[]{Format.createSampleFormat(((EventStream) list.get(i)).id(), MimeTypes.APPLICATION_EMSG, null, -1, null)});
            int i3 = i2 + 1;
            dashMediaPeriod$TrackGroupInfoArr[i2] = DashMediaPeriod$TrackGroupInfo.mpdEventTrack(i);
            i++;
            i2 = i3;
        }
    }

    private ChunkSampleStream<DashChunkSource> buildSampleStream(DashMediaPeriod$TrackGroupInfo dashMediaPeriod$TrackGroupInfo, TrackSelection trackSelection, long j) {
        int i;
        DashMediaPeriod dashMediaPeriod = this;
        DashMediaPeriod$TrackGroupInfo dashMediaPeriod$TrackGroupInfo2 = dashMediaPeriod$TrackGroupInfo;
        int[] iArr = new int[2];
        Format[] formatArr = new Format[2];
        boolean z = dashMediaPeriod$TrackGroupInfo2.embeddedEventMessageTrackGroupIndex != -1;
        if (z) {
            formatArr[0] = dashMediaPeriod.trackGroups.get(dashMediaPeriod$TrackGroupInfo2.embeddedEventMessageTrackGroupIndex).getFormat(0);
            iArr[0] = 4;
            i = 1;
        } else {
            i = 0;
        }
        boolean z2 = dashMediaPeriod$TrackGroupInfo2.embeddedCea608TrackGroupIndex != -1;
        if (z2) {
            formatArr[i] = dashMediaPeriod.trackGroups.get(dashMediaPeriod$TrackGroupInfo2.embeddedCea608TrackGroupIndex).getFormat(0);
            int i2 = i + 1;
            iArr[i] = 3;
            i = i2;
        }
        if (i < iArr.length) {
            formatArr = (Format[]) Arrays.copyOf(formatArr, i);
            iArr = Arrays.copyOf(iArr, i);
        }
        Format[] formatArr2 = formatArr;
        int[] iArr2 = iArr;
        PlayerEmsgHandler$PlayerTrackEmsgHandler newPlayerTrackEmsgHandler = (dashMediaPeriod.manifest.dynamic && z) ? dashMediaPeriod.playerEmsgHandler.newPlayerTrackEmsgHandler() : null;
        PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler = newPlayerTrackEmsgHandler;
        PlayerEmsgHandler$PlayerTrackEmsgHandler playerEmsgHandler$PlayerTrackEmsgHandler2 = playerEmsgHandler$PlayerTrackEmsgHandler;
        ChunkSampleStream<DashChunkSource> chunkSampleStream = new ChunkSampleStream(dashMediaPeriod$TrackGroupInfo2.trackType, iArr2, formatArr2, dashMediaPeriod.chunkSourceFactory.createDashChunkSource(dashMediaPeriod.manifestLoaderErrorThrower, dashMediaPeriod.manifest, dashMediaPeriod.periodIndex, dashMediaPeriod$TrackGroupInfo2.adaptationSetIndices, trackSelection, dashMediaPeriod$TrackGroupInfo2.trackType, dashMediaPeriod.elapsedRealtimeOffset, z, z2, playerEmsgHandler$PlayerTrackEmsgHandler), this, dashMediaPeriod.allocator, j, dashMediaPeriod.minLoadableRetryCount, dashMediaPeriod.eventDispatcher);
        synchronized (this) {
            dashMediaPeriod.trackEmsgHandlerBySampleStream.put(chunkSampleStream, playerEmsgHandler$PlayerTrackEmsgHandler2);
        }
        return chunkSampleStream;
    }

    private static Descriptor findAdaptationSetSwitchingProperty(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = (Descriptor) list.get(i);
            if ("urn:mpeg:dash:adaptation-set-switching:2016".equals(descriptor.schemeIdUri)) {
                return descriptor;
            }
        }
        return null;
    }

    private static boolean hasEventMessageTrack(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List list2 = ((AdaptationSet) list.get(i)).representations;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!((Representation) list2.get(i2)).inbandEventStreams.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasCea608Track(List<AdaptationSet> list, int[] iArr) {
        for (int i : iArr) {
            List list2 = ((AdaptationSet) list.get(i)).accessibilityDescriptors;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if ("urn:scte:dash:cc:cea-608:2015".equals(((Descriptor) list2.get(i2)).schemeIdUri)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static ChunkSampleStream<DashChunkSource>[] newSampleStreamArray(int i) {
        return new ChunkSampleStream[i];
    }
}
