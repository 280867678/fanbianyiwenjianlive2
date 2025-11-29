package com.jg.ce;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public class Interface {
    static {
        StubApp.interface11(11139);
    }

    public static native int interface1(Context context);

    public static native int interface2(Context context);

    public static native int interface3(Context context);

    public static native int interface4(Context context);

    public static native int interface5(Context context);

    public static native int interface6(Context context);

    public static native int interface7(Context context);

    public static native String interface8(Context context);

    public static native int interfacel1(Context context);

    public static native int interfacel2(Context context);

    public static native int interfacel3(Context context);

    public static native int interfacel4(Context context);

    public static native int interfacel5(Context context);

    public static native int interfaec10();

    public static native int interfaec5();

    public static native int interfaec6();

    public static native int interfaec7();

    public static native int interfaec8();

    public static native int interfaec9();

    public static native int intreface16(String str);

    public static native int intreface17(String str);

    public static native int intreface18(String str);

    public static native int intreface19(String str);

    public static native int intreface20(String str);

    /* renamed from: ٌٌٌٍٍٍَََُُُُِِّْٕٜٕٜٕٟٙٗٓٗٞٞٗٝٝٙٙٝٛٞٛٚٔ  reason: not valid java name and contains not printable characters */
    private static String m4455(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59272));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52839));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48103));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍُُُِِّّٕٕٕٖٕٜٕٟٟٖٟٜٕٕٙٗٗٚٞ٘ٚ٘ٔٗٛ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m4456(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1052311182);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
