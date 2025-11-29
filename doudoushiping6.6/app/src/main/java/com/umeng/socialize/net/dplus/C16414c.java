package com.umeng.socialize.net.dplus;

import android.content.Context;
import com.umeng.commonsdk.C15964b;
import com.umeng.commonsdk.stateless.C16093a;
import com.umeng.socialize.net.dplus.cache.C16422e;
import com.umeng.socialize.net.dplus.cache.DplusCacheListener;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16503b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.c */
/* loaded from: classes5.dex */
public class C16414c {

    /* renamed from: a */
    public static String f51403a = "umpx_share";

    /* renamed from: a */
    public static void m22897a(final Context context, final int i, Object obj) {
        C16093a.f50027a = context;
        if (i == 24581) {
            C16422e.m22854a().m22850a(context, (JSONObject) obj, i, new DplusCacheListener() { // from class: com.umeng.socialize.net.dplus.c.1
                @Override // com.umeng.socialize.net.dplus.cache.DplusCacheListener
                /* renamed from: a */
                public void mo22894a(JSONObject jSONObject) {
                }
            });
        } else {
            C16422e.m22854a().m22850a(context, (JSONObject) obj, i, new DplusCacheListener() { // from class: com.umeng.socialize.net.dplus.c.2
                @Override // com.umeng.socialize.net.dplus.cache.DplusCacheListener
                /* renamed from: a */
                public void mo22894a(JSONObject jSONObject) {
                    C16093a aVar = new C16093a();
                    JSONObject a = aVar.m24161a(context, C16414c.m22895b(context, aVar.m24162a(context)), C16422e.m22854a().m22852a(context, i), C16414c.f51403a);
                    if (a == null) {
                        return;
                    }
                    if (!a.has("exception")) {
                        C16422e.m22854a().m22847b(context);
                    } else if (a.optInt("exception") != 101) {
                        C16422e.m22854a().m22847b(context);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22895b(Context context, JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("header");
            if (optJSONObject != null) {
                optJSONObject.put("s_sdk_v", "6.7.1");
                optJSONObject.put(C16398a.f51307b, C16310c.f50895i);
                optJSONObject.put("umid", C15964b.m24707a(context));
                optJSONObject.put("imei", C16503b.m22595a(context));
            }
            jSONObject.put("header", optJSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
