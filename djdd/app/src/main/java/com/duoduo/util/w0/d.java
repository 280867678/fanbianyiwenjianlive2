package com.duoduo.util.w0;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: HttpRequestListener.java */
/* loaded from: classes.dex */
public interface d<T> {

    /* compiled from: HttpRequestListener.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        /* renamed from: ًًًٌٌٍٍَََُِّّٜٖٜٕٕٕٟٟٟٜٜٚٚٝٓٞٔٚٓٛٗٞٓٛٙ٘  reason: not valid java name and contains not printable characters */
        private static String m4145(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20465));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26540));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34015));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََََُُُُِِِِِّّْٜٟٟٜٖٜٜٕٜٜٓٝٗٙٝٗٙٝٗ  reason: not valid java name and contains not printable characters */
        private static int m4146(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1422730523;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(T t);
    }

    /* compiled from: HttpRequestListener.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًٌٌٍََََُُُّّّّْْْٜٟٜٟٛٙٓٙٚٙ٘ٔٛٛٚ٘ٛٚٔٞٝ  reason: not valid java name and contains not printable characters */
        private static String m4147(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22782));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62159));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20328));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَََِِّّْْْْٜٜٖٟٖٟٖٟٛٓ٘ٞٝٞٙ٘ٞٛٔ٘ٞٔ٘  reason: not valid java name and contains not printable characters */
        private static int m4148(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1453724730;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onError();
    }

    /* compiled from: HttpRequestListener.java */
    /* loaded from: classes.dex */
    public interface c<T> {
        /* renamed from: ًًًًٍٍِِِِّّّّْٖٟٖٟٜ٘ٛ٘ٗٙٝٛٝٛٙٛ٘ٔٙ٘ٚٓٚٛٓ  reason: not valid java name and contains not printable characters */
        private static String m4149(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8074));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11322));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36187));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌُِِِّْْٟٟٕٕٕٟٟٟٖٜٕٛٓٙٚٗٔٗٚٓٛٗٞ٘ٛٝٔٚٚ  reason: not valid java name and contains not printable characters */
        private static int m4150(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-995080613);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(T t);
    }

    /* renamed from: ًٌٌٌٍٍََِِِِْْٟٖٟٖٟٜٜٕٖٗٚٛٔٚٝٝٗ٘ٞٞ٘ٓٛٞ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4143(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1178668882);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍٍَِِِِّْٜٜٕٟٖٟٚٞ٘ٓٚ٘ٚ٘ٚٞٙٛٗٛٗ٘ٝٗٙٝٛ  reason: not valid java name and contains not printable characters */
    private static String m4144(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63523));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47746));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
