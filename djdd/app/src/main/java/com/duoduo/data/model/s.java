package com.duoduo.data.model;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.h.j;
import d.e.b.h.n;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SongMenu.java */
/* loaded from: classes.dex */
public class s implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3698a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3699b;

    /* renamed from: c  reason: collision with root package name */
    public String f3700c;

    /* renamed from: d  reason: collision with root package name */
    public String f3701d;

    /* renamed from: e  reason: collision with root package name */
    public String f3702e;

    /* renamed from: f  reason: collision with root package name */
    public String f3703f;

    /* renamed from: g  reason: collision with root package name */
    public String f3704g;

    /* renamed from: h  reason: collision with root package name */
    public int f3705h;

    /* renamed from: i  reason: collision with root package name */
    public int f3706i;

    /* renamed from: j  reason: collision with root package name */
    public int f3707j;

    /* renamed from: k  reason: collision with root package name */
    public int f3708k;

    public static String a(int i2, String str, int i3) {
        if (k0.e(str)) {
            return null;
        }
        if (str.startsWith(m2606("Ӏ\u0cce茅ﾏ").intern())) {
            return str;
        }
        if (str.startsWith(m2606("҇").intern())) {
            return a.a() + str;
        }
        return a.a() + String.format(m2606("҇\u0cd3茜ﾘ҇\u0cc9茞ﾑӏೖ茘ﾌӜಕ茒ﾐӞ\u0cdf范\uffd0ҍಊ荂ﾛ҇ಟ茕\uffd0").intern(), Integer.valueOf(i2 % 1000), Integer.valueOf(i3)) + str;
    }

    /* renamed from: ًًًًٌٌٌٍٍٍََِِِِْْٟٜٖٕٕٜٖٕٕٜٜٞٚٝٛٔٓٚٓٚٞٓ  reason: not valid java name and contains not printable characters */
    private static int m2605(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-872341773);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍَِِِِِّّّّْٜٖٟٖٜٞٛٗٛٝٝٓٙٞٓٞٔٝ  reason: not valid java name and contains not printable characters */
    private static String m2606(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1192));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3258));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33649));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String b() {
        if (k0.e(this.f3700c)) {
            return null;
        }
        return a(this.f3707j, this.f3700c, 150);
    }

    public String c() {
        if (k0.e(this.f3700c)) {
            return null;
        }
        return a(this.f3707j, this.f3700c, 80);
    }

    public static List<s> b(JSONObject jSONObject) {
        try {
            List<s> a2 = j.a(jSONObject, m2606("Ӥ\u0cd3茂ﾋ").intern(), n.a());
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

    public String a() {
        if (k0.e(this.f3700c)) {
            return null;
        }
        return a(this.f3707j, this.f3700c, 300);
    }

    public static s a(JSONObject jSONObject) {
        try {
            return n.a().parse(jSONObject.optJSONObject(m2606("ӡ\u0cce茔ﾒ").intern()));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
