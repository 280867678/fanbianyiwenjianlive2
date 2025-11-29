package com.bytedance.embedapplog.util;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f1485a;

    /* renamed from: b  reason: collision with root package name */
    private static long f1486b;

    /* renamed from: c  reason: collision with root package name */
    private static long f1487c;

    public static long a() {
        return System.currentTimeMillis() / t.T_MS_DAY;
    }

    public static void b() {
        f1486b++;
        h.a(m709("䔣见쯟ﾹ䔣觌쯗ﾚ䔦触쯔ﾊ䔬觑쮛").intern() + f1486b, null);
    }

    public static boolean c() {
        h.a(m709("䔡规쯕ﾬ䔣觓쯞\uffdf").intern() + f1485a, null);
        return f1485a;
    }

    public static boolean d() {
        boolean z = f1486b < 3 && a() != f1487c && f1485a;
        h.a(m709("䔡规쯕ﾬ䔧觋쯟\uffdf").intern() + z, null);
        return z;
    }

    public static void e() {
        f1487c = a();
        h.a(m709("䔱觀쯏ﾬ䔧觋쯟ﾹ䔫觋쯒ﾌ䔪觀쯟\uffdf").intern() + f1487c, null);
    }

    /* renamed from: ًٌٌٍََََِِِّّّّْْْٖٜٟٜٟٖٖٟٗ٘٘ٗٚ٘ٗٙٗٗٓٝٝٓ  reason: not valid java name and contains not printable characters */
    private static String m709(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17730));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35237));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52155));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍَََُُُِِّّّّْْْْٟٕٜٙٓٚٙٛ٘ٞٓٚٙٓ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m710(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1267523008;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(boolean z) {
        f1485a = z;
    }
}
