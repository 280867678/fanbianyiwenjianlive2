package f.c.a.a;

import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.login.LoginConstants;
import com.taobao.tao.remotebusiness.b.e;
import f.b.c.d;
import f.c.c.j;
import f.c.d.h;
import f.c.e.c;
import f.c.j.g;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.xstate.b;

/* compiled from: ProtocolParamBuilder.java */
/* loaded from: classes.dex */
public class a {
    public Map<String, String> a(e eVar) {
        long currentTimeMillis = System.currentTimeMillis();
        String d2 = eVar.a.d();
        f.c.f.a e2 = eVar.a.e();
        if (e2.l == null) {
            String str = eVar.h;
            f.b.c.e.b("mtopsdk.OpenProtocolParamBuilderImpl", str, d2 + " [buildParams] ISign in mtopConfig of mtopInstance  is null");
            return null;
        }
        h hVar = eVar.b;
        j jVar = eVar.d;
        f.c.g.a aVar = eVar.a;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("api", hVar.a().toLowerCase(Locale.US));
        hashMap.put("v", hVar.e().toLowerCase(Locale.US));
        hashMap.put("data", hVar.b());
        if (d.a(jVar.K)) {
            jVar.K = e2.f11563j;
            jVar.L = e2.f11561h;
        }
        String str2 = jVar.K;
        String str3 = jVar.L;
        hashMap.put("appKey", str2);
        hashMap.put("accessToken", b.a(d.a(aVar.d(), jVar.y), "accessToken"));
        hashMap.put(LoginConstants.TIMESTAMP, String.valueOf(f.c.f.d.a()));
        hashMap.put(LoginConstants.UTDID, eVar.a.j());
        hashMap.put("pv", "1.3");
        hashMap.put("x-features", String.valueOf(c.a(aVar)));
        hashMap.put("ttid", jVar.f11503k);
        hashMap.put(LoginConstants.SID, aVar.a(jVar.J));
        if (!TextUtils.isEmpty(jVar.n)) {
            hashMap.put("open-biz", jVar.n);
            if (!TextUtils.isEmpty(jVar.o)) {
                hashMap.put("mini-appkey", jVar.o);
            }
            if (!TextUtils.isEmpty(jVar.K)) {
                hashMap.put("req-appkey", jVar.p);
            }
            if (!TextUtils.isEmpty(jVar.q)) {
                hashMap.put("open-biz-data", jVar.q);
            }
            jVar.z = b.a(d.a(aVar.d(), jVar.o), "accessToken");
            if (!TextUtils.isEmpty(jVar.z)) {
                hashMap.put("accessToken", jVar.z);
            }
        }
        f.e.a aVar2 = e2.l;
        HashMap<String, String> hashMap2 = new HashMap<>();
        String str4 = "";
        hashMap2.put("pageId", TextUtils.isEmpty(jVar.T) ? str4 : jVar.T);
        if (!TextUtils.isEmpty(jVar.S)) {
            str4 = jVar.S;
        }
        hashMap2.put("pageName", str4);
        boolean z = jVar.v >= 0 || jVar.w;
        long b2 = eVar.g.b();
        HashMap<String, String> a2 = aVar2.a(hashMap, hashMap2, str2, str3, z);
        g gVar = eVar.g;
        gVar.m = gVar.b() - b2;
        if (a2 != null) {
            String str5 = a2.get("x-sign");
            if (d.a(str5)) {
                String str6 = eVar.h;
                f.b.c.e.b("mtopsdk.OpenProtocolParamBuilderImpl", str6, "[buildParams]get sign failed empty output , apiKey=" + hVar.c() + ",authCode=" + str3);
                return hashMap;
            }
            hashMap.put("sign", str5);
            if (z) {
                String str7 = a2.get("wua");
                hashMap.put("wua", str7);
                if (d.a(str7)) {
                    String str8 = eVar.h;
                    f.b.c.e.b("mtopsdk.OpenProtocolParamBuilderImpl", str8, "[buildParams]get wua failed empty output , apiKey=" + hVar.c() + ",authCode=" + str3);
                }
            }
            String str9 = a2.get("x-mini-wua");
            hashMap.put("x-mini-wua", str9);
            if (d.a(str9)) {
                String str10 = eVar.h;
                f.b.c.e.b("mtopsdk.OpenProtocolParamBuilderImpl", str10, "[buildParams]get mini wua failed empty output , apiKey=" + hVar.c() + ",authCode=" + str3);
            }
            String str11 = a2.get("x-umt");
            hashMap.put("umt", str11);
            if (d.a(str11)) {
                String str12 = eVar.h;
                f.b.c.e.b("mtopsdk.OpenProtocolParamBuilderImpl", str12, "[buildParams]get umt failed empty output , apiKey=" + hVar.c() + ",authCode=" + str3);
            }
            String str13 = a2.get("x-sgext");
            if (d.c(str13)) {
                hashMap.put("x-sgext", str13);
            }
        }
        String str14 = eVar.a.e().o;
        if (d.c(str14)) {
            hashMap.put("x-app-ver", str14);
        }
        String a3 = b.a(Constants.UA);
        if (a3 != null) {
            hashMap.put("user-agent", a3);
        }
        String a4 = b.a("lat");
        if (d.c(a4)) {
            String a5 = b.a("lng");
            if (d.c(a5)) {
                hashMap.put("lat", a4);
                hashMap.put("lng", a5);
            }
        }
        eVar.g.f11641j = System.currentTimeMillis() - currentTimeMillis;
        return hashMap;
    }
}
