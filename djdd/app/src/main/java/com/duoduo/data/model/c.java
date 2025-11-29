package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.b;
import d.e.b.h.j;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Category.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public int f3605a;

    /* renamed from: b  reason: collision with root package name */
    public String f3606b;

    public c() {
    }

    public static List<c> a(JSONObject jSONObject) {
        return j.a(jSONObject, m2567("ㅽ펅蹖ﾋ").intern(), b.a());
    }

    /* renamed from: ًٌٌٍٍََُُِِّّّْْْْٖٜٕٕٕٟٖٜ٘ٞٝٓٞٗٛٗٝٛ٘ٛٔٛ  reason: not valid java name and contains not printable characters */
    private static String m2567(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12593));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54252));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36389));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍََُِِّّّْٖٜٖٕٟٕٜٟٟٜٕٚٝٛٓٔٝٚٗٙٞٚٔٓ٘٘ٚ٘  reason: not valid java name and contains not printable characters */
    private static int m2568(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1952640415);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public c(int i2, String str) {
        this.f3605a = i2;
        this.f3606b = str;
    }
}
