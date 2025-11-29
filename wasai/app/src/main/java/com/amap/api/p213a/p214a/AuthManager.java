package com.amap.api.p213a.p214a;

import android.content.Context;
import android.util.Log;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* renamed from: com.amap.api.a.a.gb */
/* loaded from: classes.dex */
public class AuthManager {

    /* renamed from: a */
    public static int f9871a = -1;

    /* renamed from: b */
    public static String f9872b = "";

    /* renamed from: c */
    private static SDKInfo f9873c = null;

    /* renamed from: d */
    private static String f9874d = "http://apiinit.amap.com/v3/log/init";

    /* renamed from: e */
    private static String f9875e;

    /* renamed from: a */
    private static boolean m15028a(Context context, SDKInfo glVar, boolean z) {
        f9873c = glVar;
        try {
            String a = m15031a();
            HashMap hashMap = new HashMap();
            hashMap.put(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
            hashMap.put("Accept-Encoding", "gzip");
            hashMap.put(HttpConstants.Header.CONNECTION, "Keep-Alive");
            hashMap.put(HttpConstants.Header.USER_AGENT, f9873c.m14906d());
            hashMap.put("X-INFO", ClientInfo.m15018b(context));
            hashMap.put("logversion", "2.1");
            hashMap.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", f9873c.m14909b(), f9873c.m14913a()));
            BaseNetManager a2 = BaseNetManager.m14428a();
            AuthRequest gnVar = new AuthRequest();
            gnVar.setProxy(ProxyUtil.m14924a(context));
            gnVar.m14857a(hashMap);
            gnVar.m14856b(m15030a(context));
            gnVar.m14858a(a);
            return m15027a(a2.mo14389b(gnVar));
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "Auth", "getAuth");
            return true;
        }
    }

    @Deprecated
    /* renamed from: a */
    public static synchronized boolean m15029a(Context context, SDKInfo glVar) {
        boolean a;
        synchronized (AuthManager.class) {
            a = m15028a(context, glVar, false);
        }
        return a;
    }

    /* renamed from: a */
    private static String m15031a() {
        return f9874d;
    }

    /* renamed from: a */
    private static boolean m15027a(byte[] bArr) {
        if (bArr == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2109gm.m14878a(bArr));
            if (jSONObject.has("status")) {
                int i = jSONObject.getInt("status");
                if (i == 1) {
                    f9871a = 1;
                } else if (i == 0) {
                    f9871a = 0;
                }
            }
            if (jSONObject.has("info")) {
                f9872b = jSONObject.getString("info");
            }
            if (f9871a == 0) {
                Log.i("AuthFailure", f9872b);
            }
            return f9871a == 1;
        } catch (JSONException e) {
            BasicLogHandler.m14831a(e, "Auth", "lData");
            return false;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "Auth", "lData");
            return false;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m15030a(Context context) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("resType", "json");
            hashMap.put("encode", "UTF-8");
            String a = ClientInfo.m15026a();
            hashMap.put("ts", a);
            hashMap.put("key", AppInfo.m15053f(context));
            hashMap.put("scode", ClientInfo.m15022a(context, a, C2109gm.m14867d("resType=json&encode=UTF-8&key=" + AppInfo.m15053f(context))));
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "Auth", "gParams");
        }
        return hashMap;
    }
}
