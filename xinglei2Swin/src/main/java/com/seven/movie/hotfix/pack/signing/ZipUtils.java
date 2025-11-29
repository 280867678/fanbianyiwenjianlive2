package com.seven.movie.hotfix.pack.signing;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bouncycastle.asn1.cmc.BodyPartID;

public abstract class ZipUtils {
    private static final int UINT16_MAX_VALUE = 65535;
    private static final int ZIP64_EOCD_LOCATOR_SIG = 117853008;
    private static final int ZIP64_EOCD_LOCATOR_SIZE = 20;
    private static final int ZIP_EOCD_CENTRAL_DIR_OFFSET_FIELD_OFFSET = 16;
    private static final int ZIP_EOCD_CENTRAL_DIR_SIZE_FIELD_OFFSET = 12;
    private static final int ZIP_EOCD_COMMENT_LENGTH_FIELD_OFFSET = 20;
    private static final int ZIP_EOCD_REC_MIN_SIZE = 22;
    private static final int ZIP_EOCD_REC_SIG = 101010256;

    private ZipUtils() {
    }

    public static int findZipEndOfCentralDirectoryRecord(ByteBuffer byteBuffer) {
        assertByteOrderLittleEndian(byteBuffer);
        int capacity = byteBuffer.capacity();
        if (capacity < 22) {
            return -1;
        }
        capacity -= 22;
        int min = Math.min(capacity, 65535);
        int i = 0;
        while (i < min) {
            int i2 = capacity - i;
            if (byteBuffer.getInt(i2) == ZIP_EOCD_REC_SIG && getUnsignedInt16(byteBuffer, i2 + 20) == i) {
                return i2;
            }
            i++;
        }
        return -1;
    }

    public static boolean isZip64EndOfCentralDirectoryLocatorPresent(ByteBuffer byteBuffer, int i) {
        assertByteOrderLittleEndian(byteBuffer);
        i -= 20;
        boolean z = false;
        if (i < 0) {
            return false;
        }
        if (byteBuffer.getInt(i) == ZIP64_EOCD_LOCATOR_SIG) {
            z = true;
        }
        return z;
    }

    public static long getZipEocdCentralDirectoryOffset(ByteBuffer byteBuffer) {
        assertByteOrderLittleEndian(byteBuffer);
        return getUnsignedInt32(byteBuffer, byteBuffer.position() + 16);
    }

    public static void setZipEocdCentralDirectoryOffset(ByteBuffer byteBuffer, long j) {
        assertByteOrderLittleEndian(byteBuffer);
        setUnsignedInt32(byteBuffer, byteBuffer.position() + 16, j);
    }

    public static long getZipEocdCentralDirectorySizeBytes(ByteBuffer byteBuffer) {
        assertByteOrderLittleEndian(byteBuffer);
        return getUnsignedInt32(byteBuffer, byteBuffer.position() + 12);
    }

    private static void assertByteOrderLittleEndian(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static int getUnsignedInt16(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    private static long getUnsignedInt32(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & BodyPartID.bodyIdMax;
    }

    private static void setUnsignedInt32(ByteBuffer byteBuffer, int i, long j) {
        if (j < 0 || j > BodyPartID.bodyIdMax) {
            i = new StringBuilder();
            i.append("uint32 value of out range: ");
            i.append(j);
            throw new IllegalArgumentException(i.toString());
        }
        byteBuffer.putInt(byteBuffer.position() + i, (int) j);
    }
}
