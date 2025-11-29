package com.bytedance.embedapplog.util;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1488a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1489b;

    public static void a(String str, Throwable th) {
        if (f1489b) {
            Log.d(m711("佛㏡柤ﾳ你㏣").intern(), str, th);
        }
    }

    public static void b(String str, Throwable th) {
        Log.w(m711("佛㏡柤ﾳ你㏣").intern(), str, th);
    }

    public static void c(String str, Throwable th) {
        Log.e(m711("佛㏡柤ﾳ你㏣").intern(), str, th);
    }

    public static void d(String str, Throwable th) {
        Log.i(m711("佛㏡柤ﾳ你㏣").intern(), str, th);
    }

    /* renamed from: ًٌٌٍٍٍَُِِِّْْٖٜٖٜٜٕٟٟٜٙٙ٘ٔٗٔٛٚٔٛٛٙٗٞٓٓٙ  reason: not valid java name and contains not printable characters */
    private static String m711(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20239));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13188));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26501));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََََََُُُِِِِِّّْٜٕٕٕٜٟٓ٘ٙٝٗٝٚٓٛٝٚٔ٘  reason: not valid java name and contains not printable characters */
    private static int m712(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1295291232;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(Throwable th) {
        Log.e(m711("佛㏡柤ﾳ你㏣").intern(), m711("佚㎤柖ﾷ低㏈柉\uffdf佁㏋柑\uffdf佟㏅柖ﾬ伮").intern(), th);
    }
}
