package com.huawei.hms.p329g;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.ar */
/* loaded from: classes.dex */
public final class C3346ar {

    /* renamed from: a */
    private static C3346ar f15827a;

    /* renamed from: b */
    private Context f15828b;

    /* renamed from: c */
    private final Object f15829c = new Object();

    private C3346ar() {
    }

    /* renamed from: a */
    public static C3346ar m8655a() {
        if (f15827a == null) {
            m8649b();
        }
        return f15827a;
    }

    /* renamed from: a */
    private JSONObject m8650a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                C3385g.m8411d("HiAnalyticsEventManager", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    private static synchronized void m8649b() {
        synchronized (C3346ar.class) {
            if (f15827a == null) {
                f15827a = new C3346ar();
            }
        }
    }

    /* renamed from: a */
    public void m8654a(Context context) {
        synchronized (this.f15829c) {
            if (this.f15828b == null) {
                this.f15828b = context;
                C3398r.m8358a().m8357a(context);
            }
        }
    }

    /* renamed from: a */
    public void m8653a(String str, int i) {
        C3398r.m8358a().m8356a(str, i);
    }

    /* renamed from: a */
    public void m8652a(String str, int i, String str2, LinkedHashMap<String, String> linkedHashMap) {
        C3398r.m8358a().m8355a(str, i, str2, m8650a(linkedHashMap));
    }

    /* renamed from: a */
    public void m8651a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            C3398r.m8358a().m8355a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            C3385g.m8413c("HiAnalyticsEventManager", "onEvent():JSON structure Exception!");
        }
    }
}
