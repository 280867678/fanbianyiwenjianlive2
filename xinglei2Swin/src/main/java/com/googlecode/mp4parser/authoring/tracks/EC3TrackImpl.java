package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import com.googlecode.mp4parser.boxes.EC3SpecificBox$Entry;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

public class EC3TrackImpl extends AbstractTrack {
    private static final long MAX_FRAMES_PER_MMAP = 20;
    private List<BitStreamInfo> bitStreamInfos = new LinkedList();
    private int bitrate;
    private final DataSource dataSource;
    private long[] decodingTimes;
    private int frameSize;
    SampleDescriptionBox sampleDescriptionBox;
    private List<Sample> samples;
    TrackMetaData trackMetaData = new TrackMetaData();

    public static class BitStreamInfo extends EC3SpecificBox$Entry {
        public int bitrate;
        public int chanmap;
        public int frameSize;
        public int samplerate;
        public int strmtyp;
        public int substreamid;

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("BitStreamInfo{frameSize=");
            stringBuilder.append(this.frameSize);
            stringBuilder.append(", substreamid=");
            stringBuilder.append(this.substreamid);
            stringBuilder.append(", bitrate=");
            stringBuilder.append(this.bitrate);
            stringBuilder.append(", samplerate=");
            stringBuilder.append(this.samplerate);
            stringBuilder.append(", strmtyp=");
            stringBuilder.append(this.strmtyp);
            stringBuilder.append(", chanmap=");
            stringBuilder.append(this.chanmap);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        return null;
    }

    public String getHandler() {
        return "soun";
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        return null;
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return null;
    }

    public long[] getSyncSamples() {
        return null;
    }

    public EC3TrackImpl(DataSource dataSource) throws IOException {
        super(dataSource.toString());
        this.dataSource = dataSource;
        Object obj = null;
        while (obj == null) {
            BitStreamInfo readVariables = readVariables();
            if (readVariables != null) {
                for (BitStreamInfo bitStreamInfo : this.bitStreamInfos) {
                    if (readVariables.strmtyp != 1 && bitStreamInfo.substreamid == readVariables.substreamid) {
                        obj = 1;
                    }
                }
                if (obj == null) {
                    this.bitStreamInfos.add(readVariables);
                }
            } else {
                throw new IOException();
            }
        }
        if (this.bitStreamInfos.size() != 0) {
            int i = ((BitStreamInfo) this.bitStreamInfos.get(0)).samplerate;
            this.sampleDescriptionBox = new SampleDescriptionBox();
            Object audioSampleEntry = new AudioSampleEntry(AudioSampleEntry.TYPE9);
            audioSampleEntry.setChannelCount(2);
            long j = (long) i;
            audioSampleEntry.setSampleRate(j);
            audioSampleEntry.setDataReferenceIndex(1);
            audioSampleEntry.setSampleSize(16);
            Box eC3SpecificBox = new EC3SpecificBox();
            int[] iArr = new int[this.bitStreamInfos.size()];
            int[] iArr2 = new int[this.bitStreamInfos.size()];
            for (BitStreamInfo bitStreamInfo2 : this.bitStreamInfos) {
                if (bitStreamInfo2.strmtyp == 1) {
                    int i2 = bitStreamInfo2.substreamid;
                    iArr[i2] = iArr[i2] + 1;
                    int i3 = bitStreamInfo2.chanmap;
                    iArr2[i2] = ((i3 >> 5) & 255) | ((i3 >> 6) & 256);
                }
            }
            for (BitStreamInfo bitStreamInfo22 : this.bitStreamInfos) {
                if (bitStreamInfo22.strmtyp != 1) {
                    EC3SpecificBox$Entry eC3SpecificBox$Entry = new EC3SpecificBox$Entry();
                    eC3SpecificBox$Entry.fscod = bitStreamInfo22.fscod;
                    eC3SpecificBox$Entry.bsid = bitStreamInfo22.bsid;
                    eC3SpecificBox$Entry.bsmod = bitStreamInfo22.bsmod;
                    eC3SpecificBox$Entry.acmod = bitStreamInfo22.acmod;
                    eC3SpecificBox$Entry.lfeon = bitStreamInfo22.lfeon;
                    eC3SpecificBox$Entry.reserved = 0;
                    int i4 = bitStreamInfo22.substreamid;
                    eC3SpecificBox$Entry.num_dep_sub = iArr[i4];
                    eC3SpecificBox$Entry.chan_loc = iArr2[i4];
                    eC3SpecificBox$Entry.reserved2 = 0;
                    eC3SpecificBox.addEntry(eC3SpecificBox$Entry);
                }
                this.bitrate += bitStreamInfo22.bitrate;
                this.frameSize += bitStreamInfo22.frameSize;
            }
            eC3SpecificBox.setDataRate(this.bitrate / 1000);
            audioSampleEntry.addBox(eC3SpecificBox);
            this.sampleDescriptionBox.addBox(audioSampleEntry);
            this.trackMetaData.setCreationTime(new Date());
            this.trackMetaData.setModificationTime(new Date());
            this.trackMetaData.setTimescale(j);
            this.trackMetaData.setVolume(1.0f);
            dataSource.position(0);
            this.samples = readSamples();
            this.decodingTimes = new long[this.samples.size()];
            Arrays.fill(this.decodingTimes, 1536);
            return;
        }
        throw new IOException();
    }

    public void close() throws IOException {
        this.dataSource.close();
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.decodingTimes;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    private BitStreamInfo readVariables() throws IOException {
        long position = this.dataSource.position();
        ByteBuffer allocate = ByteBuffer.allocate(200);
        this.dataSource.read(allocate);
        allocate.rewind();
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(allocate);
        if (bitReaderBuffer.readBits(16) != 2935) {
            return null;
        }
        int i;
        int i2;
        int i3;
        EC3SpecificBox$Entry bitStreamInfo = new BitStreamInfo();
        bitStreamInfo.strmtyp = bitReaderBuffer.readBits(2);
        bitStreamInfo.substreamid = bitReaderBuffer.readBits(3);
        bitStreamInfo.frameSize = (bitReaderBuffer.readBits(11) + 1) * 2;
        bitStreamInfo.fscod = bitReaderBuffer.readBits(2);
        int i4 = -1;
        if (bitStreamInfo.fscod == 3) {
            i4 = bitReaderBuffer.readBits(2);
            i = 3;
        } else {
            i = bitReaderBuffer.readBits(2);
        }
        int i5 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 6 : 3 : 2 : 1;
        bitStreamInfo.frameSize *= 6 / i5;
        bitStreamInfo.acmod = bitReaderBuffer.readBits(3);
        bitStreamInfo.lfeon = bitReaderBuffer.readBits(1);
        bitStreamInfo.bsid = bitReaderBuffer.readBits(5);
        bitReaderBuffer.readBits(5);
        if (1 == bitReaderBuffer.readBits(1)) {
            bitReaderBuffer.readBits(8);
        }
        if (bitStreamInfo.acmod == 0) {
            bitReaderBuffer.readBits(5);
            if (1 == bitReaderBuffer.readBits(1)) {
                bitReaderBuffer.readBits(8);
            }
        }
        if (1 == bitStreamInfo.strmtyp && 1 == bitReaderBuffer.readBits(1)) {
            bitStreamInfo.chanmap = bitReaderBuffer.readBits(16);
        }
        if (1 == bitReaderBuffer.readBits(1)) {
            if (bitStreamInfo.acmod > 2) {
                bitReaderBuffer.readBits(2);
            }
            i2 = bitStreamInfo.acmod;
            if (1 == (i2 & 1) && i2 > 2) {
                bitReaderBuffer.readBits(3);
                bitReaderBuffer.readBits(3);
            }
            if ((bitStreamInfo.acmod & 4) > 0) {
                bitReaderBuffer.readBits(3);
                bitReaderBuffer.readBits(3);
            }
            if (1 == bitStreamInfo.lfeon && 1 == bitReaderBuffer.readBits(1)) {
                bitReaderBuffer.readBits(5);
            }
            if (bitStreamInfo.strmtyp == 0) {
                if (1 == bitReaderBuffer.readBits(1)) {
                    bitReaderBuffer.readBits(6);
                }
                if (bitStreamInfo.acmod == 0 && 1 == bitReaderBuffer.readBits(1)) {
                    bitReaderBuffer.readBits(6);
                }
                if (1 == bitReaderBuffer.readBits(1)) {
                    bitReaderBuffer.readBits(6);
                }
                i2 = bitReaderBuffer.readBits(2);
                if (1 == i2) {
                    bitReaderBuffer.readBits(5);
                } else if (2 == i2) {
                    bitReaderBuffer.readBits(12);
                } else if (3 == i2) {
                    i2 = bitReaderBuffer.readBits(5);
                    if (1 == bitReaderBuffer.readBits(1)) {
                        bitReaderBuffer.readBits(5);
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(4);
                        }
                        if (1 == bitReaderBuffer.readBits(1)) {
                            if (1 == bitReaderBuffer.readBits(1)) {
                                bitReaderBuffer.readBits(4);
                            }
                            if (1 == bitReaderBuffer.readBits(1)) {
                                bitReaderBuffer.readBits(4);
                            }
                        }
                    }
                    if (1 == bitReaderBuffer.readBits(1)) {
                        bitReaderBuffer.readBits(5);
                        if (1 == bitReaderBuffer.readBits(1)) {
                            bitReaderBuffer.readBits(7);
                            if (1 == bitReaderBuffer.readBits(1)) {
                                bitReaderBuffer.readBits(8);
                            }
                        }
                    }
                    for (i3 = 0; i3 < i2 + 2; i3++) {
                        bitReaderBuffer.readBits(8);
                    }
                    bitReaderBuffer.byteSync();
                }
                if (bitStreamInfo.acmod < 2) {
                    if (1 == bitReaderBuffer.readBits(1)) {
                        bitReaderBuffer.readBits(14);
                    }
                    if (bitStreamInfo.acmod == 0 && 1 == bitReaderBuffer.readBits(1)) {
                        bitReaderBuffer.readBits(14);
                    }
                    if (1 == bitReaderBuffer.readBits(1)) {
                        if (i == 0) {
                            bitReaderBuffer.readBits(5);
                        } else {
                            for (i2 = 0; i2 < i5; i2++) {
                                if (1 == bitReaderBuffer.readBits(1)) {
                                    bitReaderBuffer.readBits(5);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (1 == bitReaderBuffer.readBits(1)) {
            bitStreamInfo.bsmod = bitReaderBuffer.readBits(3);
        }
        i2 = bitStreamInfo.fscod;
        if (i2 == 0) {
            bitStreamInfo.samplerate = 48000;
        } else if (i2 == 1) {
            bitStreamInfo.samplerate = 44100;
        } else if (i2 == 2) {
            bitStreamInfo.samplerate = 32000;
        } else if (i2 == 3) {
            if (i4 == 0) {
                bitStreamInfo.samplerate = 24000;
            } else if (i4 == 1) {
                bitStreamInfo.samplerate = 22050;
            } else if (i4 == 2) {
                bitStreamInfo.samplerate = 16000;
            } else if (i4 == 3) {
                bitStreamInfo.samplerate = 0;
            }
        }
        i2 = bitStreamInfo.samplerate;
        if (i2 == 0) {
            return null;
        }
        double d = (double) i2;
        Double.isNaN(d);
        d /= 1536.0d;
        i3 = bitStreamInfo.frameSize;
        double d2 = (double) i3;
        Double.isNaN(d2);
        bitStreamInfo.bitrate = (int) ((d * d2) * 8.0d);
        r0.dataSource.position(position + ((long) i3));
        return bitStreamInfo;
    }

    private List<Sample> readSamples() throws IOException {
        int l2i = CastUtils.l2i((this.dataSource.size() - this.dataSource.position()) / ((long) this.frameSize));
        List<Sample> arrayList = new ArrayList(l2i);
        for (int i = 0; i < l2i; i++) {
            final int i2 = this.frameSize * i;
            arrayList.add(new Sample() {
                public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                    EC3TrackImpl.this.dataSource.transferTo((long) i2, (long) EC3TrackImpl.this.frameSize, writableByteChannel);
                }

                public long getSize() {
                    return (long) EC3TrackImpl.this.frameSize;
                }

                public ByteBuffer asByteBuffer() {
                    try {
                        return EC3TrackImpl.this.dataSource.map((long) i2, (long) EC3TrackImpl.this.frameSize);
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EC3TrackImpl{bitrate=");
        stringBuilder.append(this.bitrate);
        stringBuilder.append(", bitStreamInfos=");
        stringBuilder.append(this.bitStreamInfos);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
