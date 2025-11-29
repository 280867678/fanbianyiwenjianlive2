package com.pgl.sys.ces;

import android.content.Context;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.c.b;
import com.pgl.sys.ces.out.ISdkLite;
import d.i.a.b.f;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f5558a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static long f5559b = 3600;

    /* renamed from: c  reason: collision with root package name */
    public static long f5560c;

    public static synchronized void a(Context context) {
        synchronized (d.class) {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            if (currentTimeMillis - f5560c >= f5559b) {
                int i2 = 0;
                b.f5538h = false;
                f5558a = 0;
                f5560c = currentTimeMillis;
                while (i2 < 3) {
                    if (!b.f5538h && f5558a < 3) {
                        b(context);
                        f5558a++;
                    }
                    i2++;
                    f.a(i2 * c.TRANSFER_TIMEOUT);
                    if (b.f5538h) {
                        break;
                    }
                }
            }
        }
    }

    private static void b(Context context) {
        new b(context, b.d()).a(2, 2, null);
    }

    /* renamed from: ًًًٌٍٍٍٍٍََُّْٜٜٕٖٕٖٟٟٛٙٙٛٛٗٗٚٞٙٔٞٓٗٙٗٛٝ  reason: not valid java name and contains not printable characters */
    private static int m4613(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1826493872;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍََََََُُِِِّّّّّْٟٕٜٜٛٚٙٛٛٚ٘ٙٝٚٛٞٗٙٔ٘  reason: not valid java name and contains not printable characters */
    private static String m4614(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34645));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4131));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
