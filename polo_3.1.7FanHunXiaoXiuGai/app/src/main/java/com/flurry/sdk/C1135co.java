package com.flurry.sdk;

import android.content.Context;
import android.os.Build;
import android.support.transition.Transition;
import android.text.TextUtils;
import com.flurry.android.FlurryAgent;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.co */
/* loaded from: classes.dex */
public final class C1135co {
    /* renamed from: a */
    public static String m19645a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject.put("guid", str);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("APP");
            try {
                Class.forName("com.flurry.android.config.killswitch.KillSwitch");
                jSONArray.put("KILLSWITCH");
            } catch (ClassNotFoundException unused) {
            }
            for (String str2 : C1125cg.m19679a().keySet()) {
                jSONArray.put(str2);
            }
            jSONObject.put("documents", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(C1138cr.m19634a() ? "com.flurry.configkey.prod.ec.2" : "com.flurry.configkey.prod.rot.7");
            jSONArray2.put("com.flurry.configkey.prod.fs.0");
            jSONObject.put("signatureKeys", jSONArray2);
            C1066bl a = C1066bl.m19789a();
            Context a2 = C1038b.m19815a();
            C1109bz a3 = C1109bz.m19724a();
            C1118ca caVar = a3.f2512a;
            if (C1138cr.m19631a(caVar.m19696d())) {
                Object obj = null;
                if (caVar.f2541a != null) {
                    obj = caVar.f2541a.getString("lastETag", null);
                }
                if (obj != null) {
                    jSONObject.put("etag", obj);
                }
            }
            jSONObject.put("apiKey", C1415n.m19299a().f3191h.f2168a);
            jSONObject.put("appVersion", a.m19787b());
            jSONObject.put("appBuild", Integer.toString(C1066bl.m19786b(a2)));
            jSONObject.put("sdkVersion", FlurryAgent.getAgentVersion());
            jSONObject.put("platform", 3);
            jSONObject.put("platformVersion", Build.VERSION.RELEASE);
            jSONObject.put("deviceIds", C1122cd.m19687a());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("brand", Build.BRAND);
            jSONObject2.put("device", Build.DEVICE);
            jSONObject2.put(Transition.MATCH_ID_STR, Build.ID);
            jSONObject2.put("model", Build.MODEL);
            jSONObject2.put("product", Build.PRODUCT);
            jSONObject2.put("version_release", Build.VERSION.RELEASE);
            jSONObject.put("deviceTags", jSONObject2);
            jSONObject.put("bundleId", C1197dx.m19522a(a2));
            C1415n.m19299a();
            jSONObject.put("locale", C1014ar.m19852a());
            String str3 = C1415n.m19299a().f3191h.f2169b;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("publisherUserId", str3);
            }
            List<C1130cj> e = a3.m19709e();
            if (e != null && e.size() > 0) {
                JSONArray jSONArray3 = new JSONArray();
                for (C1130cj cjVar : e) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(Transition.MATCH_ID_STR, cjVar.f2579b);
                    jSONObject3.put(LitePalParser.NODE_VERSION, cjVar.f2580c);
                    jSONArray3.put(jSONObject3);
                }
                jSONObject.put("currentVariants", jSONArray3);
            }
        } catch (JSONException e2) {
            C1150cy.m19606a("ParameterProvider", "ParameterProvider error", e2);
        }
        String jSONObject4 = jSONObject.toString();
        C1150cy.m19607a("ParameterProvider", "Request Parameters: ".concat(String.valueOf(jSONObject4)));
        return jSONObject4;
    }
}
