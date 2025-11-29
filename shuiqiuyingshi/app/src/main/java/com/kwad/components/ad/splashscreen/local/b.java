package com.kwad.components.ad.splashscreen.local;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.as;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {
    public static void a(Context context) {
        a b2 = b(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (b2 == null) {
            b2 = new a(currentTimeMillis, 1);
        } else if (!b2.a(currentTimeMillis)) {
            b2.f2438a = currentTimeMillis;
            b2.f2439b = 1;
        } else {
            b2.f2439b++;
        }
        a(context, b2);
    }

    private static void a(Context context, a aVar) {
        if (context == null || aVar == null) {
            com.kwad.sdk.core.d.b.a("SplashLocalHelper", "saveSplashLocalInfo illegal arguments.");
            return;
        }
        context.getSharedPreferences("ksadsdk_splash_local_ad_force_active", 0).edit().putString("key_local_info", aVar.toJson().toString()).apply();
    }

    public static a b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(context.getSharedPreferences("ksadsdk_splash_local_ad_force_active", 0).getString("key_local_info", null));
            a aVar = new a();
            aVar.parseJson(jSONObject);
            return aVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public static void c(Context context) {
        a d = d(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (d == null) {
            d = new a(currentTimeMillis, 1);
        } else if (!d.a(currentTimeMillis)) {
            d.f2438a = currentTimeMillis;
            d.f2439b = 1;
        } else {
            d.f2439b++;
        }
        if (context == null || d == null) {
            return;
        }
        as.n(context, d.toJson().toString());
    }

    public static a d(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String g = as.g(context);
            if (TextUtils.isEmpty(g)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(g);
            a aVar = new a();
            aVar.parseJson(jSONObject);
            return aVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public static a e(Context context) {
        if (context == null) {
            return null;
        }
        try {
            String h = as.h(context);
            if (TextUtils.isEmpty(h)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(h);
            a aVar = new a();
            aVar.parseJson(jSONObject);
            return aVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public static void f(Context context) {
        a e = e(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (e == null) {
            e = new a(currentTimeMillis, 1);
        } else if (!e.a(currentTimeMillis)) {
            e.f2438a = currentTimeMillis;
            e.f2439b = 1;
        } else {
            e.f2439b++;
        }
        if (context == null || e == null) {
            return;
        }
        as.o(context, e.toJson().toString());
    }
}
