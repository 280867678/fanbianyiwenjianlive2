package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.r */
/* loaded from: classes2.dex */
public class C6930r {

    /* renamed from: a */
    private static final int f27550a = 0;

    /* renamed from: b */
    private static final int f27551b = 1;

    /* renamed from: c */
    private static final int f27552c = 2;

    /* renamed from: d */
    private static final int f27553d = 3;

    /* renamed from: e */
    private final long f27554e;

    /* renamed from: com.umeng.analytics.pro.r$a */
    /* loaded from: classes2.dex */
    private static class C6932a {

        /* renamed from: a */
        public static final C6930r f27555a = new C6930r();

        private C6932a() {
        }
    }

    private C6930r() {
        this.f27554e = 60000L;
    }

    /* renamed from: a */
    public static C6930r m3669a() {
        return C6932a.f27555a;
    }

    /* renamed from: a */
    private void m3666a(JSONObject jSONObject, boolean z) {
        if (!z && jSONObject.has(C6889d.f27275n)) {
            jSONObject.remove(C6889d.f27275n);
        }
        if (jSONObject.has(C6889d.f27213L)) {
            jSONObject.remove(C6889d.f27213L);
        }
        if (jSONObject.has("error")) {
            jSONObject.remove("error");
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(C6889d.f27221T)) {
            jSONObject.remove(C6889d.f27221T);
        }
        if (jSONObject.has(C6889d.f27213L)) {
            jSONObject.remove(C6889d.f27213L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: b */
    private JSONArray m3665b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6943y.m3616a().m3613a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6889d.f27277p, currentTimeMillis);
            jSONObject.put(C6889d.f27278q, currentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: c */
    private JSONArray m3663c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C6943y.m3616a().m3605d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C6889d.f27277p, currentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: a */
    public int m3668a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    public void m3667a(JSONObject jSONObject, Context context) {
        int m3668a = m3668a(context);
        if (m3668a != 1) {
            if (m3668a != 2) {
                if (m3668a != 3) {
                    return;
                }
                m3666a(jSONObject, false);
                C6910i.m3802a(context).m3782b(false, true);
            }
            jSONObject.remove(C6889d.f27275n);
            try {
                jSONObject.put(C6889d.f27275n, m3665b());
            } catch (Exception unused) {
            }
        }
        m3666a(jSONObject, true);
        C6910i.m3802a(context).m3782b(false, true);
    }

    /* renamed from: b */
    public void m3664b(JSONObject jSONObject, Context context) {
        int m3668a = m3668a(context);
        if (m3668a == 1) {
            if (jSONObject.has(C6889d.f27213L)) {
                jSONObject.remove(C6889d.f27213L);
            }
            if (jSONObject.has(C6889d.f27275n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(C6889d.f27275n);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has(C6889d.f27257au)) {
                            jSONObject2.remove(C6889d.f27257au);
                        }
                        if (jSONObject2.has(C6889d.f27258av)) {
                            jSONObject2.remove(C6889d.f27258av);
                        }
                    }
                } catch (JSONException | Exception unused) {
                }
            }
        } else if (m3668a == 2) {
            if (jSONObject.has(C6889d.f27213L)) {
                jSONObject.remove(C6889d.f27213L);
            }
            if (jSONObject.has(C6889d.f27275n)) {
                jSONObject.remove(C6889d.f27275n);
            }
            jSONObject.put(C6889d.f27275n, m3663c());
        } else if (m3668a != 3) {
            return;
        } else {
            if (jSONObject.has(C6889d.f27213L)) {
                jSONObject.remove(C6889d.f27213L);
            }
            jSONObject.remove(C6889d.f27275n);
        }
        C6910i.m3802a(context).m3790a(false, true);
    }
}
