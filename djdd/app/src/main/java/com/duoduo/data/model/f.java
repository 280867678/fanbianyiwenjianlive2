package com.duoduo.data.model;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.h.e;
import d.e.b.h.j;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Comment.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public int f3616a;

    /* renamed from: b  reason: collision with root package name */
    public String f3617b;

    /* renamed from: c  reason: collision with root package name */
    public String f3618c;

    /* renamed from: d  reason: collision with root package name */
    public int f3619d;

    /* renamed from: e  reason: collision with root package name */
    public int f3620e;

    /* renamed from: f  reason: collision with root package name */
    public int f3621f;

    /* renamed from: g  reason: collision with root package name */
    public int f3622g;

    /* renamed from: h  reason: collision with root package name */
    public int f3623h;

    /* renamed from: i  reason: collision with root package name */
    public int f3624i;

    /* renamed from: j  reason: collision with root package name */
    public String f3625j;

    /* renamed from: k  reason: collision with root package name */
    public String f3626k;
    public String l;
    public f m;
    public int n;

    /* renamed from: ًًًٌٌٍَُُُُِِِِِّْْٜٕٟٖٖٖٟٕٟٜٚٙٔٛٝٛٓٞٚٞ٘  reason: not valid java name and contains not printable characters */
    private static int m2573(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 868703878;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍَِِِّّْْٕٖٟٜٕٟٙ٘ٝ٘ٓ٘ٙٙٚٓٛٙٝ٘ٞٙٝٝ٘  reason: not valid java name and contains not printable characters */
    private static String m2574(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21038));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41056));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44735));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        if (k0.e(this.f3626k)) {
            return null;
        }
        String str = this.f3626k;
        if (str != null && str.startsWith(m2574("剆ꀔ껋ﾏ").intern())) {
            return this.f3626k;
        }
        String str2 = this.f3626k;
        if (str2 == null || !str2.startsWith(m2574("刁").intern())) {
            return a.a() + String.format(m2574("刁ꀄ껕\uffd0剛ꀓ껚ﾍ刁ꁅ꺏ￌ削ꁏ꺚ﾛ刁").intern(), Integer.valueOf(this.f3623h % 1000), 80) + this.f3626k;
        }
        return a.a() + this.f3626k;
    }

    public static List<f> a(JSONObject jSONObject) {
        return a(jSONObject, m2574("剦ꀏ껋ﾼ剁ꀍ껒ﾚ剀ꀔ껌").intern());
    }

    public static List<f> a(JSONObject jSONObject, String str) {
        return j.a(jSONObject, str, e.a());
    }
}
