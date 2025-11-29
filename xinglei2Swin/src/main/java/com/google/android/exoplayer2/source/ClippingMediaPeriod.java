package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod.Callback;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class ClippingMediaPeriod implements MediaPeriod, Callback {
    private Callback callback;
    long endUs;
    public final MediaPeriod mediaPeriod;
    private long pendingInitialDiscontinuityPositionUs;
    private ClippingSampleStream[] sampleStreams = new ClippingSampleStream[null];
    long startUs;

    private final class ClippingSampleStream implements SampleStream {
        public final SampleStream childStream;
        private boolean sentEos;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.childStream = sampleStream;
        }

        public void clearSentEos() {
            this.sentEos = false;
        }

        public boolean isReady() {
            return !ClippingMediaPeriod.this.isPendingInitialDiscontinuity() && this.childStream.isReady();
        }

        public void maybeThrowError() throws IOException {
            this.childStream.maybeThrowError();
        }

        public int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z) {
            if (ClippingMediaPeriod.this.isPendingInitialDiscontinuity()) {
                return -3;
            }
            if (this.sentEos) {
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            z = this.childStream.readData(formatHolder, decoderInputBuffer, z);
            if (z) {
                decoderInputBuffer = formatHolder.format;
                if (decoderInputBuffer.encoderDelay || decoderInputBuffer.encoderPadding) {
                    z = false;
                    int i = ClippingMediaPeriod.this.startUs != 0 ? 0 : decoderInputBuffer.encoderDelay;
                    if (ClippingMediaPeriod.this.endUs == Long.MIN_VALUE) {
                        z = decoderInputBuffer.encoderPadding;
                    }
                    formatHolder.format = decoderInputBuffer.copyWithGaplessInfo(i, z);
                }
                return -5;
            }
            long j = ClippingMediaPeriod.this.endUs;
            if (j == Long.MIN_VALUE || ((!z || decoderInputBuffer.timeUs < j) && (!z || ClippingMediaPeriod.this.getBufferedPositionUs() != Long.MIN_VALUE))) {
                return z;
            }
            decoderInputBuffer.clear();
            decoderInputBuffer.setFlags(4);
            this.sentEos = true;
            return -4;
        }

        public int skipData(long j) {
            if (ClippingMediaPeriod.this.isPendingInitialDiscontinuity()) {
                return -3;
            }
            return this.childStream.skipData(j);
        }
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z, long j, long j2) {
        this.mediaPeriod = mediaPeriod;
        this.pendingInitialDiscontinuityPositionUs = z ? j : 1;
        this.startUs = j;
        this.endUs = j2;
    }

    public void updateClipping(long j, long j2) {
        this.startUs = j;
        this.endUs = j2;
    }

    public void prepare(Callback callback, long j) {
        this.callback = callback;
        this.mediaPeriod.prepare(this, j);
    }

    public void maybeThrowPrepareError() throws IOException {
        this.mediaPeriod.maybeThrowPrepareError();
    }

    public TrackGroupArray getTrackGroups() {
        return this.mediaPeriod.getTrackGroups();
    }

    public long selectTracks(TrackSelection[] trackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        SampleStream[] sampleStreamArr2 = sampleStreamArr;
        this.sampleStreams = new ClippingSampleStream[sampleStreamArr2.length];
        SampleStream[] sampleStreamArr3 = new SampleStream[sampleStreamArr2.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            SampleStream sampleStream = null;
            if (i2 >= sampleStreamArr2.length) {
                break;
            }
            ClippingSampleStream[] clippingSampleStreamArr = r0.sampleStreams;
            clippingSampleStreamArr[i2] = (ClippingSampleStream) sampleStreamArr2[i2];
            if (clippingSampleStreamArr[i2] != null) {
                sampleStream = clippingSampleStreamArr[i2].childStream;
            }
            sampleStreamArr3[i2] = sampleStream;
            i2++;
        }
        long selectTracks = r0.mediaPeriod.selectTracks(trackSelectionArr, zArr, sampleStreamArr3, zArr2, j);
        if (isPendingInitialDiscontinuity()) {
            j2 = r0.startUs;
            if (j == j2) {
                TrackSelection[] trackSelectionArr2 = trackSelectionArr;
                if (shouldKeepInitialDiscontinuity(j2, trackSelectionArr)) {
                    j2 = selectTracks;
                    r0.pendingInitialDiscontinuityPositionUs = j2;
                    if (selectTracks != j) {
                        if (selectTracks >= r0.startUs) {
                            j2 = r0.endUs;
                            if (j2 != Long.MIN_VALUE) {
                                if (selectTracks <= j2) {
                                }
                            }
                        }
                        z = false;
                        Assertions.checkState(z);
                        while (i < sampleStreamArr2.length) {
                            if (sampleStreamArr3[i] != null) {
                                r0.sampleStreams[i] = null;
                            } else if (sampleStreamArr2[i] != null || r0.sampleStreams[i].childStream != sampleStreamArr3[i]) {
                                r0.sampleStreams[i] = new ClippingSampleStream(sampleStreamArr3[i]);
                            }
                            sampleStreamArr2[i] = r0.sampleStreams[i];
                            i++;
                        }
                        return selectTracks;
                    }
                    z = true;
                    Assertions.checkState(z);
                    while (i < sampleStreamArr2.length) {
                        if (sampleStreamArr3[i] != null) {
                            if (sampleStreamArr2[i] != null) {
                            }
                            r0.sampleStreams[i] = new ClippingSampleStream(sampleStreamArr3[i]);
                        } else {
                            r0.sampleStreams[i] = null;
                        }
                        sampleStreamArr2[i] = r0.sampleStreams[i];
                        i++;
                    }
                    return selectTracks;
                }
            }
        }
        j2 = C.TIME_UNSET;
        r0.pendingInitialDiscontinuityPositionUs = j2;
        if (selectTracks != j) {
            if (selectTracks >= r0.startUs) {
                j2 = r0.endUs;
                if (j2 != Long.MIN_VALUE) {
                    if (selectTracks <= j2) {
                    }
                }
            }
            z = false;
            Assertions.checkState(z);
            while (i < sampleStreamArr2.length) {
                if (sampleStreamArr3[i] != null) {
                    r0.sampleStreams[i] = null;
                } else {
                    if (sampleStreamArr2[i] != null) {
                    }
                    r0.sampleStreams[i] = new ClippingSampleStream(sampleStreamArr3[i]);
                }
                sampleStreamArr2[i] = r0.sampleStreams[i];
                i++;
            }
            return selectTracks;
        }
        z = true;
        Assertions.checkState(z);
        while (i < sampleStreamArr2.length) {
            if (sampleStreamArr3[i] != null) {
                if (sampleStreamArr2[i] != null) {
                }
                r0.sampleStreams[i] = new ClippingSampleStream(sampleStreamArr3[i]);
            } else {
                r0.sampleStreams[i] = null;
            }
            sampleStreamArr2[i] = r0.sampleStreams[i];
            i++;
        }
        return selectTracks;
    }

    public void discardBuffer(long j, boolean z) {
        this.mediaPeriod.discardBuffer(j, z);
    }

    public void reevaluateBuffer(long j) {
        this.mediaPeriod.reevaluateBuffer(j);
    }

    public long readDiscontinuity() {
        long j;
        if (isPendingInitialDiscontinuity()) {
            j = this.pendingInitialDiscontinuityPositionUs;
            this.pendingInitialDiscontinuityPositionUs = C.TIME_UNSET;
            long readDiscontinuity = readDiscontinuity();
            if (readDiscontinuity != C.TIME_UNSET) {
                j = readDiscontinuity;
            }
            return j;
        }
        j = this.mediaPeriod.readDiscontinuity();
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = true;
        Assertions.checkState(j >= this.startUs);
        long j2 = this.endUs;
        if (j2 != Long.MIN_VALUE) {
            if (j > j2) {
                z = false;
            }
        }
        Assertions.checkState(z);
        return j;
    }

    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.mediaPeriod.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.endUs;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long seekToUs(long r7) {
        /*
        r6 = this;
        r0 = -9223372036854775807; // 0x8000000000000001 float:1.4E-45 double:-4.9E-324;
        r6.pendingInitialDiscontinuityPositionUs = r0;
        r0 = r6.sampleStreams;
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x000c:
        if (r3 >= r1) goto L_0x0018;
    L_0x000e:
        r4 = r0[r3];
        if (r4 == 0) goto L_0x0015;
    L_0x0012:
        r4.clearSentEos();
    L_0x0015:
        r3 = r3 + 1;
        goto L_0x000c;
    L_0x0018:
        r0 = r6.mediaPeriod;
        r0 = r0.seekToUs(r7);
        r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
        if (r3 == 0) goto L_0x0034;
    L_0x0022:
        r7 = r6.startUs;
        r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
        if (r3 < 0) goto L_0x0035;
    L_0x0028:
        r7 = r6.endUs;
        r3 = -9223372036854775808;
        r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1));
        if (r5 == 0) goto L_0x0034;
    L_0x0030:
        r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1));
        if (r3 > 0) goto L_0x0035;
    L_0x0034:
        r2 = 1;
    L_0x0035:
        com.google.android.exoplayer2.util.Assertions.checkState(r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.seekToUs(long):long");
    }

    public long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        long j2 = this.startUs;
        if (j == j2) {
            return j2;
        }
        return this.mediaPeriod.getAdjustedSeekPositionUs(j, clipSeekParameters(j, seekParameters));
    }

    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.mediaPeriod.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.endUs;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    public boolean continueLoading(long j) {
        return this.mediaPeriod.continueLoading(j);
    }

    public void onPrepared(MediaPeriod mediaPeriod) {
        this.callback.onPrepared(this);
    }

    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.callback.onContinueLoadingRequested(this);
    }

    boolean isPendingInitialDiscontinuity() {
        return this.pendingInitialDiscontinuityPositionUs != C.TIME_UNSET;
    }

    private SeekParameters clipSeekParameters(long j, SeekParameters seekParameters) {
        long constrainValue = Util.constrainValue(seekParameters.toleranceBeforeUs, 0, j - this.startUs);
        long j2 = seekParameters.toleranceAfterUs;
        long j3 = this.endUs;
        j = Util.constrainValue(j2, 0, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (constrainValue == seekParameters.toleranceBeforeUs && j == seekParameters.toleranceAfterUs) {
            return seekParameters;
        }
        return new SeekParameters(constrainValue, j);
    }

    private static boolean shouldKeepInitialDiscontinuity(long j, TrackSelection[] trackSelectionArr) {
        if (j != 0) {
            for (TrackSelection trackSelection : trackSelectionArr) {
                if (trackSelection != null && !MimeTypes.isAudio(trackSelection.getSelectedFormat().sampleMimeType)) {
                    return 1;
                }
            }
        }
        return false;
    }
}
