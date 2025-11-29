package com.duoduo.ui.widgets.nbrecycleView;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IScrollObservableFragment.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: IScrollObservableFragment.java */
    /* renamed from: com.duoduo.ui.widgets.nbrecycleView.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0108a {
        /* renamed from: ًٌٍٍٍََُّّْْْْْٜٟٜٟٟٖٕٙٚ٘ٗٙٙٞٓٚٔٛٗٓٓٚٚٝٞ  reason: not valid java name and contains not printable characters */
        private static String m3829(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11319));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21667));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18583));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍََُُِِّٖٖٟٟٖٝٙٚٓٚٙٚٚ٘ٝٗٝٚ٘ٛٝٚٔٔٔ٘  reason: not valid java name and contains not printable characters */
        private static int m3830(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-350977090);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(a aVar, int i2, int i3, int i4, int i5);
    }

    /* renamed from: ًًٌٌٌٍٍٍٍَََُِِّّّْْٖٟٜٟٙٚٞٞٙٔٚٗ٘ٛٓٝٛٝٓٔ  reason: not valid java name and contains not printable characters */
    private static String m3827(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51969));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50051));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15095));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍََََُّّْْٕٕٜٕٖٟٜٓٓٚٓٗٙٝٙٔٝٞٙٚٚٚٙٝٔ  reason: not valid java name and contains not printable characters */
    private static int m3828(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2133802337);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(int i2);

    void a(AbstractC0108a aVar);

    void b(int i2);
}
