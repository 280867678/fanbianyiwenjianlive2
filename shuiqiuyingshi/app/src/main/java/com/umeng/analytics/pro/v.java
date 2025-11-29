package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.i;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ViewPageTracker.java */
/* loaded from: classes6.dex */
public class v {
    private static final int c = 5;
    private static JSONArray d = new JSONArray();
    private static Object e = new Object();
    private final Map<String, Long> f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    Stack<String> f5102a = new Stack<>();

    /* renamed from: b  reason: collision with root package name */
    com.umeng.analytics.vshelper.a f5103b = PageNameMonitor.getInstance();

    protected int a() {
        return 2;
    }

    public static void a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (e) {
                    jSONArray = d.toString();
                    d = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put("__a", new JSONArray(jSONArray));
                if (jSONObject.length() <= 0) {
                    return;
                }
                i.a(context).a(u.a().c(), jSONObject, i.a.PAGE);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog() && this.f5102a.size() != 0) {
                UMLog.aq(j.F, 0, "\\|", new String[]{"@"}, new String[]{this.f5102a.peek()}, null, null);
            }
            this.f5103b.customPageBegin(str);
            synchronized (this.f) {
                this.f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f5102a.push(str);
                }
            }
        }
    }

    public void b(String str) {
        Long l;
        Context appContext;
        if (!TextUtils.isEmpty(str)) {
            if (this.f.containsKey(str)) {
                synchronized (this.f) {
                    l = this.f.get(str);
                    this.f.remove(str);
                }
                if (l == null) {
                    return;
                }
                if (UMConfigure.isDebugLog() && this.f5102a.size() > 0 && str.equals(this.f5102a.peek())) {
                    this.f5102a.pop();
                }
                long currentTimeMillis = System.currentTimeMillis() - l.longValue();
                synchronized (e) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(d.v, str);
                        jSONObject.put("duration", currentTimeMillis);
                        jSONObject.put(d.x, l);
                        jSONObject.put("type", a());
                        d.put(jSONObject);
                        if (d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                            UMWorkDispatch.sendEvent(appContext, 4099, CoreProtocol.getInstance(appContext), null);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!UMConfigure.isDebugLog() || this.f5102a.size() == 0) {
                    return;
                }
                UMLog.aq(j.E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
            } else if (!UMConfigure.isDebugLog() || this.f5102a.size() != 0) {
            } else {
                UMLog.aq(j.G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
            }
        }
    }

    public void b() {
        String str;
        synchronized (this.f) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    long longValue = entry.getValue().longValue();
                    str = entry.getKey();
                    j = longValue;
                }
            }
        }
        if (str != null) {
            b(str);
        }
    }
}
