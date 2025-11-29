package com.jg.bh;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public class BH {
    public static final String AUTO = "8";
    public static final String BASE_STATION = "6";
    public static final String BH_TAG = "1";
    public static final String REASON_LOCATION = "7";
    public static boolean isGmain = false;
    public static Context CONTEXT = null;

    public static native String getMsg(Context context);

    public static native String getMsg(Context context, String str);

    public static native void install(Context context);

    public static native void mark2(String str, double d2, double d3);

    public static native String mark3();

    public static native String mark4();

    public static native void mark5();

    public static native boolean mark6(Context context);

    public static native String mark7(Context context);

    public static native void update();

    public static native void updateConfig(Context context, String str);

    /* renamed from: ًٌََُُُُُُُِّّّّْٖٜٕٜٖٟٖٕٖٕٚٙٗٓ٘٘٘ٚٙٝٞٓٞ  reason: not valid java name and contains not printable characters */
    private static String m4409(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52619));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49248));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31955));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍََُُِِّْْْْٟٟٕٝٔٓٚٔٝٓٗٙٗٙٔ٘ٞٗ٘ٔ٘ٚٝ  reason: not valid java name and contains not printable characters */
    private static int m4410(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2068492074;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static {
        StubApp.interface11(11114);
    }
}
