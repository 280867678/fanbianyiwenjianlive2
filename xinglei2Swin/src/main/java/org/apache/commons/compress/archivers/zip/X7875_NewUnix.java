package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.zip.ZipException;

public class X7875_NewUnix implements ZipExtraField, Cloneable, Serializable {
    private static final ZipShort HEADER_ID = new ZipShort(30837);
    private static final BigInteger ONE_THOUSAND = BigInteger.valueOf(1000);
    private static final long serialVersionUID = 1;
    private BigInteger gid;
    private BigInteger uid;
    private int version = 1;

    public X7875_NewUnix() {
        reset();
    }

    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public long getUID() {
        return ZipUtil.bigToLong(this.uid);
    }

    public long getGID() {
        return ZipUtil.bigToLong(this.gid);
    }

    public void setUID(long j) {
        this.uid = ZipUtil.longToBig(j);
    }

    public void setGID(long j) {
        this.gid = ZipUtil.longToBig(j);
    }

    public ZipShort getLocalFileDataLength() {
        return new ZipShort((trimLeadingZeroesForceMinLength(this.uid.toByteArray()).length + 3) + trimLeadingZeroesForceMinLength(this.gid.toByteArray()).length);
    }

    public ZipShort getCentralDirectoryLength() {
        return getLocalFileDataLength();
    }

    public byte[] getLocalFileDataData() {
        byte[] toByteArray = this.uid.toByteArray();
        byte[] toByteArray2 = this.gid.toByteArray();
        Object trimLeadingZeroesForceMinLength = trimLeadingZeroesForceMinLength(toByteArray);
        Object trimLeadingZeroesForceMinLength2 = trimLeadingZeroesForceMinLength(toByteArray2);
        Object obj = new byte[((trimLeadingZeroesForceMinLength.length + 3) + trimLeadingZeroesForceMinLength2.length)];
        ZipUtil.reverse(trimLeadingZeroesForceMinLength);
        ZipUtil.reverse(trimLeadingZeroesForceMinLength2);
        obj[0] = ZipUtil.unsignedIntToSignedByte(this.version);
        obj[1] = ZipUtil.unsignedIntToSignedByte(trimLeadingZeroesForceMinLength.length);
        System.arraycopy(trimLeadingZeroesForceMinLength, 0, obj, 2, trimLeadingZeroesForceMinLength.length);
        int length = 2 + trimLeadingZeroesForceMinLength.length;
        int i = length + 1;
        obj[length] = ZipUtil.unsignedIntToSignedByte(trimLeadingZeroesForceMinLength2.length);
        System.arraycopy(trimLeadingZeroesForceMinLength2, 0, obj, i, trimLeadingZeroesForceMinLength2.length);
        return obj;
    }

    public byte[] getCentralDirectoryData() {
        return getLocalFileDataData();
    }

    public void parseFromLocalFileData(byte[] bArr, int i, int i2) throws ZipException {
        reset();
        i2 = i + 1;
        this.version = ZipUtil.signedByteToUnsignedInt(bArr[i]);
        i = i2 + 1;
        i2 = ZipUtil.signedByteToUnsignedInt(bArr[i2]);
        Object obj = new byte[i2];
        System.arraycopy(bArr, i, obj, 0, i2);
        i += i2;
        this.uid = new BigInteger(1, ZipUtil.reverse(obj));
        i2 = i + 1;
        i = ZipUtil.signedByteToUnsignedInt(bArr[i]);
        obj = new byte[i];
        System.arraycopy(bArr, i2, obj, 0, i);
        this.gid = new BigInteger(1, ZipUtil.reverse(obj));
    }

    public void parseFromCentralDirectoryData(byte[] bArr, int i, int i2) throws ZipException {
        reset();
        parseFromLocalFileData(bArr, i, i2);
    }

    private void reset() {
        BigInteger bigInteger = ONE_THOUSAND;
        this.uid = bigInteger;
        this.gid = bigInteger;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("0x7875 Zip Extra Field: UID=");
        stringBuilder.append(this.uid);
        stringBuilder.append(" GID=");
        stringBuilder.append(this.gid);
        return stringBuilder.toString();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof X7875_NewUnix)) {
            return false;
        }
        X7875_NewUnix x7875_NewUnix = (X7875_NewUnix) obj;
        if (this.version == x7875_NewUnix.version && this.uid.equals(x7875_NewUnix.uid) && this.gid.equals(x7875_NewUnix.gid) != null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.version * -1234567) ^ Integer.rotateLeft(this.uid.hashCode(), 16)) ^ this.gid.hashCode();
    }

    static byte[] trimLeadingZeroesForceMinLength(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length && bArr[i] == (byte) 0) {
            i2++;
            i++;
        }
        Object obj = new byte[Math.max(1, bArr.length - i2)];
        i = obj.length - (bArr.length - i2);
        System.arraycopy(bArr, i2, obj, i, obj.length - i);
        return obj;
    }
}
