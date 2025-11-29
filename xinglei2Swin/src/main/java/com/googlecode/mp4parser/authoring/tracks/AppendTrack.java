package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.coremedia.iso.boxes.sampleentry.SampleEntry;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.util.Logger;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class AppendTrack extends AbstractTrack {
    private static Logger LOG = Logger.getLogger(AppendTrack.class);
    SampleDescriptionBox stsd;
    Track[] tracks;

    public static String appendTracknames(Track... trackArr) {
        String str = "";
        for (Track track : trackArr) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(track.getName());
            stringBuilder.append(" + ");
            str = stringBuilder.toString();
        }
        return str.substring(0, str.length() - 3);
    }

    public AppendTrack(Track... trackArr) throws IOException {
        super(appendTracknames(trackArr));
        this.tracks = trackArr;
        for (Track track : trackArr) {
            SampleDescriptionBox sampleDescriptionBox = this.stsd;
            if (sampleDescriptionBox == null) {
                this.stsd = new SampleDescriptionBox();
                this.stsd.addBox((Box) track.getSampleDescriptionBox().getBoxes(SampleEntry.class).get(0));
            } else {
                this.stsd = mergeStsds(sampleDescriptionBox, track.getSampleDescriptionBox());
            }
        }
    }

    public void close() throws IOException {
        for (Closeable close : this.tracks) {
            close.close();
        }
    }

    private SampleDescriptionBox mergeStsds(SampleDescriptionBox sampleDescriptionBox, SampleDescriptionBox sampleDescriptionBox2) throws IOException {
        Class cls = SampleEntry.class;
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            sampleDescriptionBox.getBox(Channels.newChannel(byteArrayOutputStream));
            sampleDescriptionBox2.getBox(Channels.newChannel(byteArrayOutputStream2));
            if (!Arrays.equals(byteArrayOutputStream2.toByteArray(), byteArrayOutputStream.toByteArray())) {
                SampleEntry mergeSampleEntry = mergeSampleEntry((SampleEntry) sampleDescriptionBox.getBoxes(cls).get(0), (SampleEntry) sampleDescriptionBox2.getBoxes(cls).get(0));
                if (mergeSampleEntry != null) {
                    sampleDescriptionBox.setBoxes(Collections.singletonList(mergeSampleEntry));
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cannot merge ");
                    stringBuilder.append(sampleDescriptionBox.getBoxes(cls).get(0));
                    stringBuilder.append(" and ");
                    stringBuilder.append(sampleDescriptionBox2.getBoxes(cls).get(0));
                    throw new IOException(stringBuilder.toString());
                }
            }
            return sampleDescriptionBox;
        } catch (SampleDescriptionBox sampleDescriptionBox3) {
            LOG.logError(sampleDescriptionBox3.getMessage());
            return null;
        }
    }

    private SampleEntry mergeSampleEntry(SampleEntry sampleEntry, SampleEntry sampleEntry2) {
        if (!sampleEntry.getType().equals(sampleEntry2.getType())) {
            return null;
        }
        if ((sampleEntry instanceof VisualSampleEntry) && (sampleEntry2 instanceof VisualSampleEntry)) {
            return mergeVisualSampleEntry((VisualSampleEntry) sampleEntry, (VisualSampleEntry) sampleEntry2);
        }
        if ((sampleEntry instanceof AudioSampleEntry) && (sampleEntry2 instanceof AudioSampleEntry)) {
            return mergeAudioSampleEntries((AudioSampleEntry) sampleEntry, (AudioSampleEntry) sampleEntry2);
        }
        return null;
    }

    private VisualSampleEntry mergeVisualSampleEntry(VisualSampleEntry visualSampleEntry, VisualSampleEntry visualSampleEntry2) {
        BasicContainer visualSampleEntry3 = new VisualSampleEntry();
        if (visualSampleEntry.getHorizresolution() == visualSampleEntry2.getHorizresolution()) {
            visualSampleEntry3.setHorizresolution(visualSampleEntry.getHorizresolution());
            visualSampleEntry3.setCompressorname(visualSampleEntry.getCompressorname());
            if (visualSampleEntry.getDepth() == visualSampleEntry2.getDepth()) {
                visualSampleEntry3.setDepth(visualSampleEntry.getDepth());
                if (visualSampleEntry.getFrameCount() == visualSampleEntry2.getFrameCount()) {
                    visualSampleEntry3.setFrameCount(visualSampleEntry.getFrameCount());
                    if (visualSampleEntry.getHeight() == visualSampleEntry2.getHeight()) {
                        visualSampleEntry3.setHeight(visualSampleEntry.getHeight());
                        if (visualSampleEntry.getWidth() == visualSampleEntry2.getWidth()) {
                            visualSampleEntry3.setWidth(visualSampleEntry.getWidth());
                            if (visualSampleEntry.getVertresolution() == visualSampleEntry2.getVertresolution()) {
                                visualSampleEntry3.setVertresolution(visualSampleEntry.getVertresolution());
                                if (visualSampleEntry.getHorizresolution() == visualSampleEntry2.getHorizresolution()) {
                                    visualSampleEntry3.setHorizresolution(visualSampleEntry.getHorizresolution());
                                    if (visualSampleEntry.getBoxes().size() == visualSampleEntry2.getBoxes().size()) {
                                        visualSampleEntry2 = visualSampleEntry2.getBoxes().iterator();
                                        for (Box box : visualSampleEntry.getBoxes()) {
                                            Box box2 = (Box) visualSampleEntry2.next();
                                            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                box.getBox(Channels.newChannel(byteArrayOutputStream));
                                                box2.getBox(Channels.newChannel(byteArrayOutputStream2));
                                                if (Arrays.equals(byteArrayOutputStream.toByteArray(), byteArrayOutputStream2.toByteArray())) {
                                                    visualSampleEntry3.addBox(box);
                                                } else if ((box instanceof AbstractDescriptorBox) && (box2 instanceof AbstractDescriptorBox)) {
                                                    AbstractDescriptorBox abstractDescriptorBox = (AbstractDescriptorBox) box;
                                                    abstractDescriptorBox.setDescriptor(mergeDescriptors(abstractDescriptorBox.getDescriptor(), ((AbstractDescriptorBox) box2).getDescriptor()));
                                                    visualSampleEntry3.addBox(box);
                                                }
                                            } catch (VisualSampleEntry visualSampleEntry4) {
                                                LOG.logWarn(visualSampleEntry4.getMessage());
                                                return null;
                                            }
                                        }
                                    }
                                    return visualSampleEntry3;
                                }
                                LOG.logError("horizontal resolution differs");
                                return null;
                            }
                            LOG.logError("vert resolution differs");
                            return null;
                        }
                        LOG.logError("width differs");
                        return null;
                    }
                    LOG.logError("height differs");
                    return null;
                }
                LOG.logError("frame count differs");
                return null;
            }
            LOG.logError("Depth differs");
            return null;
        }
        LOG.logError("Horizontal Resolution differs");
        return null;
    }

    private AudioSampleEntry mergeAudioSampleEntries(AudioSampleEntry audioSampleEntry, AudioSampleEntry audioSampleEntry2) {
        BasicContainer audioSampleEntry3 = new AudioSampleEntry(audioSampleEntry2.getType());
        if (audioSampleEntry.getBytesPerFrame() == audioSampleEntry2.getBytesPerFrame()) {
            audioSampleEntry3.setBytesPerFrame(audioSampleEntry.getBytesPerFrame());
            if (audioSampleEntry.getBytesPerPacket() == audioSampleEntry2.getBytesPerPacket()) {
                audioSampleEntry3.setBytesPerPacket(audioSampleEntry.getBytesPerPacket());
                if (audioSampleEntry.getBytesPerSample() == audioSampleEntry2.getBytesPerSample()) {
                    audioSampleEntry3.setBytesPerSample(audioSampleEntry.getBytesPerSample());
                    if (audioSampleEntry.getChannelCount() == audioSampleEntry2.getChannelCount()) {
                        audioSampleEntry3.setChannelCount(audioSampleEntry.getChannelCount());
                        if (audioSampleEntry.getPacketSize() == audioSampleEntry2.getPacketSize()) {
                            audioSampleEntry3.setPacketSize(audioSampleEntry.getPacketSize());
                            if (audioSampleEntry.getCompressionId() == audioSampleEntry2.getCompressionId()) {
                                audioSampleEntry3.setCompressionId(audioSampleEntry.getCompressionId());
                                if (audioSampleEntry.getSampleRate() == audioSampleEntry2.getSampleRate()) {
                                    audioSampleEntry3.setSampleRate(audioSampleEntry.getSampleRate());
                                    if (audioSampleEntry.getSampleSize() == audioSampleEntry2.getSampleSize()) {
                                        audioSampleEntry3.setSampleSize(audioSampleEntry.getSampleSize());
                                        if (audioSampleEntry.getSamplesPerPacket() == audioSampleEntry2.getSamplesPerPacket()) {
                                            audioSampleEntry3.setSamplesPerPacket(audioSampleEntry.getSamplesPerPacket());
                                            if (audioSampleEntry.getSoundVersion() == audioSampleEntry2.getSoundVersion()) {
                                                audioSampleEntry3.setSoundVersion(audioSampleEntry.getSoundVersion());
                                                if (Arrays.equals(audioSampleEntry.getSoundVersion2Data(), audioSampleEntry2.getSoundVersion2Data())) {
                                                    audioSampleEntry3.setSoundVersion2Data(audioSampleEntry.getSoundVersion2Data());
                                                    if (audioSampleEntry.getBoxes().size() == audioSampleEntry2.getBoxes().size()) {
                                                        audioSampleEntry2 = audioSampleEntry2.getBoxes().iterator();
                                                        for (Box box : audioSampleEntry.getBoxes()) {
                                                            Box box2 = (Box) audioSampleEntry2.next();
                                                            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                            OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                            try {
                                                                box.getBox(Channels.newChannel(byteArrayOutputStream));
                                                                box2.getBox(Channels.newChannel(byteArrayOutputStream2));
                                                                if (Arrays.equals(byteArrayOutputStream.toByteArray(), byteArrayOutputStream2.toByteArray())) {
                                                                    audioSampleEntry3.addBox(box);
                                                                } else {
                                                                    String type = box.getType();
                                                                    String str = ESDescriptorBox.TYPE;
                                                                    if (str.equals(type) && str.equals(box2.getType())) {
                                                                        ESDescriptorBox eSDescriptorBox = (ESDescriptorBox) box;
                                                                        eSDescriptorBox.setDescriptor(mergeDescriptors(eSDescriptorBox.getEsDescriptor(), ((ESDescriptorBox) box2).getEsDescriptor()));
                                                                        audioSampleEntry3.addBox(box);
                                                                    }
                                                                }
                                                            } catch (AudioSampleEntry audioSampleEntry4) {
                                                                LOG.logWarn(audioSampleEntry4.getMessage());
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                    return audioSampleEntry3;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return null;
                        }
                        LOG.logError("ChannelCount differ");
                    }
                    return null;
                }
                LOG.logError("BytesPerSample differ");
            }
            return null;
        }
        LOG.logError("BytesPerFrame differ");
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor mergeDescriptors(com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor r9, com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor r10) {
        /*
        r8 = this;
        r0 = r9 instanceof com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
        r1 = 0;
        if (r0 == 0) goto L_0x017b;
    L_0x0005:
        r0 = r10 instanceof com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
        if (r0 == 0) goto L_0x017b;
    L_0x0009:
        r9 = (com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor) r9;
        r10 = (com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor) r10;
        r0 = r9.getURLFlag();
        r2 = r10.getURLFlag();
        if (r0 == r2) goto L_0x0018;
    L_0x0017:
        return r1;
    L_0x0018:
        r9.getURLLength();
        r10.getURLLength();
        r0 = r9.getDependsOnEsId();
        r2 = r10.getDependsOnEsId();
        if (r0 == r2) goto L_0x0029;
    L_0x0028:
        return r1;
    L_0x0029:
        r0 = r9.getEsId();
        r2 = r10.getEsId();
        if (r0 == r2) goto L_0x0034;
    L_0x0033:
        return r1;
    L_0x0034:
        r0 = r9.getoCREsId();
        r2 = r10.getoCREsId();
        if (r0 == r2) goto L_0x003f;
    L_0x003e:
        return r1;
    L_0x003f:
        r0 = r9.getoCRstreamFlag();
        r2 = r10.getoCRstreamFlag();
        if (r0 == r2) goto L_0x004a;
    L_0x0049:
        return r1;
    L_0x004a:
        r0 = r9.getRemoteODFlag();
        r2 = r10.getRemoteODFlag();
        if (r0 == r2) goto L_0x0055;
    L_0x0054:
        return r1;
    L_0x0055:
        r0 = r9.getStreamDependenceFlag();
        r2 = r10.getStreamDependenceFlag();
        if (r0 == r2) goto L_0x0060;
    L_0x005f:
        return r1;
    L_0x0060:
        r9.getStreamPriority();
        r10.getStreamPriority();
        r0 = r9.getURLString();
        if (r0 == 0) goto L_0x0079;
    L_0x006c:
        r0 = r9.getURLString();
        r2 = r10.getURLString();
        r0 = r0.equals(r2);
        goto L_0x007c;
    L_0x0079:
        r10.getURLString();
    L_0x007c:
        r0 = r9.getDecoderConfigDescriptor();
        if (r0 == 0) goto L_0x0091;
    L_0x0082:
        r0 = r9.getDecoderConfigDescriptor();
        r2 = r10.getDecoderConfigDescriptor();
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x0142;
    L_0x0090:
        goto L_0x0097;
    L_0x0091:
        r0 = r10.getDecoderConfigDescriptor();
        if (r0 == 0) goto L_0x0142;
    L_0x0097:
        r0 = r9.getDecoderConfigDescriptor();
        r2 = r10.getDecoderConfigDescriptor();
        r3 = r0.getAudioSpecificInfo();
        if (r3 == 0) goto L_0x00ba;
    L_0x00a5:
        r3 = r2.getAudioSpecificInfo();
        if (r3 == 0) goto L_0x00ba;
    L_0x00ab:
        r3 = r0.getAudioSpecificInfo();
        r4 = r2.getAudioSpecificInfo();
        r3 = r3.equals(r4);
        if (r3 != 0) goto L_0x00ba;
    L_0x00b9:
        return r1;
    L_0x00ba:
        r3 = r0.getAvgBitRate();
        r5 = r2.getAvgBitRate();
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 == 0) goto L_0x00d5;
    L_0x00c6:
        r3 = r0.getAvgBitRate();
        r5 = r2.getAvgBitRate();
        r3 = r3 + r5;
        r5 = 2;
        r3 = r3 / r5;
        r0.setAvgBitRate(r3);
    L_0x00d5:
        r0.getBufferSizeDB();
        r2.getBufferSizeDB();
        r3 = r0.getDecoderSpecificInfo();
        if (r3 == 0) goto L_0x00f0;
    L_0x00e1:
        r3 = r0.getDecoderSpecificInfo();
        r4 = r2.getDecoderSpecificInfo();
        r3 = r3.equals(r4);
        if (r3 != 0) goto L_0x00f7;
    L_0x00ef:
        goto L_0x00f6;
    L_0x00f0:
        r3 = r2.getDecoderSpecificInfo();
        if (r3 == 0) goto L_0x00f7;
    L_0x00f6:
        return r1;
    L_0x00f7:
        r3 = r0.getMaxBitRate();
        r5 = r2.getMaxBitRate();
        r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r7 == 0) goto L_0x0112;
    L_0x0103:
        r3 = r0.getMaxBitRate();
        r5 = r2.getMaxBitRate();
        r3 = java.lang.Math.max(r3, r5);
        r0.setMaxBitRate(r3);
    L_0x0112:
        r3 = r0.getProfileLevelIndicationDescriptors();
        r4 = r2.getProfileLevelIndicationDescriptors();
        r3 = r3.equals(r4);
        if (r3 != 0) goto L_0x0121;
    L_0x0120:
        return r1;
    L_0x0121:
        r3 = r0.getObjectTypeIndication();
        r4 = r2.getObjectTypeIndication();
        if (r3 == r4) goto L_0x012c;
    L_0x012b:
        return r1;
    L_0x012c:
        r3 = r0.getStreamType();
        r4 = r2.getStreamType();
        if (r3 == r4) goto L_0x0137;
    L_0x0136:
        return r1;
    L_0x0137:
        r0 = r0.getUpStream();
        r2 = r2.getUpStream();
        if (r0 == r2) goto L_0x0142;
    L_0x0141:
        return r1;
    L_0x0142:
        r0 = r9.getOtherDescriptors();
        if (r0 == 0) goto L_0x0157;
    L_0x0148:
        r0 = r9.getOtherDescriptors();
        r2 = r10.getOtherDescriptors();
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x015e;
    L_0x0156:
        goto L_0x015d;
    L_0x0157:
        r0 = r10.getOtherDescriptors();
        if (r0 == 0) goto L_0x015e;
    L_0x015d:
        return r1;
    L_0x015e:
        r0 = r9.getSlConfigDescriptor();
        if (r0 == 0) goto L_0x0173;
    L_0x0164:
        r0 = r9.getSlConfigDescriptor();
        r10 = r10.getSlConfigDescriptor();
        r10 = r0.equals(r10);
        if (r10 != 0) goto L_0x017a;
    L_0x0172:
        goto L_0x0179;
    L_0x0173:
        r10 = r10.getSlConfigDescriptor();
        if (r10 == 0) goto L_0x017a;
    L_0x0179:
        return r1;
    L_0x017a:
        return r9;
    L_0x017b:
        r9 = LOG;
        r10 = "I can only merge ESDescriptors";
        r9.logError(r10);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.authoring.tracks.AppendTrack.mergeDescriptors(com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor, com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor):com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor");
    }

    public List<Sample> getSamples() {
        List arrayList = new ArrayList();
        for (Track samples : this.tracks) {
            arrayList.addAll(samples.getSamples());
        }
        return arrayList;
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.stsd;
    }

    public synchronized long[] getSampleDurations() {
        long[] jArr;
        int i = 0;
        for (Track sampleDurations : this.tracks) {
            i += sampleDurations.getSampleDurations().length;
        }
        jArr = new long[i];
        Track[] trackArr = this.tracks;
        int length = trackArr.length;
        i = 0;
        int i2 = 0;
        while (i < length) {
            long[] sampleDurations2 = trackArr[i].getSampleDurations();
            int length2 = sampleDurations2.length;
            int i3 = i2;
            i2 = 0;
            while (i2 < length2) {
                int i4 = i3 + 1;
                jArr[i3] = sampleDurations2[i2];
                i2++;
                i3 = i4;
            }
            i++;
            i2 = i3;
        }
        return jArr;
    }

    public List<CompositionTimeToSample$Entry> getCompositionTimeEntries() {
        if (this.tracks[0].getCompositionTimeEntries() == null || this.tracks[0].getCompositionTimeEntries().isEmpty()) {
            return null;
        }
        List<int[]> linkedList = new LinkedList();
        for (Track compositionTimeEntries : this.tracks) {
            linkedList.add(CompositionTimeToSample.blowupCompositionTimes(compositionTimeEntries.getCompositionTimeEntries()));
        }
        List linkedList2 = new LinkedList();
        for (int[] iArr : linkedList) {
            for (int i : (int[]) r0.next()) {
                if (!linkedList2.isEmpty()) {
                    if (((CompositionTimeToSample$Entry) linkedList2.getLast()).getOffset() == i) {
                        CompositionTimeToSample$Entry compositionTimeToSample$Entry = (CompositionTimeToSample$Entry) linkedList2.getLast();
                        compositionTimeToSample$Entry.setCount(compositionTimeToSample$Entry.getCount() + 1);
                    }
                }
                linkedList2.add(new CompositionTimeToSample$Entry(1, i));
            }
        }
        return linkedList2;
    }

    public long[] getSyncSamples() {
        if (this.tracks[0].getSyncSamples() == null || this.tracks[0].getSyncSamples().length <= 0) {
            return null;
        }
        int i = 0;
        for (Track syncSamples : this.tracks) {
            i += syncSamples.getSyncSamples().length;
        }
        long[] jArr = new long[i];
        Track[] trackArr = this.tracks;
        int length = trackArr.length;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Track track = trackArr[i2];
            long[] syncSamples2 = track.getSyncSamples();
            int length2 = syncSamples2.length;
            int i4 = i3;
            i3 = 0;
            while (i3 < length2) {
                int i5 = i4 + 1;
                jArr[i4] = syncSamples2[i3] + j;
                i3++;
                i4 = i5;
            }
            j += (long) track.getSamples().size();
            i2++;
            i3 = i4;
        }
        return jArr;
    }

    public List<SampleDependencyTypeBox$Entry> getSampleDependencies() {
        int i = 0;
        if (this.tracks[0].getSampleDependencies() == null || this.tracks[0].getSampleDependencies().isEmpty()) {
            return null;
        }
        List<SampleDependencyTypeBox$Entry> linkedList = new LinkedList();
        Track[] trackArr = this.tracks;
        int length = trackArr.length;
        while (i < length) {
            linkedList.addAll(trackArr[i].getSampleDependencies());
            i++;
        }
        return linkedList;
    }

    public TrackMetaData getTrackMetaData() {
        return this.tracks[0].getTrackMetaData();
    }

    public String getHandler() {
        return this.tracks[0].getHandler();
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.tracks[0].getSubsampleInformationBox();
    }
}
