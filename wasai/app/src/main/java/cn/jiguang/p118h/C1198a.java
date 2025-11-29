package cn.jiguang.p118h;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import cn.jpush.android.api.JThirdPlatFormInterface;
import org.json.JSONObject;

/* renamed from: cn.jiguang.h.a */
/* loaded from: classes.dex */
public class C1198a {

    /* renamed from: a */
    private static long f6150a;

    /* renamed from: a */
    public static void m19307a(Context context, int i) {
        C0972a.m20678b("JAnalytics", "sendStartAPP:" + i);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f6150a < 2000) {
            C0972a.m20678b("JAnalytics", "sendStartAPP return:" + i);
            return;
        }
        f6150a = currentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i);
        } catch (Throwable unused) {
        }
        m19306a(context, 2021, "Start the APP", jSONObject);
    }

    /* renamed from: a */
    public static void m19306a(Context context, int i, String str, JSONObject jSONObject) {
        m19305b(context, i, str, jSONObject);
    }

    /* renamed from: b */
    public static void m19305b(Context context, int i, String str, JSONObject jSONObject) {
        if (context == null) {
            C0972a.m20673g("JAnalytics", "reportPushAnylysis NULL context");
        } else if (C1232d.m19107c()) {
            Bundle bundle = new Bundle();
            bundle.putInt(JThirdPlatFormInterface.KEY_CODE, i);
            bundle.putString("msg", str);
            JCoreManager.onEvent(context, null, 87, null, bundle, jSONObject);
        }
    }
}
