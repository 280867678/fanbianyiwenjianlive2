package com.duoduo.data.model;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.g.q;
import d.e.b.h.d;
import d.e.b.h.j;
import d.e.b.h.l;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Message.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public int f3656a;

    /* renamed from: b  reason: collision with root package name */
    public String f3657b;

    /* renamed from: c  reason: collision with root package name */
    public String f3658c;

    /* renamed from: d  reason: collision with root package name */
    public int f3659d;

    /* renamed from: e  reason: collision with root package name */
    public int f3660e;

    /* renamed from: f  reason: collision with root package name */
    public String f3661f;

    /* renamed from: g  reason: collision with root package name */
    public String f3662g;

    /* renamed from: h  reason: collision with root package name */
    public int f3663h;

    /* renamed from: i  reason: collision with root package name */
    public String f3664i;

    /* renamed from: j  reason: collision with root package name */
    public String f3665j;

    /* renamed from: k  reason: collision with root package name */
    public List<e> f3666k;
    public int l;
    public int m;
    public String n;

    /* renamed from: ٌَََُُُِّْْٟٖٜٟٖٜٟٔٝٙٞٔٛٙٞٛٔٔٝٝٓٚٙٞٓٝٞٝٝ  reason: not valid java name and contains not printable characters */
    private static int m2589(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-930640148);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍٍُْْٕٜٖٟٟٖٟٕٖٜٖٞٚٗٗٚٝٙٗٞٗٓٔٞٓٓٗٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2590(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31268));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33545));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38527));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a(int i2) {
        return i2 == this.f3660e ? this.f3664i : this.f3661f;
    }

    public String b(int i2) {
        String str = this.f3662g;
        int i3 = this.f3660e;
        if (i2 == i3) {
            str = this.f3665j;
            i3 = this.f3663h;
        }
        if (str != null && str.startsWith(m2590("穌荽阋ﾏ").intern())) {
            return str;
        }
        if (str == null || !str.startsWith(m2590("程").intern())) {
            return a.a() + String.format(m2590("程荭阕\uffd0穑荺阚ﾍ程茬陏ￌ穀茦陚ﾛ程").intern(), Integer.valueOf(i3 % 1000), 80) + str;
        }
        return a.a() + str;
    }

    public int a() {
        if (this.f3660e != q.k().c()) {
            return this.f3660e;
        }
        return this.f3663h;
    }

    public static List<n> a(JSONObject jSONObject) {
        return a(jSONObject, m2590("穨荠阌ﾋ").intern());
    }

    public static List<n> a(JSONObject jSONObject, String str) {
        return j.a(jSONObject, str, l.a());
    }

    public static n b(JSONObject jSONObject) {
        n nVar = null;
        try {
            nVar = l.a().parse(jSONObject);
            nVar.f3666k = j.a(jSONObject, m2590("穨荠阌ﾋ").intern(), d.a());
            t tVar = new t(m2590("稕茰陈ￏ稉茹陎ￒ稔茸陟ￏ稔茳陏ￏ稞茹陏").intern());
            for (e eVar : nVar.f3666k) {
                t tVar2 = new t(eVar.f3613b);
                if (tVar2.a(tVar, 1) > 300) {
                    eVar.f3615d = true;
                } else {
                    eVar.f3615d = false;
                }
                tVar = tVar2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return nVar;
    }
}
