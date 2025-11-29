package com.ta.utdid2.b.a;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public interface b {

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٌٍََََُُُّّّّّْْٟٕٕٕٕٕٕٞٔٚٗٚٝٙٙ٘ٗٔٚ  reason: not valid java name and contains not printable characters */
        private static int m5188(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 962854443;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍََِِّّٟٕٖٖٜٛٙٙٙٛٙٚٙٓٗٛٓٓٗٔٝٛٛٝٚٞٔٝٓ  reason: not valid java name and contains not printable characters */
        private static String m5189(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1198));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14626));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1884));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        a a(String str);

        a a(String str, float f2);

        a a(String str, int i2);

        a a(String str, long j2);

        a a(String str, String str2);

        a a(String str, boolean z);

        a b();

        boolean commit();
    }

    /* renamed from: com.ta.utdid2.b.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0151b {
        /* renamed from: ًٌٍٍَََُِِِّْٖٟٟٖٜٜٜ٘ٗٝٓٙٞٚٚٙٓٝٔٓٝٓ٘ٗٙٔٓ  reason: not valid java name and contains not printable characters */
        private static int m5190(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-733806402);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍََِِّّّْْْٖٖٖٕٟٕٞٗٙٙٔٔٙٝٚ٘ٔٓٝٝٝٔ٘ٝٔ  reason: not valid java name and contains not printable characters */
        private static String m5191(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29573));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12596));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39020));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(b bVar, String str);
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍٍََُِِّّْٟٕٖٖٜٖٟٟ٘ٓٝٞٗٞٔٔٙٚٙٛٞ  reason: not valid java name and contains not printable characters */
    private static String m5186(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31580));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6649));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46350));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍَََُِِِِِّّٖٕٟٕٜٜٖٖٜٖٗٓ٘ٞٚٚٓ٘ٙ٘ٞٚٙٓ  reason: not valid java name and contains not printable characters */
    private static int m5187(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 925572786;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    a a();

    boolean b();

    Map<String, ?> getAll();

    long getLong(String str, long j2);

    String getString(String str, String str2);
}
