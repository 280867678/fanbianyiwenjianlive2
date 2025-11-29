package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

public final class H262Reader implements ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private final H262Reader$CsdBuffer csdBuffer = new H262Reader$CsdBuffer(128);
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private final boolean[] prefixFlags = new boolean[4];
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;

    public void packetFinished() {
    }

    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.reset();
        this.totalBytesWritten = 0;
        this.startedFirstSample = false;
    }

    public void createTracks(ExtractorOutput extractorOutput, TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        this.output = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
    }

    public void packetStarted(long j, boolean z) {
        this.pesTimeUs = j;
    }

    public void consume(ParsableByteArray parsableByteArray) {
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        int position = parsableByteArray.getPosition();
        int limit = parsableByteArray.limit();
        byte[] bArr = parsableByteArray2.data;
        this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray2, parsableByteArray.bytesLeft());
        while (true) {
            int findNalUnit = NalUnitUtil.findNalUnit(bArr, position, limit, r0.prefixFlags);
            if (findNalUnit == limit) {
                break;
            }
            boolean z;
            int i = findNalUnit + 3;
            int i2 = parsableByteArray2.data[i] & 255;
            if (!r0.hasOutputFormat) {
                int i3 = findNalUnit - position;
                if (i3 > 0) {
                    r0.csdBuffer.onData(bArr, position, findNalUnit);
                }
                if (r0.csdBuffer.onStartCode(i2, i3 < 0 ? -i3 : 0)) {
                    Pair parseCsdBuffer = parseCsdBuffer(r0.csdBuffer, r0.formatId);
                    r0.output.format((Format) parseCsdBuffer.first);
                    r0.frameDurationUs = ((Long) parseCsdBuffer.second).longValue();
                    r0.hasOutputFormat = true;
                }
            }
            if (i2 != 0) {
                if (i2 != START_SEQUENCE_HEADER) {
                    if (i2 == START_GROUP) {
                        r0.sampleIsKeyframe = true;
                    }
                    position = i;
                }
            }
            position = limit - findNalUnit;
            if (r0.startedFirstSample && r0.sampleHasPicture && r0.hasOutputFormat) {
                r0.output.sampleMetadata(r0.sampleTimeUs, r0.sampleIsKeyframe, ((int) (r0.totalBytesWritten - r0.samplePosition)) - position, position, null);
            }
            if (r0.startedFirstSample) {
                if (!r0.sampleHasPicture) {
                    z = false;
                    if (i2 == 0) {
                        z = true;
                    }
                    r0.sampleHasPicture = z;
                    position = i;
                }
            }
            r0.samplePosition = r0.totalBytesWritten - ((long) position);
            long j = r0.pesTimeUs;
            if (j == C.TIME_UNSET) {
                j = r0.startedFirstSample ? r0.sampleTimeUs + r0.frameDurationUs : 0;
            }
            r0.sampleTimeUs = j;
            z = false;
            r0.sampleIsKeyframe = false;
            r0.pesTimeUs = C.TIME_UNSET;
            r0.startedFirstSample = true;
            if (i2 == 0) {
                z = true;
            }
            r0.sampleHasPicture = z;
            position = i;
        }
        if (!r0.hasOutputFormat) {
            r0.csdBuffer.onData(bArr, position, limit);
        }
    }

    private static Pair<Format, Long> parseCsdBuffer(H262Reader$CsdBuffer h262Reader$CsdBuffer, String str) {
        float f;
        float f2;
        String str2;
        Format createVideoSampleFormat;
        long j;
        int i;
        double[] dArr;
        double d;
        H262Reader$CsdBuffer h262Reader$CsdBuffer2 = h262Reader$CsdBuffer;
        Object copyOf = Arrays.copyOf(h262Reader$CsdBuffer2.data, h262Reader$CsdBuffer2.length);
        int i2 = copyOf[5] & 255;
        int i3 = ((copyOf[4] & 255) << 4) | (i2 >> 4);
        int i4 = ((i2 & 15) << 8) | (copyOf[6] & 255);
        i2 = (copyOf[7] & 240) >> 4;
        if (i2 == 2) {
            f = (float) (i4 * 4);
            i2 = i3 * 3;
        } else if (i2 == 3) {
            f = (float) (i4 * 16);
            i2 = i3 * 9;
        } else if (i2 != 4) {
            f2 = 1.0f;
            str2 = str;
            createVideoSampleFormat = Format.createVideoSampleFormat(str2, MimeTypes.VIDEO_MPEG2, null, -1, -1, i3, i4, -1.0f, Collections.singletonList(copyOf), -1, f2, null);
            j = 0;
            i = (copyOf[7] & 15) - 1;
            if (i >= 0) {
                dArr = FRAME_RATE_VALUES;
                if (i < dArr.length) {
                    int i5;
                    d = dArr[i];
                    i5 = h262Reader$CsdBuffer2.sequenceExtensionPosition + 9;
                    i = (copyOf[i5] & 96) >> 5;
                    i5 = copyOf[i5] & 31;
                    if (i != i5) {
                        double d2 = (double) i;
                        Double.isNaN(d2);
                        d2 += 1.0d;
                        double d3 = (double) (i5 + 1);
                        Double.isNaN(d3);
                        d *= d2 / d3;
                    }
                    j = (long) (1000000.0d / d);
                }
            }
            return Pair.create(createVideoSampleFormat, Long.valueOf(j));
        } else {
            f = (float) (i4 * 121);
            i2 = i3 * 100;
        }
        f2 = f / ((float) i2);
        str2 = str;
        createVideoSampleFormat = Format.createVideoSampleFormat(str2, MimeTypes.VIDEO_MPEG2, null, -1, -1, i3, i4, -1.0f, Collections.singletonList(copyOf), -1, f2, null);
        j = 0;
        i = (copyOf[7] & 15) - 1;
        if (i >= 0) {
            dArr = FRAME_RATE_VALUES;
            if (i < dArr.length) {
                d = dArr[i];
                i5 = h262Reader$CsdBuffer2.sequenceExtensionPosition + 9;
                i = (copyOf[i5] & 96) >> 5;
                i5 = copyOf[i5] & 31;
                if (i != i5) {
                    double d22 = (double) i;
                    Double.isNaN(d22);
                    d22 += 1.0d;
                    double d32 = (double) (i5 + 1);
                    Double.isNaN(d32);
                    d *= d22 / d32;
                }
                j = (long) (1000000.0d / d);
            }
        }
        return Pair.create(createVideoSampleFormat, Long.valueOf(j));
    }
}
