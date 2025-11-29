package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.r */
/* loaded from: classes.dex */
public class C6588r {

    /* renamed from: a */
    private static final int f26792a = 0;

    /* renamed from: b */
    private static final int f26793b = 1;

    /* renamed from: c */
    private static final int f26794c = 2;

    /* renamed from: d */
    private static final int f26795d = 3;

    /* renamed from: e */
    private final long f26796e;

    /* renamed from: com.umeng.analytics.pro.r$a */
    /* loaded from: classes.dex */
    private static class C6590a {

        /* renamed from: a */
        public static final C6588r f26797a = new C6588r();

        private C6590a() {
        }
    }

    private C6588r() {
        this.f26796e = 60000L;
    }

    /* renamed from: a */
    public static C6588r m3540a() {
        return C6590a.f26797a;
    }

    /* renamed from: a */
    private void m3537a(JSONObject jSONObject, boolean z) {
        if (!z && jSONObject.has(C6547d.f26517n)) {
            jSONObject.remove(C6547d.f26517n);
        }
        if (jSONObject.has(C6547d.f26455L)) {
            jSONObject.remove(C6547d.f26455L);
        }
        if (jSONObject.has("error")) {
            jSONObject.remove("error");
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(C6547d.f26463T)) {
            jSONObject.remove(C6547d.f26463T);
        }
        if (jSONObject.has(C6547d.f26455L)) {
            jSONObject.remove(C6547d.f26455L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: b */
    private JSONArray m3536b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6601y.m3487a().m3484a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6547d.f26519p, currentTimeMillis);
            jSONObject.put(C6547d.f26520q, currentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: c */
    private JSONArray m3534c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6601y.m3487a().m3476d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6547d.f26519p, currentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: a */
    public int m3539a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    public void m3538a(JSONObject jSONObject, Context context) {
        int m3539a = m3539a(context);
        if (m3539a != 1) {
            if (m3539a != 2) {
                if (m3539a != 3) {
                    return;
                }
                m3537a(jSONObject, false);
                C6568i.m3673a(context).m3653b(false, true);
            }
            jSONObject.remove(C6547d.f26517n);
            try {
                jSONObject.put(C6547d.f26517n, m3536b());
            } catch (Exception unused) {
            }
        }
        m3537a(jSONObject, true);
        C6568i.m3673a(context).m3653b(false, true);
    }

    /* renamed from: b */
    public void m3535b(JSONObject jSONObject, Context context) {
        int m3539a = m3539a(context);
        if (m3539a == 1) {
            if (jSONObject.has(C6547d.f26455L)) {
                jSONObject.remove(C6547d.f26455L);
            }
            if (jSONObject.has(C6547d.f26517n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(C6547d.f26517n);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has(C6547d.f26499au)) {
                            jSONObject2.remove(C6547d.f26499au);
                        }
                        if (jSONObject2.has(C6547d.f26500av)) {
                            jSONObject2.remove(C6547d.f26500av);
                        }
                    }
                } catch (JSONException | Exception unused) {
                }
            }
        } else if (m3539a == 2) {
            if (jSONObject.has(C6547d.f26455L)) {
                jSONObject.remove(C6547d.f26455L);
            }
            if (jSONObject.has(C6547d.f26517n)) {
                jSONObject.remove(C6547d.f26517n);
            }
            jSONObject.put(C6547d.f26517n, m3534c());
        } else if (m3539a != 3) {
            return;
        } else {
            if (jSONObject.has(C6547d.f26455L)) {
                jSONObject.remove(C6547d.f26455L);
            }
            jSONObject.remove(C6547d.f26517n);
        }
        C6568i.m3673a(context).m3661a(false, true);
    }
}
