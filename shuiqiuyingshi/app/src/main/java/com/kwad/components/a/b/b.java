package com.kwad.components.a.b;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.report.k;
import com.kwad.sdk.utils.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public static final Map<String, JSONObject> f1365a = new HashMap();

    /* renamed from: b */
    public static boolean f1366b = true;
    private static Boolean c;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        public String f1367a;
    }

    public static void a(com.kwad.sdk.e.kwai.b bVar, int i) {
        if (a()) {
            return;
        }
        k.a(ILoggerReporter.Category.APM_LOG, new HybridLoadMsg().setSceneId(bVar.f3610a).setH5Version(bVar.f).setLoadType(bVar.h).setState(i).setPackageUrl(bVar.e).setInterval(String.valueOf(System.currentTimeMillis() - bVar.a())));
    }

    public static void a(com.kwad.sdk.e.kwai.b bVar, int i, int i2, String str) {
        if (a()) {
            return;
        }
        k.a(ILoggerReporter.Category.ERROR_LOG, new HybridLoadMsg().setSceneId(bVar.f3610a).setH5Version(bVar.f).setLoadType(bVar.h).setState(0).setPackageUrl(bVar.e).setFailState(i2).setInterval(String.valueOf(System.currentTimeMillis() - bVar.a())).setFailReason(str));
    }

    public static void a(String str) {
        if (a()) {
            return;
        }
        JSONObject b2 = b(str);
        long b3 = com.kwad.components.a.a.a().b();
        long currentTimeMillis = b3 <= 0 ? -1L : System.currentTimeMillis() - b3;
        r.a(b2, "c_loadUrl", System.currentTimeMillis());
        r.a(b2, "c_init_interval", currentTimeMillis);
        r.a(b2, "c_init_state", f1366b ? 1 : 2);
        f1366b = false;
    }

    public static void a(String str, String str2) {
        if (a()) {
            return;
        }
        JSONObject b2 = b(str);
        r.a(b2, "c_" + str2, System.currentTimeMillis());
    }

    private static void a(String str, String str2, int i, String str3) {
        long currentTimeMillis;
        if (a()) {
            c(str2);
            return;
        }
        JSONObject jSONObject = f1365a.get(str2);
        if (jSONObject == null) {
            currentTimeMillis = -3;
        } else {
            long optLong = jSONObject.optLong("c_loadUrl");
            if (optLong <= 0) {
                currentTimeMillis = -2;
            } else {
                currentTimeMillis = System.currentTimeMillis() - optLong;
                if (currentTimeMillis > 100000 || currentTimeMillis < 0) {
                    currentTimeMillis = -1;
                }
            }
        }
        k.a(i == 0 ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG, new WebViewLoadMsg().setUrl(str).setState(i).setCostTime(jSONObject != null ? jSONObject.toString() : "").setInterval(String.valueOf(currentTimeMillis)).setFailReason(str3));
        c(str2);
    }

    public static void a(String str, String str2, int i, String str3, long j) {
        if (a()) {
            return;
        }
        String str4 = i == 0 ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG;
        if (j > 60000 || j < 0) {
            j = -1;
        }
        k.b(str4, new HybridLoadMsg().setSceneId(str2).setUrl(str).setState(i).setInterval(String.valueOf(j)).setFailReason(str3));
    }

    public static void a(String str, String str2, String str3) {
        if (a()) {
            return;
        }
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        JSONObject b2 = b(str);
        r.a(b2, "c_responseStart_" + str2 + "_" + str3, System.currentTimeMillis());
    }

    public static void a(String str, String str2, String str3, String str4) {
        if (a()) {
            return;
        }
        JSONObject b2 = b(str2);
        r.a(b2, "c_" + str3, System.currentTimeMillis());
        if (!str3.equals("pageStatus")) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str4)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str4);
            int optInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
            String optString = jSONObject.optString("errorMsg", "");
            String optString2 = jSONObject.optString("webViewCostParams", "");
            if (!TextUtils.isEmpty(optString2)) {
                JSONObject jSONObject2 = new JSONObject(optString2);
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    b2.put(next, jSONObject2.opt(next));
                }
            }
            if (!TextUtils.isEmpty(str)) {
                if (optInt == 1) {
                    c(str, str2);
                } else {
                    b(str, optString);
                }
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        } finally {
            c(str2);
        }
    }

    private static boolean a() {
        if (c == null) {
            c = Boolean.valueOf(new Random().nextFloat() < d.j(KsAdSDKImpl.get().getContext()));
        }
        return !c.booleanValue();
    }

    private static JSONObject b(String str) {
        Map<String, JSONObject> map = f1365a;
        JSONObject jSONObject = map.get(str);
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            map.put(str, jSONObject2);
            return jSONObject2;
        }
        return jSONObject;
    }

    public static void b(String str, String str2) {
        if (a()) {
            return;
        }
        a(str, "", 0, str2);
    }

    public static void b(String str, String str2, String str3) {
        if (a()) {
            return;
        }
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        JSONObject b2 = b(str);
        r.a(b2, "c_responseEnd_" + str2 + "_" + str3, System.currentTimeMillis());
    }

    private static void c(String str) {
        f1365a.remove(str);
    }

    private static void c(String str, String str2) {
        if (a()) {
            return;
        }
        a(str, str2, 1, "");
    }
}
