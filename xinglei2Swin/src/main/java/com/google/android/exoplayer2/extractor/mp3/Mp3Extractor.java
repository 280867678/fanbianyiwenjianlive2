package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.Id3Peeker;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.IOException;

public final class Mp3Extractor implements Extractor {
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() {
        public Extractor[] createExtractors() {
            return new Extractor[]{new Mp3Extractor()};
        }
    };
    public static final int FLAG_DISABLE_ID3_METADATA = 2;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    private static final int MAX_SNIFF_BYTES = 16384;
    private static final int MAX_SYNC_BYTES = 131072;
    private static final int MPEG_AUDIO_HEADER_MASK = -128000;
    private static final int SCRATCH_LENGTH = 10;
    private static final int SEEK_HEADER_INFO = Util.getIntegerCodeForString("Info");
    private static final int SEEK_HEADER_UNSET = 0;
    private static final int SEEK_HEADER_VBRI = Util.getIntegerCodeForString("VBRI");
    private static final int SEEK_HEADER_XING = Util.getIntegerCodeForString("Xing");
    private long basisTimeUs;
    private ExtractorOutput extractorOutput;
    private final int flags;
    private final long forcedFirstSampleTimestampUs;
    private final GaplessInfoHolder gaplessInfoHolder;
    private final Id3Peeker id3Peeker;
    private Metadata metadata;
    private int sampleBytesRemaining;
    private long samplesRead;
    private final ParsableByteArray scratch;
    private Seeker seeker;
    private final MpegAudioHeader synchronizedHeader;
    private int synchronizedHeaderData;
    private TrackOutput trackOutput;

    interface Seeker extends SeekMap {
        long getTimeUs(long j);
    }

    private static boolean headersMatch(int i, long j) {
        return ((long) (i & MPEG_AUDIO_HEADER_MASK)) == (j & -128000);
    }

    public void release() {
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int i) {
        this(i, C.TIME_UNSET);
    }

    public Mp3Extractor(int i, long j) {
        this.flags = i;
        this.forcedFirstSampleTimestampUs = j;
        this.scratch = new ParsableByteArray(10);
        this.synchronizedHeader = new MpegAudioHeader();
        this.gaplessInfoHolder = new GaplessInfoHolder();
        this.basisTimeUs = 1;
        this.id3Peeker = new Id3Peeker();
    }

    public boolean sniff(ExtractorInput extractorInput) throws IOException, InterruptedException {
        return synchronize(extractorInput, true);
    }

    public void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
        this.trackOutput = this.extractorOutput.track(0, 1);
        this.extractorOutput.endTracks();
    }

    public void seek(long j, long j2) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = C.TIME_UNSET;
        this.samplesRead = 0;
        this.sampleBytesRemaining = 0;
    }

    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r20, com.google.android.exoplayer2.extractor.PositionHolder r21) throws java.io.IOException, java.lang.InterruptedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r19 = this;
        r0 = r19;
        r1 = r0.synchronizedHeaderData;
        if (r1 != 0) goto L_0x000f;
    L_0x0006:
        r1 = 0;
        r2 = r20;
        r0.synchronize(r2, r1);	 Catch:{ EOFException -> 0x000d }
        goto L_0x0011;
    L_0x000d:
        r1 = -1;
        return r1;
    L_0x000f:
        r2 = r20;
    L_0x0011:
        r1 = r0.seeker;
        if (r1 != 0) goto L_0x0078;
    L_0x0015:
        r1 = r19.maybeReadSeekFrame(r20);
        r0.seeker = r1;
        r1 = r0.seeker;
        if (r1 == 0) goto L_0x002b;
    L_0x001f:
        r1 = r1.isSeekable();
        if (r1 != 0) goto L_0x0031;
    L_0x0025:
        r1 = r0.flags;
        r1 = r1 & 1;
        if (r1 == 0) goto L_0x0031;
    L_0x002b:
        r1 = r19.getConstantBitrateSeeker(r20);
        r0.seeker = r1;
    L_0x0031:
        r1 = r0.extractorOutput;
        r3 = r0.seeker;
        r1.seekMap(r3);
        r1 = r0.trackOutput;
        r3 = 0;
        r4 = r0.synchronizedHeader;
        r5 = r4.mimeType;
        r6 = 0;
        r7 = -1;
        r8 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r9 = r4.channels;
        r10 = r4.sampleRate;
        r11 = -1;
        r4 = r0.gaplessInfoHolder;
        r12 = r4.encoderDelay;
        r13 = r4.encoderPadding;
        r14 = 0;
        r15 = 0;
        r16 = 0;
        r17 = 0;
        r4 = r0.flags;
        r4 = r4 & 2;
        if (r4 == 0) goto L_0x005c;
    L_0x005a:
        r4 = 0;
        goto L_0x005e;
    L_0x005c:
        r4 = r0.metadata;
    L_0x005e:
        r18 = r4;
        r4 = r5;
        r5 = r6;
        r6 = r7;
        r7 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r11;
        r11 = r12;
        r12 = r13;
        r13 = r14;
        r14 = r15;
        r15 = r16;
        r16 = r17;
        r17 = r18;
        r3 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
        r1.format(r3);
    L_0x0078:
        r1 = r19.readSample(r20);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.read(com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.extractor.PositionHolder):int");
    }

    private int readSample(ExtractorInput extractorInput) throws IOException, InterruptedException {
        if (this.sampleBytesRemaining == 0) {
            extractorInput.resetPeekPosition();
            if (!extractorInput.peekFully(this.scratch.data, 0, 4, true)) {
                return -1;
            }
            this.scratch.setPosition(0);
            int readInt = this.scratch.readInt();
            if (headersMatch(readInt, (long) this.synchronizedHeaderData)) {
                if (MpegAudioHeader.getFrameSize(readInt) != -1) {
                    MpegAudioHeader.populateHeader(readInt, this.synchronizedHeader);
                    if (this.basisTimeUs == C.TIME_UNSET) {
                        this.basisTimeUs = this.seeker.getTimeUs(extractorInput.getPosition());
                        if (this.forcedFirstSampleTimestampUs != C.TIME_UNSET) {
                            this.basisTimeUs += this.forcedFirstSampleTimestampUs - this.seeker.getTimeUs(0);
                        }
                    }
                    this.sampleBytesRemaining = this.synchronizedHeader.frameSize;
                }
            }
            extractorInput.skipFully(1);
            this.synchronizedHeaderData = 0;
            return 0;
        }
        extractorInput = this.trackOutput.sampleData(extractorInput, this.sampleBytesRemaining, true);
        if (extractorInput == -1) {
            return -1;
        }
        this.sampleBytesRemaining -= extractorInput;
        if (this.sampleBytesRemaining > null) {
            return 0;
        }
        long j = this.basisTimeUs;
        long j2 = this.samplesRead * 1000000;
        extractorInput = this.synchronizedHeader;
        this.trackOutput.sampleMetadata(j + (j2 / ((long) extractorInput.sampleRate)), 1, extractorInput.frameSize, 0, null);
        this.samplesRead += (long) this.synchronizedHeader.samplesPerFrame;
        this.sampleBytesRemaining = 0;
        return 0;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean synchronize(com.google.android.exoplayer2.extractor.ExtractorInput r13, boolean r14) throws java.io.IOException, java.lang.InterruptedException {
        /*
        r12 = this;
        if (r14 == 0) goto L_0x0005;
    L_0x0002:
        r0 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;
        goto L_0x0007;
    L_0x0005:
        r0 = 131072; // 0x20000 float:1.83671E-40 double:6.47582E-319;
    L_0x0007:
        r13.resetPeekPosition();
        r1 = r13.getPosition();
        r3 = 0;
        r5 = 1;
        r6 = 0;
        r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r7 != 0) goto L_0x0045;
    L_0x0016:
        r1 = r12.flags;
        r1 = r1 & 2;
        if (r1 == 0) goto L_0x001e;
    L_0x001c:
        r1 = 1;
        goto L_0x001f;
    L_0x001e:
        r1 = 0;
    L_0x001f:
        if (r1 == 0) goto L_0x0024;
    L_0x0021:
        r1 = com.google.android.exoplayer2.extractor.GaplessInfoHolder.GAPLESS_INFO_ID3_FRAME_PREDICATE;
        goto L_0x0025;
    L_0x0024:
        r1 = 0;
    L_0x0025:
        r2 = r12.id3Peeker;
        r1 = r2.peekId3Data(r13, r1);
        r12.metadata = r1;
        r1 = r12.metadata;
        if (r1 == 0) goto L_0x0036;
    L_0x0031:
        r2 = r12.gaplessInfoHolder;
        r2.setFromMetadata(r1);
    L_0x0036:
        r1 = r13.getPeekPosition();
        r2 = (int) r1;
        if (r14 != 0) goto L_0x0040;
    L_0x003d:
        r13.skipFully(r2);
    L_0x0040:
        r4 = r2;
        r1 = 0;
        r2 = 0;
        r3 = 0;
        goto L_0x0049;
    L_0x0045:
        r1 = 0;
        r2 = 0;
        r3 = 0;
        r4 = 0;
    L_0x0049:
        r7 = r12.scratch;
        r7 = r7.data;
        if (r1 <= 0) goto L_0x0051;
    L_0x004f:
        r8 = 1;
        goto L_0x0052;
    L_0x0051:
        r8 = 0;
    L_0x0052:
        r9 = 4;
        r7 = r13.peekFully(r7, r6, r9, r8);
        if (r7 != 0) goto L_0x005a;
    L_0x0059:
        goto L_0x00a3;
    L_0x005a:
        r7 = r12.scratch;
        r7.setPosition(r6);
        r7 = r12.scratch;
        r7 = r7.readInt();
        if (r2 == 0) goto L_0x006e;
    L_0x0067:
        r10 = (long) r2;
        r8 = headersMatch(r7, r10);
        if (r8 == 0) goto L_0x0075;
    L_0x006e:
        r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.getFrameSize(r7);
        r10 = -1;
        if (r8 != r10) goto L_0x0096;
    L_0x0075:
        r1 = r3 + 1;
        if (r3 != r0) goto L_0x0084;
    L_0x0079:
        if (r14 == 0) goto L_0x007c;
    L_0x007b:
        return r6;
    L_0x007c:
        r13 = new com.google.android.exoplayer2.ParserException;
        r14 = "Searched too many bytes.";
        r13.<init>(r14);
        throw r13;
    L_0x0084:
        if (r14 == 0) goto L_0x008f;
    L_0x0086:
        r13.resetPeekPosition();
        r2 = r4 + r1;
        r13.advancePeekPosition(r2);
        goto L_0x0092;
    L_0x008f:
        r13.skipFully(r5);
    L_0x0092:
        r3 = r1;
        r1 = 0;
        r2 = 0;
        goto L_0x0049;
    L_0x0096:
        r1 = r1 + 1;
        if (r1 != r5) goto L_0x00a1;
    L_0x009a:
        r2 = r12.synchronizedHeader;
        com.google.android.exoplayer2.extractor.MpegAudioHeader.populateHeader(r7, r2);
        r2 = r7;
        goto L_0x00b0;
    L_0x00a1:
        if (r1 != r9) goto L_0x00b0;
    L_0x00a3:
        if (r14 == 0) goto L_0x00aa;
    L_0x00a5:
        r4 = r4 + r3;
        r13.skipFully(r4);
        goto L_0x00ad;
    L_0x00aa:
        r13.resetPeekPosition();
    L_0x00ad:
        r12.synchronizedHeaderData = r2;
        return r5;
    L_0x00b0:
        r8 = r8 + -4;
        r13.advancePeekPosition(r8);
        goto L_0x0049;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.synchronize(com.google.android.exoplayer2.extractor.ExtractorInput, boolean):boolean");
    }

    private Seeker maybeReadSeekFrame(ExtractorInput extractorInput) throws IOException, InterruptedException {
        int i;
        int seekFrameHeader;
        Seeker create;
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.synchronizedHeader.frameSize);
        extractorInput.peekFully(parsableByteArray.data, 0, this.synchronizedHeader.frameSize);
        MpegAudioHeader mpegAudioHeader = this.synchronizedHeader;
        int i2 = mpegAudioHeader.version & 1;
        int i3 = mpegAudioHeader.channels;
        if (i2 != 0) {
            if (i3 != 1) {
                i = 36;
                seekFrameHeader = getSeekFrameHeader(parsableByteArray, i);
                if (seekFrameHeader != SEEK_HEADER_XING) {
                    if (seekFrameHeader == SEEK_HEADER_INFO) {
                        if (seekFrameHeader == SEEK_HEADER_VBRI) {
                            create = VbriSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
                            extractorInput.skipFully(this.synchronizedHeader.frameSize);
                        } else {
                            create = null;
                            extractorInput.resetPeekPosition();
                        }
                        return create;
                    }
                }
                create = XingSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
                if (!(create == null || this.gaplessInfoHolder.hasGaplessInfo())) {
                    extractorInput.resetPeekPosition();
                    extractorInput.advancePeekPosition(i + ErrorCode.NEEDDOWNLOAD_2);
                    extractorInput.peekFully(this.scratch.data, 0, 3);
                    this.scratch.setPosition(0);
                    this.gaplessInfoHolder.setFromXingHeaderValue(this.scratch.readUnsignedInt24());
                }
                extractorInput.skipFully(this.synchronizedHeader.frameSize);
                if (!(create == null || create.isSeekable() || seekFrameHeader != SEEK_HEADER_INFO)) {
                    return getConstantBitrateSeeker(extractorInput);
                }
                return create;
            }
        } else if (i3 == 1) {
            i = 13;
            seekFrameHeader = getSeekFrameHeader(parsableByteArray, i);
            if (seekFrameHeader != SEEK_HEADER_XING) {
                if (seekFrameHeader == SEEK_HEADER_INFO) {
                    if (seekFrameHeader == SEEK_HEADER_VBRI) {
                        create = null;
                        extractorInput.resetPeekPosition();
                    } else {
                        create = VbriSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
                        extractorInput.skipFully(this.synchronizedHeader.frameSize);
                    }
                    return create;
                }
            }
            create = XingSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
            extractorInput.resetPeekPosition();
            extractorInput.advancePeekPosition(i + ErrorCode.NEEDDOWNLOAD_2);
            extractorInput.peekFully(this.scratch.data, 0, 3);
            this.scratch.setPosition(0);
            this.gaplessInfoHolder.setFromXingHeaderValue(this.scratch.readUnsignedInt24());
            extractorInput.skipFully(this.synchronizedHeader.frameSize);
            return getConstantBitrateSeeker(extractorInput);
        }
        i = 21;
        seekFrameHeader = getSeekFrameHeader(parsableByteArray, i);
        if (seekFrameHeader != SEEK_HEADER_XING) {
            if (seekFrameHeader == SEEK_HEADER_INFO) {
                if (seekFrameHeader == SEEK_HEADER_VBRI) {
                    create = VbriSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
                    extractorInput.skipFully(this.synchronizedHeader.frameSize);
                } else {
                    create = null;
                    extractorInput.resetPeekPosition();
                }
                return create;
            }
        }
        create = XingSeeker.create(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader, parsableByteArray);
        extractorInput.resetPeekPosition();
        extractorInput.advancePeekPosition(i + ErrorCode.NEEDDOWNLOAD_2);
        extractorInput.peekFully(this.scratch.data, 0, 3);
        this.scratch.setPosition(0);
        this.gaplessInfoHolder.setFromXingHeaderValue(this.scratch.readUnsignedInt24());
        extractorInput.skipFully(this.synchronizedHeader.frameSize);
        return getConstantBitrateSeeker(extractorInput);
    }

    private Seeker getConstantBitrateSeeker(ExtractorInput extractorInput) throws IOException, InterruptedException {
        extractorInput.peekFully(this.scratch.data, 0, 4);
        this.scratch.setPosition(0);
        MpegAudioHeader.populateHeader(this.scratch.readInt(), this.synchronizedHeader);
        return new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.synchronizedHeader);
    }

    private static int getSeekFrameHeader(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.limit() >= i + 4) {
            parsableByteArray.setPosition(i);
            i = parsableByteArray.readInt();
            if (i == SEEK_HEADER_XING || i == SEEK_HEADER_INFO) {
                return i;
            }
        }
        if (parsableByteArray.limit() >= 40) {
            parsableByteArray.setPosition(36);
            parsableByteArray = parsableByteArray.readInt();
            i = SEEK_HEADER_VBRI;
            if (parsableByteArray == i) {
                return i;
            }
        }
        return null;
    }
}
