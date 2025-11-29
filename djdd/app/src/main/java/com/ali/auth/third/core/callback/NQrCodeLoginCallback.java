package com.ali.auth.third.core.callback;

import android.graphics.Bitmap;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface NQrCodeLoginCallback extends LoginCallback {

    /* loaded from: classes.dex */
    public interface NQrCodeLoginController {
        /* renamed from: ًًًًًٌٍُِِِّّْْْْٜٕٖٟٕٛٚ٘ٚٔٛٞٗٗٙٛٙٛٓٚٙٙٙ  reason: not valid java name and contains not printable characters */
        private static String m22(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42049));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62004));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 44307));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌَُُُِِِِّّْْْٟٖٟٖٜٟٕٜٔ٘ٞٛٓٚٔٗٛٝٞٚٙٞٝٚٗ  reason: not valid java name and contains not printable characters */
        private static int m23(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 925142090;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void cancle();
    }

    /* renamed from: ًًٌٍَََََُِّْْْٕٕٖٕٟٜٕٕٖٟٔٙٓٙ٘ٚٛٙٗٗٞ٘ٙٙ٘  reason: not valid java name and contains not printable characters */
    private static int m20(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-875880246);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌََُُُّّْْٕٟٖٕٖٟٙٚٚ٘ٗٔٛٗٔٛٚٞٞٝٙٗٛٙ٘  reason: not valid java name and contains not printable characters */
    private static String m21(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48990));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10083));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10114));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onQrImageLoaded(String str, Bitmap bitmap, NQrCodeLoginController nQrCodeLoginController);

    void onQrImageStatusChanged(String str, int i2);
}
