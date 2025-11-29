package org.apache.commons.compress.archivers.zip;

import java.util.zip.CRC32;
import java.util.zip.ZipException;

public abstract class AbstractUnicodeExtraField implements ZipExtraField {
    private byte[] data;
    private long nameCRC32;
    private byte[] unicodeName;

    protected AbstractUnicodeExtraField() {
    }

    protected AbstractUnicodeExtraField(String str, byte[] bArr, int i, int i2) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i, i2);
        this.nameCRC32 = crc32.getValue();
        try {
            this.unicodeName = str.getBytes("UTF-8");
        } catch (String str2) {
            throw new RuntimeException("FATAL: UTF-8 encoding not supported.", str2);
        }
    }

    protected AbstractUnicodeExtraField(String str, byte[] bArr) {
        this(str, bArr, 0, bArr.length);
    }

    private void assembleData() {
        byte[] bArr = this.unicodeName;
        if (bArr != null) {
            this.data = new byte[(bArr.length + 5)];
            this.data[0] = (byte) 1;
            System.arraycopy(ZipLong.getBytes(this.nameCRC32), 0, this.data, 1, 4);
            Object obj = this.unicodeName;
            System.arraycopy(obj, 0, this.data, 5, obj.length);
        }
    }

    public long getNameCRC32() {
        return this.nameCRC32;
    }

    public void setNameCRC32(long j) {
        this.nameCRC32 = j;
        this.data = 0;
    }

    public byte[] getUnicodeName() {
        Object obj = this.unicodeName;
        if (obj == null) {
            return null;
        }
        byte[] bArr = new byte[obj.length];
        System.arraycopy(obj, 0, bArr, 0, bArr.length);
        return bArr;
    }

    public void setUnicodeName(byte[] bArr) {
        if (bArr != null) {
            this.unicodeName = new byte[bArr.length];
            System.arraycopy(bArr, 0, this.unicodeName, 0, bArr.length);
        } else {
            this.unicodeName = null;
        }
        this.data = null;
    }

    public byte[] getCentralDirectoryData() {
        if (this.data == null) {
            assembleData();
        }
        Object obj = this.data;
        if (obj == null) {
            return null;
        }
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        return obj2;
    }

    public ZipShort getCentralDirectoryLength() {
        if (this.data == null) {
            assembleData();
        }
        byte[] bArr = this.data;
        return new ZipShort(bArr != null ? bArr.length : 0);
    }

    public byte[] getLocalFileDataData() {
        return getCentralDirectoryData();
    }

    public ZipShort getLocalFileDataLength() {
        return getCentralDirectoryLength();
    }

    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 >= 5) {
            byte b = bArr[i];
            if (b == (byte) 1) {
                this.nameCRC32 = ZipLong.getValue(bArr, i + 1);
                i2 -= 5;
                this.unicodeName = new byte[i2];
                System.arraycopy(bArr, i + 5, this.unicodeName, 0, i2);
                this.data = null;
                return;
            }
            i = new StringBuilder();
            i.append("Unsupported version [");
            i.append(b);
            i.append("] for UniCode path extra data.");
            throw new ZipException(i.toString());
        }
        throw new ZipException("UniCode path extra data must have at least 5 bytes.");
    }

    public void parseFromCentralDirectoryData(byte[] bArr, int i, int i2) throws ZipException {
        parseFromLocalFileData(bArr, i, i2);
    }
}
