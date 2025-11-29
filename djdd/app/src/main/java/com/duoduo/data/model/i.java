package com.duoduo.data.model;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.h.h;
import d.e.b.h.j;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: Goods.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public int f3642a;

    /* renamed from: b  reason: collision with root package name */
    public String f3643b;

    /* renamed from: c  reason: collision with root package name */
    public int f3644c;

    /* renamed from: d  reason: collision with root package name */
    public int f3645d;

    /* renamed from: e  reason: collision with root package name */
    public int f3646e;

    /* renamed from: f  reason: collision with root package name */
    public int f3647f;

    /* renamed from: g  reason: collision with root package name */
    public int f3648g;

    /* renamed from: h  reason: collision with root package name */
    public int f3649h;

    /* renamed from: i  reason: collision with root package name */
    public String f3650i;

    /* renamed from: j  reason: collision with root package name */
    public String f3651j;

    /* renamed from: k  reason: collision with root package name */
    public String f3652k;
    public String l;
    public String m;
    public int n;

    /* renamed from: ًًٌٌٍََُُُِّّٕٖٟٟٕٖٜٜٜٟٓ٘٘ٛٓٙٚٚٙٔ٘ٞٓٚٗٙٛ  reason: not valid java name and contains not printable characters */
    private static String m2579(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49243));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1473));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9267));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََُِِِِِّّّّْْْْٕٟٜٜٟٔٚٚٝٝٔٞ٘٘ٙٞٗٔٞٝ  reason: not valid java name and contains not printable characters */
    private static int m2580(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1672699396;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a(int i2) {
        return a(this.l, i2);
    }

    public static String a(String str, int i2) {
        String intern = m2579("쁴״␃\uffd0").intern();
        String intern2 = m2579("쁴").intern();
        if (str != null && str.startsWith(m2579("쀳ֵ⑇ﾏ").intern())) {
            return k0.c(str, intern, intern2 + i2 + intern2);
        } else if (str == null || !str.startsWith(intern2)) {
            return a.a() + String.format(Locale.CHINA, m2579("쁴֨\u245eﾘ쁴֦\u245aﾙ쀯\u05ee␖ﾛ쁴").intern(), Integer.valueOf(i2)) + str;
        } else {
            return a.a() + k0.c(str, intern, intern2 + i2 + intern2);
        }
    }

    public static List<i> a(JSONObject jSONObject) {
        return j.a(jSONObject, m2579("쀗֨⑀ﾋ").intern(), h.a());
    }
}
