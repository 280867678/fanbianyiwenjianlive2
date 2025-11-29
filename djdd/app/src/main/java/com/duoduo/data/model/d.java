package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.c;
import d.e.b.h.j;
import d.e.b.h.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Channel.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f3607a;

    /* renamed from: b  reason: collision with root package name */
    public String f3608b;

    /* renamed from: c  reason: collision with root package name */
    public String f3609c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3610d;

    /* renamed from: e  reason: collision with root package name */
    public String f3611e;

    public d() {
    }

    public static List<d> a(JSONObject jSONObject) {
        return j.a(jSONObject, m2570("䰼蹤㏘ﾋ").intern(), c.a());
    }

    public static List<r> b(JSONObject jSONObject) {
        try {
            List<r> a2 = j.a(jSONObject, m2570("䰼蹤㏘ﾋ").intern(), o.Network);
            if (a2 == null) {
                return null;
            }
            if (a2.size() > 0) {
                return a2;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ٌٌٍٍٍٍَََُُُِِِّّْْٕٜٟٕٟٟٜٓٛٞٗٞٙٛ٘ٝٙٝٔٛٞ  reason: not valid java name and contains not printable characters */
    private static int m2569(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1619939622;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٌٍَُِِِِِّّّّْْْْْٜٖٕٕٕٕٜٚٙٛٝٚٝٗٔٝ  reason: not valid java name and contains not printable characters */
    private static String m2570(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19568));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36365));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13227));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String toString() {
        return this.f3608b;
    }

    public d(int i2, String str) {
        this.f3607a = i2;
        this.f3608b = str;
    }
}
