package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class MP3TrackImpl extends AbstractTrack {
    private static final int[] BIT_RATE = new int[]{0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0};
    private static final int ES_OBJECT_TYPE_INDICATION = 107;
    private static final int ES_STREAM_TYPE = 5;
    private static final int MPEG_L3 = 1;
    private static final int MPEG_V1 = 3;
    private static final int SAMPLES_PER_FRAME = 1152;
    private static final int[] SAMPLE_RATE = new int[]{44100, 48000, 32000, 0};
    long avgBitRate;
    private final DataSource dataSource;
    private long[] durations;
    MP3TrackImpl$MP3Header firstHeader;
    long maxBitRate;
    SampleDescriptionBox sampleDescriptionBox;
    private List<Sample> samples;
    TrackMetaData trackMetaData;

    public String getHandler() {
        return "soun";
    }

    public String toString() {
        return "MP3TrackImpl";
    }

    public MP3TrackImpl(DataSource dataSource) throws IOException {
        this(dataSource, "eng");
    }

    public void close() throws IOException {
        this.dataSource.close();
    }

    public MP3TrackImpl(DataSource dataSource, String str) throws IOException {
        super(dataSource.toString());
        this.trackMetaData = new TrackMetaData();
        this.dataSource = dataSource;
        this.samples = new LinkedList();
        this.firstHeader = readSamples(dataSource);
        double d = (double) this.firstHeader.sampleRate;
        Double.isNaN(d);
        d /= 1152.0d;
        double size = (double) this.samples.size();
        Double.isNaN(size);
        size /= d;
        dataSource = new LinkedList();
        Iterator it = this.samples.iterator();
        long j = 0;
        while (true) {
            int i = 0;
            if (it.hasNext()) {
                int size2 = (int) ((Sample) it.next()).getSize();
                j += (long) size2;
                dataSource.add(Integer.valueOf(size2));
                while (((double) dataSource.size()) > d) {
                    dataSource.pop();
                }
                if (dataSource.size() == ((int) d)) {
                    Iterator it2 = dataSource.iterator();
                    while (it2.hasNext()) {
                        i += ((Integer) it2.next()).intValue();
                    }
                    double d2 = (double) i;
                    Double.isNaN(d2);
                    d2 *= 8.0d;
                    double size3 = (double) dataSource.size();
                    Double.isNaN(size3);
                    d2 = (d2 / size3) * d;
                    if (d2 > ((double) this.maxBitRate)) {
                        this.maxBitRate = (long) ((int) d2);
                    }
                }
            } else {
                d = (double) (j * 8);
                Double.isNaN(d);
                this.avgBitRate = (long) ((int) (d / size));
                this.sampleDescriptionBox = new SampleDescriptionBox();
                dataSource = new AudioSampleEntry(AudioSampleEntry.TYPE3);
                dataSource.setChannelCount(this.firstHeader.channelCount);
                dataSource.setSampleRate((long) this.firstHeader.sampleRate);
                dataSource.setDataReferenceIndex(1);
                dataSource.setSampleSize(16);
                Box eSDescriptorBox = new ESDescriptorBox();
                ESDescriptor eSDescriptor = new ESDescriptor();
                eSDescriptor.setEsId(0);
                SLConfigDescriptor sLConfigDescriptor = new SLConfigDescriptor();
                sLConfigDescriptor.setPredefined(2);
                eSDescriptor.setSlConfigDescriptor(sLConfigDescriptor);
                DecoderConfigDescriptor decoderConfigDescriptor = new DecoderConfigDescriptor();
                decoderConfigDescriptor.setObjectTypeIndication(107);
                decoderConfigDescriptor.setStreamType(5);
                decoderConfigDescriptor.setMaxBitRate(this.maxBitRate);
                decoderConfigDescriptor.setAvgBitRate(this.avgBitRate);
                eSDescriptor.setDecoderConfigDescriptor(decoderConfigDescriptor);
                eSDescriptorBox.setData(eSDescriptor.serialize());
                dataSource.addBox(eSDescriptorBox);
                this.sampleDescriptionBox.addBox(dataSource);
                this.trackMetaData.setCreationTime(new Date());
                this.trackMetaData.setModificationTime(new Date());
                this.trackMetaData.setLanguage(str);
                this.trackMetaData.setVolume(1.0f);
                this.trackMetaData.setTimescale((long) this.firstHeader.sampleRate);
                this.durations = new long[this.samples.size()];
                Arrays.fill(this.durations, 1152);
                return;
            }
        }
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.durations;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    private MP3TrackImpl$MP3Header readSamples(DataSource dataSource) throws IOException {
        MP3TrackImpl$MP3Header mP3TrackImpl$MP3Header = null;
        while (true) {
            long position = dataSource.position();
            MP3TrackImpl$MP3Header readMP3Header = readMP3Header(dataSource);
            if (readMP3Header == null) {
                return mP3TrackImpl$MP3Header;
            }
            if (mP3TrackImpl$MP3Header == null) {
                mP3TrackImpl$MP3Header = readMP3Header;
            }
            dataSource.position(position);
            ByteBuffer allocate = ByteBuffer.allocate(readMP3Header.getFrameLength());
            dataSource.read(allocate);
            allocate.rewind();
            this.samples.add(new SampleImpl(allocate));
        }
    }

    private MP3TrackImpl$MP3Header readMP3Header(DataSource dataSource) throws IOException {
        MP3TrackImpl$MP3Header mP3TrackImpl$MP3Header = new MP3TrackImpl$MP3Header(this);
        ByteBuffer allocate = ByteBuffer.allocate(4);
        while (allocate.position() < 4) {
            if (dataSource.read(allocate) == -1) {
                return null;
            }
        }
        dataSource = new BitReaderBuffer((ByteBuffer) allocate.rewind());
        if (dataSource.readBits(11) == 2047) {
            int i = 2;
            mP3TrackImpl$MP3Header.mpegVersion = dataSource.readBits(2);
            if (mP3TrackImpl$MP3Header.mpegVersion == 3) {
                mP3TrackImpl$MP3Header.layer = dataSource.readBits(2);
                if (mP3TrackImpl$MP3Header.layer == 1) {
                    mP3TrackImpl$MP3Header.protectionAbsent = dataSource.readBits(1);
                    mP3TrackImpl$MP3Header.bitRateIndex = dataSource.readBits(4);
                    mP3TrackImpl$MP3Header.bitRate = BIT_RATE[mP3TrackImpl$MP3Header.bitRateIndex];
                    if (mP3TrackImpl$MP3Header.bitRate != 0) {
                        mP3TrackImpl$MP3Header.sampleFrequencyIndex = dataSource.readBits(2);
                        mP3TrackImpl$MP3Header.sampleRate = SAMPLE_RATE[mP3TrackImpl$MP3Header.sampleFrequencyIndex];
                        if (mP3TrackImpl$MP3Header.sampleRate != 0) {
                            mP3TrackImpl$MP3Header.padding = dataSource.readBits(1);
                            dataSource.readBits(1);
                            mP3TrackImpl$MP3Header.channelMode = dataSource.readBits(2);
                            if (mP3TrackImpl$MP3Header.channelMode == 3) {
                                i = 1;
                            }
                            mP3TrackImpl$MP3Header.channelCount = i;
                            return mP3TrackImpl$MP3Header;
                        }
                        throw new IOException("Unexpected (reserved) sample rate frequency");
                    }
                    throw new IOException("Unexpected (free/bad) bit rate");
                }
                throw new IOException("Expected Layer III");
            }
            throw new IOException("Expected MPEG Version 1 (ISO/IEC 11172-3)");
        }
        throw new IOException("Expected Start Word 0x7ff");
    }
}
