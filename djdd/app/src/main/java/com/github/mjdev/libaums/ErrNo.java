package com.github.mjdev.libaums;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class ErrNo {

    /* renamed from: a  reason: collision with root package name */
    private static String f5133a = "ErrNo";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5134b = true;

    static {
        try {
            System.loadLibrary(m4208("焆辳욓ﾑ焌迬욍ﾖ焁").intern());
        } catch (UnsatisfiedLinkError e2) {
            f5134b = false;
            Log.e(f5133a, m4208("焀辮요ﾓ焇迡욏ﾐ焗迡욍ﾐ焂辥웁ﾚ焑辳욏ﾐ煎辭욈ﾝ").intern(), e2);
        }
    }

    public static int a() {
        if (f5134b) {
            return getErrnoNative();
        }
        return 1337;
    }

    public static String b() {
        return f5134b ? getErrstrNative() : m4208("焆辳욓ﾑ焌迬욍ﾖ焁迡욂ﾐ焖辭욅\uffdf焍辮욕\uffdf焁辤웁ﾓ焌辠욅ﾚ焇迠").intern();
    }

    public static native int getErrnoNative();

    public static native String getErrstrNative();

    /* renamed from: ًٍٍَُِّّّْْٟٜٟٜٕٕٕٖٓ٘ٝٞٞٗٙٙٔٔٙ٘ٔٝٓٞ٘ٙٙٞٞ  reason: not valid java name and contains not printable characters */
    private static int m4207(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 763069610;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٌٌٍَُُِِّّّّْٕٕٟٕٛٔٓٔٞٓٞ٘ٓٚٙٗٛٗٗٗ  reason: not valid java name and contains not printable characters */
    private static String m4208(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29027));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36801));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50913));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
