package org.apache.commons.compress.archivers.zip;

import com.seven.movie.hotfix.tk.ziputil.ZipConstants;
import java.io.Serializable;
import org.bouncycastle.asn1.cmc.BodyPartID;

public final class ZipLong implements Cloneable, Serializable {
    public static final ZipLong AED_SIG = new ZipLong(134630224);
    private static final int BYTE_1 = 1;
    private static final int BYTE_1_MASK = 65280;
    private static final int BYTE_1_SHIFT = 8;
    private static final int BYTE_2 = 2;
    private static final int BYTE_2_MASK = 16711680;
    private static final int BYTE_2_SHIFT = 16;
    private static final int BYTE_3 = 3;
    private static final long BYTE_3_MASK = 4278190080L;
    private static final int BYTE_3_SHIFT = 24;
    public static final ZipLong CFH_SIG = new ZipLong((long) ZipConstants.CENSIG);
    public static final ZipLong DD_SIG = new ZipLong((long) ZipConstants.EXTSIG);
    public static final ZipLong LFH_SIG = new ZipLong((long) ZipConstants.LOCSIG);
    public static final ZipLong SINGLE_SEGMENT_SPLIT_MARKER = new ZipLong(808471376);
    static final ZipLong ZIP64_MAGIC = new ZipLong((long) BodyPartID.bodyIdMax);
    private static final long serialVersionUID = 1;
    private final long value;

    public static byte[] getBytes(long j) {
        return new byte[]{(byte) ((int) (255 & j)), (byte) ((int) ((65280 & j) >> 8)), (byte) ((int) ((16711680 & j) >> 16)), (byte) ((int) ((j & BYTE_3_MASK) >> 24))};
    }

    public ZipLong(long j) {
        this.value = j;
    }

    public ZipLong(byte[] bArr) {
        this(bArr, 0);
    }

    public ZipLong(byte[] bArr, int i) {
        this.value = getValue(bArr, i);
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public long getValue() {
        return this.value;
    }

    public static long getValue(byte[] bArr, int i) {
        return (((((long) (bArr[i + 3] << 24)) & BYTE_3_MASK) + ((long) ((bArr[i + 2] << 16) & BYTE_2_MASK))) + ((long) ((bArr[i + 1] << 8) & 65280))) + ((long) (bArr[i] & 255));
    }

    public static long getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof ZipLong)) {
            return false;
        }
        if (this.value == ((ZipLong) obj).getValue()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (int) this.value;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZipLong value: ");
        stringBuilder.append(this.value);
        return stringBuilder.toString();
    }
}
