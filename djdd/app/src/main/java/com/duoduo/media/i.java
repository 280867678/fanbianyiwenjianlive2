package com.duoduo.media;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PlayError.java */
/* loaded from: classes.dex */
public enum i {
    RETRY_FAILED,
    MEDIA_PLAYER_ERROR,
    SDCARD_ERROR,
    NOT_ENOUGH_SPACE,
    FILE_NOT_FOUND,
    DOWNLOAD_FILE_NOT_FOUND,
    MEDIA_TYPE_NOT_SUPPORTED,
    NETWORK_UNAVAILABLE,
    UNKNOWN_FILE_LENGTH,
    PROTOCOL_ERROR,
    OPEN_CONNECTION_ERROR,
    DOWNLOAD_WEB_ERROR,
    FILE_IO_ERROR,
    DOWNLOAD_IO_ERROR,
    GET_NET_STREAM_ERROR,
    PARAM_ERROR,
    NO_SDCARD_PERMISSION;

    /* renamed from: ًًًًًٌٌٍٍََََُِِّّْٕٖٟٖٖٟٜٓٔٗٝٔٙٛٞٞٛٝٞٓٔ  reason: not valid java name and contains not printable characters */
    private static String m2957(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49888));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27549));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40100));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌَََُُِِّّّّّٜٕٕٜٟٚٝٞ٘ٚٓٚ٘٘٘ٔٞٛٙٛٝٝٔٝٗٗ  reason: not valid java name and contains not printable characters */
    private static int m2958(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 86025002;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
