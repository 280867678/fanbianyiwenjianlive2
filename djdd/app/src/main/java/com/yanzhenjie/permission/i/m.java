package com.yanzhenjie.permission.i;

import android.database.Cursor;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PermissionTest.java */
/* loaded from: classes.dex */
interface m {

    /* compiled from: PermissionTest.java */
    /* loaded from: classes.dex */
    public static class a {
        public static void a(Cursor cursor) {
            if (cursor.getCount() > 0) {
                cursor.moveToFirst();
                int type = cursor.getType(0);
                if (type != 0 && type != 4) {
                    cursor.getString(0);
                }
            }
        }

        /* renamed from: ًٌٍٍٍٍَََُُِِِْٜٟٖٕٕٖٝٔٚٛٝٛٛ٘ٓٝٓٗٝٗٛٓٞٞٔ  reason: not valid java name and contains not printable characters */
        private static String m5450(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42601));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43171));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11135));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍُُِّّْْٖٖٜٜٜٟٕٖٖٚٝٔٞٛٚٛٗٝٚٓٗٛٛٛٗٚٗ  reason: not valid java name and contains not printable characters */
        private static int m5451(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 716113235;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* renamed from: ًًًًٍٍَُُُِْْْٟٟٖٕٜٕٜٔٙٓٙٙٝٝٞٙ٘٘ٗٝٙٔٛٔٔٝ  reason: not valid java name and contains not printable characters */
    private static String m5448(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30973));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57572));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29957));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَََََُُُِّٜٖٖٟٟٕٜٙٔٔٗٙٞٛٔٞٚٝ٘ٓٛٞٗٗٞ  reason: not valid java name and contains not printable characters */
    private static int m5449(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1057371053;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    boolean test() throws Throwable;
}
