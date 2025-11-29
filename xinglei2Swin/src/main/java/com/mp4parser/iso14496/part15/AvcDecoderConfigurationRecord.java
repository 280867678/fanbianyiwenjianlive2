package com.mp4parser.iso14496.part15;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class AvcDecoderConfigurationRecord {
    public int avcLevelIndication;
    public int avcProfileIndication;
    public int bitDepthChromaMinus8;
    public int bitDepthChromaMinus8PaddingBits;
    public int bitDepthLumaMinus8;
    public int bitDepthLumaMinus8PaddingBits;
    public int chromaFormat;
    public int chromaFormatPaddingBits;
    public int configurationVersion;
    public boolean hasExts;
    public int lengthSizeMinusOne;
    public int lengthSizeMinusOnePaddingBits;
    public int numberOfSequenceParameterSetsPaddingBits;
    public List<byte[]> pictureParameterSets;
    public int profileCompatibility;
    public List<byte[]> sequenceParameterSetExts;
    public List<byte[]> sequenceParameterSets;

    public AvcDecoderConfigurationRecord() {
        this.sequenceParameterSets = new ArrayList();
        this.pictureParameterSets = new ArrayList();
        this.hasExts = true;
        this.chromaFormat = 1;
        this.bitDepthLumaMinus8 = 0;
        this.bitDepthChromaMinus8 = 0;
        this.sequenceParameterSetExts = new ArrayList();
        this.lengthSizeMinusOnePaddingBits = 63;
        this.numberOfSequenceParameterSetsPaddingBits = 7;
        this.chromaFormatPaddingBits = 31;
        this.bitDepthLumaMinus8PaddingBits = 31;
        this.bitDepthChromaMinus8PaddingBits = 31;
    }

    public AvcDecoderConfigurationRecord(ByteBuffer byteBuffer) {
        this.sequenceParameterSets = new ArrayList();
        this.pictureParameterSets = new ArrayList();
        this.hasExts = true;
        this.chromaFormat = 1;
        int i = 0;
        this.bitDepthLumaMinus8 = 0;
        this.bitDepthChromaMinus8 = 0;
        this.sequenceParameterSetExts = new ArrayList();
        this.lengthSizeMinusOnePaddingBits = 63;
        this.numberOfSequenceParameterSetsPaddingBits = 7;
        this.chromaFormatPaddingBits = 31;
        this.bitDepthLumaMinus8PaddingBits = 31;
        this.bitDepthChromaMinus8PaddingBits = 31;
        this.configurationVersion = IsoTypeReader.readUInt8(byteBuffer);
        this.avcProfileIndication = IsoTypeReader.readUInt8(byteBuffer);
        this.profileCompatibility = IsoTypeReader.readUInt8(byteBuffer);
        this.avcLevelIndication = IsoTypeReader.readUInt8(byteBuffer);
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
        this.lengthSizeMinusOnePaddingBits = bitReaderBuffer.readBits(6);
        this.lengthSizeMinusOne = bitReaderBuffer.readBits(2);
        this.numberOfSequenceParameterSetsPaddingBits = bitReaderBuffer.readBits(3);
        int readBits = bitReaderBuffer.readBits(5);
        for (int i2 = 0; i2 < readBits; i2++) {
            Object obj = new byte[IsoTypeReader.readUInt16(byteBuffer)];
            byteBuffer.get(obj);
            this.sequenceParameterSets.add(obj);
        }
        long readUInt8 = (long) IsoTypeReader.readUInt8(byteBuffer);
        for (readBits = 0; ((long) readBits) < readUInt8; readBits++) {
            Object obj2 = new byte[IsoTypeReader.readUInt16(byteBuffer)];
            byteBuffer.get(obj2);
            this.pictureParameterSets.add(obj2);
        }
        if (byteBuffer.remaining() < 4) {
            this.hasExts = false;
        }
        if (this.hasExts) {
            readBits = this.avcProfileIndication;
            if (readBits == 100 || readBits == 110 || readBits == 122 || readBits == 144) {
                bitReaderBuffer = new BitReaderBuffer(byteBuffer);
                this.chromaFormatPaddingBits = bitReaderBuffer.readBits(6);
                this.chromaFormat = bitReaderBuffer.readBits(2);
                this.bitDepthLumaMinus8PaddingBits = bitReaderBuffer.readBits(5);
                this.bitDepthLumaMinus8 = bitReaderBuffer.readBits(3);
                this.bitDepthChromaMinus8PaddingBits = bitReaderBuffer.readBits(5);
                this.bitDepthChromaMinus8 = bitReaderBuffer.readBits(3);
                long readUInt82 = (long) IsoTypeReader.readUInt8(byteBuffer);
                while (((long) i) < readUInt82) {
                    Object obj3 = new byte[IsoTypeReader.readUInt16(byteBuffer)];
                    byteBuffer.get(obj3);
                    this.sequenceParameterSetExts.add(obj3);
                    i++;
                }
                return;
            }
        }
        this.chromaFormat = -1;
        this.bitDepthLumaMinus8 = -1;
        this.bitDepthChromaMinus8 = -1;
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeUInt8(byteBuffer, this.configurationVersion);
        IsoTypeWriter.writeUInt8(byteBuffer, this.avcProfileIndication);
        IsoTypeWriter.writeUInt8(byteBuffer, this.profileCompatibility);
        IsoTypeWriter.writeUInt8(byteBuffer, this.avcLevelIndication);
        BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
        bitWriterBuffer.writeBits(this.lengthSizeMinusOnePaddingBits, 6);
        bitWriterBuffer.writeBits(this.lengthSizeMinusOne, 2);
        bitWriterBuffer.writeBits(this.numberOfSequenceParameterSetsPaddingBits, 3);
        bitWriterBuffer.writeBits(this.pictureParameterSets.size(), 5);
        for (byte[] bArr : this.sequenceParameterSets) {
            IsoTypeWriter.writeUInt16(byteBuffer, bArr.length);
            byteBuffer.put(bArr);
        }
        IsoTypeWriter.writeUInt8(byteBuffer, this.pictureParameterSets.size());
        for (byte[] bArr2 : this.pictureParameterSets) {
            IsoTypeWriter.writeUInt16(byteBuffer, bArr2.length);
            byteBuffer.put(bArr2);
        }
        if (this.hasExts) {
            int i = this.avcProfileIndication;
            if (i == 100 || i == 110 || i == 122 || i == 144) {
                bitWriterBuffer = new BitWriterBuffer(byteBuffer);
                bitWriterBuffer.writeBits(this.chromaFormatPaddingBits, 6);
                bitWriterBuffer.writeBits(this.chromaFormat, 2);
                bitWriterBuffer.writeBits(this.bitDepthLumaMinus8PaddingBits, 5);
                bitWriterBuffer.writeBits(this.bitDepthLumaMinus8, 3);
                bitWriterBuffer.writeBits(this.bitDepthChromaMinus8PaddingBits, 5);
                bitWriterBuffer.writeBits(this.bitDepthChromaMinus8, 3);
                for (byte[] bArr22 : this.sequenceParameterSetExts) {
                    IsoTypeWriter.writeUInt16(byteBuffer, bArr22.length);
                    byteBuffer.put(bArr22);
                }
            }
        }
    }

    public long getContentSize() {
        long j = 6;
        for (byte[] length : this.sequenceParameterSets) {
            j = (j + 2) + ((long) length.length);
        }
        j++;
        for (byte[] length2 : this.pictureParameterSets) {
            j = (j + 2) + ((long) length2.length);
        }
        if (this.hasExts) {
            int i = this.avcProfileIndication;
            if (i == 100 || i == 110 || i == 122 || i == 144) {
                j += 4;
                for (byte[] length22 : this.sequenceParameterSetExts) {
                    j = (j + 2) + ((long) length22.length);
                }
            }
        }
        return j;
    }

    public String[] getPPS() {
        ArrayList arrayList = new ArrayList();
        for (byte[] bArr : this.pictureParameterSets) {
            try {
                arrayList.add(PictureParameterSet.read(new ByteArrayInputStream(bArr, 1, bArr.length - 1)).toString());
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public java.lang.String[] getSPS() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r7.sequenceParameterSets;
        r1 = r1.iterator();
    L_0x000b:
        r2 = r1.hasNext();
        if (r2 == 0) goto L_0x0033;
    L_0x0011:
        r2 = r1.next();
        r2 = (byte[]) r2;
        r3 = new com.googlecode.mp4parser.authoring.tracks.CleanInputStream;	 Catch:{ IOException -> 0x002d }
        r4 = new java.io.ByteArrayInputStream;	 Catch:{ IOException -> 0x002d }
        r5 = r2.length;	 Catch:{ IOException -> 0x002d }
        r6 = 1;	 Catch:{ IOException -> 0x002d }
        r5 = r5 - r6;	 Catch:{ IOException -> 0x002d }
        r4.<init>(r2, r6, r5);	 Catch:{ IOException -> 0x002d }
        r3.<init>(r4);	 Catch:{ IOException -> 0x002d }
        r2 = com.googlecode.mp4parser.h264.model.SeqParameterSet.read(r3);	 Catch:{ IOException -> 0x002d }
        r2 = r2.toString();	 Catch:{ IOException -> 0x002d }
        goto L_0x002f;
    L_0x002d:
        r2 = "not parsable";
    L_0x002f:
        r0.add(r2);
        goto L_0x000b;
    L_0x0033:
        r1 = r0.size();
        r1 = new java.lang.String[r1];
        r0 = r0.toArray(r1);
        r0 = (java.lang.String[]) r0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord.getSPS():java.lang.String[]");
    }

    public List<String> getSequenceParameterSetsAsStrings() {
        List<String> arrayList = new ArrayList(this.sequenceParameterSets.size());
        for (byte[] encodeHex : this.sequenceParameterSets) {
            arrayList.add(Hex.encodeHex(encodeHex));
        }
        return arrayList;
    }

    public List<String> getSequenceParameterSetExtsAsStrings() {
        List<String> arrayList = new ArrayList(this.sequenceParameterSetExts.size());
        for (byte[] encodeHex : this.sequenceParameterSetExts) {
            arrayList.add(Hex.encodeHex(encodeHex));
        }
        return arrayList;
    }

    public List<String> getPictureParameterSetsAsStrings() {
        List<String> arrayList = new ArrayList(this.pictureParameterSets.size());
        for (byte[] encodeHex : this.pictureParameterSets) {
            arrayList.add(Hex.encodeHex(encodeHex));
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AvcDecoderConfigurationRecord{configurationVersion=");
        stringBuilder.append(this.configurationVersion);
        stringBuilder.append(", avcProfileIndication=");
        stringBuilder.append(this.avcProfileIndication);
        stringBuilder.append(", profileCompatibility=");
        stringBuilder.append(this.profileCompatibility);
        stringBuilder.append(", avcLevelIndication=");
        stringBuilder.append(this.avcLevelIndication);
        stringBuilder.append(", lengthSizeMinusOne=");
        stringBuilder.append(this.lengthSizeMinusOne);
        stringBuilder.append(", hasExts=");
        stringBuilder.append(this.hasExts);
        stringBuilder.append(", chromaFormat=");
        stringBuilder.append(this.chromaFormat);
        stringBuilder.append(", bitDepthLumaMinus8=");
        stringBuilder.append(this.bitDepthLumaMinus8);
        stringBuilder.append(", bitDepthChromaMinus8=");
        stringBuilder.append(this.bitDepthChromaMinus8);
        stringBuilder.append(", lengthSizeMinusOnePaddingBits=");
        stringBuilder.append(this.lengthSizeMinusOnePaddingBits);
        stringBuilder.append(", numberOfSequenceParameterSetsPaddingBits=");
        stringBuilder.append(this.numberOfSequenceParameterSetsPaddingBits);
        stringBuilder.append(", chromaFormatPaddingBits=");
        stringBuilder.append(this.chromaFormatPaddingBits);
        stringBuilder.append(", bitDepthLumaMinus8PaddingBits=");
        stringBuilder.append(this.bitDepthLumaMinus8PaddingBits);
        stringBuilder.append(", bitDepthChromaMinus8PaddingBits=");
        stringBuilder.append(this.bitDepthChromaMinus8PaddingBits);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
