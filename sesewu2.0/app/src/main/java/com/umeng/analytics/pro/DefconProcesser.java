package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.n */
/* loaded from: classes.dex */
public class DefconProcesser {

    /* renamed from: a */
    private static final int f3813a = 0;

    /* renamed from: b */
    private static final int f3814b = 1;

    /* renamed from: c */
    private static final int f3815c = 2;

    /* renamed from: d */
    private static final int f3816d = 3;

    /* renamed from: e */
    private final long f3817e;

    /* compiled from: DefconProcesser.java */
    /* renamed from: com.umeng.analytics.pro.n$a */
    /* loaded from: classes.dex */
    public static class C0640a {

        /* renamed from: a */
        public static final DefconProcesser f3818a = new DefconProcesser();

        private C0640a() {
        }
    }

    /* renamed from: a */
    public static DefconProcesser m11118a() {
        return C0640a.f3818a;
    }

    /* renamed from: c */
    private JSONArray m11112c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", SessionIdManager.m11068a().m11057d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(UContent.f3540p, currentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: b */
    public void m11113b(JSONObject jSONObject, Context context) {
        int a = m11117a(context);
        if (a == 1) {
            if (jSONObject.has(UContent.f3478K)) {
                jSONObject.remove(UContent.f3478K);
            }
            if (jSONObject.has(UContent.f3538n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(UContent.f3538n);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has(UContent.f3517ar)) {
                            jSONObject2.remove(UContent.f3517ar);
                        }
                        if (jSONObject2.has(UContent.f3518as)) {
                            jSONObject2.remove(UContent.f3518as);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            UMStoreManager.m11220a(context).m11209a(false, true);
        } else if (a == 2) {
            if (jSONObject.has(UContent.f3478K)) {
                jSONObject.remove(UContent.f3478K);
            }
            if (jSONObject.has(UContent.f3538n)) {
                jSONObject.remove(UContent.f3538n);
            }
            try {
                jSONObject.put(UContent.f3538n, m11112c());
            } catch (Exception unused2) {
            }
            UMStoreManager.m11220a(context).m11209a(false, true);
        } else if (a == 3) {
            if (jSONObject.has(UContent.f3478K)) {
                jSONObject.remove(UContent.f3478K);
            }
            jSONObject.remove(UContent.f3538n);
            UMStoreManager.m11220a(context).m11209a(false, true);
        }
    }

    private DefconProcesser() {
        this.f3817e = 60000L;
    }

    /* renamed from: a */
    public int m11117a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    private void m11115a(JSONObject jSONObject, boolean z) {
        if (!z && jSONObject.has(UContent.f3538n)) {
            jSONObject.remove(UContent.f3538n);
        }
        if (jSONObject.has(UContent.f3478K)) {
            jSONObject.remove(UContent.f3478K);
        }
        if (jSONObject.has("error")) {
            jSONObject.remove("error");
        }
        if (jSONObject.has(UContent.f3485R)) {
            jSONObject.remove(UContent.f3485R);
        }
        if (jSONObject.has(UContent.f3486S)) {
            jSONObject.remove(UContent.f3486S);
        }
        if (jSONObject.has(UContent.f3478K)) {
            jSONObject.remove(UContent.f3478K);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: a */
    public void m11116a(JSONObject jSONObject, Context context) {
        int a = m11117a(context);
        if (a == 1) {
            m11115a(jSONObject, true);
            UMStoreManager.m11220a(context).m11202b(false, true);
        } else if (a == 2) {
            jSONObject.remove(UContent.f3538n);
            try {
                jSONObject.put(UContent.f3538n, m11114b());
            } catch (Exception unused) {
            }
            m11115a(jSONObject, true);
            UMStoreManager.m11220a(context).m11202b(false, true);
        } else if (a == 3) {
            m11115a(jSONObject, false);
            UMStoreManager.m11220a(context).m11202b(false, true);
        }
    }

    /* renamed from: b */
    private JSONArray m11114b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", SessionIdManager.m11068a().m11065a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(UContent.f3540p, currentTimeMillis);
            jSONObject.put(UContent.f3541q, currentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
