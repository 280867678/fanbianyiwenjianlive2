package cn.jpush.android.p148h;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.p137a.C1301b;
import cn.jpush.android.p145e.AbstractC1359c;
import cn.jpush.android.p145e.C1358b;
import cn.jpush.android.p146f.C1360a;
import cn.jpush.android.p146f.C1361b;
import cn.jpush.android.p146f.C1362c;
import cn.jpush.android.p146f.C1364e;
import cn.jpush.android.p149i.C1386b;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.h.a */
/* loaded from: classes.dex */
public final class C1370a {
    /* renamed from: a */
    public static void m18401a(Context context, String str, AbstractC1359c cVar) {
        if (TextUtils.isEmpty(str)) {
            C1386b.m18309g("PushPlatformManager", "appId is empty");
            if (cVar != null) {
                cVar.mo18417a(new C1358b(C1364e.f6768b, "", "appId is empty"));
            }
        } else if (str.length() != 24) {
            C1386b.m18309g("PushPlatformManager", "Invalid appId : " + str + ", Please check your appId again!");
            if (cVar != null) {
                cVar.mo18417a(new C1358b(C1364e.f6768b, "", "Invalid appId"));
            }
        } else {
            try {
                String b = C1301b.m18787b(context);
                if (!TextUtils.isEmpty(b)) {
                    C1386b.m18312d("PushPlatformManager", "has register,token:" + b);
                    if (cVar != null) {
                        cVar.mo18417a(new C1358b(0, b, "has register"));
                        return;
                    }
                    return;
                }
                C1362c.f6755b = str;
                C1386b.m18314b("PushPlatformManager", "register: appId - " + str);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("JPUSH_APPKEY", str);
                jSONObject.put("FIRST_REQUESTA", C1301b.m18786c(context));
                C1301b.m18785d(context);
                long a = C1362c.m18412a();
                C1360a.m18414a(new C1361b("ups.register", a), cVar);
                C1362c.m18410a(context, "ups.register", a, jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
