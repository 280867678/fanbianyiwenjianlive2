package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.analytics.pro.UMStoreManager;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.r */
/* loaded from: classes.dex */
public class ViewPageTracker {

    /* renamed from: b */
    private static final int f3838b = 5;

    /* renamed from: c */
    private static JSONArray f3839c = new JSONArray();

    /* renamed from: d */
    private static Object f3840d = new Object();

    /* renamed from: e */
    private final Map<String, Long> f3842e = new HashMap();

    /* renamed from: a */
    public Stack<String> f3841a = new Stack<>();

    /* renamed from: a */
    public static void m11077a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f3840d) {
                    jSONArray = f3839c.toString();
                    f3839c = new JSONArray();
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("__a", new JSONArray(jSONArray));
                    if (jSONObject.length() > 0) {
                        UMStoreManager.m11220a(context).m11215a(SessionTracker.m11094a().m11083c(), jSONObject, UMStoreManager.EnumC0631a.PAGE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public int mo11078a() {
        return 2;
    }

    /* renamed from: b */
    public void m11074b(String str) {
        Long l;
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f3842e.containsKey(str)) {
            synchronized (this.f3842e) {
                l = this.f3842e.get(str);
            }
            if (l != null) {
                if (UMConfigure.isDebugLog() && this.f3841a.size() > 0 && str.equals(this.f3841a.peek())) {
                    this.f3841a.pop();
                }
                long currentTimeMillis = System.currentTimeMillis() - l.longValue();
                synchronized (f3840d) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(UContent.f3545u, str);
                        jSONObject.put("duration", currentTimeMillis);
                        jSONObject.put(UContent.f3547w, l);
                        jSONObject.put("type", mo11078a());
                        f3839c.put(jSONObject);
                        if (f3839c.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                            UMWorkDispatch.sendEvent(appContext, CoreProtocolImpl.C0635a.f3781c, CoreProtocol.getInstance(appContext), null);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (UMConfigure.isDebugLog() && this.f3841a.size() != 0) {
                    UMLog.m10992aq(UMLogAnalytics.f3650E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                }
            }
        } else if (UMConfigure.isDebugLog() && this.f3841a.size() == 0) {
            UMLog.m10992aq(UMLogAnalytics.f3652G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
        }
    }

    /* renamed from: a */
    public void m11076a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog() && this.f3841a.size() != 0) {
                UMLog.m10992aq(UMLogAnalytics.f3651F, 0, "\\|", new String[]{"@"}, new String[]{this.f3841a.peek()}, null, null);
            }
            synchronized (this.f3842e) {
                this.f3842e.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f3841a.push(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void m11075b() {
        String str;
        synchronized (this.f3842e) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f3842e.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    j = entry.getValue().longValue();
                    str = entry.getKey();
                }
            }
        }
        if (str != null) {
            m11074b(str);
        }
    }
}
