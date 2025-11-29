package com.duoduo.util.w0;

import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.r0.b;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SignService.java */
/* loaded from: classes.dex */
public class n {
    public static void a(String str, String str2) {
        a.a(m4191("荶踒悘ﾑ荶踞悍ﾉ荌踘悚").intern(), m4191("荶踒悘ﾑ茉蹛悔ﾚ荜蹁").intern() + str + m4191("茉蹛悌ﾖ荂踕惂").intern() + str2);
        if (!k0.e(str) && !k0.e(str2)) {
            f0.b(str, str2);
        }
    }

    public static String b(String str) {
        if (b.c().d(m4191("荭踯悫ﾯ荺踿悾ﾻ荤").intern(), str)) {
            return f0.b(str);
        }
        return null;
    }

    /* renamed from: ًًًٌََُُِّْْْٕٟٟٜٖٟٖٖٕٟ٘ٓٛٞٚٙٓٗٔٞٚٝٗٙٙٚٝ  reason: not valid java name and contains not printable characters */
    private static String m4191(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33573));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36475));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24831));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍَََََُُُُِِِّْْٜٜٟٟٜٟٜٞٓٛٙ٘٘ٛٝٓٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4192(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2001634674;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(String str) {
        if (!k0.e(str)) {
            f0.a(str);
        }
    }
}
