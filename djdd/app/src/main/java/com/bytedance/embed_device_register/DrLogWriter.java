package com.bytedance.embed_device_register;

import android.util.Log;
import androidx.annotation.Nullable;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
interface DrLogWriter {

    /* loaded from: classes.dex */
    public static class a implements DrLogWriter {
        /* renamed from: ًًًًًٌٌٍٍََُُِِّْٕٕٜٟٖٕٟٟٗ٘ٝٝٙٓ٘ٓٛٔ٘ٝٙٓٚ  reason: not valid java name and contains not printable characters */
        private static int m527(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1854940326;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍَََُُّّّْْٜٖٟٖٕٚٙٔٓٗٓٔٓ٘ٓٓٙٞٔٙٚ٘ٞ٘  reason: not valid java name and contains not printable characters */
        private static String m528(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 409));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52325));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45237));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.embed_device_register.DrLogWriter
        public void logD(String str, String str2, Throwable th) {
            Log.d(str, str2, th);
        }

        @Override // com.bytedance.embed_device_register.DrLogWriter
        public void logE(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }

        @Override // com.bytedance.embed_device_register.DrLogWriter
        public void logI(String str, String str2, Throwable th) {
            Log.i(str, str2, th);
        }

        @Override // com.bytedance.embed_device_register.DrLogWriter
        public void logV(String str, String str2, Throwable th) {
            Log.v(str, str2, th);
        }

        @Override // com.bytedance.embed_device_register.DrLogWriter
        public void logW(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }
    }

    /* renamed from: ًًٌٌٍَُِّّْٕٜٜٜٟٜٔٞٞٚٚٛٞٝ٘ٝ٘ٛٔٞٝٝٔٞٙٚٝٞ٘  reason: not valid java name and contains not printable characters */
    private static String m525(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62434));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44560));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18995));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَُُُُُِّْٟٟٖٛٝٞٝٛٚٙٝٙٔٔٓٚٗٝٚٗٞٚٞٝٗٝ  reason: not valid java name and contains not printable characters */
    private static int m526(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-454283712);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void logD(String str, String str2, @Nullable Throwable th);

    void logE(String str, String str2, @Nullable Throwable th);

    void logI(String str, String str2, @Nullable Throwable th);

    void logV(String str, String str2, @Nullable Throwable th);

    void logW(String str, String str2, @Nullable Throwable th);
}
