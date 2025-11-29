package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.h.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
interface f extends g {
    /* renamed from: ًٌٍَََُُُّٖٖٕٟٜٖٜٖٙٙٓٓٔٚٓٚٔٓٗٗٔٛٔٛٚٙٗٔٙٛ  reason: not valid java name and contains not printable characters */
    private static int m4353(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-389875082);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍٍَُُُْْٜٜٟٕٖٜٟٕٟٖٙٗٚٚٓٗٝٛٓٗٔ٘ٗٙٔٗٚٞٝ  reason: not valid java name and contains not printable characters */
    private static String m4354(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20819));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39073));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50748));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void a();

    @Deprecated
    void a(int i2);

    void a(Context context, String str, String str2, c cVar);

    void a(String str);

    @Deprecated
    void a(List<String> list);

    void a(List<Integer> list, int i2, int i3, int i4, int i5);

    void b();

    @Deprecated
    void b(String str);

    void b(List<String> list);

    @Deprecated
    void c();

    void c(String str);

    void c(List<String> list);

    void d();

    void d(List<String> list);

    void e();

    @Deprecated
    void e(List<String> list);

    void f();

    @Deprecated
    void f(List<String> list);

    String g();

    void h();

    void i();

    void j();

    @Deprecated
    void k();

    void l();

    void m();
}
