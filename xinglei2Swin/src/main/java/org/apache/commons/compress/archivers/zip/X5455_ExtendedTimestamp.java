package org.apache.commons.compress.archivers.zip;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.zip.ZipException;

public class X5455_ExtendedTimestamp implements ZipExtraField, Cloneable, Serializable {
    public static final byte ACCESS_TIME_BIT = (byte) 2;
    public static final byte CREATE_TIME_BIT = (byte) 4;
    private static final ZipShort HEADER_ID = new ZipShort(21589);
    public static final byte MODIFY_TIME_BIT = (byte) 1;
    private static final long serialVersionUID = 1;
    private ZipLong accessTime;
    private boolean bit0_modifyTimePresent;
    private boolean bit1_accessTimePresent;
    private boolean bit2_createTimePresent;
    private ZipLong createTime;
    private byte flags;
    private ZipLong modifyTime;

    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public ZipShort getLocalFileDataLength() {
        int i = 4;
        int i2 = (this.bit0_modifyTimePresent ? 4 : 0) + 1;
        int i3 = (!this.bit1_accessTimePresent || this.accessTime == null) ? 0 : 4;
        i2 += i3;
        if (!this.bit2_createTimePresent || this.createTime == null) {
            i = 0;
        }
        return new ZipShort(i2 + i);
    }

    public ZipShort getCentralDirectoryLength() {
        return new ZipShort((this.bit0_modifyTimePresent ? 4 : 0) + 1);
    }

    public byte[] getLocalFileDataData() {
        ZipLong zipLong;
        Object obj = new byte[getLocalFileDataLength().getValue()];
        obj[0] = null;
        int i = 1;
        if (this.bit0_modifyTimePresent) {
            obj[0] = (byte) (obj[0] | 1);
            System.arraycopy(this.modifyTime.getBytes(), 0, obj, 1, 4);
            i = 5;
        }
        if (this.bit1_accessTimePresent) {
            zipLong = this.accessTime;
            if (zipLong != null) {
                obj[0] = (byte) (obj[0] | 2);
                System.arraycopy(zipLong.getBytes(), 0, obj, i, 4);
                i += 4;
            }
        }
        if (this.bit2_createTimePresent) {
            zipLong = this.createTime;
            if (zipLong != null) {
                obj[0] = (byte) (obj[0] | 4);
                System.arraycopy(zipLong.getBytes(), 0, obj, i, 4);
            }
        }
        return obj;
    }

    public byte[] getCentralDirectoryData() {
        Object obj = new byte[getCentralDirectoryLength().getValue()];
        System.arraycopy(getLocalFileDataData(), 0, obj, 0, obj.length);
        return obj;
    }

    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        reset();
        i2 += i;
        int i3 = i + 1;
        setFlags(bArr[i]);
        if (this.bit0_modifyTimePresent != 0) {
            this.modifyTime = new ZipLong(bArr, i3);
            i3 += 4;
        }
        if (this.bit1_accessTimePresent != 0) {
            i = i3 + 4;
            if (i <= i2) {
                this.accessTime = new ZipLong(bArr, i3);
                if (this.bit2_createTimePresent && i + 4 <= i2) {
                    this.createTime = new ZipLong(bArr, i);
                    return;
                }
            }
        }
        i = i3;
        if (this.bit2_createTimePresent) {
        }
    }

    public void parseFromCentralDirectoryData(byte[] bArr, int i, int i2) throws ZipException {
        reset();
        parseFromLocalFileData(bArr, i, i2);
    }

    private void reset() {
        setFlags((byte) 0);
        this.modifyTime = null;
        this.accessTime = null;
        this.createTime = null;
    }

    public void setFlags(byte b) {
        this.flags = b;
        boolean z = false;
        this.bit0_modifyTimePresent = (b & 1) == 1;
        this.bit1_accessTimePresent = (b & 2) == 2;
        if ((b & (byte) 4) == (byte) 4) {
            z = true;
        }
        this.bit2_createTimePresent = z;
    }

    public byte getFlags() {
        return this.flags;
    }

    public boolean isBit0_modifyTimePresent() {
        return this.bit0_modifyTimePresent;
    }

    public boolean isBit1_accessTimePresent() {
        return this.bit1_accessTimePresent;
    }

    public boolean isBit2_createTimePresent() {
        return this.bit2_createTimePresent;
    }

    public ZipLong getModifyTime() {
        return this.modifyTime;
    }

    public ZipLong getAccessTime() {
        return this.accessTime;
    }

    public ZipLong getCreateTime() {
        return this.createTime;
    }

    public Date getModifyJavaTime() {
        ZipLong zipLong = this.modifyTime;
        return zipLong != null ? new Date(zipLong.getValue() * 1000) : null;
    }

    public Date getAccessJavaTime() {
        ZipLong zipLong = this.accessTime;
        return zipLong != null ? new Date(zipLong.getValue() * 1000) : null;
    }

    public Date getCreateJavaTime() {
        ZipLong zipLong = this.createTime;
        return zipLong != null ? new Date(zipLong.getValue() * 1000) : null;
    }

    public void setModifyTime(ZipLong zipLong) {
        this.bit0_modifyTimePresent = zipLong != null;
        this.flags = (byte) (zipLong != null ? 1 | this.flags : this.flags & -2);
        this.modifyTime = zipLong;
    }

    public void setAccessTime(ZipLong zipLong) {
        this.bit1_accessTimePresent = zipLong != null;
        byte b = this.flags;
        this.flags = (byte) (zipLong != null ? b | 2 : b & -3);
        this.accessTime = zipLong;
    }

    public void setCreateTime(ZipLong zipLong) {
        this.bit2_createTimePresent = zipLong != null;
        byte b = this.flags;
        this.flags = (byte) (zipLong != null ? b | 4 : b & -5);
        this.createTime = zipLong;
    }

    public void setModifyJavaTime(Date date) {
        setModifyTime(dateToZipLong(date));
    }

    public void setAccessJavaTime(Date date) {
        setAccessTime(dateToZipLong(date));
    }

    public void setCreateJavaTime(Date date) {
        setCreateTime(dateToZipLong(date));
    }

    private static ZipLong dateToZipLong(Date date) {
        if (date == null) {
            return null;
        }
        long time = date.getTime() / 1000;
        if (time < 4294967296L) {
            return new ZipLong(time);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot set an X5455 timestamp larger than 2^32: ");
        stringBuilder.append(time);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("0x5455 Zip Extra Field: Flags=");
        stringBuilder.append(Integer.toBinaryString(ZipUtil.unsignedIntToSignedByte(this.flags)));
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String str = "] ";
        if (this.bit0_modifyTimePresent && this.modifyTime != null) {
            Date modifyJavaTime = getModifyJavaTime();
            stringBuilder.append(" Modify:[");
            stringBuilder.append(modifyJavaTime);
            stringBuilder.append(str);
        }
        if (this.bit1_accessTimePresent && this.accessTime != null) {
            modifyJavaTime = getAccessJavaTime();
            stringBuilder.append(" Access:[");
            stringBuilder.append(modifyJavaTime);
            stringBuilder.append(str);
        }
        if (this.bit2_createTimePresent && this.createTime != null) {
            modifyJavaTime = getCreateJavaTime();
            stringBuilder.append(" Create:[");
            stringBuilder.append(modifyJavaTime);
            stringBuilder.append(str);
        }
        return stringBuilder.toString();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof X5455_ExtendedTimestamp)) {
            return false;
        }
        X5455_ExtendedTimestamp x5455_ExtendedTimestamp = (X5455_ExtendedTimestamp) obj;
        if ((this.flags & 7) != (x5455_ExtendedTimestamp.flags & 7)) {
            return false;
        }
        ZipLong zipLong = this.modifyTime;
        ZipLong zipLong2 = x5455_ExtendedTimestamp.modifyTime;
        if (zipLong != zipLong2 && (zipLong == null || !zipLong.equals(zipLong2))) {
            return false;
        }
        zipLong = this.accessTime;
        zipLong2 = x5455_ExtendedTimestamp.accessTime;
        if (zipLong != zipLong2 && (zipLong == null || !zipLong.equals(zipLong2))) {
            return false;
        }
        zipLong = this.createTime;
        ZipLong zipLong3 = x5455_ExtendedTimestamp.createTime;
        if (zipLong == zipLong3 || (zipLong != null && zipLong.equals(zipLong3) != null)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i = (this.flags & 7) * -123;
        ZipLong zipLong = this.modifyTime;
        if (zipLong != null) {
            i ^= zipLong.hashCode();
        }
        zipLong = this.accessTime;
        if (zipLong != null) {
            i ^= Integer.rotateLeft(zipLong.hashCode(), 11);
        }
        zipLong = this.createTime;
        return zipLong != null ? i ^ Integer.rotateLeft(zipLong.hashCode(), 22) : i;
    }
}
