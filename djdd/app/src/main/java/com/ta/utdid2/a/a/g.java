package com.ta.utdid2.a.a;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f6067a = Pattern.compile(m5180("露㩲\uf574\ufff2霐㩴\uf554ￔ").intern());

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m5181a(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: ًًًًٌٌٍَُِِْْْْْٟٖٜٕٕٜٜٖٖ٘ٗٓٙٙٛٛٓٝٝ٘ٛٙٔ٘  reason: not valid java name and contains not printable characters */
    private static int m5179(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-513836659);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍٍَََُُُّّْْٖٜٟٖٖٟٕٞٔٓٔٓٙٞٓٝٗٚٝٚٗٓ  reason: not valid java name and contains not printable characters */
    private static String m5180(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38682));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14889));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62845));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static int a(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i2 = 0;
        for (char c2 : str.toCharArray()) {
            i2 = (i2 * 31) + c2;
        }
        return i2;
    }
}
