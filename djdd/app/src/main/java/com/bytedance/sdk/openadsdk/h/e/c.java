package com.bytedance.sdk.openadsdk.h.e;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: NetworkSourceManager.java */
/* loaded from: classes.dex */
public class c {

    /* compiled from: NetworkSourceManager.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f3252a = new c();

        /* renamed from: ًٌٌٍََُِّْٜٕٖٜٜٟٕٖٕٜٙ٘ٚٝٝٓٝٓٛٙٝٛٞٔ٘ٔٚٙ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m2201(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1692369063;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍَُُُُِّّْْْْٜٖٟٜٔٚٗٚ٘ٚٗٓٚٚٙٞٔٞٚٙٚ  reason: not valid java name and contains not printable characters */
        private static String m2202(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25211));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14786));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28776));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static c a() {
        return a.f3252a;
    }

    /* renamed from: ًًٌٌٍٍٍَََََُُِِِِِِّّْٟٜٕٖٜٝٛٝٛٗٝٝٞٞٚٞٙ  reason: not valid java name and contains not printable characters */
    private static int m2199(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1973333904;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًَََََُُِِْْٟٟٕٕٖٟٖٜٜٟٗٞٝٓٚٗٚٛٗٓٝٛٞٔٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2200(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55246));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46306));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25084));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public b b() {
        return new d();
    }
}
