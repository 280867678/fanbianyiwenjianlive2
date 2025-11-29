package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.j;
import d.e.b.h.m;
import d.e.b.h.o;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Rank.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public int f3667a;

    /* renamed from: b  reason: collision with root package name */
    public String f3668b;

    /* renamed from: c  reason: collision with root package name */
    public String f3669c;

    /* renamed from: d  reason: collision with root package name */
    public String f3670d;

    /* renamed from: e  reason: collision with root package name */
    public String f3671e;

    /* renamed from: f  reason: collision with root package name */
    public List<r> f3672f;

    /* renamed from: g  reason: collision with root package name */
    public String f3673g;

    /* renamed from: h  reason: collision with root package name */
    public int f3674h;

    public static List<p> b(JSONObject jSONObject) {
        return j.a(jSONObject, m2593("㈂櫾溕ﾋ").intern(), m.a());
    }

    public static List<r> c(JSONObject jSONObject) {
        return j.a(jSONObject, m2593("㈂櫾溕ﾋ").intern(), o.Network);
    }

    /* renamed from: ًًٌٌٍٍٍََُُُُِّّْْٜٜٟٕٕٜٖٜٜٝٗٙٗٙٗٝٚٔٞٓٞٝ  reason: not valid java name and contains not printable characters */
    private static String m2593(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12878));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27287));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28390));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٌٍٍُِِِِّّْْْٕٜٟٟٓ٘ٚ٘ٛ٘ٝٚ٘ٛ٘ٗٝٝ٘ٛٗٝٗ  reason: not valid java name and contains not printable characters */
    private static int m2594(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-307319740);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        int i2 = this.f3674h;
        if (i2 < 10000) {
            return "" + this.f3674h;
        } else if (i2 > 100000000) {
            return (this.f3674h / 100000000) + m2593("糱").intern();
        } else {
            return (this.f3674h / 10000) + m2593("籉").intern();
        }
    }

    public static p a(JSONObject jSONObject) {
        try {
            return m.a().parse(jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
