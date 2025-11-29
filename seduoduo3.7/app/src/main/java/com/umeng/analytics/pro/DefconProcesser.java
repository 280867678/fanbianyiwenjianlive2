package com.umeng.analytics.pro;

import android.content.Context;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.umeng.analytics.pro.n */
/* loaded from: classes2.dex */
public class DefconProcesser {

    /* renamed from: a */
    public final long f34233a;

    /* compiled from: DefconProcesser.java */
    /* renamed from: com.umeng.analytics.pro.n$a */
    /* loaded from: classes2.dex */
    private static class C4975a {

        /* renamed from: a */
        public static final DefconProcesser f34234a = new DefconProcesser();
    }

    /* renamed from: a */
    public static DefconProcesser m7242a() {
        return C4975a.f34234a;
    }

    /* renamed from: b */
    public void m7237b(JSONObject jSONObject, Context context) {
        int a = m7241a(context);
        if (a == 1) {
            if (jSONObject.has("active_user")) {
                jSONObject.remove("active_user");
            }
            if (jSONObject.has("sessions")) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("sessions");
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has("_$sp")) {
                            jSONObject2.remove("_$sp");
                        }
                        if (jSONObject2.has("_$pp")) {
                            jSONObject2.remove("_$pp");
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            UMStoreManager.m7337a(context).m7327a(false, true);
        } else if (a == 2) {
            if (jSONObject.has("active_user")) {
                jSONObject.remove("active_user");
            }
            if (jSONObject.has("sessions")) {
                jSONObject.remove("sessions");
            }
            try {
                jSONObject.put("sessions", m7236c());
            } catch (Exception unused2) {
            }
            UMStoreManager.m7337a(context).m7327a(false, true);
        } else if (a == 3) {
            if (jSONObject.has("active_user")) {
                jSONObject.remove("active_user");
            }
            jSONObject.remove("sessions");
            UMStoreManager.m7337a(context).m7327a(false, true);
        }
    }

    /* renamed from: c */
    public final JSONArray m7236c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(VUserManagerService.ATTR_ID, SessionIdManager.m7204a().m7196d(UMGlobalContext.m6796a((Context) null)));
            jSONObject.put("start_time", currentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    public DefconProcesser() {
        this.f34233a = 60000L;
    }

    /* renamed from: a */
    public int m7241a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.m7100a(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    public final void m7239a(JSONObject jSONObject, boolean z) {
        if (!z && jSONObject.has("sessions")) {
            jSONObject.remove("sessions");
        }
        if (jSONObject.has("active_user")) {
            jSONObject.remove("active_user");
        }
        if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)) {
            jSONObject.remove(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has("gkv")) {
            jSONObject.remove("gkv");
        }
        if (jSONObject.has("active_user")) {
            jSONObject.remove("active_user");
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: a */
    public void m7240a(JSONObject jSONObject, Context context) {
        int a = m7241a(context);
        if (a == 1) {
            m7239a(jSONObject, true);
            UMStoreManager.m7337a(context).m7320b(false, true);
        } else if (a == 2) {
            jSONObject.remove("sessions");
            try {
                jSONObject.put("sessions", m7238b());
            } catch (Exception unused) {
            }
            m7239a(jSONObject, true);
            UMStoreManager.m7337a(context).m7320b(false, true);
        } else if (a == 3) {
            m7239a(jSONObject, false);
            UMStoreManager.m7337a(context).m7320b(false, true);
        }
    }

    /* renamed from: b */
    public final JSONArray m7238b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(VUserManagerService.ATTR_ID, SessionIdManager.m7204a().m7202a(UMGlobalContext.m6796a((Context) null)));
            jSONObject.put("start_time", currentTimeMillis);
            jSONObject.put("end_time", currentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
