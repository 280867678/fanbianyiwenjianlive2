package com.jg.ce;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public class Interface2 {
    public static native int interface1();

    public static native int interface1(Context context);

    public static native int interface10(Context context);

    public static native int interface11(Context context);

    public static native int interface12(Context context);

    public static native int interface13(Context context);

    public static native int interface14(Context context);

    public static native int interface15(Context context);

    public static native int interface16(Context context);

    public static native int interface2();

    public static native int interface2(Context context);

    public static native int interface3();

    public static native int interface3(Context context);

    public static native int interface4();

    public static native int interface4(Context context);

    public static native int interface5();

    public static native int interface5(Context context);

    public static native int interface6();

    public static native int interface6(Context context);

    public static native int interface7(Context context);

    public static native String interface8(Context context);

    public static native void interface88(Context context, boolean z);

    public static native int interface9(Context context);

    public static native boolean interface99(Context context);

    public static native int interfacel1(Context context);

    public static native int interfacel2(Context context);

    public static native int interfacel3(Context context);

    public static native int interfacel4(Context context);

    public static native int interfacel5(Context context);

    public static native int interfaec10();

    public static native int interfaec4();

    public static native int interfaec5();

    public static native int interfaec6();

    public static native int interfaec7();

    public static native int interfaec8();

    public static native int interfaec9();

    /* renamed from: ًٌٌُُِِِّّْْٕٖٜٜٟٜٜٖٛٚٝٓٞٙٛٗٛٞٙٝٗٙٚٝ٘٘ٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4457(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59044));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5569));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16572));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍٍِِِِّْٟٟٕٟٖٟٕٟٟٖٕٕٚٞ٘ٙٚٛٙٚٝٞٔ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m4458(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-848827922);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static {
        try {
            StubApp.interface11(11138);
            System.loadLibrary(m4457("\ue6ceᖦ䃞ﾺ\ue6e7").intern());
        } catch (Throwable th) {
        }
    }
}
