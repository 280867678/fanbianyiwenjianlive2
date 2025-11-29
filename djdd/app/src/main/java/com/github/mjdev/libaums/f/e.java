package com.github.mjdev.libaums.f;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PartitionTypes.java */
/* loaded from: classes.dex */
public class e {
    public static final int APPLE_HFS_HFS_PLUS = 4;
    public static final int FAT12 = 0;
    public static final int FAT16 = 1;
    public static final int FAT32 = 2;
    public static final int ISO9660 = 5;
    public static final int LINUX_EXT = 3;
    public static final int NTFS_EXFAT = 6;
    public static final int UNKNOWN = -1;

    /* renamed from: ًًًٌٍٍٍَََُُّّْٟٟٖٟٚٚ٘ٝ٘ٔٝٔٞٓٗٛٙٚٗٚٚٔٚٞٗ  reason: not valid java name and contains not printable characters */
    private static String m4301(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32852));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2857));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18047));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍٍَُِِّّّْٟٟٟٖٟٔٙٚٚٞٞٗٔٙٗٚٝٛٚٚٛٝٓٛٗ  reason: not valid java name and contains not printable characters */
    private static int m4302(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1346102019;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
