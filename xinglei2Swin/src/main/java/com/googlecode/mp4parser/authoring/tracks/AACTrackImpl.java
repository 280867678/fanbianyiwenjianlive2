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
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.AudioSpecificConfig;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.archivers.zip.UnixStat;

public class AACTrackImpl extends AbstractTrack {
    static Map<Integer, String> audioObjectTypes = new HashMap();
    public static Map<Integer, Integer> samplingFrequencyIndexMap = new HashMap();
    long avgBitRate;
    int bufferSizeDB;
    private DataSource dataSource;
    long[] decTimes;
    AACTrackImpl$AdtsHeader firstHeader;
    private String lang;
    long maxBitRate;
    SampleDescriptionBox sampleDescriptionBox;
    private List<Sample> samples;
    TrackMetaData trackMetaData;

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

    static {
        Map map = audioObjectTypes;
        Integer valueOf = Integer.valueOf(1);
        map.put(valueOf, "AAC Main");
        map = audioObjectTypes;
        Integer valueOf2 = Integer.valueOf(2);
        map.put(valueOf2, "AAC LC (Low Complexity)");
        map = audioObjectTypes;
        Integer valueOf3 = Integer.valueOf(3);
        map.put(valueOf3, "AAC SSR (Scalable Sample Rate)");
        map = audioObjectTypes;
        Integer valueOf4 = Integer.valueOf(4);
        map.put(valueOf4, "AAC LTP (Long Term Prediction)");
        map = audioObjectTypes;
        Integer valueOf5 = Integer.valueOf(5);
        map.put(valueOf5, "SBR (Spectral Band Replication)");
        map = audioObjectTypes;
        Integer valueOf6 = Integer.valueOf(6);
        map.put(valueOf6, "AAC Scalable");
        map = audioObjectTypes;
        Integer valueOf7 = Integer.valueOf(7);
        map.put(valueOf7, "TwinVQ");
        audioObjectTypes.put(Integer.valueOf(8), "CELP (Code Excited Linear Prediction)");
        audioObjectTypes.put(Integer.valueOf(9), "HXVC (Harmonic Vector eXcitation Coding)");
        String str = "Reserved";
        audioObjectTypes.put(Integer.valueOf(10), str);
        audioObjectTypes.put(Integer.valueOf(11), str);
        audioObjectTypes.put(Integer.valueOf(12), "TTSI (Text-To-Speech Interface)");
        audioObjectTypes.put(Integer.valueOf(13), "Main Synthesis");
        audioObjectTypes.put(Integer.valueOf(14), "Wavetable Synthesis");
        audioObjectTypes.put(Integer.valueOf(15), "General MIDI");
        audioObjectTypes.put(Integer.valueOf(16), "Algorithmic Synthesis and Audio Effects");
        audioObjectTypes.put(Integer.valueOf(17), "ER (Error Resilient) AAC LC");
        audioObjectTypes.put(Integer.valueOf(18), str);
        audioObjectTypes.put(Integer.valueOf(19), "ER AAC LTP");
        audioObjectTypes.put(Integer.valueOf(20), "ER AAC Scalable");
        audioObjectTypes.put(Integer.valueOf(21), "ER TwinVQ");
        audioObjectTypes.put(Integer.valueOf(22), "ER BSAC (Bit-Sliced Arithmetic Coding)");
        audioObjectTypes.put(Integer.valueOf(23), "ER AAC LD (Low Delay)");
        audioObjectTypes.put(Integer.valueOf(24), "ER CELP");
        audioObjectTypes.put(Integer.valueOf(25), "ER HVXC");
        audioObjectTypes.put(Integer.valueOf(26), "ER HILN (Harmonic and Individual Lines plus Noise)");
        audioObjectTypes.put(Integer.valueOf(27), "ER Parametric");
        audioObjectTypes.put(Integer.valueOf(28), "SSC (SinuSoidal Coding)");
        audioObjectTypes.put(Integer.valueOf(29), "PS (Parametric Stereo)");
        audioObjectTypes.put(Integer.valueOf(30), "MPEG Surround");
        audioObjectTypes.put(Integer.valueOf(31), "(Escape value)");
        audioObjectTypes.put(Integer.valueOf(32), "Layer-1");
        audioObjectTypes.put(Integer.valueOf(33), "Layer-2");
        audioObjectTypes.put(Integer.valueOf(34), "Layer-3");
        audioObjectTypes.put(Integer.valueOf(35), "DST (Direct Stream Transfer)");
        audioObjectTypes.put(Integer.valueOf(36), "ALS (Audio Lossless)");
        audioObjectTypes.put(Integer.valueOf(37), "SLS (Scalable LosslesS)");
        audioObjectTypes.put(Integer.valueOf(38), "SLS non-core");
        audioObjectTypes.put(Integer.valueOf(39), "ER AAC ELD (Enhanced Low Delay)");
        audioObjectTypes.put(Integer.valueOf(40), "SMR (Symbolic Music Representation) Simple");
        audioObjectTypes.put(Integer.valueOf(41), "SMR Main");
        audioObjectTypes.put(Integer.valueOf(42), "USAC (Unified Speech and Audio Coding) (no SBR)");
        audioObjectTypes.put(Integer.valueOf(43), "SAOC (Spatial Audio Object Coding)");
        audioObjectTypes.put(Integer.valueOf(44), "LD MPEG Surround");
        audioObjectTypes.put(Integer.valueOf(45), "USAC");
        samplingFrequencyIndexMap.put(Integer.valueOf(96000), Integer.valueOf(0));
        samplingFrequencyIndexMap.put(Integer.valueOf(88200), valueOf);
        samplingFrequencyIndexMap.put(Integer.valueOf(64000), valueOf2);
        samplingFrequencyIndexMap.put(Integer.valueOf(48000), valueOf3);
        samplingFrequencyIndexMap.put(Integer.valueOf(44100), valueOf4);
        samplingFrequencyIndexMap.put(Integer.valueOf(32000), valueOf5);
        samplingFrequencyIndexMap.put(Integer.valueOf(24000), valueOf6);
        samplingFrequencyIndexMap.put(Integer.valueOf(22050), valueOf7);
        samplingFrequencyIndexMap.put(Integer.valueOf(16000), Integer.valueOf(8));
        samplingFrequencyIndexMap.put(Integer.valueOf(12000), Integer.valueOf(9));
        samplingFrequencyIndexMap.put(Integer.valueOf(11025), Integer.valueOf(10));
        samplingFrequencyIndexMap.put(Integer.valueOf(8000), Integer.valueOf(11));
        samplingFrequencyIndexMap.put(Integer.valueOf(0), Integer.valueOf(96000));
        samplingFrequencyIndexMap.put(valueOf, Integer.valueOf(88200));
        samplingFrequencyIndexMap.put(valueOf2, Integer.valueOf(64000));
        samplingFrequencyIndexMap.put(valueOf3, Integer.valueOf(48000));
        samplingFrequencyIndexMap.put(valueOf4, Integer.valueOf(44100));
        samplingFrequencyIndexMap.put(valueOf5, Integer.valueOf(32000));
        samplingFrequencyIndexMap.put(valueOf6, Integer.valueOf(24000));
        samplingFrequencyIndexMap.put(valueOf7, Integer.valueOf(22050));
        samplingFrequencyIndexMap.put(Integer.valueOf(8), Integer.valueOf(16000));
        samplingFrequencyIndexMap.put(Integer.valueOf(9), Integer.valueOf(12000));
        samplingFrequencyIndexMap.put(Integer.valueOf(10), Integer.valueOf(11025));
        samplingFrequencyIndexMap.put(Integer.valueOf(11), Integer.valueOf(8000));
    }

    public void close() throws IOException {
        this.dataSource.close();
    }

    public AACTrackImpl(DataSource dataSource) throws IOException {
        this(dataSource, "eng");
    }

    public AACTrackImpl(DataSource dataSource, String str) throws IOException {
        super(dataSource.toString());
        this.trackMetaData = new TrackMetaData();
        this.lang = "eng";
        this.lang = str;
        this.dataSource = dataSource;
        this.samples = new ArrayList();
        this.firstHeader = readSamples(dataSource);
        double d = (double) this.firstHeader.sampleRate;
        Double.isNaN(d);
        d /= 1024.0d;
        double size = (double) this.samples.size();
        Double.isNaN(size);
        size /= d;
        dataSource = new LinkedList();
        Iterator it = this.samples.iterator();
        long j = 0;
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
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
        }
        d = (double) (j * 8);
        Double.isNaN(d);
        this.avgBitRate = (long) ((int) (d / size));
        this.bufferSizeDB = 1536;
        this.sampleDescriptionBox = new SampleDescriptionBox();
        dataSource = new AudioSampleEntry(AudioSampleEntry.TYPE3);
        int i2 = this.firstHeader.channelconfig;
        if (i2 == 7) {
            dataSource.setChannelCount(8);
        } else {
            dataSource.setChannelCount(i2);
        }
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
        decoderConfigDescriptor.setObjectTypeIndication(64);
        decoderConfigDescriptor.setStreamType(5);
        decoderConfigDescriptor.setBufferSizeDB(this.bufferSizeDB);
        decoderConfigDescriptor.setMaxBitRate(this.maxBitRate);
        decoderConfigDescriptor.setAvgBitRate(this.avgBitRate);
        AudioSpecificConfig audioSpecificConfig = new AudioSpecificConfig();
        audioSpecificConfig.setAudioObjectType(2);
        audioSpecificConfig.setSamplingFrequencyIndex(this.firstHeader.sampleFrequencyIndex);
        audioSpecificConfig.setChannelConfiguration(this.firstHeader.channelconfig);
        decoderConfigDescriptor.setAudioSpecificInfo(audioSpecificConfig);
        eSDescriptor.setDecoderConfigDescriptor(decoderConfigDescriptor);
        ByteBuffer serialize = eSDescriptor.serialize();
        eSDescriptorBox.setEsDescriptor(eSDescriptor);
        eSDescriptorBox.setData(serialize);
        dataSource.addBox(eSDescriptorBox);
        this.sampleDescriptionBox.addBox(dataSource);
        this.trackMetaData.setCreationTime(new Date());
        this.trackMetaData.setModificationTime(new Date());
        this.trackMetaData.setLanguage(str);
        this.trackMetaData.setVolume(1.0f);
        this.trackMetaData.setTimescale((long) this.firstHeader.sampleRate);
        this.decTimes = new long[this.samples.size()];
        Arrays.fill(this.decTimes, 1024);
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.decTimes;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    private AACTrackImpl$AdtsHeader readADTSHeader(DataSource dataSource) throws IOException {
        AACTrackImpl$AdtsHeader aACTrackImpl$AdtsHeader = new AACTrackImpl$AdtsHeader(this);
        ByteBuffer allocate = ByteBuffer.allocate(7);
        while (allocate.position() < 7) {
            if (dataSource.read(allocate) == -1) {
                return null;
            }
        }
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer((ByteBuffer) allocate.rewind());
        if (bitReaderBuffer.readBits(12) == UnixStat.PERM_MASK) {
            aACTrackImpl$AdtsHeader.mpegVersion = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.layer = bitReaderBuffer.readBits(2);
            aACTrackImpl$AdtsHeader.protectionAbsent = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.profile = bitReaderBuffer.readBits(2) + 1;
            aACTrackImpl$AdtsHeader.sampleFrequencyIndex = bitReaderBuffer.readBits(4);
            aACTrackImpl$AdtsHeader.sampleRate = ((Integer) samplingFrequencyIndexMap.get(Integer.valueOf(aACTrackImpl$AdtsHeader.sampleFrequencyIndex))).intValue();
            bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.channelconfig = bitReaderBuffer.readBits(3);
            aACTrackImpl$AdtsHeader.original = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.home = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.copyrightedStream = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.copyrightStart = bitReaderBuffer.readBits(1);
            aACTrackImpl$AdtsHeader.frameLength = bitReaderBuffer.readBits(13);
            aACTrackImpl$AdtsHeader.bufferFullness = bitReaderBuffer.readBits(11);
            aACTrackImpl$AdtsHeader.numAacFramesPerAdtsFrame = bitReaderBuffer.readBits(2) + 1;
            if (aACTrackImpl$AdtsHeader.numAacFramesPerAdtsFrame == 1) {
                if (aACTrackImpl$AdtsHeader.protectionAbsent == 0) {
                    dataSource.read(ByteBuffer.allocate(2));
                }
                return aACTrackImpl$AdtsHeader;
            }
            throw new IOException("This muxer can only work with 1 AAC frame per ADTS frame");
        }
        throw new IOException("Expected Start Word 0xfff");
    }

    private AACTrackImpl$AdtsHeader readSamples(DataSource dataSource) throws IOException {
        AACTrackImpl$AdtsHeader aACTrackImpl$AdtsHeader = null;
        while (true) {
            AACTrackImpl$AdtsHeader readADTSHeader = readADTSHeader(dataSource);
            if (readADTSHeader == null) {
                return aACTrackImpl$AdtsHeader;
            }
            if (aACTrackImpl$AdtsHeader == null) {
                aACTrackImpl$AdtsHeader = readADTSHeader;
            }
            final long position = dataSource.position();
            final long size = (long) (readADTSHeader.frameLength - readADTSHeader.getSize());
            this.samples.add(new Sample() {
                public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                    AACTrackImpl.this.dataSource.transferTo(position, size, writableByteChannel);
                }

                public long getSize() {
                    return size;
                }

                public ByteBuffer asByteBuffer() {
                    try {
                        return AACTrackImpl.this.dataSource.map(position, size);
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            dataSource.position((dataSource.position() + ((long) readADTSHeader.frameLength)) - ((long) readADTSHeader.getSize()));
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AACTrackImpl{sampleRate=");
        stringBuilder.append(this.firstHeader.sampleRate);
        stringBuilder.append(", channelconfig=");
        stringBuilder.append(this.firstHeader.channelconfig);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
