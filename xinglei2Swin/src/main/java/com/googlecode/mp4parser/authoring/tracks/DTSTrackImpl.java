package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.DTSSpecificBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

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
    String type = SchedulerSupport.NONE;

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return null;
    }

    public String getHandler() {
        return "soun";
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return null;
    }

    public long[] getSyncSamples() {
        return null;
    }

    public DTSTrackImpl(DataSource dataSource, String str) throws IOException {
        super(dataSource.toString());
        this.lang = str;
        this.dataSource = dataSource;
        parse();
    }

    public DTSTrackImpl(DataSource dataSource) throws IOException {
        super(dataSource.toString());
        this.dataSource = dataSource;
        parse();
    }

    public void close() throws IOException {
        this.dataSource.close();
    }

    private void parse() throws IOException {
        if (readVariables()) {
            this.sampleDescriptionBox = new SampleDescriptionBox();
            Object audioSampleEntry = new AudioSampleEntry(this.type);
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

    public List<Sample> getSamples() {
        return this.samples;
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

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
        ByteBuffer map = this.dataSource.map(0, 25000);
        int i = map.getInt();
        int i2 = map.getInt();
        if (i == 1146377032 && i2 == 1145586770) {
            int i3;
            int i4;
            while (true) {
                i3 = 0;
                if (!(i == 1398035021 && r2 == 1145132097) && map.remaining() > 100) {
                    i4 = (int) map.getLong();
                    if (i == 1146377032 && r2 == 1145586770) {
                        parseDtshdhdr(i4, map);
                    } else if (i == 1129271877 && r2 == 1397968196) {
                        if (!parseCoressmd(i4, map)) {
                            return false;
                        }
                    } else if (i == 1096110162 && r2 == 759710802) {
                        if (!parseAuprhdr(i4, map)) {
                            return false;
                        }
                    } else if (i != 1163416659 || r2 != 1398754628) {
                        while (i3 < i4) {
                            map.get();
                            i3++;
                        }
                    } else if (!parseExtssmd(i4, map)) {
                        return false;
                    }
                    i = map.getInt();
                    i2 = map.getInt();
                }
            }
            long j = map.getLong();
            r6.dataOffset = map.position();
            Object obj = null;
            i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = 0;
            int i8 = 0;
            Object obj2 = null;
            Object obj3 = null;
            Object obj4 = null;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (obj == null) {
                int position = map.position();
                i = map.getInt();
                Object obj5 = obj;
                BitReaderBuffer bitReaderBuffer;
                if (i == 2147385345) {
                    if (i5 == 1) {
                        obj = 1;
                    } else {
                        bitReaderBuffer = new BitReaderBuffer(map);
                        i2 = bitReaderBuffer.readBits(1);
                        i5 = bitReaderBuffer.readBits(5);
                        i4 = bitReaderBuffer.readBits(1);
                        if (i2 == 1 && i5 == 31) {
                            if (i4 == 0) {
                                r6.samplesPerFrame = (bitReaderBuffer.readBits(7) + 1) * 32;
                                i2 = bitReaderBuffer.readBits(14);
                                r6.frameSize += i2 + 1;
                                i8 = bitReaderBuffer.readBits(6);
                                r6.samplerate = getSampleRate(bitReaderBuffer.readBits(4));
                                r6.bitrate = getBitRate(bitReaderBuffer.readBits(5));
                                if (bitReaderBuffer.readBits(1) != 0) {
                                    return false;
                                }
                                bitReaderBuffer.readBits(1);
                                bitReaderBuffer.readBits(1);
                                bitReaderBuffer.readBits(1);
                                bitReaderBuffer.readBits(1);
                                i9 = bitReaderBuffer.readBits(3);
                                i5 = bitReaderBuffer.readBits(1);
                                bitReaderBuffer.readBits(1);
                                int i13 = i5;
                                bitReaderBuffer.readBits(2);
                                bitReaderBuffer.readBits(1);
                                if (i4 == 1) {
                                    bitReaderBuffer.readBits(16);
                                }
                                bitReaderBuffer.readBits(1);
                                i3 = bitReaderBuffer.readBits(4);
                                bitReaderBuffer.readBits(2);
                                i5 = bitReaderBuffer.readBits(3);
                                if (i5 == 0 || i5 == 1) {
                                    r6.sampleSize = 16;
                                } else if (i5 == 2 || i5 == 3) {
                                    r6.sampleSize = 20;
                                } else if (i5 != 5 && i5 != 6) {
                                    return false;
                                } else {
                                    r6.sampleSize = 24;
                                }
                                bitReaderBuffer.readBits(1);
                                bitReaderBuffer.readBits(1);
                                if (i3 == 6) {
                                    bitReaderBuffer.readBits(4);
                                } else if (i3 != 7) {
                                    bitReaderBuffer.readBits(4);
                                } else {
                                    bitReaderBuffer.readBits(4);
                                }
                                map.position((position + i2) + 1);
                                i4 = i8;
                                i8 = i13;
                                obj = obj5;
                                i5 = 1;
                            }
                        }
                        return false;
                    }
                } else if (i == 1683496997) {
                    if (i5 == -1) {
                        r6.samplesPerFrame = r6.samplesPerFrameAtMaxFs;
                        i5 = 0;
                    }
                    bitReaderBuffer = new BitReaderBuffer(map);
                    bitReaderBuffer.readBits(8);
                    bitReaderBuffer.readBits(2);
                    if (bitReaderBuffer.readBits(1) == 0) {
                        i2 = 8;
                        i6 = 16;
                    } else {
                        i2 = 12;
                        i6 = 20;
                    }
                    i2 = bitReaderBuffer.readBits(i2) + 1;
                    i = bitReaderBuffer.readBits(i6) + 1;
                    map.position(position + i2);
                    i2 = map.getInt();
                    if (i2 == 1515870810) {
                        obj = obj4 == 1 ? 1 : obj5;
                        i6 = i10;
                        obj4 = 1;
                        i10 = i5;
                    } else if (i2 == 1191201283) {
                        obj = i10 == 1 ? 1 : obj5;
                        i10 = i5;
                        i6 = 1;
                    } else {
                        i6 = i10;
                        i10 = i5;
                        if (i2 == 496366178) {
                            obj = i11 == 1 ? 1 : obj5;
                            i11 = 1;
                        } else if (i2 == 1700671838) {
                            obj = i12 == 1 ? 1 : obj5;
                            i12 = 1;
                        } else if (i2 == 176167201) {
                            obj = obj2 == 1 ? 1 : obj5;
                            obj2 = 1;
                        } else if (i2 == 1101174087) {
                            obj = i7 == 1 ? 1 : obj5;
                            i7 = 1;
                        } else if (i2 == 45126241) {
                            obj = obj3 == 1 ? 1 : obj5;
                            obj3 = 1;
                        } else {
                            obj = obj5;
                        }
                    }
                    if (obj == null) {
                        r6.frameSize += i;
                    }
                    map.position(position + i);
                    i5 = i10;
                    i10 = i6;
                    i6 = 1;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("No DTS_SYNCWORD_* found at ");
                    stringBuilder.append(map.position());
                    throw new IOException(stringBuilder.toString());
                }
            }
            i3 = i10;
            int i14 = i11;
            i = i12;
            i2 = r6.samplesPerFrame;
            i2 = i2 != 512 ? i2 != 1024 ? i2 != 2048 ? i2 != 4096 ? -1 : 3 : 2 : 1 : 0;
            if (i2 == -1) {
                return false;
            }
            if (!(i4 == 0 || i4 == 2)) {
                switch (i4) {
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        break;
                    default:
                        i4 = 31;
                        break;
                }
            }
            String str = AudioSampleEntry.TYPE12;
            if (i5 == 0) {
                i10 = i5;
                if (i7 == 1) {
                    if (obj3 == null) {
                        i3 = 17;
                        r6.type = AudioSampleEntry.TYPE11;
                    } else {
                        i3 = 21;
                        r6.type = str;
                    }
                } else if (obj2 == 1) {
                    i3 = 18;
                    r6.type = AudioSampleEntry.TYPE13;
                } else {
                    if (obj3 == 1) {
                        r6.type = str;
                        if (i3 == 0 && i7 == 0) {
                            i3 = 19;
                        } else if (i3 == 1 && i7 == 0) {
                            i3 = 20;
                        } else if (i3 == 0 && i7 == 1) {
                            i3 = 21;
                        }
                    }
                    i3 = 0;
                }
                r6.samplerate = r6.maxSampleRate;
                r6.sampleSize = 24;
            } else {
                i10 = i5;
                if (i6 >= 1) {
                    r6.type = str;
                    if (i8 == 0) {
                        if (obj3 == null && i3 == 1 && i14 == 0 && i == 0 && i7 == 0 && obj2 == null) {
                            i3 = 5;
                        } else {
                            if (obj3 == null && i3 == 0 && i14 == 0) {
                                i5 = 1;
                                if (i == 1 && i7 == 0 && obj2 == null) {
                                    i3 = 6;
                                }
                            } else {
                                i5 = 1;
                            }
                            if (obj3 == null && i3 == r5 && i14 == 0 && i == r5 && i7 == 0 && obj2 == null) {
                                i3 = 9;
                            } else if (obj3 == null && i3 == 0 && i14 == 1 && i == 0 && i7 == 0 && obj2 == null) {
                                i3 = 10;
                            } else if (obj3 == null && i3 == 1 && i14 == 1 && i == 0 && i7 == 0 && obj2 == null) {
                                i3 = 13;
                            } else if (obj3 == null && i3 == 0 && i14 == 0 && i == 0 && i7 == 1 && obj2 == null) {
                                i3 = 14;
                            }
                        }
                    } else if (i9 == 0 && obj3 == null && i3 == 0 && i14 == 0 && i == 1 && i7 == 0 && obj2 == null) {
                        i3 = 7;
                    } else if (i9 == 6 && obj3 == null && i3 == 0 && i14 == 0 && i == 1 && i7 == 0 && obj2 == null) {
                        i3 = 8;
                    } else if (i9 == 0 && obj3 == null && i3 == 0 && i14 == 1 && i == 0 && i7 == 0 && obj2 == null) {
                        i3 = 11;
                    } else if (i9 == 6 && obj3 == null && i3 == 0 && i14 == 1 && i == 0 && i7 == 0 && obj2 == null) {
                        i3 = 12;
                    } else if (i9 == 0 && obj3 == null && i3 == 0 && i14 == 0 && i == 0 && i7 == 1 && obj2 == null) {
                        i3 = 15;
                    } else if (i9 == 2 && obj3 == null && i3 == 0 && i14 == 0 && i == 0 && i7 == 1 && obj2 == null) {
                        i3 = 16;
                    }
                } else if (i8 <= 0) {
                    r6.type = "dtsc";
                    i3 = 1;
                } else if (i9 == 0) {
                    r6.type = "dtsc";
                    i3 = 2;
                } else if (i9 == 2) {
                    r6.type = "dtsc";
                    i3 = 4;
                } else if (i9 != 6) {
                    r6.type = str;
                } else {
                    r6.type = str;
                    i3 = 3;
                }
                i3 = 0;
            }
            r6.ddts.setDTSSamplingFrequency((long) r6.maxSampleRate);
            if (r6.isVBR) {
                r6.ddts.setMaxBitRate((long) ((r6.coreBitRate + r6.extPeakBitrate) * 1000));
            } else {
                r6.ddts.setMaxBitRate((long) ((r6.coreBitRate + r6.extAvgBitrate) * 1000));
            }
            r6.ddts.setAvgBitRate((long) ((r6.coreBitRate + r6.extAvgBitrate) * 1000));
            r6.ddts.setPcmSampleDepth(r6.sampleSize);
            r6.ddts.setFrameDuration(i2);
            r6.ddts.setStreamConstruction(i3);
            i14 = r6.coreChannelMask;
            if ((i14 & 8) <= 0) {
                if ((i14 & 4096) <= 0) {
                    r6.ddts.setCoreLFEPresent(0);
                    r6.ddts.setCoreLayout(i4);
                    r6.ddts.setCoreSize(r6.coreFramePayloadInBytes);
                    r6.ddts.setStereoDownmix(0);
                    r6.ddts.setRepresentationType(4);
                    r6.ddts.setChannelLayout(r6.channelMask);
                    if (r6.coreMaxSampleRate > 0 || r6.extAvgBitrate <= 0) {
                        i5 = 0;
                        r6.ddts.setMultiAssetFlag(0);
                    } else {
                        r6.ddts.setMultiAssetFlag(1);
                        i5 = 0;
                    }
                    r6.ddts.setLBRDurationMod(r6.lbrCodingPresent);
                    r6.ddts.setReservedBoxPresent(i5);
                    r6.channelCount = i5;
                    while (i5 < 16) {
                        if (((r6.channelMask >> i5) & 1) == 1) {
                            if (i5 == 0 && i5 != 12) {
                                if (i5 != 14) {
                                    if (i5 != 3) {
                                        if (i5 != 4) {
                                            if (!(i5 == 7 || i5 == 8)) {
                                                r6.channelCount += 2;
                                            }
                                        }
                                    }
                                }
                            }
                            r6.channelCount++;
                            i5++;
                        }
                        i5++;
                    }
                    r6.samples = generateSamples(r6.dataSource, r6.dataOffset, j, i10);
                    r6.sampleDurations = new long[r6.samples.size()];
                    Arrays.fill(r6.sampleDurations, (long) r6.samplesPerFrame);
                    return true;
                }
            }
            r6.ddts.setCoreLFEPresent(1);
            r6.ddts.setCoreLayout(i4);
            r6.ddts.setCoreSize(r6.coreFramePayloadInBytes);
            r6.ddts.setStereoDownmix(0);
            r6.ddts.setRepresentationType(4);
            r6.ddts.setChannelLayout(r6.channelMask);
            if (r6.coreMaxSampleRate > 0) {
            }
            i5 = 0;
            r6.ddts.setMultiAssetFlag(0);
            r6.ddts.setLBRDurationMod(r6.lbrCodingPresent);
            r6.ddts.setReservedBoxPresent(i5);
            r6.channelCount = i5;
            while (i5 < 16) {
                if (((r6.channelMask >> i5) & 1) == 1) {
                    if (i5 == 0) {
                    }
                    r6.channelCount++;
                    i5++;
                }
                i5++;
            }
            r6.samples = generateSamples(r6.dataSource, r6.dataOffset, j, i10);
            r6.sampleDurations = new long[r6.samples.size()];
            Arrays.fill(r6.sampleDurations, (long) r6.samplesPerFrame);
            return true;
        }
        throw new IOException("data does not start with 'DTSHDHDR' as required for a DTS-HD file");
    }

    private List<Sample> generateSamples(DataSource dataSource, int i, long j, int i2) throws IOException {
        DTSTrackImpl$LookAhead dTSTrackImpl$LookAhead = new DTSTrackImpl$LookAhead(this, dataSource, (long) i, j, i2);
        dataSource = new ArrayList();
        while (true) {
            i = dTSTrackImpl$LookAhead.findNextStart();
            if (i != 0) {
                dataSource.add(new Sample() {
                    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                        writableByteChannel.write((ByteBuffer) i.rewind());
                    }

                    public long getSize() {
                        return (long) i.rewind().remaining();
                    }

                    public ByteBuffer asByteBuffer() {
                        return i;
                    }
                });
            } else {
                System.err.println("all samples found");
                return dataSource;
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
            default:
                throw new IOException("Unknown Sample Rate");
        }
    }
}
