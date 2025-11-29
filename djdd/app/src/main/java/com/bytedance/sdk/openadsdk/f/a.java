package com.bytedance.sdk.openadsdk.f;

import a.b.a.g0;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.bytedance.sdk.openadsdk.core.b;
import com.bytedance.sdk.openadsdk.core.e.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: StatsLogManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f3040a;

    /* renamed from: b  reason: collision with root package name */
    private ExecutorService f3041b = Executors.newFixedThreadPool(5);

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(d dVar) {
        return dVar == null;
    }

    public void b() {
        boolean alist = h.b().c().alist();
        boolean isCanUseLocation = h.b().c().isCanUseLocation();
        boolean isCanUseWriteExternal = h.b().c().isCanUseWriteExternal();
        boolean isCanUseWifiState = h.b().c().isCanUseWifiState();
        boolean isCanUsePhoneState = h.b().c().isCanUsePhoneState();
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        try {
            jSONObject.put("access_fine_location", isCanUseLocation ? 1 : 0);
            jSONObject.put("applist", alist ? 1 : 0);
            jSONObject.put("external_storage", isCanUseWriteExternal ? 1 : 0);
            jSONObject.put("wifi_state", isCanUseWifiState ? 1 : 0);
            if (!isCanUsePhoneState) {
                i2 = 0;
            }
            jSONObject.put("phone_state", i2);
        } catch (Throwable unused) {
        }
        n.j().a(d.b().a("sdk_permission").b(jSONObject.toString()), false);
    }

    public void c(d dVar) {
        if (!o(dVar)) {
            dVar.a("outer_call_send");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    public void d(d dVar) {
        if (!o(dVar)) {
            dVar.a("outer_call_no_rsp");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    public void e(d dVar) {
        if (!o(dVar)) {
            dVar.a("load_ad_duration_no_ad");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar);
        }
    }

    public void f(d dVar) {
        if (!o(dVar)) {
            dVar.a("load_creative_error");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    public void g(d dVar) {
        if (!o(dVar)) {
            dVar.a("load_timeout");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    public void h(d dVar) {
        if (!o(dVar)) {
            dVar.a("express_ad_render");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar);
        }
    }

    public void i(@g0 final d dVar) {
        if (!o(dVar)) {
            this.f3041b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.1
                /* renamed from: ًًًٍٍٍٍَِّّّٖٕٖٟٖٜٕٕٙٝٙٚٚٙٓ٘ٝٚٝٝٚ٘ٗٙ٘ٚ٘ٝ  reason: not valid java name and contains not printable characters */
                private static int m2049(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1464098090);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٌٍٍٍََََُُِِِِّّْْٕٟٕٟٟٕٟٚٗٓ٘ٙٞ٘ٚٙٛٙ  reason: not valid java name and contains not printable characters */
                private static String m2050(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 46534));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 27575));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 60930));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!a.this.o(dVar) && a.this.a(dVar.e(), 1)) {
                        dVar.a(m2050("떴毒\uee65ﾠ떥毅\uee67ﾞ떲毞\uee74ﾚ").intern());
                        n.j().a(dVar);
                    }
                }
            });
        }
    }

    public void j(@g0 final d dVar) {
        if (!o(dVar)) {
            this.f3041b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.2
                /* renamed from: ًًًًًٍٍََُُُُِّّْْٕٟٕٕٖٜٕٟٜٟٟٙٝٗٙٞٞٓٗٙٞٔ  reason: not valid java name and contains not printable characters */
                private static int m2051(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 796798497;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٌٌٌٍٍَََُُِّْٖٟٕٖٕٕٟٞٛٚ٘ٔٝٚٔٗٚٞ٘ٛٔٞٝٓٛٝ  reason: not valid java name and contains not printable characters */
                private static String m2052(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 1125));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 34664));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 6568));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!a.this.o(dVar) && a.this.a(dVar.e(), 0)) {
                        dVar.a(m2052("Ћ蜇᧷ﾍЀ蜏᧷ﾜЗ蜍ᧉﾋЌ蜞\u19cd").intern());
                        n.j().a(dVar);
                    }
                }
            });
        }
    }

    public void k(@g0 d dVar) {
        if (!o(dVar)) {
            dVar.a("load_icon_error");
            n.j().a(dVar);
        }
    }

    public void l(d dVar) {
        if (!o(dVar)) {
            dVar.a("show_backup_endcard");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar);
        }
    }

    public void m(@g0 d dVar) {
        if (!o(dVar)) {
            n.j().a(dVar);
        }
    }

    public void n(@g0 d dVar) {
        if (!o(dVar)) {
            dVar.a("splash_creative_check");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    public static a a() {
        if (f3040a == null) {
            synchronized (a.class) {
                if (f3040a == null) {
                    f3040a = new a();
                }
            }
        }
        return f3040a;
    }

    public void a(d dVar) {
        if (!o(dVar)) {
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, int i2) {
        com.bytedance.sdk.openadsdk.core.d a2 = com.bytedance.sdk.openadsdk.core.d.a(n.a());
        boolean z = false;
        int b2 = a2.b(str, 0);
        if ((b2 & 2) == 0 || (b2 & 1) != i2) {
            z = true;
        }
        if (z) {
            a2.a(str, i2 + 2);
        }
        return z;
    }

    public void a(boolean z, String[] strArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("if_sd", z ? 1 : 0);
            if (strArr != null && strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                        sb.append(",");
                    }
                }
                jSONObject.put("permission", sb.toString());
            }
        } catch (Throwable unused) {
        }
        n.j().a(d.b().a("download_permission").c(System.currentTimeMillis() / 1000).b(jSONObject.toString()));
    }

    public void b(d dVar) {
        if (!o(dVar)) {
            dVar.a("outer_call");
            dVar.c(System.currentTimeMillis() / 1000);
            n.j().a(dVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(@g0 List<c> list, @g0 k kVar) {
        if (list == null || list.size() == 0 || kVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("log_extra", kVar.J());
            jSONObject2.put("network_type", u.c(n.a()));
            jSONObject2.put(LoginConstants.KEY_TIMESTAMP, System.currentTimeMillis() / 1000);
            jSONObject2.put("cid", kVar.G());
            jSONObject2.put("platform", "Android");
            jSONObject2.put("app", h.b().e());
            jSONObject2.put("device_id", i.a(n.a()));
            com.bytedance.sdk.openadsdk.utils.c a2 = com.bytedance.sdk.openadsdk.utils.d.a(n.a());
            JSONObject jSONObject3 = new JSONObject();
            if (a2 != null) {
                jSONObject3.put("longitude", a2.f3497b);
                jSONObject3.put("latitude", a2.f3496a);
            }
            jSONObject2.put("location", jSONObject3);
            JSONArray jSONArray = new JSONArray();
            for (c cVar : list) {
                if (cVar != null) {
                    jSONArray.put(cVar.a());
                }
            }
            jSONObject2.put("pages", jSONArray);
            String a3 = com.bytedance.sdk.openadsdk.core.a.a(af.i(jSONObject2.toString()), b.c());
            jSONObject.put(com.heytap.mcssdk.n.d.CONTENT, a3);
            s.e("StatsLogManager", "html content:" + a3);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void a(@g0 final List<c> list, @g0 final k kVar) {
        if (list != null && list.size() != 0 && kVar != null) {
            this.f3041b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.3
                /* renamed from: ٌٌٌٍٍَُُّّّّْْْٖٟٖٟٕٜٕٓٙٝٚٚٓٔٗٛ٘ٗٝٙٚٓٛٚٞ  reason: not valid java name and contains not printable characters */
                private static String m2053(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 40053));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 2426));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 52123));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٍُُِِّّّّْٖٟٖٜٜٕٟٜٕٜٟٓٙٛ٘ٙٞٚٓٞٚٝٚ٘ٙٚٛٙ  reason: not valid java name and contains not printable characters */
                private static int m2054(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1537376934);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!n.h().r() || u.c(n.a()) == 4) {
                        n.f().a(a.this.b(list, kVar), 1);
                    }
                }
            });
        }
    }
}
