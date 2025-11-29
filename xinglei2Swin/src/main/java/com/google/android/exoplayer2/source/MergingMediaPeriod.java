package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.source.MediaPeriod.Callback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

final class MergingMediaPeriod implements MediaPeriod, Callback {
    private Callback callback;
    private final ArrayList<MediaPeriod> childrenPendingPreparation = new ArrayList();
    private SequenceableLoader compositeSequenceableLoader;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private MediaPeriod[] enabledPeriods;
    public final MediaPeriod[] periods;
    private final IdentityHashMap<SampleStream, Integer> streamPeriodIndices;
    private TrackGroupArray trackGroups;

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaPeriod... mediaPeriodArr) {
        this.compositeSequenceableLoaderFactory = compositeSequenceableLoaderFactory;
        this.periods = mediaPeriodArr;
        this.compositeSequenceableLoader = compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(new SequenceableLoader[null]);
        this.streamPeriodIndices = new IdentityHashMap();
    }

    public void prepare(Callback callback, long j) {
        this.callback = callback;
        Collections.addAll(this.childrenPendingPreparation, this.periods);
        for (MediaPeriod prepare : this.periods) {
            prepare.prepare(this, j);
        }
    }

    public void maybeThrowPrepareError() throws IOException {
        for (MediaPeriod maybeThrowPrepareError : this.periods) {
            maybeThrowPrepareError.maybeThrowPrepareError();
        }
    }

    public TrackGroupArray getTrackGroups() {
        return this.trackGroups;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r20, boolean[] r21, com.google.android.exoplayer2.source.SampleStream[] r22, boolean[] r23, long r24) {
        /*
        r19 = this;
        r0 = r19;
        r1 = r20;
        r2 = r22;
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
        r7 = r0.streamPeriodIndices;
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
        r10 = r0.periods;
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
        r6 = r0.streamPeriodIndices;
        r6.clear();
        r6 = r1.length;
        r6 = new com.google.android.exoplayer2.source.SampleStream[r6];
        r7 = r1.length;
        r7 = new com.google.android.exoplayer2.source.SampleStream[r7];
        r8 = r1.length;
        r15 = new com.google.android.exoplayer2.trackselection.TrackSelection[r8];
        r13 = new java.util.ArrayList;
        r8 = r0.periods;
        r8 = r8.length;
        r13.<init>(r8);
        r16 = r24;
        r14 = 0;
    L_0x0067:
        r8 = r0.periods;
        r8 = r8.length;
        if (r14 >= r8) goto L_0x00ef;
    L_0x006c:
        r8 = 0;
    L_0x006d:
        r9 = r1.length;
        if (r8 >= r9) goto L_0x0086;
    L_0x0070:
        r9 = r3[r8];
        r10 = 0;
        if (r9 != r14) goto L_0x0078;
    L_0x0075:
        r9 = r2[r8];
        goto L_0x0079;
    L_0x0078:
        r9 = r10;
    L_0x0079:
        r7[r8] = r9;
        r9 = r4[r8];
        if (r9 != r14) goto L_0x0081;
    L_0x007f:
        r10 = r1[r8];
    L_0x0081:
        r15[r8] = r10;
        r8 = r8 + 1;
        goto L_0x006d;
    L_0x0086:
        r8 = r0.periods;
        r8 = r8[r14];
        r9 = r15;
        r10 = r21;
        r11 = r7;
        r12 = r23;
        r5 = r13;
        r18 = r15;
        r15 = r14;
        r13 = r16;
        r8 = r8.selectTracks(r9, r10, r11, r12, r13);
        if (r15 != 0) goto L_0x009f;
    L_0x009c:
        r16 = r8;
        goto L_0x00a3;
    L_0x009f:
        r10 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1));
        if (r10 != 0) goto L_0x00e7;
    L_0x00a3:
        r8 = 0;
        r9 = 0;
    L_0x00a5:
        r10 = r1.length;
        if (r8 >= r10) goto L_0x00d8;
    L_0x00a8:
        r10 = r4[r8];
        r11 = 1;
        if (r10 != r15) goto L_0x00c8;
    L_0x00ad:
        r9 = r7[r8];
        if (r9 == 0) goto L_0x00b3;
    L_0x00b1:
        r9 = 1;
        goto L_0x00b4;
    L_0x00b3:
        r9 = 0;
    L_0x00b4:
        com.google.android.exoplayer2.util.Assertions.checkState(r9);
        r9 = r7[r8];
        r6[r8] = r9;
        r9 = r0.streamPeriodIndices;
        r10 = r7[r8];
        r12 = java.lang.Integer.valueOf(r15);
        r9.put(r10, r12);
        r9 = 1;
        goto L_0x00d5;
    L_0x00c8:
        r10 = r3[r8];
        if (r10 != r15) goto L_0x00d5;
    L_0x00cc:
        r10 = r7[r8];
        if (r10 != 0) goto L_0x00d1;
    L_0x00d0:
        goto L_0x00d2;
    L_0x00d1:
        r11 = 0;
    L_0x00d2:
        com.google.android.exoplayer2.util.Assertions.checkState(r11);
    L_0x00d5:
        r8 = r8 + 1;
        goto L_0x00a5;
    L_0x00d8:
        if (r9 == 0) goto L_0x00e1;
    L_0x00da:
        r8 = r0.periods;
        r8 = r8[r15];
        r5.add(r8);
    L_0x00e1:
        r14 = r15 + 1;
        r13 = r5;
        r15 = r18;
        goto L_0x0067;
    L_0x00e7:
        r1 = new java.lang.IllegalStateException;
        r2 = "Children enabled at different positions.";
        r1.<init>(r2);
        throw r1;
    L_0x00ef:
        r5 = r13;
        r1 = r6.length;
        r3 = 0;
        java.lang.System.arraycopy(r6, r3, r2, r3, r1);
        r1 = r5.size();
        r1 = new com.google.android.exoplayer2.source.MediaPeriod[r1];
        r0.enabledPeriods = r1;
        r1 = r0.enabledPeriods;
        r5.toArray(r1);
        r1 = r0.compositeSequenceableLoaderFactory;
        r2 = r0.enabledPeriods;
        r1 = r1.createCompositeSequenceableLoader(r2);
        r0.compositeSequenceableLoader = r1;
        return r16;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MergingMediaPeriod.selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long):long");
    }

    public void discardBuffer(long j, boolean z) {
        for (MediaPeriod discardBuffer : this.enabledPeriods) {
            discardBuffer.discardBuffer(j, z);
        }
    }

    public void reevaluateBuffer(long j) {
        this.compositeSequenceableLoader.reevaluateBuffer(j);
    }

    public boolean continueLoading(long j) {
        if (this.childrenPendingPreparation.isEmpty()) {
            return this.compositeSequenceableLoader.continueLoading(j);
        }
        int size = this.childrenPendingPreparation.size();
        for (int i = 0; i < size; i++) {
            ((MediaPeriod) this.childrenPendingPreparation.get(i)).continueLoading(j);
        }
        return false;
    }

    public long getNextLoadPositionUs() {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    public long readDiscontinuity() {
        long readDiscontinuity = this.periods[0].readDiscontinuity();
        int i = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.periods;
            if (i >= mediaPeriodArr.length) {
                break;
            } else if (mediaPeriodArr[i].readDiscontinuity() == C.TIME_UNSET) {
                i++;
            } else {
                throw new IllegalStateException("Child reported discontinuity.");
            }
        }
        if (readDiscontinuity != C.TIME_UNSET) {
            for (MediaPeriod mediaPeriod : this.enabledPeriods) {
                if (mediaPeriod != this.periods[0]) {
                    if (mediaPeriod.seekToUs(readDiscontinuity) != readDiscontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
            }
        }
        return readDiscontinuity;
    }

    public long getBufferedPositionUs() {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    public long seekToUs(long j) {
        j = this.enabledPeriods[0].seekToUs(j);
        int i = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.enabledPeriods;
            if (i >= mediaPeriodArr.length) {
                return j;
            }
            if (mediaPeriodArr[i].seekToUs(j) == j) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        return this.enabledPeriods[0].getAdjustedSeekPositionUs(j, seekParameters);
    }

    public void onPrepared(MediaPeriod mediaPeriod) {
        this.childrenPendingPreparation.remove(mediaPeriod);
        if (this.childrenPendingPreparation.isEmpty() != null) {
            int i = 0;
            for (MediaPeriod trackGroups : this.periods) {
                i += trackGroups.getTrackGroups().length;
            }
            mediaPeriod = new TrackGroup[i];
            MediaPeriod[] mediaPeriodArr = this.periods;
            int length = mediaPeriodArr.length;
            i = 0;
            int i2 = 0;
            while (i < length) {
                TrackGroupArray trackGroups2 = mediaPeriodArr[i].getTrackGroups();
                int i3 = trackGroups2.length;
                int i4 = i2;
                i2 = 0;
                while (i2 < i3) {
                    int i5 = i4 + 1;
                    mediaPeriod[i4] = trackGroups2.get(i2);
                    i2++;
                    i4 = i5;
                }
                i++;
                i2 = i4;
            }
            this.trackGroups = new TrackGroupArray(mediaPeriod);
            this.callback.onPrepared(this);
        }
    }

    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.callback.onContinueLoadingRequested(this);
    }
}
