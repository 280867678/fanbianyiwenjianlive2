package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample$Entry;
import com.coremedia.iso.boxes.SampleDependencyTypeBox$Entry;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.H264TrackImpl.SliceHeader.SliceType;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import com.googlecode.mp4parser.h264.model.VUIParameters;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class H264TrackImpl extends AbstractH26XTrack {
    private static final Logger LOG = Logger.getLogger(H264TrackImpl.class.getName());
    PictureParameterSet currentPictureParameterSet;
    SeqParameterSet currentSeqParameterSet;
    private boolean determineFrameRate;
    PictureParameterSet firstPictureParameterSet;
    SeqParameterSet firstSeqParameterSet;
    int frameNrInGop;
    private int frametick;
    private int height;
    private String lang;
    RangeStartMap<Integer, byte[]> pictureParameterRangeMap;
    Map<Integer, PictureParameterSet> ppsIdToPps;
    Map<Integer, byte[]> ppsIdToPpsBytes;
    SampleDescriptionBox sampleDescriptionBox;
    private List<Sample> samples;
    private H264TrackImpl$SEIMessage seiMessage;
    RangeStartMap<Integer, byte[]> seqParameterRangeMap;
    Map<Integer, SeqParameterSet> spsIdToSps;
    Map<Integer, byte[]> spsIdToSpsBytes;
    private long timescale;
    private int width;

    public String getHandler() {
        return "vide";
    }

    public H264TrackImpl(DataSource dataSource, String str, long j, int i) throws IOException {
        super(dataSource);
        this.spsIdToSpsBytes = new HashMap();
        this.spsIdToSps = new HashMap();
        this.ppsIdToPpsBytes = new HashMap();
        this.ppsIdToPps = new HashMap();
        this.firstSeqParameterSet = null;
        this.firstPictureParameterSet = null;
        this.currentSeqParameterSet = null;
        this.currentPictureParameterSet = null;
        this.seqParameterRangeMap = new RangeStartMap();
        this.pictureParameterRangeMap = new RangeStartMap();
        this.frameNrInGop = 0;
        this.determineFrameRate = true;
        this.lang = "eng";
        this.lang = str;
        this.timescale = j;
        this.frametick = i;
        if (j > 0 && i > 0) {
            this.determineFrameRate = false;
        }
        parse(new AbstractH26XTrack$LookAhead(dataSource));
    }

    public H264TrackImpl(DataSource dataSource, String str) throws IOException {
        this(dataSource, str, -1, -1);
    }

    public H264TrackImpl(DataSource dataSource) throws IOException {
        this(dataSource, "eng");
    }

    private void parse(AbstractH26XTrack$LookAhead abstractH26XTrack$LookAhead) throws IOException {
        this.samples = new LinkedList();
        if (readSamples(abstractH26XTrack$LookAhead) == null) {
            throw new IOException();
        } else if (readVariables() != null) {
            this.sampleDescriptionBox = new SampleDescriptionBox();
            abstractH26XTrack$LookAhead = new VisualSampleEntry(VisualSampleEntry.TYPE3);
            abstractH26XTrack$LookAhead.setDataReferenceIndex(1);
            abstractH26XTrack$LookAhead.setDepth(24);
            abstractH26XTrack$LookAhead.setFrameCount(1);
            abstractH26XTrack$LookAhead.setHorizresolution(72.0d);
            abstractH26XTrack$LookAhead.setVertresolution(72.0d);
            abstractH26XTrack$LookAhead.setWidth(this.width);
            abstractH26XTrack$LookAhead.setHeight(this.height);
            abstractH26XTrack$LookAhead.setCompressorname("AVC Coding");
            Box avcConfigurationBox = new AvcConfigurationBox();
            avcConfigurationBox.setSequenceParameterSets(new ArrayList(this.spsIdToSpsBytes.values()));
            avcConfigurationBox.setPictureParameterSets(new ArrayList(this.ppsIdToPpsBytes.values()));
            avcConfigurationBox.setAvcLevelIndication(this.firstSeqParameterSet.level_idc);
            avcConfigurationBox.setAvcProfileIndication(this.firstSeqParameterSet.profile_idc);
            avcConfigurationBox.setBitDepthLumaMinus8(this.firstSeqParameterSet.bit_depth_luma_minus8);
            avcConfigurationBox.setBitDepthChromaMinus8(this.firstSeqParameterSet.bit_depth_chroma_minus8);
            avcConfigurationBox.setChromaFormat(this.firstSeqParameterSet.chroma_format_idc.getId());
            avcConfigurationBox.setConfigurationVersion(1);
            avcConfigurationBox.setLengthSizeMinusOne(3);
            int i = 0;
            int i2 = (((this.firstSeqParameterSet.constraint_set_0_flag ? 128 : 0) + (this.firstSeqParameterSet.constraint_set_1_flag ? 64 : 0)) + (this.firstSeqParameterSet.constraint_set_2_flag ? 32 : 0)) + (this.firstSeqParameterSet.constraint_set_3_flag ? 16 : 0);
            if (this.firstSeqParameterSet.constraint_set_4_flag) {
                i = 8;
            }
            avcConfigurationBox.setProfileCompatibility((i2 + i) + ((int) (this.firstSeqParameterSet.reserved_zero_2bits & 3)));
            abstractH26XTrack$LookAhead.addBox(avcConfigurationBox);
            this.sampleDescriptionBox.addBox(abstractH26XTrack$LookAhead);
            this.trackMetaData.setCreationTime(new Date());
            this.trackMetaData.setModificationTime(new Date());
            this.trackMetaData.setLanguage(this.lang);
            this.trackMetaData.setTimescale(this.timescale);
            this.trackMetaData.setWidth((double) this.width);
            this.trackMetaData.setHeight((double) this.height);
        } else {
            throw new IOException();
        }
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    private boolean readVariables() {
        SeqParameterSet seqParameterSet = this.firstSeqParameterSet;
        this.width = (seqParameterSet.pic_width_in_mbs_minus1 + 1) * 16;
        int i = seqParameterSet.frame_mbs_only_flag ? 1 : 2;
        SeqParameterSet seqParameterSet2 = this.firstSeqParameterSet;
        this.height = ((seqParameterSet2.pic_height_in_map_units_minus1 + 1) * 16) * i;
        if (seqParameterSet2.frame_cropping_flag) {
            int subWidth;
            int i2 = 0;
            if (!seqParameterSet2.residual_color_transform_flag) {
                i2 = seqParameterSet2.chroma_format_idc.getId();
            }
            if (i2 != 0) {
                subWidth = this.firstSeqParameterSet.chroma_format_idc.getSubWidth();
                i *= this.firstSeqParameterSet.chroma_format_idc.getSubHeight();
            } else {
                subWidth = 1;
            }
            i2 = this.width;
            SeqParameterSet seqParameterSet3 = this.firstSeqParameterSet;
            this.width = i2 - (subWidth * (seqParameterSet3.frame_crop_left_offset + seqParameterSet3.frame_crop_right_offset));
            this.height -= i * (seqParameterSet3.frame_crop_top_offset + seqParameterSet3.frame_crop_bottom_offset);
        }
        return true;
    }

    private boolean readSamples(AbstractH26XTrack$LookAhead abstractH26XTrack$LookAhead) throws IOException {
        List arrayList = new ArrayList();
        H264TrackImpl$1FirstVclNalDetector h264TrackImpl$1FirstVclNalDetector = null;
        while (true) {
            ByteBuffer findNextNal = findNextNal(abstractH26XTrack$LookAhead);
            if (findNextNal != null) {
                byte b = findNextNal.get(0);
                int i = (b >> 5) & 3;
                int i2 = b & 31;
                switch (i2) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        H264TrackImpl$1FirstVclNalDetector h264TrackImpl$1FirstVclNalDetector2 = new H264TrackImpl$1FirstVclNalDetector(this, findNextNal, i, i2);
                        if (h264TrackImpl$1FirstVclNalDetector != null) {
                            if (h264TrackImpl$1FirstVclNalDetector.isFirstInNew(h264TrackImpl$1FirstVclNalDetector2)) {
                                createSample(arrayList);
                            }
                            arrayList.add((ByteBuffer) findNextNal.rewind());
                            continue;
                        }
                        h264TrackImpl$1FirstVclNalDetector = h264TrackImpl$1FirstVclNalDetector2;
                        arrayList.add((ByteBuffer) findNextNal.rewind());
                        continue;
                    case 6:
                        if (h264TrackImpl$1FirstVclNalDetector != null) {
                            createSample(arrayList);
                            h264TrackImpl$1FirstVclNalDetector = null;
                        }
                        this.seiMessage = new H264TrackImpl$SEIMessage(this, AbstractH26XTrack.cleanBuffer(new H264TrackImpl$ByteBufferBackedInputStream(this, findNextNal)), this.currentSeqParameterSet);
                        arrayList.add(findNextNal);
                        continue;
                    case 7:
                        if (h264TrackImpl$1FirstVclNalDetector != null) {
                            createSample(arrayList);
                            h264TrackImpl$1FirstVclNalDetector = null;
                        }
                        handleSPS((ByteBuffer) findNextNal.rewind());
                        continue;
                    case 8:
                        if (h264TrackImpl$1FirstVclNalDetector != null) {
                            createSample(arrayList);
                            h264TrackImpl$1FirstVclNalDetector = null;
                        }
                        handlePPS((ByteBuffer) findNextNal.rewind());
                        continue;
                    case 9:
                        if (h264TrackImpl$1FirstVclNalDetector != null) {
                            createSample(arrayList);
                            h264TrackImpl$1FirstVclNalDetector = null;
                        }
                        arrayList.add(findNextNal);
                        continue;
                    case 10:
                    case 11:
                        break;
                    case 13:
                        throw new RuntimeException("Sequence parameter set extension is not yet handled. Needs TLC.");
                    default:
                        PrintStream printStream = System.err;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unknown NAL unit type: ");
                        stringBuilder.append(i2);
                        printStream.println(stringBuilder.toString());
                        continue;
                }
            }
            createSample(arrayList);
            this.decodingTimes = new long[this.samples.size()];
            Arrays.fill(this.decodingTimes, (long) this.frametick);
            return true;
        }
    }

    private void createSample(List<ByteBuffer> list) throws IOException {
        int i = 0;
        boolean z = false;
        for (ByteBuffer byteBuffer : list) {
            if ((byteBuffer.get(0) & 31) == 5) {
                z = true;
            }
        }
        int i2 = z ? 38 : 22;
        if (new H264TrackImpl$SliceHeader(AbstractH26XTrack.cleanBuffer(new H264TrackImpl$ByteBufferBackedInputStream(this, (ByteBuffer) list.get(list.size() - 1))), this.spsIdToSps, this.ppsIdToPps, z).slice_type == SliceType.B) {
            i2 += 4;
        }
        Sample createSampleObject = createSampleObject(list);
        list.clear();
        list = this.seiMessage;
        if (list == null || list.n_frames == null) {
            this.frameNrInGop = 0;
        }
        list = this.seiMessage;
        if (list == null || !list.clock_timestamp_flag) {
            list = this.seiMessage;
            if (list != null && list.removal_delay_flag) {
                i = list.dpb_removal_delay / 2;
            }
        } else {
            i = list.n_frames - this.frameNrInGop;
        }
        this.ctts.add(new CompositionTimeToSample$Entry(1, i * this.frametick));
        this.sdtp.add(new SampleDependencyTypeBox$Entry(i2));
        this.frameNrInGop += 1;
        this.samples.add(createSampleObject);
        if (z) {
            this.stss.add(Integer.valueOf(this.samples.size()));
        }
    }

    private void handlePPS(ByteBuffer byteBuffer) throws IOException {
        InputStream h264TrackImpl$ByteBufferBackedInputStream = new H264TrackImpl$ByteBufferBackedInputStream(this, byteBuffer);
        h264TrackImpl$ByteBufferBackedInputStream.read();
        PictureParameterSet read = PictureParameterSet.read(h264TrackImpl$ByteBufferBackedInputStream);
        if (this.firstPictureParameterSet == null) {
            this.firstPictureParameterSet = read;
        }
        this.currentPictureParameterSet = read;
        byteBuffer = AbstractH26XTrack.toArray((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = (byte[]) this.ppsIdToPpsBytes.get(Integer.valueOf(read.pic_parameter_set_id));
        if (bArr != null) {
            if (!Arrays.equals(bArr, byteBuffer)) {
                throw new RuntimeException("OMG - I got two SPS with same ID but different settings! (AVC3 is the solution)");
            }
        }
        if (bArr == null) {
            this.pictureParameterRangeMap.put(Integer.valueOf(this.samples.size()), byteBuffer);
        }
        this.ppsIdToPpsBytes.put(Integer.valueOf(read.pic_parameter_set_id), byteBuffer);
        this.ppsIdToPps.put(Integer.valueOf(read.pic_parameter_set_id), read);
    }

    private void handleSPS(ByteBuffer byteBuffer) throws IOException {
        InputStream cleanBuffer = AbstractH26XTrack.cleanBuffer(new H264TrackImpl$ByteBufferBackedInputStream(this, byteBuffer));
        cleanBuffer.read();
        SeqParameterSet read = SeqParameterSet.read(cleanBuffer);
        if (this.firstSeqParameterSet == null) {
            this.firstSeqParameterSet = read;
            configureFramerate();
        }
        this.currentSeqParameterSet = read;
        byteBuffer = AbstractH26XTrack.toArray((ByteBuffer) byteBuffer.rewind());
        byte[] bArr = (byte[]) this.spsIdToSpsBytes.get(Integer.valueOf(read.seq_parameter_set_id));
        if (bArr != null) {
            if (!Arrays.equals(bArr, byteBuffer)) {
                throw new RuntimeException("OMG - I got two SPS with same ID but different settings!");
            }
        }
        if (bArr != null) {
            this.seqParameterRangeMap.put(Integer.valueOf(this.samples.size()), byteBuffer);
        }
        this.spsIdToSpsBytes.put(Integer.valueOf(read.seq_parameter_set_id), byteBuffer);
        this.spsIdToSps.put(Integer.valueOf(read.seq_parameter_set_id), read);
    }

    private void configureFramerate() {
        if (this.determineFrameRate) {
            VUIParameters vUIParameters = this.firstSeqParameterSet.vuiParams;
            if (vUIParameters != null) {
                this.timescale = (long) (vUIParameters.time_scale >> 1);
                this.frametick = vUIParameters.num_units_in_tick;
                if (this.timescale == 0 || this.frametick == 0) {
                    PrintStream printStream = System.err;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Warning: vuiParams contain invalid values: time_scale: ");
                    stringBuilder.append(this.timescale);
                    stringBuilder.append(" and frame_tick: ");
                    stringBuilder.append(this.frametick);
                    stringBuilder.append(". Setting frame rate to 25fps");
                    printStream.println(stringBuilder.toString());
                    this.timescale = 90000;
                    this.frametick = 3600;
                    return;
                }
                return;
            }
            System.err.println("Warning: Can't determine frame rate. Guessing 25 fps");
            this.timescale = 90000;
            this.frametick = 3600;
        }
    }
}
