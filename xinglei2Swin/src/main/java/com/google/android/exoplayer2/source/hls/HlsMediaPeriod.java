package com.google.android.exoplayer2.source.hls;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$HlsUrl;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

public final class HlsMediaPeriod implements MediaPeriod, Callback, PlaylistEventListener {
    private final Allocator allocator;
    private final boolean allowChunklessPreparation;
    @Nullable
    private MediaPeriod.Callback callback;
    private SequenceableLoader compositeSequenceableLoader;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final HlsDataSourceFactory dataSourceFactory;
    private HlsSampleStreamWrapper[] enabledSampleStreamWrappers = new HlsSampleStreamWrapper[0];
    private final MediaSourceEventListener$EventDispatcher eventDispatcher;
    private final HlsExtractorFactory extractorFactory;
    private final int minLoadableRetryCount;
    private boolean notifiedReadingStarted;
    private int pendingPrepareCount;
    private final HlsPlaylistTracker playlistTracker;
    private HlsSampleStreamWrapper[] sampleStreamWrappers = new HlsSampleStreamWrapper[0];
    private final IdentityHashMap<SampleStream, Integer> streamWrapperIndices = new IdentityHashMap();
    private final TimestampAdjusterProvider timestampAdjusterProvider = new TimestampAdjusterProvider();
    private TrackGroupArray trackGroups;

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        return j;
    }

    public HlsMediaPeriod(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory hlsDataSourceFactory, int i, MediaSourceEventListener$EventDispatcher mediaSourceEventListener$EventDispatcher, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, boolean z) {
        this.extractorFactory = hlsExtractorFactory;
        this.playlistTracker = hlsPlaylistTracker;
        this.dataSourceFactory = hlsDataSourceFactory;
        this.minLoadableRetryCount = i;
        this.eventDispatcher = mediaSourceEventListener$EventDispatcher;
        this.allocator = allocator;
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.allowChunklessPreparation = z;
        this.compositeSequenceableLoader = compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(new SequenceableLoader[0]);
        mediaSourceEventListener$EventDispatcher.mediaPeriodCreated();
    }

    public void release() {
        this.playlistTracker.removeListener(this);
        for (HlsSampleStreamWrapper release : this.sampleStreamWrappers) {
            release.release();
        }
        this.callback = null;
        this.eventDispatcher.mediaPeriodReleased();
    }

    public void prepare(MediaPeriod.Callback callback, long j) {
        this.callback = callback;
        this.playlistTracker.addListener(this);
        buildAndPrepareSampleStreamWrappers(j);
    }

    public void maybeThrowPrepareError() throws IOException {
        for (HlsSampleStreamWrapper maybeThrowPrepareError : this.sampleStreamWrappers) {
            maybeThrowPrepareError.maybeThrowPrepareError();
        }
    }

    public TrackGroupArray getTrackGroups() {
        return this.trackGroups;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25) {
        /*
        r20 = this;
        r0 = r20;
        r1 = r21;
        r2 = r23;
        r3 = r1.length;
        r3 = new int[r3];
        r4 = r1.length;
        r4 = new int[r4];
        r6 = 0;
    L_0x000d:
        r7 = r1.length;
        if (r6 >= r7) goto L_0x004e;
    L_0x0010:
        r7 = r2[r6];
        r8 = -1;
        if (r7 != 0) goto L_0x0017;
    L_0x0015:
        r7 = -1;
        goto L_0x0025;
    L_0x0017:
        r7 = r0.streamWrapperIndices;
        r9 = r2[r6];
        r7 = r7.get(r9);
        r7 = (java.lang.Integer) r7;
        r7 = r7.intValue();
    L_0x0025:
        r3[r6] = r7;
        r4[r6] = r8;
        r7 = r1[r6];
        if (r7 == 0) goto L_0x004b;
    L_0x002d:
        r7 = r1[r6];
        r7 = r7.getTrackGroup();
        r9 = 0;
    L_0x0034:
        r10 = r0.sampleStreamWrappers;
        r11 = r10.length;
        if (r9 >= r11) goto L_0x004b;
    L_0x0039:
        r10 = r10[r9];
        r10 = r10.getTrackGroups();
        r10 = r10.indexOf(r7);
        if (r10 == r8) goto L_0x0048;
    L_0x0045:
        r4[r6] = r9;
        goto L_0x004b;
    L_0x0048:
        r9 = r9 + 1;
        goto L_0x0034;
    L_0x004b:
        r6 = r6 + 1;
        goto L_0x000d;
    L_0x004e:
        r6 = r0.streamWrapperIndices;
        r6.clear();
        r6 = r1.length;
        r6 = new com.google.android.exoplayer2.source.SampleStream[r6];
        r7 = r1.length;
        r7 = new com.google.android.exoplayer2.source.SampleStream[r7];
        r8 = r1.length;
        r15 = new com.google.android.exoplayer2.trackselection.TrackSelection[r8];
        r8 = r0.sampleStreamWrappers;
        r8 = r8.length;
        r13 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[r8];
        r12 = 0;
        r14 = 0;
        r16 = 0;
    L_0x0065:
        r8 = r0.sampleStreamWrappers;
        r8 = r8.length;
        if (r14 >= r8) goto L_0x010a;
    L_0x006a:
        r8 = 0;
    L_0x006b:
        r9 = r1.length;
        if (r8 >= r9) goto L_0x0084;
    L_0x006e:
        r9 = r3[r8];
        r10 = 0;
        if (r9 != r14) goto L_0x0076;
    L_0x0073:
        r9 = r2[r8];
        goto L_0x0077;
    L_0x0076:
        r9 = r10;
    L_0x0077:
        r7[r8] = r9;
        r9 = r4[r8];
        if (r9 != r14) goto L_0x007f;
    L_0x007d:
        r10 = r1[r8];
    L_0x007f:
        r15[r8] = r10;
        r8 = r8 + 1;
        goto L_0x006b;
    L_0x0084:
        r8 = r0.sampleStreamWrappers;
        r11 = r8[r14];
        r8 = r11;
        r9 = r15;
        r10 = r22;
        r5 = r11;
        r11 = r7;
        r2 = r12;
        r12 = r24;
        r17 = r2;
        r18 = r13;
        r2 = r14;
        r13 = r25;
        r19 = r15;
        r15 = r16;
        r8 = r8.selectTracks(r9, r10, r11, r12, r13, r15);
        r9 = 0;
        r10 = 0;
    L_0x00a2:
        r11 = r1.length;
        r12 = 1;
        if (r9 >= r11) goto L_0x00d5;
    L_0x00a6:
        r11 = r4[r9];
        if (r11 != r2) goto L_0x00c5;
    L_0x00aa:
        r10 = r7[r9];
        if (r10 == 0) goto L_0x00b0;
    L_0x00ae:
        r10 = 1;
        goto L_0x00b1;
    L_0x00b0:
        r10 = 0;
    L_0x00b1:
        com.google.android.exoplayer2.util.Assertions.checkState(r10);
        r10 = r7[r9];
        r6[r9] = r10;
        r10 = r0.streamWrapperIndices;
        r11 = r7[r9];
        r13 = java.lang.Integer.valueOf(r2);
        r10.put(r11, r13);
        r10 = 1;
        goto L_0x00d2;
    L_0x00c5:
        r11 = r3[r9];
        if (r11 != r2) goto L_0x00d2;
    L_0x00c9:
        r11 = r7[r9];
        if (r11 != 0) goto L_0x00ce;
    L_0x00cd:
        goto L_0x00cf;
    L_0x00ce:
        r12 = 0;
    L_0x00cf:
        com.google.android.exoplayer2.util.Assertions.checkState(r12);
    L_0x00d2:
        r9 = r9 + 1;
        goto L_0x00a2;
    L_0x00d5:
        if (r10 == 0) goto L_0x00fd;
    L_0x00d7:
        r18[r17] = r5;
        r9 = r17 + 1;
        if (r17 != 0) goto L_0x00f7;
    L_0x00dd:
        r5.setIsTimestampMaster(r12);
        if (r8 != 0) goto L_0x00ed;
    L_0x00e2:
        r8 = r0.enabledSampleStreamWrappers;
        r10 = r8.length;
        if (r10 == 0) goto L_0x00ed;
    L_0x00e7:
        r10 = 0;
        r8 = r8[r10];
        if (r5 == r8) goto L_0x00fb;
    L_0x00ec:
        goto L_0x00ee;
    L_0x00ed:
        r10 = 0;
    L_0x00ee:
        r5 = r0.timestampAdjusterProvider;
        r5.reset();
        r12 = r9;
        r16 = 1;
        goto L_0x0100;
    L_0x00f7:
        r10 = 0;
        r5.setIsTimestampMaster(r10);
    L_0x00fb:
        r12 = r9;
        goto L_0x0100;
    L_0x00fd:
        r10 = 0;
        r12 = r17;
    L_0x0100:
        r14 = r2 + 1;
        r2 = r23;
        r13 = r18;
        r15 = r19;
        goto L_0x0065;
    L_0x010a:
        r17 = r12;
        r18 = r13;
        r10 = 0;
        r1 = r6.length;
        r2 = r23;
        java.lang.System.arraycopy(r6, r10, r2, r10, r1);
        r1 = r18;
        r1 = java.util.Arrays.copyOf(r1, r12);
        r1 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[]) r1;
        r0.enabledSampleStreamWrappers = r1;
        r1 = r0.compositeSequenceableLoaderFactory;
        r2 = r0.enabledSampleStreamWrappers;
        r1 = r1.createCompositeSequenceableLoader(r2);
        r0.compositeSequenceableLoader = r1;
        return r25;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaPeriod.selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long):long");
    }

    public void discardBuffer(long j, boolean z) {
        for (HlsSampleStreamWrapper discardBuffer : this.enabledSampleStreamWrappers) {
            discardBuffer.discardBuffer(j, z);
        }
    }

    public void reevaluateBuffer(long j) {
        this.compositeSequenceableLoader.reevaluateBuffer(j);
    }

    public boolean continueLoading(long j) {
        if (this.trackGroups != null) {
            return this.compositeSequenceableLoader.continueLoading(j);
        }
        for (HlsSampleStreamWrapper continuePreparing : this.sampleStreamWrappers) {
            continuePreparing.continuePreparing();
        }
        return false;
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
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.enabledSampleStreamWrappers;
        if (hlsSampleStreamWrapperArr.length > 0) {
            boolean seekToUs = hlsSampleStreamWrapperArr[0].seekToUs(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = this.enabledSampleStreamWrappers;
                if (i >= hlsSampleStreamWrapperArr2.length) {
                    break;
                }
                hlsSampleStreamWrapperArr2[i].seekToUs(j, seekToUs);
                i++;
            }
            if (seekToUs) {
                this.timestampAdjusterProvider.reset();
            }
        }
        return j;
    }

    public void onPrepared() {
        int i = this.pendingPrepareCount - 1;
        this.pendingPrepareCount = i;
        if (i <= 0) {
            int i2 = 0;
            for (HlsSampleStreamWrapper trackGroups : this.sampleStreamWrappers) {
                i2 += trackGroups.getTrackGroups().length;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i2];
            HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.sampleStreamWrappers;
            int length = hlsSampleStreamWrapperArr.length;
            i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper = hlsSampleStreamWrapperArr[i2];
                int i4 = hlsSampleStreamWrapper.getTrackGroups().length;
                int i5 = i3;
                i3 = 0;
                while (i3 < i4) {
                    int i6 = i5 + 1;
                    trackGroupArr[i5] = hlsSampleStreamWrapper.getTrackGroups().get(i3);
                    i3++;
                    i5 = i6;
                }
                i2++;
                i3 = i5;
            }
            this.trackGroups = new TrackGroupArray(trackGroupArr);
            this.callback.onPrepared(this);
        }
    }

    public void onPlaylistRefreshRequired(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl) {
        this.playlistTracker.refreshPlaylist(hlsMasterPlaylist$HlsUrl);
    }

    public void onContinueLoadingRequested(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.callback.onContinueLoadingRequested(this);
    }

    public void onPlaylistChanged() {
        this.callback.onContinueLoadingRequested(this);
    }

    public boolean onPlaylistError(HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl, boolean z) {
        boolean z2 = true;
        for (HlsSampleStreamWrapper onPlaylistError : this.sampleStreamWrappers) {
            z2 &= onPlaylistError.onPlaylistError(hlsMasterPlaylist$HlsUrl, z);
        }
        this.callback.onContinueLoadingRequested(this);
        return z2;
    }

    private void buildAndPrepareSampleStreamWrappers(long j) {
        HlsMasterPlaylist masterPlaylist = this.playlistTracker.getMasterPlaylist();
        List list = masterPlaylist.audios;
        List list2 = masterPlaylist.subtitles;
        int size = (list.size() + 1) + list2.size();
        this.sampleStreamWrappers = new HlsSampleStreamWrapper[size];
        this.pendingPrepareCount = size;
        buildAndPrepareMainSampleStreamWrapper(masterPlaylist, j);
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (i2 < list.size()) {
            HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl = (HlsMasterPlaylist$HlsUrl) list.get(i2);
            HlsSampleStreamWrapper buildSampleStreamWrapper = buildSampleStreamWrapper(1, new HlsMasterPlaylist$HlsUrl[]{(HlsMasterPlaylist$HlsUrl) list.get(i2)}, null, Collections.emptyList(), j);
            int i4 = i3 + 1;
            r7.sampleStreamWrappers[i3] = buildSampleStreamWrapper;
            Format format = hlsMasterPlaylist$HlsUrl.format;
            if (!r7.allowChunklessPreparation || format.codecs == null) {
                buildSampleStreamWrapper.continuePreparing();
            } else {
                TrackGroup[] trackGroupArr = new TrackGroup[1];
                trackGroupArr[0] = new TrackGroup(new Format[]{format});
                buildSampleStreamWrapper.prepareWithMasterPlaylistInfo(new TrackGroupArray(trackGroupArr), 0, TrackGroupArray.EMPTY);
            }
            i2++;
            i3 = i4;
            i = 0;
        }
        int i5 = 0;
        while (i5 < list2.size()) {
            hlsMasterPlaylist$HlsUrl = (HlsMasterPlaylist$HlsUrl) list2.get(i5);
            buildSampleStreamWrapper = buildSampleStreamWrapper(3, new HlsMasterPlaylist$HlsUrl[]{hlsMasterPlaylist$HlsUrl}, null, Collections.emptyList(), j);
            i4 = i3 + 1;
            r7.sampleStreamWrappers[i3] = buildSampleStreamWrapper;
            TrackGroup[] trackGroupArr2 = new TrackGroup[1];
            trackGroupArr2[0] = new TrackGroup(new Format[]{hlsMasterPlaylist$HlsUrl.format});
            buildSampleStreamWrapper.prepareWithMasterPlaylistInfo(new TrackGroupArray(trackGroupArr2), 0, TrackGroupArray.EMPTY);
            i5++;
            i3 = i4;
        }
        r7.enabledSampleStreamWrappers = r7.sampleStreamWrappers;
    }

    private void buildAndPrepareMainSampleStreamWrapper(HlsMasterPlaylist hlsMasterPlaylist, long j) {
        List list;
        HlsMediaPeriod hlsMediaPeriod = this;
        HlsMasterPlaylist hlsMasterPlaylist2 = hlsMasterPlaylist;
        List arrayList = new ArrayList(hlsMasterPlaylist2.variants);
        ArrayList arrayList2 = new ArrayList();
        Collection arrayList3 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            HlsMasterPlaylist$HlsUrl hlsMasterPlaylist$HlsUrl = (HlsMasterPlaylist$HlsUrl) arrayList.get(i);
            Format format = hlsMasterPlaylist$HlsUrl.format;
            if (format.height <= 0) {
                if (Util.getCodecsOfType(format.codecs, 2) == null) {
                    if (Util.getCodecsOfType(format.codecs, 1) != null) {
                        arrayList3.add(hlsMasterPlaylist$HlsUrl);
                    }
                }
            }
            arrayList2.add(hlsMasterPlaylist$HlsUrl);
        }
        if (arrayList2.isEmpty()) {
            if (arrayList3.size() < arrayList.size()) {
                arrayList.removeAll(arrayList3);
            }
            list = arrayList;
        } else {
            list = arrayList2;
        }
        Assertions.checkArgument(list.isEmpty() ^ true);
        HlsMasterPlaylist$HlsUrl[] hlsMasterPlaylist$HlsUrlArr = (HlsMasterPlaylist$HlsUrl[]) list.toArray(new HlsMasterPlaylist$HlsUrl[0]);
        String str = hlsMasterPlaylist$HlsUrlArr[0].format.codecs;
        HlsSampleStreamWrapper buildSampleStreamWrapper = buildSampleStreamWrapper(0, hlsMasterPlaylist$HlsUrlArr, hlsMasterPlaylist2.muxedAudioFormat, hlsMasterPlaylist2.muxedCaptionFormats, j);
        hlsMediaPeriod.sampleStreamWrappers[0] = buildSampleStreamWrapper;
        if (!hlsMediaPeriod.allowChunklessPreparation || str == null) {
            buildSampleStreamWrapper.setIsTimestampMaster(true);
            buildSampleStreamWrapper.continuePreparing();
            return;
        }
        Object obj = Util.getCodecsOfType(str, 2) != null ? 1 : null;
        Object obj2 = Util.getCodecsOfType(str, 1) != null ? 1 : null;
        List arrayList4 = new ArrayList();
        Format[] formatArr;
        int i2;
        if (obj != null) {
            formatArr = new Format[list.size()];
            for (int i3 = 0; i3 < formatArr.length; i3++) {
                formatArr[i3] = deriveVideoFormat(hlsMasterPlaylist$HlsUrlArr[i3].format);
            }
            arrayList4.add(new TrackGroup(formatArr));
            if (obj2 != null && (hlsMasterPlaylist2.muxedAudioFormat != null || hlsMasterPlaylist2.audios.isEmpty())) {
                arrayList4.add(new TrackGroup(new Format[]{deriveMuxedAudioFormat(hlsMasterPlaylist$HlsUrlArr[0].format, hlsMasterPlaylist2.muxedAudioFormat, -1)}));
            }
            List list2 = hlsMasterPlaylist2.muxedCaptionFormats;
            if (list2 != null) {
                for (i2 = 0; i2 < list2.size(); i2++) {
                    arrayList4.add(new TrackGroup(new Format[]{(Format) list2.get(i2)}));
                }
            }
        } else if (obj2 != null) {
            formatArr = new Format[list.size()];
            for (i2 = 0; i2 < formatArr.length; i2++) {
                format = hlsMasterPlaylist$HlsUrlArr[i2].format;
                formatArr[i2] = deriveMuxedAudioFormat(format, hlsMasterPlaylist2.muxedAudioFormat, format.bitrate);
            }
            arrayList4.add(new TrackGroup(formatArr));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected codecs attribute: ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        arrayList4.add(new TrackGroup(new Format[]{Format.createSampleFormat("ID3", MimeTypes.APPLICATION_ID3, null, -1, null)}));
        buildSampleStreamWrapper.prepareWithMasterPlaylistInfo(new TrackGroupArray((TrackGroup[]) arrayList4.toArray(new TrackGroup[0])), 0, new TrackGroupArray(new TrackGroup[]{r1}));
    }

    private HlsSampleStreamWrapper buildSampleStreamWrapper(int i, HlsMasterPlaylist$HlsUrl[] hlsMasterPlaylist$HlsUrlArr, Format format, List<Format> list, long j) {
        return new HlsSampleStreamWrapper(i, this, new HlsChunkSource(this.extractorFactory, this.playlistTracker, hlsMasterPlaylist$HlsUrlArr, this.dataSourceFactory, this.timestampAdjusterProvider, list), this.allocator, j, format, this.minLoadableRetryCount, this.eventDispatcher);
    }

    private static Format deriveVideoFormat(Format format) {
        String codecsOfType = Util.getCodecsOfType(format.codecs, 2);
        return Format.createVideoSampleFormat(format.id, MimeTypes.getMediaMimeType(codecsOfType), codecsOfType, format.bitrate, -1, format.width, format.height, format.frameRate, null, null);
    }

    private static Format deriveMuxedAudioFormat(Format format, Format format2, int i) {
        String str;
        String str2;
        int i2;
        int i3;
        Format format3 = format;
        Format format4 = format2;
        if (format4 != null) {
            String str3 = format4.codecs;
            int i4 = format4.channelCount;
            int i5 = format4.selectionFlags;
            str = format4.language;
            str2 = str3;
            i2 = i4;
            i3 = i5;
        } else {
            str = null;
            str2 = Util.getCodecsOfType(format3.codecs, 1);
            i2 = -1;
            i3 = 0;
        }
        return Format.createAudioSampleFormat(format3.id, MimeTypes.getMediaMimeType(str2), str2, i, -1, i2, -1, null, null, i3, str);
    }
}
