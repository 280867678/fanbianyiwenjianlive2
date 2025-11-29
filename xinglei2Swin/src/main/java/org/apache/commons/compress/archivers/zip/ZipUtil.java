package org.apache.commons.compress.archivers.zip;

import androidx.core.view.InputDeviceCompat;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.Feature;

public abstract class ZipUtil {
    private static final byte[] DOS_TIME_MIN = ZipLong.getBytes(8448);

    public static long adjustToLong(int i) {
        return i < 0 ? ((long) i) + 4294967296L : (long) i;
    }

    public static int signedByteToUnsignedInt(byte b) {
        return b >= (byte) 0 ? b : b + 256;
    }

    public static ZipLong toDosTime(Date date) {
        return new ZipLong(toDosTime(date.getTime()));
    }

    public static byte[] toDosTime(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        int i = instance.get(1);
        if (i < 1980) {
            return copy(DOS_TIME_MIN);
        }
        return ZipLong.getBytes((long) ((instance.get(13) >> 1) | ((((((i - 1980) << 25) | ((instance.get(2) + 1) << 21)) | (instance.get(5) << 16)) | (instance.get(11) << 11)) | (instance.get(12) << 5))));
    }

    public static byte[] reverse(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b = bArr[i];
            int i2 = length - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    static long bigToLong(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 63) {
            return bigInteger.longValue();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The BigInteger cannot fit inside a 64 bit java long: [");
        stringBuilder.append(bigInteger);
        stringBuilder.append("]");
        throw new NumberFormatException(stringBuilder.toString());
    }

    static BigInteger longToBig(long j) {
        if (j >= -2147483648L) {
            if (j < 0 && j >= -2147483648L) {
                j = adjustToLong((int) j);
            }
            return BigInteger.valueOf(j);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Negative longs < -2^31 not permitted: [");
        stringBuilder.append(j);
        stringBuilder.append("]");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static byte unsignedIntToSignedByte(int i) {
        if (i <= 255 && i >= 0) {
            return i < 128 ? (byte) i : (byte) (i + InputDeviceCompat.SOURCE_ANY);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can only convert non-negative integers between [0,255] to byte: [");
            stringBuilder.append(i);
            stringBuilder.append("]");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public static Date fromDosTime(ZipLong zipLong) {
        return new Date(dosToJavaTime(zipLong.getValue()));
    }

    public static long dosToJavaTime(long j) {
        Calendar instance = Calendar.getInstance();
        instance.set(1, ((int) ((j >> 25) & 127)) + 1980);
        instance.set(2, ((int) ((j >> 21) & 15)) - 1);
        instance.set(5, ((int) (j >> 16)) & 31);
        instance.set(11, ((int) (j >> 11)) & 31);
        instance.set(12, ((int) (j >> 5)) & 63);
        instance.set(13, ((int) (j << 1)) & 62);
        instance.set(14, 0);
        return instance.getTime().getTime();
    }

    static void setNameAndCommentFromExtraFields(ZipArchiveEntry zipArchiveEntry, byte[] bArr, byte[] bArr2) {
        UnicodePathExtraField unicodePathExtraField = (UnicodePathExtraField) zipArchiveEntry.getExtraField(UnicodePathExtraField.UPATH_ID);
        String name = zipArchiveEntry.getName();
        bArr = getUnicodeStringIfOriginalMatches(unicodePathExtraField, bArr);
        if (!(bArr == null || name.equals(bArr))) {
            zipArchiveEntry.setName(bArr);
        }
        if (bArr2 != null && bArr2.length > null) {
            bArr = getUnicodeStringIfOriginalMatches((UnicodeCommentExtraField) zipArchiveEntry.getExtraField(UnicodeCommentExtraField.UCOM_ID), bArr2);
            if (bArr != null) {
                zipArchiveEntry.setComment(bArr);
            }
        }
    }

    private static java.lang.String getUnicodeStringIfOriginalMatches(org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField r5, byte[] r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 == 0) goto L_0x0022;
    L_0x0003:
        r1 = new java.util.zip.CRC32;
        r1.<init>();
        r1.update(r6);
        r1 = r1.getValue();
        r3 = r5.getNameCRC32();
        r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));
        if (r6 != 0) goto L_0x0022;
    L_0x0017:
        r6 = org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING;	 Catch:{ IOException -> 0x0022 }
        r5 = r5.getUnicodeName();	 Catch:{ IOException -> 0x0022 }
        r5 = r6.decode(r5);	 Catch:{ IOException -> 0x0022 }
        return r5;
    L_0x0022:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.zip.ZipUtil.getUnicodeStringIfOriginalMatches(org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField, byte[]):java.lang.String");
    }

    static byte[] copy(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        Object obj = new byte[bArr.length];
        System.arraycopy(bArr, 0, obj, 0, obj.length);
        return obj;
    }

    static boolean canHandleEntryData(ZipArchiveEntry zipArchiveEntry) {
        return (!supportsEncryptionOf(zipArchiveEntry) || supportsMethodOf(zipArchiveEntry) == null) ? null : true;
    }

    private static boolean supportsEncryptionOf(ZipArchiveEntry zipArchiveEntry) {
        return zipArchiveEntry.getGeneralPurposeBit().usesEncryption() ^ 1;
    }

    private static boolean supportsMethodOf(ZipArchiveEntry zipArchiveEntry) {
        if (!(zipArchiveEntry.getMethod() == 0 || zipArchiveEntry.getMethod() == ZipMethod.UNSHRINKING.getCode() || zipArchiveEntry.getMethod() == ZipMethod.IMPLODING.getCode())) {
            if (zipArchiveEntry.getMethod() != 8) {
                return null;
            }
        }
        return true;
    }

    static void checkRequestedFeatures(ZipArchiveEntry zipArchiveEntry) throws UnsupportedZipFeatureException {
        if (!supportsEncryptionOf(zipArchiveEntry)) {
            throw new UnsupportedZipFeatureException(Feature.ENCRYPTION, zipArchiveEntry);
        } else if (!supportsMethodOf(zipArchiveEntry)) {
            ZipMethod methodByCode = ZipMethod.getMethodByCode(zipArchiveEntry.getMethod());
            if (methodByCode == null) {
                throw new UnsupportedZipFeatureException(Feature.METHOD, zipArchiveEntry);
            }
            throw new UnsupportedZipFeatureException(methodByCode, zipArchiveEntry);
        }
    }
}
