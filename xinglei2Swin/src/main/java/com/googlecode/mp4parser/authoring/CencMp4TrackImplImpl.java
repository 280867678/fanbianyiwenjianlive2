package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.ChunkOffsetBox;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair;
import com.mp4parser.iso23001.part7.TrackEncryptionBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class CencMp4TrackImplImpl extends Mp4TrackImpl implements CencEncryptedTrack {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private UUID defaultKeyId;
    private List<CencSampleAuxiliaryDataFormat> sampleEncryptionEntries = new ArrayList();

    public boolean hasSubSampleEncryption() {
        return false;
    }

    static {
        Class cls = CencMp4TrackImplImpl.class;
    }

    public CencMp4TrackImplImpl(String str, TrackBox trackBox, IsoFile... isoFileArr) throws IOException {
        AbstractContainerBox abstractContainerBox = trackBox;
        super(str, trackBox, isoFileArr);
        SchemeTypeBox schemeTypeBox = (SchemeTypeBox) Path.getPath(abstractContainerBox, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
        long trackId = trackBox.getTrackHeaderBox().getTrackId();
        String str2 = "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]";
        int i;
        long j;
        if (trackBox.getParent().getBoxes(MovieExtendsBox.class).size() > 0) {
            Iterator it = ((Box) trackBox.getParent()).getParent().getBoxes(MovieFragmentBox.class).iterator();
            while (it.hasNext()) {
                BasicContainer basicContainer = (MovieFragmentBox) it.next();
                Iterator it2 = basicContainer.getBoxes(TrackFragmentBox.class).iterator();
                while (it2.hasNext()) {
                    long j2;
                    TrackFragmentBox trackFragmentBox = (TrackFragmentBox) it2.next();
                    if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == trackId) {
                        Container parent;
                        long baseDataOffset;
                        TrackEncryptionBox trackEncryptionBox = (TrackEncryptionBox) Path.getPath(abstractContainerBox, str2);
                        r0.defaultKeyId = trackEncryptionBox.getDefault_KID();
                        if (trackFragmentBox.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                            parent = ((Box) trackBox.getParent()).getParent();
                            baseDataOffset = trackFragmentBox.getTrackFragmentHeaderBox().getBaseDataOffset();
                        } else {
                            parent = basicContainer;
                            baseDataOffset = 0;
                        }
                        CencMp4TrackImplImpl$FindSaioSaizPair invoke = new CencMp4TrackImplImpl$FindSaioSaizPair(r0, trackFragmentBox).invoke();
                        SampleAuxiliaryInformationOffsetsBox saio = invoke.getSaio();
                        SampleAuxiliaryInformationSizesBox saiz = invoke.getSaiz();
                        long[] offsets = saio.getOffsets();
                        List boxes = trackFragmentBox.getBoxes(TrackRunBox.class);
                        j2 = trackId;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < offsets.length) {
                            int i4;
                            SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox;
                            int size = ((TrackRunBox) boxes.get(i2)).getEntries().size();
                            long j3 = offsets[i2];
                            Iterator it3 = it;
                            isoFileArr = offsets;
                            List list = boxes;
                            i = i3;
                            j = 0;
                            while (true) {
                                i4 = i3 + size;
                                if (i >= i4) {
                                    break;
                                }
                                j += (long) saiz.getSize(i);
                                i++;
                                basicContainer = basicContainer;
                                it2 = it2;
                            }
                            BasicContainer basicContainer2 = basicContainer;
                            Iterator it4 = it2;
                            ByteBuffer byteBuffer = parent.getByteBuffer(baseDataOffset + j3, j);
                            i = i3;
                            while (i < i4) {
                                sampleAuxiliaryInformationSizesBox = saiz;
                                r0.sampleEncryptionEntries.add(parseCencAuxDataFormat(trackEncryptionBox.getDefaultIvSize(), byteBuffer, (long) saiz.getSize(i)));
                                i++;
                                saiz = sampleAuxiliaryInformationSizesBox;
                            }
                            sampleAuxiliaryInformationSizesBox = saiz;
                            i2++;
                            offsets = isoFileArr;
                            i3 = i4;
                            boxes = list;
                            it = it3;
                            basicContainer = basicContainer2;
                            it2 = it4;
                        }
                    } else {
                        j2 = trackId;
                    }
                    trackId = j2;
                    it = it;
                    basicContainer = basicContainer;
                    it2 = it2;
                }
            }
            return;
        }
        TrackEncryptionBox trackEncryptionBox2 = (TrackEncryptionBox) Path.getPath(abstractContainerBox, str2);
        r0.defaultKeyId = trackEncryptionBox2.getDefault_KID();
        ChunkOffsetBox chunkOffsetBox = (ChunkOffsetBox) Path.getPath(abstractContainerBox, "mdia[0]/minf[0]/stbl[0]/stco[0]");
        if (chunkOffsetBox == null) {
            chunkOffsetBox = (ChunkOffsetBox) Path.getPath(abstractContainerBox, "mdia[0]/minf[0]/stbl[0]/co64[0]");
        }
        long[] blowup = trackBox.getSampleTableBox().getSampleToChunkBox().blowup(chunkOffsetBox.getChunkOffsets().length);
        CencMp4TrackImplImpl$FindSaioSaizPair invoke2 = new CencMp4TrackImplImpl$FindSaioSaizPair(r0, (Container) Path.getPath(abstractContainerBox, "mdia[0]/minf[0]/stbl[0]")).invoke();
        SampleAuxiliaryInformationOffsetsBox access$000 = CencMp4TrackImplImpl$FindSaioSaizPair.access$000(invoke2);
        SampleAuxiliaryInformationSizesBox access$100 = CencMp4TrackImplImpl$FindSaioSaizPair.access$100(invoke2);
        Container parent2 = ((MovieBox) trackBox.getParent()).getParent();
        if (access$000.getOffsets().length == 1) {
            int i5 = 0;
            j = access$000.getOffsets()[0];
            if (access$100.getDefaultSampleInfoSize() > 0) {
                i = (access$100.getSampleCount() * access$100.getDefaultSampleInfoSize()) + 0;
            } else {
                int i6 = 0;
                for (i = 0; i < access$100.getSampleCount(); i++) {
                    i6 += access$100.getSampleInfoSizes()[i];
                }
                i = i6;
            }
            ByteBuffer byteBuffer2 = parent2.getByteBuffer(j, (long) i);
            while (i5 < access$100.getSampleCount()) {
                r0.sampleEncryptionEntries.add(parseCencAuxDataFormat(trackEncryptionBox2.getDefaultIvSize(), byteBuffer2, (long) access$100.getSize(i5)));
                i5++;
            }
        } else if (access$000.getOffsets().length == blowup.length) {
            int i7 = 0;
            for (int i8 = 0; i8 < blowup.length; i8++) {
                long sampleCount;
                long j4 = access$000.getOffsets()[i8];
                if (access$100.getDefaultSampleInfoSize() > 0) {
                    sampleCount = (((long) access$100.getSampleCount()) * blowup[i8]) + 0;
                } else {
                    sampleCount = 0;
                    for (int i9 = 0; ((long) i9) < blowup[i8]; i9++) {
                        sampleCount += (long) access$100.getSize(i7 + i9);
                    }
                }
                ByteBuffer byteBuffer3 = parent2.getByteBuffer(j4, sampleCount);
                for (int i10 = 0; ((long) i10) < blowup[i8]; i10++) {
                    r0.sampleEncryptionEntries.add(parseCencAuxDataFormat(trackEncryptionBox2.getDefaultIvSize(), byteBuffer3, (long) access$100.getSize(i7 + i10)));
                }
                i7 = (int) (((long) i7) + blowup[i8]);
            }
        } else {
            throw new RuntimeException("Number of saio offsets must be either 1 or number of chunks");
        }
    }

    private CencSampleAuxiliaryDataFormat parseCencAuxDataFormat(int i, ByteBuffer byteBuffer, long j) {
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = new CencSampleAuxiliaryDataFormat();
        if (j > 0) {
            cencSampleAuxiliaryDataFormat.iv = new byte[i];
            byteBuffer.get(cencSampleAuxiliaryDataFormat.iv);
            if (j > ((long) i)) {
                cencSampleAuxiliaryDataFormat.pairs = new Pair[IsoTypeReader.readUInt16(byteBuffer)];
                i = 0;
                while (true) {
                    j = cencSampleAuxiliaryDataFormat.pairs;
                    if (i >= j.length) {
                        break;
                    }
                    j[i] = cencSampleAuxiliaryDataFormat.createPair(IsoTypeReader.readUInt16(byteBuffer), IsoTypeReader.readUInt32(byteBuffer));
                    i++;
                }
            }
        }
        return cencSampleAuxiliaryDataFormat;
    }

    public UUID getDefaultKeyId() {
        return this.defaultKeyId;
    }

    public List<CencSampleAuxiliaryDataFormat> getSampleEncryptionEntries() {
        return this.sampleEncryptionEntries;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CencMp4TrackImpl{handler='");
        stringBuilder.append(getHandler());
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String getName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("enc(");
        stringBuilder.append(super.getName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
