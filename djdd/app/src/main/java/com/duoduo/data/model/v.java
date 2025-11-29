package com.duoduo.data.model;

import com.duoduo.util.d;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.h.j;
import d.e.b.h.q;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: User.java */
/* loaded from: classes.dex */
public class v {
    public int A;
    public int B;
    public boolean C;
    public String D;
    public int E;
    public String F;
    public int G;
    public int H;
    public int I;

    /* renamed from: a  reason: collision with root package name */
    public int f3717a;

    /* renamed from: b  reason: collision with root package name */
    public String f3718b;

    /* renamed from: c  reason: collision with root package name */
    public String f3719c;

    /* renamed from: d  reason: collision with root package name */
    public String f3720d;

    /* renamed from: e  reason: collision with root package name */
    public int f3721e;

    /* renamed from: f  reason: collision with root package name */
    public int f3722f;

    /* renamed from: g  reason: collision with root package name */
    public String f3723g;

    /* renamed from: h  reason: collision with root package name */
    public String f3724h;

    /* renamed from: i  reason: collision with root package name */
    public int f3725i;

    /* renamed from: j  reason: collision with root package name */
    public int f3726j;

    /* renamed from: k  reason: collision with root package name */
    public int f3727k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public String q;
    public String r;
    public String s;
    public int t;
    public int u;
    public int v;
    public String w;
    public int x;
    public int y;
    public int z;

    public static String a(int i2, String str, int i3) {
        if (k0.e(str)) {
            return null;
        }
        if (str.startsWith(m2611("諅瘽횳ﾏ").intern())) {
            return str;
        }
        if (str.startsWith(m2611("誂").intern())) {
            return a.a() + str;
        }
        return a.a() + String.format(m2611("誂瘭횭\uffd0諘瘺횢ﾍ誂癬훷ￌ諉癦훢ﾛ誂").intern(), Integer.valueOf(i2 % 1000), Integer.valueOf(i3)) + str;
    }

    /* renamed from: ًًٌٍَُُُِِِِّّّْْٕٕٕٕٞٔٞٙٞٙٚٝٚ٘٘ٗٞٓٓٝٗٞ٘  reason: not valid java name and contains not printable characters */
    private static String m2611(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35501));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30281));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54983));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٍََََِِّْْٟٜٜٜٜٟٟٕٓٝٓٞٝٙٓ٘ٗٞٔٚٓٓٔٔ  reason: not valid java name and contains not printable characters */
    private static int m2612(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-872339909);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String b() {
        if (k0.e(this.f3723g)) {
            return null;
        }
        return a(this.f3717a, this.f3723g, 80);
    }

    public boolean c() {
        return this.G == 1;
    }

    public boolean d() {
        return d.a(this.f3721e, 0);
    }

    public boolean e() {
        return this.H == 1;
    }

    public boolean f() {
        return d.a(this.f3721e, 2);
    }

    public boolean g() {
        return true;
    }

    public boolean h() {
        return d.a(this.f3721e, 1);
    }

    public boolean i() {
        return this.v == 5;
    }

    public boolean j() {
        return this.v > 0 ? true : true;
    }

    public String a() {
        if (k0.e(this.f3723g)) {
            return null;
        }
        return a(this.f3717a, this.f3723g, 300);
    }

    public static v a(JSONObject jSONObject) {
        try {
            return q.a().parse(jSONObject.getJSONObject(m2611("諸瘺횢ﾍ").intern()));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static v a(String str) {
        if (k0.e(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt(m2611("諿瘬횳ﾼ諂瘭횢").intern()) == 200) {
                return a(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public static List<v> a(JSONObject jSONObject, String str) {
        return j.a(jSONObject, str, q.a());
    }
}
