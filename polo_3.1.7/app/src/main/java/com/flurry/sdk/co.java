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

/* loaded from: classes.dex */
public final class co {
    public static String a(String str) {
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
            for (String str2 : cg.a().keySet()) {
                jSONArray.put(str2);
            }
            jSONObject.put("documents", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(cr.a() ? "com.flurry.configkey.prod.ec.2" : "com.flurry.configkey.prod.rot.7");
            jSONArray2.put("com.flurry.configkey.prod.fs.0");
            jSONObject.put("signatureKeys", jSONArray2);
            bl a2 = bl.a();
            Context a3 = b.a();
            bz a4 = bz.a();
            ca caVar = a4.f1738a;
            if (cr.a(caVar.d())) {
                Object obj = null;
                if (caVar.f1762a != null) {
                    obj = caVar.f1762a.getString("lastETag", null);
                }
                if (obj != null) {
                    jSONObject.put("etag", obj);
                }
            }
            jSONObject.put("apiKey", n.a().f2330h.f1411a);
            jSONObject.put("appVersion", a2.b());
            jSONObject.put("appBuild", Integer.toString(bl.b(a3)));
            jSONObject.put("sdkVersion", FlurryAgent.getAgentVersion());
            jSONObject.put("platform", 3);
            jSONObject.put("platformVersion", Build.VERSION.RELEASE);
            jSONObject.put("deviceIds", cd.a());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("brand", Build.BRAND);
            jSONObject2.put("device", Build.DEVICE);
            jSONObject2.put(Transition.MATCH_ID_STR, Build.ID);
            jSONObject2.put("model", Build.MODEL);
            jSONObject2.put("product", Build.PRODUCT);
            jSONObject2.put("version_release", Build.VERSION.RELEASE);
            jSONObject.put("deviceTags", jSONObject2);
            jSONObject.put("bundleId", dx.a(a3));
            n.a();
            jSONObject.put("locale", ar.a());
            String str3 = n.a().f2330h.f1412b;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("publisherUserId", str3);
            }
            List<cj> e2 = a4.e();
            if (e2 != null && e2.size() > 0) {
                JSONArray jSONArray3 = new JSONArray();
                for (cj cjVar : e2) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(Transition.MATCH_ID_STR, cjVar.f1800b);
                    jSONObject3.put(LitePalParser.NODE_VERSION, cjVar.f1801c);
                    jSONArray3.put(jSONObject3);
                }
                jSONObject.put("currentVariants", jSONArray3);
            }
        } catch (JSONException e3) {
            cy.a("ParameterProvider", "ParameterProvider error", e3);
        }
        String jSONObject4 = jSONObject.toString();
        cy.a("ParameterProvider", "Request Parameters: ".concat(String.valueOf(jSONObject4)));
        return jSONObject4;
    }
}
