package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.j;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Album.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public int f3588a;

    /* renamed from: b  reason: collision with root package name */
    public String f3589b;

    /* renamed from: c  reason: collision with root package name */
    public String f3590c;

    /* renamed from: d  reason: collision with root package name */
    public String f3591d;

    /* renamed from: e  reason: collision with root package name */
    public int f3592e;

    /* renamed from: f  reason: collision with root package name */
    public String f3593f;

    /* renamed from: g  reason: collision with root package name */
    public String f3594g;

    /* renamed from: h  reason: collision with root package name */
    public List<r> f3595h;

    /* renamed from: i  reason: collision with root package name */
    public String f3596i;

    /* renamed from: j  reason: collision with root package name */
    public int f3597j;

    /* renamed from: k  reason: collision with root package name */
    public int f3598k;
    public int l;

    public static List<a> b(JSONObject jSONObject) {
        return j.a(jSONObject, m2563("葰餖뚫ﾋ").intern(), d.e.b.h.a.a());
    }

    /* renamed from: ًًًٌٌٌٍَََُُّْٖٕٟٟٟٜٜٜٗٗٙ٘٘ٔٝٛٓٛٓٙٛ٘ٗ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static String m2563(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33852));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39295));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46808));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََُُِِْٜٖٖٟٟٟٖٜٚ٘ٗٛٛٙٗٗٛٙٗٛٛ٘ٝٗٔٛ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m2564(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1957434748);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return d.e.b.a.a() + m2563("萓餛뚲\uffd0葎餞뚶ﾔ萓").intern() + this.f3591d;
    }

    public static a a(JSONObject jSONObject) {
        try {
            return d.e.b.h.a.a().parse(jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
