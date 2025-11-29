package com.bytedance.sdk.openadsdk.downloadnew.a.b;

import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.c.g;
import d.k.a.b.b.a.a;
import d.k.a.b.b.a.b;
import d.k.a.b.b.a.c;
import org.json.JSONObject;

/* compiled from: LibModelFactory.java */
/* loaded from: classes.dex */
public class b {
    private static int a(int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    return 0;
                }
            }
        }
        return i3;
    }

    public static g.b a(String str, String str2) {
        g.b b2 = new g.b().a(str).a(true).b(h.b().j()).d(!h.b().j()).b(d.f3028a);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            b2.c(true);
        }
        return b2;
    }

    private static int b(int i2) {
        if (i2 != 0) {
            return (i2 == 1 || i2 != 2) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: ًًًًًٌٌَُُُُِّّْٖٟٟٟٖٖٟٖٜٕٖٕٗٗ٘٘ٝٝ٘ٓٓٞٙٗ  reason: not valid java name and contains not printable characters */
    private static int m2023(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2103344053);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍََََََُُُُِِِْْْٖٟٖٕٜٜٜٕ٘ٓٗٓٙٗٞٓٗٚٔٚ  reason: not valid java name and contains not printable characters */
    private static String m2024(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26915));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12677));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58689));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static c.b a(String str, k kVar, JSONObject jSONObject) {
        if (kVar == null || kVar.H() == null) {
            return new c.b();
        }
        com.bytedance.sdk.openadsdk.core.e.b H = kVar.H();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m2024("楌ㇵ\ue524ﾑ楼\u31e4\ue525ﾠ楐㇡\ue52aﾠ楇\u31ea\ue536ﾑ楏\u31ea\ue520ﾛ楼㇠\ue539ﾋ楑\u31e4").intern(), a.a().a(str).b(jSONObject).a(kVar).b());
        } catch (Exception unused) {
        }
        c.b h2 = new c.b().a(Long.valueOf(kVar.G()).longValue()).d(H.b()).c(kVar.w() == null ? null : kVar.w().a()).f(H.c()).c(h.b().j()).f(!h.b().j()).b(H.d()).a(kVar.J()).a(jSONObject2).h(d.f3028a);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            h2.e(true);
        }
        if (kVar.I() != null) {
            d.k.a.a.a.d.b bVar = new d.k.a.a.a.d.b();
            bVar.a(Long.valueOf(kVar.G()).longValue());
            bVar.d(kVar.J());
            bVar.b(kVar.I().a());
            bVar.c(kVar.D());
            if (kVar.I().c() != 2 || kVar.K() == 5 || kVar.K() == 15) {
                if (kVar.I().c() == 1) {
                    bVar.a(kVar.I().b());
                } else {
                    bVar.a(kVar.y());
                }
            }
            h2.a(bVar);
        }
        return h2;
    }

    public static a.b a(k kVar) {
        boolean z = true;
        a.b a2 = new a.b().a(b(kVar == null ? 1 : kVar.p())).b(a(kVar == null ? 0 : kVar.q())).a(true);
        if (kVar == null || !kVar.o()) {
            z = false;
        }
        return a2.c(z).b(false).a(kVar);
    }

    public static b.C0287b a(k kVar, String str) {
        b.C0287b l = new b.C0287b().a(true).c(true).b(true).d(false).d(str).k(m2024("楀\u31e9\ue528ﾜ楈㇚\ue532ﾋ楂ㇷ\ue535").intern()).f(str).m(m2024("楀\u31e9\ue528ﾜ楈㇚\ue522ﾐ楍ㇱ\ue528ﾑ楖㇠").intern()).e(str).l(m2024("楀\u31e9\ue528ﾜ楈㇚\ue531ﾞ楖ㇶ\ue524").intern());
        String intern = m2024("楇\u31ea\ue536ﾑ楏\u31ea\ue520ﾛ楼㇣\ue520ﾖ楏㇠\ue525").intern();
        return l.r(intern).j(str).q(intern).g(str).n(m2024("楀\u31e9\ue528ﾜ楈㇚\ue528ﾑ楐ㇱ\ue520ﾓ楏").intern()).h(str).o(m2024("楀\u31e9\ue528ﾜ楈㇚\ue52eﾏ楆\u31eb").intern()).i(str).p(m2024("楌ㇵ\ue524ﾑ楼ㇰ\ue533ﾓ楼\u31e4\ue531ﾏ").intern()).c(str).a(str).b(str);
    }
}
