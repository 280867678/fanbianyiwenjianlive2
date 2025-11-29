package org.apache.commons.compress.archivers.zip;

import java.util.zip.CRC32;
import java.util.zip.ZipException;

public class AsiExtraField implements ZipExtraField, UnixStat, Cloneable {
    private static final ZipShort HEADER_ID = new ZipShort(30062);
    private static final int WORD = 4;
    private CRC32 crc = new CRC32();
    private boolean dirFlag = false;
    private int gid = 0;
    private String link = "";
    private int mode = 0;
    private int uid = 0;

    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public ZipShort getLocalFileDataLength() {
        return new ZipShort(getLinkedFile().getBytes().length + 14);
    }

    public ZipShort getCentralDirectoryLength() {
        return getLocalFileDataLength();
    }

    public byte[] getLocalFileDataData() {
        Object obj = new byte[(getLocalFileDataLength().getValue() - 4)];
        System.arraycopy(ZipShort.getBytes(getMode()), 0, obj, 0, 2);
        Object bytes = getLinkedFile().getBytes();
        System.arraycopy(ZipLong.getBytes((long) bytes.length), 0, obj, 2, 4);
        System.arraycopy(ZipShort.getBytes(getUserId()), 0, obj, 6, 2);
        System.arraycopy(ZipShort.getBytes(getGroupId()), 0, obj, 8, 2);
        System.arraycopy(bytes, 0, obj, 10, bytes.length);
        this.crc.reset();
        this.crc.update(obj);
        Object obj2 = new byte[(obj.length + 4)];
        System.arraycopy(ZipLong.getBytes(this.crc.getValue()), 0, obj2, 0, 4);
        System.arraycopy(obj, 0, obj2, 4, obj.length);
        return obj2;
    }

    public byte[] getCentralDirectoryData() {
        return getLocalFileDataData();
    }

    public void setUserId(int i) {
        this.uid = i;
    }

    public int getUserId() {
        return this.uid;
    }

    public void setGroupId(int i) {
        this.gid = i;
    }

    public int getGroupId() {
        return this.gid;
    }

    public void setLinkedFile(String str) {
        this.link = str;
        this.mode = getMode(this.mode);
    }

    public String getLinkedFile() {
        return this.link;
    }

    public boolean isLink() {
        return getLinkedFile().length() != 0;
    }

    public void setMode(int i) {
        this.mode = getMode(i);
    }

    public int getMode() {
        return this.mode;
    }

    public void setDirectory(boolean z) {
        this.dirFlag = z;
        this.mode = getMode(this.mode);
    }

    public boolean isDirectory() {
        return this.dirFlag && !isLink();
    }

    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        long value = ZipLong.getValue(bArr, i);
        i2 -= 4;
        Object obj = new byte[i2];
        boolean z = false;
        System.arraycopy(bArr, i + 4, obj, 0, i2);
        this.crc.reset();
        this.crc.update(obj);
        bArr = this.crc.getValue();
        if (value == bArr) {
            bArr = ZipShort.getValue(obj, 0);
            i = new byte[((int) ZipLong.getValue(obj, 2))];
            this.uid = ZipShort.getValue(obj, 6);
            this.gid = ZipShort.getValue(obj, 8);
            if (i.length == 0) {
                this.link = "";
            } else {
                System.arraycopy(obj, 10, i, 0, i.length);
                this.link = new String(i);
            }
            if ((bArr & 16384) != 0) {
                z = true;
            }
            setDirectory(z);
            setMode(bArr);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bad CRC checksum ");
        stringBuilder.append(Long.toHexString(value));
        stringBuilder.append(" instead of ");
        stringBuilder.append(Long.toHexString(bArr));
        throw new ZipException(stringBuilder.toString());
    }

    public void parseFromCentralDirectoryData(byte[] bArr, int i, int i2) throws ZipException {
        parseFromLocalFileData(bArr, i, i2);
    }

    protected int getMode(int i) {
        int i2 = isLink() ? 40960 : isDirectory() ? 16384 : 32768;
        return (i & UnixStat.PERM_MASK) | i2;
    }

    public Object clone() {
        try {
            AsiExtraField asiExtraField = (AsiExtraField) super.clone();
            asiExtraField.crc = new CRC32();
            return asiExtraField;
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
