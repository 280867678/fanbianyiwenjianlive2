package com.googlecode.mp4parser.authoring.tracks;

import android.support.v4.media.session.PlaybackStateCompat;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.DTSSpecificBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

public class DTSTrackImpl extends AbstractTrack {
    private static final int BUFFER = 67108864;
    int bcCoreBitRate = 0;
    int bcCoreChannelMask = 0;
    int bcCoreMaxSampleRate = 0;
    int bitrate;
    int channelCount;
    int channelMask = 0;
    int codecDelayAtMaxFs = 0;
    int coreBitRate = 0;
    int coreChannelMask = 0;
    int coreFramePayloadInBytes = 0;
    int coreMaxSampleRate = 0;
    boolean coreSubStreamPresent = false;
    private int dataOffset = 0;
    private DataSource dataSource;
    DTSSpecificBox ddts = new DTSSpecificBox();
    int extAvgBitrate = 0;
    int extFramePayloadInBytes = 0;
    int extPeakBitrate = 0;
    int extSmoothBuffSize = 0;
    boolean extensionSubStreamPresent = false;
    int frameSize = 0;
    boolean isVBR = false;
    private String lang = "eng";
    int lbrCodingPresent = 0;
    int lsbTrimPercent = 0;
    int maxSampleRate = 0;
    int numExtSubStreams = 0;
    int numFramesTotal = 0;
    int numSamplesOrigAudioAtMaxFs = 0;
    SampleDescriptionBox sampleDescriptionBox;
    private long[] sampleDurations;
    int sampleSize;
    int samplerate;
    private List<Sample> samples;
    int samplesPerFrame;
    int samplesPerFrameAtMaxFs = 0;
    TrackMetaData trackMetaData = new TrackMetaData();
    String type = "none";

    @Override // com.googlecode.mp4parser.authoring.Track, com.googlecode.mp4parser.authoring.AbstractTrack
    public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return "soun";
    }

    @Override // com.googlecode.mp4parser.authoring.Track, com.googlecode.mp4parser.authoring.AbstractTrack
    public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track, com.googlecode.mp4parser.authoring.AbstractTrack
    public long[] getSyncSamples() {
        return null;
    }

    public DTSTrackImpl(DataSource dataSource2, String str) throws IOException {
        super(dataSource2.toString());
        this.lang = str;
        this.dataSource = dataSource2;
        parse();
    }

    public DTSTrackImpl(DataSource dataSource2) throws IOException {
        super(dataSource2.toString());
        this.dataSource = dataSource2;
        parse();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dataSource.close();
    }

    private void parse() throws IOException {
        if (readVariables()) {
            this.sampleDescriptionBox = new SampleDescriptionBox();
            AudioSampleEntry audioSampleEntry = new AudioSampleEntry(this.type);
            audioSampleEntry.setChannelCount(this.channelCount);
            audioSampleEntry.setSampleRate((long) this.samplerate);
            audioSampleEntry.setDataReferenceIndex(1);
            audioSampleEntry.setSampleSize(16);
            audioSampleEntry.addBox(this.ddts);
            this.sampleDescriptionBox.addBox(audioSampleEntry);
            this.trackMetaData.setCreationTime(new Date());
            this.trackMetaData.setModificationTime(new Date());
            this.trackMetaData.setLanguage(this.lang);
            this.trackMetaData.setTimescale((long) this.samplerate);
            return;
        }
        throw new IOException();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.samples;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    private void parseDtshdhdr(int i, ByteBuffer byteBuffer) {
        byteBuffer.getInt();
        byteBuffer.get();
        byteBuffer.getInt();
        byteBuffer.get();
        short s = byteBuffer.getShort();
        byteBuffer.get();
        this.numExtSubStreams = byteBuffer.get();
        if ((s & 1) == 1) {
            this.isVBR = true;
        }
        if ((s & 8) == 8) {
            this.coreSubStreamPresent = true;
        }
        if ((s & 16) == 16) {
            this.extensionSubStreamPresent = true;
            this.numExtSubStreams++;
        } else {
            this.numExtSubStreams = 0;
        }
        for (int i2 = 14; i2 < i; i2++) {
            byteBuffer.get();
        }
    }

    private boolean parseCoressmd(int i, ByteBuffer byteBuffer) {
        this.coreMaxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & 65535);
        this.coreBitRate = byteBuffer.getShort();
        this.coreChannelMask = byteBuffer.getShort();
        this.coreFramePayloadInBytes = byteBuffer.getInt();
        for (int i2 = 11; i2 < i; i2++) {
            byteBuffer.get();
        }
        return true;
    }

    private boolean parseAuprhdr(int i, ByteBuffer byteBuffer) {
        int i2;
        byteBuffer.get();
        short s = byteBuffer.getShort();
        this.maxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & 65535);
        this.numFramesTotal = byteBuffer.getInt();
        this.samplesPerFrameAtMaxFs = byteBuffer.getShort();
        this.numSamplesOrigAudioAtMaxFs = (byteBuffer.get() << 32) | (byteBuffer.getInt() & 65535);
        this.channelMask = byteBuffer.getShort();
        this.codecDelayAtMaxFs = byteBuffer.getShort();
        if ((s & 3) == 3) {
            this.bcCoreMaxSampleRate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & 65535);
            this.bcCoreBitRate = byteBuffer.getShort();
            this.bcCoreChannelMask = byteBuffer.getShort();
            i2 = 28;
        } else {
            i2 = 21;
        }
        if ((s & 4) > 0) {
            this.lsbTrimPercent = byteBuffer.get();
            i2++;
        }
        if ((s & 8) > 0) {
            this.lbrCodingPresent = 1;
        }
        while (i2 < i) {
            byteBuffer.get();
            i2++;
        }
        return true;
    }

    private boolean parseExtssmd(int i, ByteBuffer byteBuffer) {
        int i2;
        this.extAvgBitrate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & 65535);
        if (this.isVBR) {
            this.extPeakBitrate = (byteBuffer.get() << 16) | (byteBuffer.getShort() & 65535);
            this.extSmoothBuffSize = byteBuffer.getShort();
            i2 = 8;
        } else {
            this.extFramePayloadInBytes = byteBuffer.getInt();
            i2 = 7;
        }
        while (i2 < i) {
            byteBuffer.get();
            i2++;
        }
        return true;
    }

    private boolean readVariables() throws IOException {
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        boolean z2;
        ByteBuffer map = this.dataSource.map(0, 25000);
        int i7 = map.getInt();
        int i8 = map.getInt();
        if (i7 == 1146377032 && i8 == 1145586770) {
            while (true) {
                if (!(i7 == 1398035021 && i8 == 1145132097) && map.remaining() > 100) {
                    int i9 = (int) map.getLong();
                    if (i7 == 1146377032 && i8 == 1145586770) {
                        parseDtshdhdr(i9, map);
                    } else if (i7 == 1129271877 && i8 == 1397968196) {
                        if (!parseCoressmd(i9, map)) {
                            return false;
                        }
                    } else if (i7 == 1096110162 && i8 == 759710802) {
                        if (!parseAuprhdr(i9, map)) {
                            return false;
                        }
                    } else if (i7 != 1163416659 || i8 != 1398754628) {
                        for (int i10 = 0; i10 < i9; i10++) {
                            map.get();
                        }
                    } else if (!parseExtssmd(i9, map)) {
                        return false;
                    }
                    i7 = map.getInt();
                    i8 = map.getInt();
                }
            }
            long j = map.getLong();
            this.dataOffset = map.position();
            boolean z3 = false;
            int i11 = -1;
            int i12 = -1;
            char c = 65535;
            boolean z4 = false;
            int i13 = 0;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            int i14 = 0;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            while (!z3) {
                int position = map.position();
                int i15 = map.getInt();
                if (i15 == 2147385345) {
                    if (i12 == 1) {
                        z3 = true;
                    } else {
                        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(map);
                        int readBits = bitReaderBuffer.readBits(1);
                        int readBits2 = bitReaderBuffer.readBits(5);
                        int readBits3 = bitReaderBuffer.readBits(1);
                        if (!(readBits == 1 && readBits2 == 31 && readBits3 == 0)) {
                            return false;
                        }
                        this.samplesPerFrame = (bitReaderBuffer.readBits(7) + 1) * 32;
                        int readBits4 = bitReaderBuffer.readBits(14);
                        this.frameSize += readBits4 + 1;
                        int readBits5 = bitReaderBuffer.readBits(6);
                        this.samplerate = getSampleRate(bitReaderBuffer.readBits(4));
                        this.bitrate = getBitRate(bitReaderBuffer.readBits(5));
                        if (bitReaderBuffer.readBits(1) != 0) {
                            return false;
                        }
                        bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(1);
                        i14 = bitReaderBuffer.readBits(3);
                        int readBits6 = bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(2);
                        bitReaderBuffer.readBits(1);
                        if (readBits3 == 1) {
                            bitReaderBuffer.readBits(16);
                        }
                        bitReaderBuffer.readBits(1);
                        int readBits7 = bitReaderBuffer.readBits(4);
                        bitReaderBuffer.readBits(2);
                        int readBits8 = bitReaderBuffer.readBits(3);
                        if (readBits8 == 0 || readBits8 == 1) {
                            this.sampleSize = 16;
                        } else if (readBits8 == 2 || readBits8 == 3) {
                            this.sampleSize = 20;
                        } else if (readBits8 != 5 && readBits8 != 6) {
                            return false;
                        } else {
                            this.sampleSize = 24;
                        }
                        bitReaderBuffer.readBits(1);
                        bitReaderBuffer.readBits(1);
                        if (readBits7 == 6) {
                            bitReaderBuffer.readBits(4);
                        } else if (readBits7 != 7) {
                            bitReaderBuffer.readBits(4);
                        } else {
                            bitReaderBuffer.readBits(4);
                        }
                        map.position(position + readBits4 + 1);
                        i11 = readBits5;
                        i13 = readBits6;
                        z3 = z3;
                        i12 = 1;
                    }
                } else if (i15 == 1683496997) {
                    if (i12 == -1) {
                        this.samplesPerFrame = this.samplesPerFrameAtMaxFs;
                        i12 = 0;
                    }
                    BitReaderBuffer bitReaderBuffer2 = new BitReaderBuffer(map);
                    bitReaderBuffer2.readBits(8);
                    bitReaderBuffer2.readBits(2);
                    if (bitReaderBuffer2.readBits(1) == 0) {
                        i5 = 8;
                        i4 = 16;
                    } else {
                        i5 = 12;
                        i4 = 20;
                    }
                    int readBits9 = bitReaderBuffer2.readBits(i4) + 1;
                    map.position(position + bitReaderBuffer2.readBits(i5) + 1);
                    int i16 = map.getInt();
                    if (i16 == 1515870810) {
                        z3 = z7 ? true : z3;
                        z2 = z8;
                        z7 = true;
                        i6 = i12;
                    } else if (i16 == 1191201283) {
                        z3 = z8 ? true : z3;
                        i6 = i12;
                        z2 = true;
                    } else {
                        z2 = z8;
                        i6 = i12;
                        if (i16 == 496366178) {
                            z3 = z9 ? true : z3;
                            z9 = true;
                        } else if (i16 == 1700671838) {
                            z3 = z10 ? true : z3;
                            z10 = true;
                        } else if (i16 == 176167201) {
                            z3 = z5 ? true : z3;
                            z5 = true;
                        } else if (i16 == 1101174087) {
                            z3 = z4 ? true : z3;
                            z4 = true;
                        } else if (i16 == 45126241) {
                            z3 = z6 ? true : z3;
                            z6 = true;
                        } else {
                            z3 = z3;
                        }
                    }
                    if (!z3) {
                        this.frameSize += readBits9;
                    }
                    map.position(position + readBits9);
                    i12 = i6;
                    z8 = z2;
                    c = 1;
                } else {
                    throw new IOException("No DTS_SYNCWORD_* found at " + map.position());
                }
            }
            int i17 = this.samplesPerFrame;
            int i18 = i17 != 512 ? i17 != 1024 ? i17 != 2048 ? i17 != 4096 ? -1 : 3 : 2 : 1 : 0;
            if (i18 == -1) {
                return false;
            }
            if (!(i11 == 0 || i11 == 2)) {
                switch (i11) {
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        break;
                    default:
                        i11 = 31;
                        break;
                }
            }
            if (i12 == 0) {
                i = i12;
                if (z4) {
                    if (!z6) {
                        i2 = 17;
                        this.type = AudioSampleEntry.TYPE11;
                    } else {
                        i2 = 21;
                        this.type = AudioSampleEntry.TYPE12;
                    }
                } else if (z5) {
                    i2 = 18;
                    this.type = AudioSampleEntry.TYPE13;
                } else {
                    if (z6) {
                        this.type = AudioSampleEntry.TYPE12;
                        if (!z8 && !z4) {
                            i2 = 19;
                        } else if (z8 && !z4) {
                            i2 = 20;
                        } else if (!z8 && z4) {
                            i2 = 21;
                        }
                    }
                    i2 = 0;
                }
                this.samplerate = this.maxSampleRate;
                this.sampleSize = 24;
            } else {
                i = i12;
                if (c >= 1) {
                    this.type = AudioSampleEntry.TYPE12;
                    if (i13 == 0) {
                        if (z6 || !z8 || z9 || z10 || z4 || z5) {
                            if (z6 || z8 || z9) {
                                z = true;
                            } else {
                                z = true;
                                if (z10 && !z4 && !z5) {
                                    i2 = 6;
                                }
                            }
                            if (!z6 && z8 == z && !z9 && z10 == z && !z4 && !z5) {
                                i2 = 9;
                            } else if (!z6 && !z8 && z9 && !z10 && !z4 && !z5) {
                                i2 = 10;
                            } else if (!z6 && z8 && z9 && !z10 && !z4 && !z5) {
                                i2 = 13;
                            } else if (!z6 && !z8 && !z9 && !z10 && z4 && !z5) {
                                i2 = 14;
                            }
                        } else {
                            i2 = 5;
                        }
                    } else if (i14 == 0 && !z6 && !z8 && !z9 && z10 && !z4 && !z5) {
                        i2 = 7;
                    } else if (i14 == 6 && !z6 && !z8 && !z9 && z10 && !z4 && !z5) {
                        i2 = 8;
                    } else if (i14 == 0 && !z6 && !z8 && z9 && !z10 && !z4 && !z5) {
                        i2 = 11;
                    } else if (i14 == 6 && !z6 && !z8 && z9 && !z10 && !z4 && !z5) {
                        i2 = 12;
                    } else if (i14 == 0 && !z6 && !z8 && !z9 && !z10 && z4 && !z5) {
                        i2 = 15;
                    } else if (i14 == 2 && !z6 && !z8 && !z9 && !z10 && z4 && !z5) {
                        i2 = 16;
                    }
                } else if (i13 <= 0) {
                    this.type = "dtsc";
                    i2 = 1;
                } else if (i14 == 0) {
                    this.type = "dtsc";
                    i2 = 2;
                } else if (i14 == 2) {
                    this.type = "dtsc";
                    i2 = 4;
                } else if (i14 != 6) {
                    this.type = AudioSampleEntry.TYPE12;
                } else {
                    this.type = AudioSampleEntry.TYPE12;
                    i2 = 3;
                }
                i2 = 0;
            }
            this.ddts.setDTSSamplingFrequency((long) this.maxSampleRate);
            if (this.isVBR) {
                this.ddts.setMaxBitRate((long) ((this.coreBitRate + this.extPeakBitrate) * 1000));
            } else {
                this.ddts.setMaxBitRate((long) ((this.coreBitRate + this.extAvgBitrate) * 1000));
            }
            this.ddts.setAvgBitRate((long) ((this.coreBitRate + this.extAvgBitrate) * 1000));
            this.ddts.setPcmSampleDepth(this.sampleSize);
            this.ddts.setFrameDuration(i18);
            this.ddts.setStreamConstruction(i2);
            int i19 = this.coreChannelMask;
            if ((i19 & 8) > 0 || (i19 & 4096) > 0) {
                this.ddts.setCoreLFEPresent(1);
            } else {
                this.ddts.setCoreLFEPresent(0);
            }
            this.ddts.setCoreLayout(i11);
            this.ddts.setCoreSize(this.coreFramePayloadInBytes);
            this.ddts.setStereoDownmix(0);
            this.ddts.setRepresentationType(4);
            this.ddts.setChannelLayout(this.channelMask);
            if (this.coreMaxSampleRate <= 0 || this.extAvgBitrate <= 0) {
                i3 = 0;
                this.ddts.setMultiAssetFlag(0);
            } else {
                this.ddts.setMultiAssetFlag(1);
                i3 = 0;
            }
            this.ddts.setLBRDurationMod(this.lbrCodingPresent);
            this.ddts.setReservedBoxPresent(i3);
            this.channelCount = i3;
            while (i3 < 16) {
                if (((this.channelMask >> i3) & 1) == 1) {
                    if (i3 != 0) {
                        if (i3 != 12) {
                            if (i3 != 14) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        if (i3 != 7) {
                                            if (i3 != 8) {
                                                this.channelCount += 2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    this.channelCount++;
                    i3++;
                }
                i3++;
            }
            this.samples = generateSamples(this.dataSource, this.dataOffset, j, i);
            this.sampleDurations = new long[this.samples.size()];
            Arrays.fill(this.sampleDurations, (long) this.samplesPerFrame);
            return true;
        }
        throw new IOException("data does not start with 'DTSHDHDR' as required for a DTS-HD file");
    }

    private List<Sample> generateSamples(DataSource dataSource2, int i, long j, int i2) throws IOException {
        LookAhead lookAhead = new LookAhead(dataSource2, (long) i, j, i2);
        ArrayList arrayList = new ArrayList();
        while (true) {
            final ByteBuffer findNextStart = lookAhead.findNextStart();
            if (findNextStart != null) {
                arrayList.add(new Sample() {
                    /* class com.googlecode.mp4parser.authoring.tracks.DTSTrackImpl.AnonymousClass1 */

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                        writableByteChannel.write((ByteBuffer) findNextStart.rewind());
                    }

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public long getSize() {
                        return (long) findNextStart.rewind().remaining();
                    }

                    @Override // com.googlecode.mp4parser.authoring.Sample
                    public ByteBuffer asByteBuffer() {
                        return findNextStart;
                    }
                });
            } else {
                System.err.println("all samples found");
                return arrayList;
            }
        }
    }

    private int getBitRate(int i) throws IOException {
        switch (i) {
            case 0:
                return 32;
            case 1:
                return 56;
            case 2:
                return 64;
            case 3:
                return 96;
            case 4:
                return 112;
            case 5:
                return 128;
            case 6:
                return 192;
            case 7:
                return 224;
            case 8:
                return 256;
            case 9:
                return 320;
            case 10:
                return BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT;
            case 11:
                return 448;
            case 12:
                return 512;
            case 13:
                return 576;
            case 14:
                return 640;
            case 15:
                return 768;
            case 16:
                return 960;
            case 17:
                return 1024;
            case 18:
                return 1152;
            case 19:
                return 1280;
            case 20:
                return 1344;
            case 21:
                return 1408;
            case 22:
                return 1411;
            case 23:
                return 1472;
            case 24:
                return 1536;
            case 25:
                return -1;
            default:
                throw new IOException("Unknown bitrate value");
        }
    }

    private int getSampleRate(int i) throws IOException {
        switch (i) {
            case 1:
                return 8000;
            case 2:
                return 16000;
            case 3:
                return 32000;
            case 4:
            case 5:
            case 9:
            case 10:
            default:
                throw new IOException("Unknown Sample Rate");
            case 6:
                return 11025;
            case 7:
                return 22050;
            case 8:
                return 44100;
            case 11:
                return 12000;
            case 12:
                return 24000;
            case 13:
                return 48000;
        }
    }

    /* access modifiers changed from: package-private */
    public class LookAhead {
        ByteBuffer buffer;
        long bufferStartPos;
        private final int corePresent;
        long dataEnd;
        DataSource dataSource;
        int inBufferPos = 0;
        long start;

        LookAhead(DataSource dataSource2, long j, long j2, int i) throws IOException {
            this.dataSource = dataSource2;
            this.bufferStartPos = j;
            this.dataEnd = j2 + j;
            this.corePresent = i;
            fillBuffer();
        }

        public ByteBuffer findNextStart() throws IOException {
            while (true) {
                try {
                    if (this.corePresent != 1) {
                        if (nextFourEquals0x64582025()) {
                            break;
                        }
                    } else if (nextFourEquals0x7FFE8001()) {
                        break;
                    }
                    discardByte();
                } catch (EOFException unused) {
                    return null;
                }
            }
            discardNext4AndMarkStart();
            while (true) {
                if (this.corePresent != 1) {
                    if (nextFourEquals0x64582025orEof()) {
                        break;
                    }
                } else if (nextFourEquals0x7FFE8001orEof()) {
                    break;
                }
                discardQWord();
            }
            return getSample();
        }

        private void fillBuffer() throws IOException {
            System.err.println("Fill Buffer");
            DataSource dataSource2 = this.dataSource;
            long j = this.bufferStartPos;
            this.buffer = dataSource2.map(j, Math.min(this.dataEnd - j, 67108864L));
        }

        private boolean nextFourEquals0x64582025() throws IOException {
            return nextFourEquals((byte) 100, (byte) 88, (byte) 32, (byte) 37);
        }

        private boolean nextFourEquals0x7FFE8001() throws IOException {
            return nextFourEquals(ByteCompanionObject.MAX_VALUE, (byte) -2, ByteCompanionObject.MIN_VALUE, (byte) 1);
        }

        private boolean nextFourEquals(byte b, byte b2, byte b3, byte b4) throws IOException {
            int limit = this.buffer.limit();
            int i = this.inBufferPos;
            if (limit - i >= 4) {
                if (this.buffer.get(i) == b && this.buffer.get(this.inBufferPos + 1) == b2 && this.buffer.get(this.inBufferPos + 2) == b3 && this.buffer.get(this.inBufferPos + 3) == b4) {
                    return true;
                }
                return false;
            } else if (this.bufferStartPos + ((long) i) + 4 < this.dataSource.size()) {
                return false;
            } else {
                throw new EOFException();
            }
        }

        private boolean nextFourEquals0x64582025orEof() throws IOException {
            return nextFourEqualsOrEof((byte) 100, (byte) 88, (byte) 32, (byte) 37);
        }

        private boolean nextFourEquals0x7FFE8001orEof() throws IOException {
            return nextFourEqualsOrEof(ByteCompanionObject.MAX_VALUE, (byte) -2, ByteCompanionObject.MIN_VALUE, (byte) 1);
        }

        private boolean nextFourEqualsOrEof(byte b, byte b2, byte b3, byte b4) throws IOException {
            int limit = this.buffer.limit();
            int i = this.inBufferPos;
            if (limit - i >= 4) {
                if ((this.bufferStartPos + ((long) i)) % PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED == 0) {
                    PrintStream printStream = System.err;
                    printStream.println("" + (((this.bufferStartPos + ((long) this.inBufferPos)) / 1024) / 1024));
                }
                if (this.buffer.get(this.inBufferPos) == b && this.buffer.get(this.inBufferPos + 1) == b2 && this.buffer.get(this.inBufferPos + 2) == b3 && this.buffer.get(this.inBufferPos + 3) == b4) {
                    return true;
                }
                return false;
            }
            long j = this.bufferStartPos;
            long j2 = this.dataEnd;
            if (((long) i) + j + 4 <= j2) {
                this.bufferStartPos = this.start;
                this.inBufferPos = 0;
                fillBuffer();
                return nextFourEquals0x7FFE8001();
            } else if (j + ((long) i) == j2) {
                return true;
            } else {
                return false;
            }
        }

        private void discardByte() {
            this.inBufferPos++;
        }

        private void discardQWord() {
            this.inBufferPos += 4;
        }

        private void discardNext4AndMarkStart() {
            long j = this.bufferStartPos;
            int i = this.inBufferPos;
            this.start = j + ((long) i);
            this.inBufferPos = i + 4;
        }

        private ByteBuffer getSample() {
            long j = this.start;
            long j2 = this.bufferStartPos;
            if (j >= j2) {
                this.buffer.position((int) (j - j2));
                ByteBuffer slice = this.buffer.slice();
                slice.limit((int) (((long) this.inBufferPos) - (this.start - this.bufferStartPos)));
                return slice;
            }
            throw new RuntimeException("damn! NAL exceeds buffer");
        }
    }
}
