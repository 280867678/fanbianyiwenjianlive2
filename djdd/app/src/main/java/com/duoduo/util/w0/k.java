package com.duoduo.util.w0;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.i.a;
import d.e.b.i.c;
import d.e.b.i.d;
import d.e.b.i.e;
import org.json.JSONObject;

/* compiled from: RequestPovider.java */
/* loaded from: classes.dex */
public class k {
    public static e<JSONObject, d> a() {
        return new e<>(d.a());
    }

    public static e<JSONObject, a> b() {
        return new e<>(a.a());
    }

    public static e<JSONObject, c> c() {
        return new e<>(c.a());
    }

    public static e<String, e> d() {
        return new e<>(e.a());
    }

    /* renamed from: ًًٌٌٍََُُّْْْٕٕٕٕٟٕٟٕٕٟٙٓٛ٘ٙٚٙٚ٘ٙٔٗٓٙٔٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4179(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1729896123);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَُُُِِّّّٖٟٖٖٜٟٕٖٚٝٔ٘ٝٝٞٛٔٚٚٚٞٝٔٓٞٝٓ  reason: not valid java name and contains not printable characters */
    private static String m4180(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63896));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58125));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2330));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
