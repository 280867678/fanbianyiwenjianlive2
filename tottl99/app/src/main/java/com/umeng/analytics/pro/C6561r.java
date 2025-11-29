package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.r */
/* loaded from: classes.dex */
public class C6561r {

    /* renamed from: a */
    private static final int f24631a = 0;

    /* renamed from: b */
    private static final int f24632b = 1;

    /* renamed from: c */
    private static final int f24633c = 2;

    /* renamed from: d */
    private static final int f24634d = 3;

    /* renamed from: e */
    private final long f24635e;

    /* renamed from: com.umeng.analytics.pro.r$a */
    /* loaded from: classes.dex */
    private static class C6563a {

        /* renamed from: a */
        public static final C6561r f24636a = new C6561r();

        private C6563a() {
        }
    }

    private C6561r() {
        this.f24635e = 60000L;
    }

    /* renamed from: a */
    public static C6561r m28717a() {
        return C6563a.f24636a;
    }

    /* renamed from: a */
    private void m28718a(JSONObject jSONObject, boolean z) {
        if (!z && jSONObject.has(C6520d.f24356n)) {
            jSONObject.remove(C6520d.f24356n);
        }
        if (jSONObject.has(C6520d.f24294L)) {
            jSONObject.remove(C6520d.f24294L);
        }
        if (jSONObject.has("error")) {
            jSONObject.remove("error");
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(C6520d.f24302T)) {
            jSONObject.remove(C6520d.f24302T);
        }
        if (jSONObject.has(C6520d.f24294L)) {
            jSONObject.remove(C6520d.f24294L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: b */
    private JSONArray m28719b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6574y.m28778a().mo23861a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6520d.f24358p, currentTimeMillis);
            jSONObject.put(C6520d.f24359q, currentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: c */
    private JSONArray m28720c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6574y.m28778a().mo23869d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6520d.f24358p, currentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: a */
    public int mo23834a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    public void mo23835a(JSONObject jSONObject, Context context) {
        int mo23834a = mo23834a(context);
        if (mo23834a != 1) {
            if (mo23834a != 2) {
                if (mo23834a != 3) {
                    return;
                }
                m28718a(jSONObject, false);
                C6541i.m28583a(context).mo23773b(false, true);
            }
            jSONObject.remove(C6520d.f24356n);
            try {
                jSONObject.put(C6520d.f24356n, m28719b());
            } catch (Exception unused) {
            }
        }
        m28718a(jSONObject, true);
        C6541i.m28583a(context).mo23773b(false, true);
    }

    /* renamed from: b */
    public void mo23836b(JSONObject jSONObject, Context context) {
        int mo23834a = mo23834a(context);
        if (mo23834a == 1) {
            if (jSONObject.has(C6520d.f24294L)) {
                jSONObject.remove(C6520d.f24294L);
            }
            if (jSONObject.has(C6520d.f24356n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(C6520d.f24356n);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has(C6520d.f24338au)) {
                            jSONObject2.remove(C6520d.f24338au);
                        }
                        if (jSONObject2.has(C6520d.f24339av)) {
                            jSONObject2.remove(C6520d.f24339av);
                        }
                    }
                } catch (JSONException | Exception unused) {
                }
            }
        } else if (mo23834a == 2) {
            if (jSONObject.has(C6520d.f24294L)) {
                jSONObject.remove(C6520d.f24294L);
            }
            if (jSONObject.has(C6520d.f24356n)) {
                jSONObject.remove(C6520d.f24356n);
            }
            jSONObject.put(C6520d.f24356n, m28720c());
        } else if (mo23834a != 3) {
            return;
        } else {
            if (jSONObject.has(C6520d.f24294L)) {
                jSONObject.remove(C6520d.f24294L);
            }
            jSONObject.remove(C6520d.f24356n);
        }
        C6541i.m28583a(context).mo23767a(false, true);
    }
}
