package com.googlecode.mp4parser.authoring.tracks.h265;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack;
import com.googlecode.mp4parser.authoring.tracks.AbstractH26XTrack$LookAhead;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.mp4parser.iso14496.part15.HevcConfigurationBox;
import com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord.Array;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class H265TrackImpl extends AbstractH26XTrack implements NalUnitTypes {
    ArrayList<ByteBuffer> pps = new ArrayList();
    ArrayList<Sample> samples = new ArrayList();
    ArrayList<ByteBuffer> sps = new ArrayList();
    SampleDescriptionBox stsd;
    ArrayList<ByteBuffer> vps = new ArrayList();

    public String getHandler() {
        return "vide";
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return null;
    }

    public H265TrackImpl(DataSource dataSource) throws IOException {
        super(dataSource);
        Object arrayList = new ArrayList();
        AbstractH26XTrack$LookAhead abstractH26XTrack$LookAhead = new AbstractH26XTrack$LookAhead(dataSource);
        boolean[] zArr = new boolean[]{false};
        boolean[] zArr2 = new boolean[]{true};
        while (true) {
            ByteBuffer findNextNal = findNextNal(abstractH26XTrack$LookAhead);
            if (findNextNal != null) {
                NalUnitHeader nalUnitHeader = getNalUnitHeader(findNextNal);
                if (zArr[0]) {
                    if (!isVcl(nalUnitHeader)) {
                        switch (nalUnitHeader.nalUnitType) {
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                                wrapUp(arrayList, zArr, zArr2);
                                break;
                            default:
                                break;
                        }
                    } else if ((findNextNal.get(2) & -128) != 0) {
                        wrapUp(arrayList, zArr, zArr2);
                    }
                }
                int i = nalUnitHeader.nalUnitType;
                if (i != 39) {
                    switch (i) {
                        case 32:
                            findNextNal.position(2);
                            this.vps.add(findNextNal.slice());
                            System.err.println("Stored VPS");
                            break;
                        case 33:
                            findNextNal.position(2);
                            this.sps.add(findNextNal.slice());
                            findNextNal.position(1);
                            SequenceParameterSetRbsp sequenceParameterSetRbsp = new SequenceParameterSetRbsp(Channels.newInputStream(new ByteBufferByteChannel(findNextNal.slice())));
                            System.err.println("Stored SPS");
                            break;
                        case 34:
                            findNextNal.position(2);
                            this.pps.add(findNextNal.slice());
                            System.err.println("Stored PPS");
                            break;
                        default:
                            break;
                    }
                }
                SEIMessage sEIMessage = new SEIMessage(new BitReaderBuffer(findNextNal.slice()));
                switch (nalUnitHeader.nalUnitType) {
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                        break;
                    default:
                        PrintStream printStream = System.err;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Adding ");
                        stringBuilder.append(nalUnitHeader.nalUnitType);
                        printStream.println(stringBuilder.toString());
                        arrayList.add(findNextNal);
                        break;
                }
                if (isVcl(nalUnitHeader)) {
                    int i2 = nalUnitHeader.nalUnitType;
                    if (i2 == 19 || i2 == 20) {
                        zArr2[0] = zArr2[0] & true;
                    } else {
                        zArr2[0] = false;
                    }
                }
                zArr[0] = zArr[0] | isVcl(nalUnitHeader);
            } else {
                this.stsd = createSampleDescriptionBox();
                this.decodingTimes = new long[this.samples.size()];
                getTrackMetaData().setTimescale(25);
                Arrays.fill(this.decodingTimes, 1);
                return;
            }
        }
    }

    private SampleDescriptionBox createSampleDescriptionBox() {
        this.stsd = new SampleDescriptionBox();
        Object visualSampleEntry = new VisualSampleEntry(VisualSampleEntry.TYPE6);
        visualSampleEntry.setDataReferenceIndex(1);
        visualSampleEntry.setDepth(24);
        visualSampleEntry.setFrameCount(1);
        visualSampleEntry.setHorizresolution(72.0d);
        visualSampleEntry.setVertresolution(72.0d);
        visualSampleEntry.setWidth(640);
        visualSampleEntry.setHeight(480);
        visualSampleEntry.setCompressorname("HEVC Coding");
        Box hevcConfigurationBox = new HevcConfigurationBox();
        Array array = new Array();
        array.array_completeness = true;
        array.nal_unit_type = 33;
        array.nalUnits = new ArrayList();
        Iterator it = this.sps.iterator();
        while (it.hasNext()) {
            array.nalUnits.add(AbstractH26XTrack.toArray((ByteBuffer) it.next()));
        }
        Array array2 = new Array();
        array2.array_completeness = true;
        array2.nal_unit_type = 34;
        array2.nalUnits = new ArrayList();
        Iterator it2 = this.pps.iterator();
        while (it2.hasNext()) {
            array2.nalUnits.add(AbstractH26XTrack.toArray((ByteBuffer) it2.next()));
        }
        Array array3 = new Array();
        array3.array_completeness = true;
        array3.nal_unit_type = 34;
        array3.nalUnits = new ArrayList();
        Iterator it3 = this.vps.iterator();
        while (it3.hasNext()) {
            array3.nalUnits.add(AbstractH26XTrack.toArray((ByteBuffer) it3.next()));
        }
        hevcConfigurationBox.getArrays().addAll(Arrays.asList(new Array[]{array, array3, array2}));
        visualSampleEntry.addBox(hevcConfigurationBox);
        this.stsd.addBox(visualSampleEntry);
        return this.stsd;
    }

    public void wrapUp(List<ByteBuffer> list, boolean[] zArr, boolean[] zArr2) {
        this.samples.add(createSampleObject(list));
        PrintStream printStream = System.err;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Create AU from ");
        stringBuilder.append(list.size());
        stringBuilder.append(" NALs");
        printStream.print(stringBuilder.toString());
        if (zArr2[0]) {
            System.err.println("  IDR");
        } else {
            System.err.println();
        }
        zArr[0] = false;
        zArr2[0] = 1;
        list.clear();
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    boolean isVcl(NalUnitHeader nalUnitHeader) {
        nalUnitHeader = nalUnitHeader.nalUnitType;
        return (nalUnitHeader < null || nalUnitHeader > 31) ? null : true;
    }

    public NalUnitHeader getNalUnitHeader(ByteBuffer byteBuffer) {
        byteBuffer.position(0);
        byteBuffer = IsoTypeReader.readUInt16(byteBuffer);
        NalUnitHeader nalUnitHeader = new NalUnitHeader();
        nalUnitHeader.forbiddenZeroFlag = (32768 & byteBuffer) >> 15;
        nalUnitHeader.nalUnitType = (byteBuffer & 32256) >> 9;
        nalUnitHeader.nuhLayerId = (byteBuffer & 504) >> 3;
        nalUnitHeader.nuhTemporalIdPlusOne = byteBuffer & 7;
        return nalUnitHeader;
    }

    public static void main(String[] strArr) throws IOException {
        strArr = new H265TrackImpl(new FileDataSourceImpl("c:\\content\\test-UHD-HEVC_01_FMV_Med_track1.hvc"));
        Movie movie = new Movie();
        movie.addTrack(strArr);
        new DefaultMp4Builder().build(movie).writeContainer(new FileOutputStream("output.mp4").getChannel());
    }
}
