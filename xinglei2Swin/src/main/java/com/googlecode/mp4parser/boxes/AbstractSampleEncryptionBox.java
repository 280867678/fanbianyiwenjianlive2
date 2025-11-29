package com.googlecode.mp4parser.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public abstract class AbstractSampleEncryptionBox extends AbstractFullBox {
    protected int algorithmId = -1;
    List<CencSampleAuxiliaryDataFormat> entries = Collections.emptyList();
    protected int ivSize = -1;
    protected byte[] kid = new byte[]{(byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1};

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected AbstractSampleEncryptionBox(java.lang.String r1) {
        /*
        r0 = this;
        r0.<init>(r1);
        r1 = -1;
        r0.algorithmId = r1;
        r0.ivSize = r1;
        r1 = 16;
        r1 = new byte[r1];
        r1 = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        r0.kid = r1;
        r1 = java.util.Collections.emptyList();
        r0.entries = r1;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox.<init>(java.lang.String):void");
    }

    public int getOffsetToFirstIV() {
        return ((getSize() > 4294967296L ? 16 : 8) + (isOverrideTrackEncryptionBoxParameters() ? this.kid.length + 4 : 0)) + 4;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        if ((getFlags() & 1) > 0) {
            this.algorithmId = IsoTypeReader.readUInt24(byteBuffer);
            this.ivSize = IsoTypeReader.readUInt8(byteBuffer);
            this.kid = new byte[16];
            byteBuffer.get(this.kid);
        }
        long readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
        ByteBuffer duplicate = byteBuffer.duplicate();
        ByteBuffer duplicate2 = byteBuffer.duplicate();
        this.entries = parseEntries(duplicate, readUInt32, 8);
        if (this.entries == null) {
            this.entries = parseEntries(duplicate2, readUInt32, 16);
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - duplicate2.remaining());
        } else {
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - duplicate.remaining());
        }
        if (this.entries == null) {
            throw new RuntimeException("Cannot parse SampleEncryptionBox");
        }
    }

    private java.util.List<com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat> parseEntries(java.nio.ByteBuffer r8, long r9, int r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
    L_0x0005:
        r1 = 1;
        r1 = r9 - r1;
        r3 = 0;
        r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1));
        if (r5 <= 0) goto L_0x004d;
    L_0x000f:
        r9 = new com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;	 Catch:{ BufferUnderflowException -> 0x004b }
        r9.<init>();	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = new byte[r11];	 Catch:{ BufferUnderflowException -> 0x004b }
        r9.iv = r10;	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = r9.iv;	 Catch:{ BufferUnderflowException -> 0x004b }
        r8.get(r10);	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = r7.getFlags();	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = r10 & 2;	 Catch:{ BufferUnderflowException -> 0x004b }
        if (r10 <= 0) goto L_0x0046;	 Catch:{ BufferUnderflowException -> 0x004b }
    L_0x0025:
        r10 = com.coremedia.iso.IsoTypeReader.readUInt16(r8);	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = new com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair[r10];	 Catch:{ BufferUnderflowException -> 0x004b }
        r9.pairs = r10;	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = 0;	 Catch:{ BufferUnderflowException -> 0x004b }
    L_0x002e:
        r3 = r9.pairs;	 Catch:{ BufferUnderflowException -> 0x004b }
        r3 = r3.length;	 Catch:{ BufferUnderflowException -> 0x004b }
        if (r10 >= r3) goto L_0x0046;	 Catch:{ BufferUnderflowException -> 0x004b }
    L_0x0033:
        r3 = r9.pairs;	 Catch:{ BufferUnderflowException -> 0x004b }
        r4 = com.coremedia.iso.IsoTypeReader.readUInt16(r8);	 Catch:{ BufferUnderflowException -> 0x004b }
        r5 = com.coremedia.iso.IsoTypeReader.readUInt32(r8);	 Catch:{ BufferUnderflowException -> 0x004b }
        r4 = r9.createPair(r4, r5);	 Catch:{ BufferUnderflowException -> 0x004b }
        r3[r10] = r4;	 Catch:{ BufferUnderflowException -> 0x004b }
        r10 = r10 + 1;	 Catch:{ BufferUnderflowException -> 0x004b }
        goto L_0x002e;	 Catch:{ BufferUnderflowException -> 0x004b }
    L_0x0046:
        r0.add(r9);	 Catch:{ BufferUnderflowException -> 0x004b }
        r9 = r1;
        goto L_0x0005;
    L_0x004b:
        r8 = 0;
        return r8;
    L_0x004d:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox.parseEntries(java.nio.ByteBuffer, long, int):java.util.List<com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat>");
    }

    public List<CencSampleAuxiliaryDataFormat> getEntries() {
        return this.entries;
    }

    public void setEntries(List<CencSampleAuxiliaryDataFormat> list) {
        this.entries = list;
    }

    @DoNotParseDetail
    public boolean isSubSampleEncryption() {
        return (getFlags() & 2) > 0;
    }

    @DoNotParseDetail
    public void setSubSampleEncryption(boolean z) {
        if (z) {
            setFlags(getFlags() | 2);
        } else {
            setFlags(getFlags() & true);
        }
    }

    @DoNotParseDetail
    protected boolean isOverrideTrackEncryptionBoxParameters() {
        return (getFlags() & 1) > 0;
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        if (isOverrideTrackEncryptionBoxParameters()) {
            IsoTypeWriter.writeUInt24(byteBuffer, this.algorithmId);
            IsoTypeWriter.writeUInt8(byteBuffer, this.ivSize);
            byteBuffer.put(this.kid);
        }
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat : this.entries) {
            if (cencSampleAuxiliaryDataFormat.getSize() > 0) {
                byte[] bArr = cencSampleAuxiliaryDataFormat.iv;
                if (bArr.length != 8) {
                    if (bArr.length != 16) {
                        throw new RuntimeException("IV must be either 8 or 16 bytes");
                    }
                }
                byteBuffer.put(cencSampleAuxiliaryDataFormat.iv);
                if (isSubSampleEncryption()) {
                    IsoTypeWriter.writeUInt16(byteBuffer, cencSampleAuxiliaryDataFormat.pairs.length);
                    for (Pair pair : cencSampleAuxiliaryDataFormat.pairs) {
                        IsoTypeWriter.writeUInt16(byteBuffer, pair.clear());
                        IsoTypeWriter.writeUInt32(byteBuffer, pair.encrypted());
                    }
                }
            }
        }
    }

    protected long getContentSize() {
        long length = (isOverrideTrackEncryptionBoxParameters() ? 8 + ((long) this.kid.length) : 4) + 4;
        for (CencSampleAuxiliaryDataFormat size : this.entries) {
            length += (long) size.getSize();
        }
        return length;
    }

    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        super.getBox(writableByteChannel);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r4 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 0;
        if (r5 == 0) goto L_0x0040;
    L_0x0007:
        r2 = r4.getClass();
        r3 = r5.getClass();
        if (r2 == r3) goto L_0x0012;
    L_0x0011:
        goto L_0x0040;
    L_0x0012:
        r5 = (com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox) r5;
        r2 = r4.algorithmId;
        r3 = r5.algorithmId;
        if (r2 == r3) goto L_0x001b;
    L_0x001a:
        return r1;
    L_0x001b:
        r2 = r4.ivSize;
        r3 = r5.ivSize;
        if (r2 == r3) goto L_0x0022;
    L_0x0021:
        return r1;
    L_0x0022:
        r2 = r4.entries;
        if (r2 == 0) goto L_0x002f;
    L_0x0026:
        r3 = r5.entries;
        r2 = r2.equals(r3);
        if (r2 != 0) goto L_0x0034;
    L_0x002e:
        goto L_0x0033;
    L_0x002f:
        r2 = r5.entries;
        if (r2 == 0) goto L_0x0034;
    L_0x0033:
        return r1;
    L_0x0034:
        r2 = r4.kid;
        r5 = r5.kid;
        r5 = java.util.Arrays.equals(r2, r5);
        if (r5 != 0) goto L_0x003f;
    L_0x003e:
        return r1;
    L_0x003f:
        return r0;
    L_0x0040:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = ((this.algorithmId * 31) + this.ivSize) * 31;
        byte[] bArr = this.kid;
        int i2 = 0;
        i = (i + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        List list = this.entries;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i + i2;
    }

    public List<Short> getEntrySizes() {
        List<Short> arrayList = new ArrayList(this.entries.size());
        for (CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat : this.entries) {
            short length = (short) cencSampleAuxiliaryDataFormat.iv.length;
            if (isSubSampleEncryption()) {
                length = (short) (((short) (length + 2)) + (cencSampleAuxiliaryDataFormat.pairs.length * 6));
            }
            arrayList.add(Short.valueOf(length));
        }
        return arrayList;
    }
}
