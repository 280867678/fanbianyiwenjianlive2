package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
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
/* loaded from: classes2.dex */
public class ViewPageTracker {

    /* renamed from: a */
    public static JSONArray f34246a = new JSONArray();

    /* renamed from: b */
    public static Object f34247b = new Object();

    /* renamed from: c */
    public final Map<String, Long> f34248c = new HashMap();

    /* renamed from: d */
    public Stack<String> f34249d = new Stack<>();

    /* renamed from: a */
    public static void m7212a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f34247b) {
                    jSONArray = f34246a.toString();
                    f34246a = new JSONArray();
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("__a", new JSONArray(jSONArray));
                    if (jSONObject.length() > 0) {
                        UMStoreManager.m7337a(context).m7332a(SessionTracker.m7229a().m7218c(), jSONObject, UMStoreManager.EnumC4966a.PAGE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public int mo7213a() {
        return 2;
    }

    /* renamed from: b */
    public void m7209b(String str) {
        Long l;
        Context a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f34248c.containsKey(str)) {
            synchronized (this.f34248c) {
                l = this.f34248c.get(str);
            }
            if (l != null) {
                if (UMConfigure.m7137a() && this.f34249d.size() > 0 && str.equals(this.f34249d.peek())) {
                    this.f34249d.pop();
                }
                long currentTimeMillis = System.currentTimeMillis() - l.longValue();
                synchronized (f34247b) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("page_name", str);
                        jSONObject.put("duration", currentTimeMillis);
                        jSONObject.put("page_start", l);
                        jSONObject.put("type", mo7213a());
                        f34246a.put(jSONObject);
                        if (f34246a.length() >= 5 && (a = UMGlobalContext.m6796a((Context) null)) != null) {
                            UMWorkDispatch.m7065a(a, 4099, CoreProtocol.m7387a(a), null);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (UMConfigure.m7137a() && this.f34249d.size() != 0) {
                    UMLog.m7115a(UMLogAnalytics.f34104B, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                }
            }
        } else if (UMConfigure.m7137a() && this.f34249d.size() == 0) {
            UMLog.m7115a(UMLogAnalytics.f34108D, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
        }
    }

    /* renamed from: a */
    public void m7211a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.m7137a() && this.f34249d.size() != 0) {
                UMLog.m7115a(UMLogAnalytics.f34106C, 0, "\\|", new String[]{"@"}, new String[]{this.f34249d.peek()}, null, null);
            }
            synchronized (this.f34248c) {
                this.f34248c.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.m7137a()) {
                    this.f34249d.push(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void m7210b() {
        String str;
        synchronized (this.f34248c) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f34248c.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    j = entry.getValue().longValue();
                    str = entry.getKey();
                }
            }
        }
        if (str != null) {
            m7209b(str);
        }
    }
}
