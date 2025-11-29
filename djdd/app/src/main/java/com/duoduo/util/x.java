package com.duoduo.util;

import com.duoduo.util.t0.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ListUtils.java */
/* loaded from: classes.dex */
public class x {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> T a(java.util.List<T> r3, com.duoduo.util.t0.c<T> r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L_0x0021
            int r1 = r3.size()
            if (r1 != 0) goto L_0x000a
            goto L_0x0021
        L_0x000a:
            java.util.Iterator r3 = r3.iterator()
        L_0x000e:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L_0x0021
            java.lang.Object r1 = r3.next()
            if (r4 == 0) goto L_0x0020
            boolean r2 = r4.a(r1)
            if (r2 == 0) goto L_0x000e
        L_0x0020:
            return r1
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.x.a(java.util.List, com.duoduo.util.t0.c):java.lang.Object");
    }

    public static <T> int b(List<T> list, c<T> cVar) {
        if (!(list == null || list.size() == 0)) {
            int i2 = 0;
            for (T t : list) {
                if (cVar == null || cVar.a(t)) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    /* renamed from: ًًٌٌٌٌٍٍٍٍٍََِّْْْٟٟٖٟٕٟٖٟٟٕٜٔٓٞٓٙٚٓٗ٘٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m4195(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36099));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31030));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌََُُُِِِّْْْٖٖٖٟٕٖٟٟٜٜٟٞ٘ٝٚٚٝٓٔٗٞٝٙٝ٘  reason: not valid java name and contains not printable characters */
    private static int m4196(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1216760190;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static <T> List<T> a(List<T> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        return arrayList;
    }
}
