package com.bytedance.embedapplog.util;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTEncryptUtils {
    static {
        try {
            System.loadLibrary(m693("屬皒芊ﾺ屵皟芍ﾛ屝皓芋ﾍ屡皍芜").intern());
        } catch (UnsatisfiedLinkError e2) {
            h.a(e2);
        }
    }

    public static byte[] a(byte[] bArr, int i2) {
        try {
            return ttEncrypt(bArr, i2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] b(byte[] bArr, int i2) {
        try {
            return ttDecrypt(bArr, i2);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static native byte[] ttDecrypt(byte[] bArr, int i2);

    private static native byte[] ttEncrypt(byte[] bArr, int i2);

    /* renamed from: ًًًًٌََُُِِِِٖٖٜٟٟٜٕٕٙٝٔٗٓٓٙٔٓٔٝٙٝٞٞٗٛٛٗ  reason: not valid java name and contains not printable characters */
    private static String m693(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23576));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30461));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33512));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَُُِِِّْْْْٟٟٟٟٟٖٟٟٙٞٚٔٓٝٓٚٝٓ٘٘ٛٝٚٗ  reason: not valid java name and contains not printable characters */
    private static int m694(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 854920621;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
