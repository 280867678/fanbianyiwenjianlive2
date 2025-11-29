package com.heytap.mcssdk.h;

import com.heytap.mcssdk.n.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
public interface c {
    /* renamed from: ٌٌٍٍٍََََُُُُِّّّّّْٕٜٖٕٜٔٝٞٞٝٗٓٚٙٚٙٚٔٓٗ  reason: not valid java name and contains not printable characters */
    private static int m4361(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1614596924;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌَََُُِِّّّْْٜٟٕٟٕٟٚٚٞٙٓٓٞٝٗٝٞٚٓ٘ٙٗٝ٘  reason: not valid java name and contains not printable characters */
    private static String m4362(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19829));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38474));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64232));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void a(int i2);

    void a(int i2, int i3);

    void a(int i2, String str);

    void a(int i2, List<i> list);

    void b(int i2, int i3);

    void b(int i2, String str);

    void b(int i2, List<i> list);

    void c(int i2, List<i> list);

    void d(int i2, List<i> list);

    void e(int i2, List<i> list);

    void f(int i2, List<i> list);

    void g(int i2, List<i> list);

    void h(int i2, List<i> list);

    void i(int i2, List<i> list);
}
