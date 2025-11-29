package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.one.cucumber.utils.C10723w;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.stateless.C16093a;
import com.umeng.commonsdk.stateless.C16101c;
import com.umeng.commonsdk.stateless.C16108g;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.utils.C16443b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.proguard.ag */
/* loaded from: classes3.dex */
public class C16030ag {

    /* renamed from: a */
    private static boolean f49796a;

    /* renamed from: b */
    private static Object f49797b = new Object();

    /* renamed from: a */
    public static void m24421a(final Context context, final Throwable th) {
        if (!f49796a) {
            C16138j.m23900a("walle-crash", "report is " + f49796a);
            new Thread(new Runnable() { // from class: com.umeng.commonsdk.proguard.ag.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (C16030ag.f49797b) {
                            if (!(context == null || th == null || C16030ag.f49796a)) {
                                boolean unused = C16030ag.f49796a = true;
                                C16138j.m23900a("walle-crash", "report thread is " + C16030ag.f49796a);
                                String a = C16033ai.m24417a(th);
                                if (!TextUtils.isEmpty(a)) {
                                    C16108g.m24058a(context, context.getFilesDir() + "/" + C16101c.f50080e + "/" + Base64.encodeToString(C15987c.f49617a.getBytes(), 0), 10);
                                    C16093a aVar = new C16093a();
                                    JSONObject a2 = aVar.m24162a(context);
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put(C16398a.f51310e, a);
                                        jSONObject.put("ts", System.currentTimeMillis());
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put(C10723w.f36408g, jSONObject);
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put(C16443b.f51506r, jSONObject2);
                                        JSONObject a3 = aVar.m24161a(context, a2, jSONObject3, C15987c.f49617a);
                                        if (a3 != null) {
                                            a3.has("exception");
                                        }
                                    } catch (JSONException unused2) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            }).start();
        }
    }
}
