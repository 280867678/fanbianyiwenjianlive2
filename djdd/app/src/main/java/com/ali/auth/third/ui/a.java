package com.ali.auth.third.ui;

import com.ali.auth.third.ui.iv.SMSVerificationView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class a {

    /* renamed from: com.ali.auth.third.ui.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0054a {

        /* renamed from: a  reason: collision with root package name */
        public static int f1156a;

        /* renamed from: b  reason: collision with root package name */
        public static SMSVerificationView f1157b;

        /* renamed from: ًًًٍٍٍَََُِِّّّْْْٕٖٖٖٖٗٝٝٗٛٓ٘ٙٝٗٗٓٗٞٞٔ٘  reason: not valid java name and contains not printable characters */
        private static int m420(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 723232143;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌََُِِّْْٖٟٟٟٜٜٜٝٙٙ٘ٚٔٝٞٚٚٛٙٝٗٞٗٓٗٞ  reason: not valid java name and contains not printable characters */
        private static String m421(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55867));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45411));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15957));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: ًًٌٍٍَََِِِْْٟٜٕٕٖٖٕٚٔٔ٘ٙٞٙٚٓٓٚٗٙٞٞٚٝٙٓٛ  reason: not valid java name and contains not printable characters */
    private static String m418(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57840));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28026));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43155));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍَُِِِِّٜٖٖٕٖٖٜٖٟٝٔٞٛٞٚٛٔٗٔٛٚٝٝٗٚ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m419(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2067668544);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
