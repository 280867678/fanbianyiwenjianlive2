package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6541i;
import com.umeng.analytics.pro.C6553o;
import com.umeng.analytics.vshelper.AbstractC6589a;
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

/* renamed from: com.umeng.analytics.pro.v */
/* loaded from: classes.dex */
public class C6571v {

    /* renamed from: c */
    private static final int f24660c = 5;

    /* renamed from: d */
    private static JSONArray f24661d = new JSONArray();

    /* renamed from: e */
    private static Object f24662e = new Object();

    /* renamed from: f */
    private final Map<String, Long> f24665f = new HashMap();

    /* renamed from: a */
    Stack<String> f24663a = new Stack<>();

    /* renamed from: b */
    AbstractC6589a f24664b = PageNameMonitor.getInstance();

    /* renamed from: a */
    public static void m28762a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f24662e) {
                    jSONArray = f24661d.toString();
                    f24661d = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put("__a", new JSONArray(jSONArray));
                if (jSONObject.length() <= 0) {
                    return;
                }
                C6541i.m28583a(context).mo23769a(C6568u.m28742a().mo23850c(), jSONObject, C6541i.EnumC6543a.PAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    protected int mo23784a() {
        return 2;
    }

    /* renamed from: a */
    public void mo23853a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog() && this.f24663a.size() != 0) {
                UMLog.m28904aq(C6545j.f24469F, 0, "\\|", new String[]{"@"}, new String[]{this.f24663a.peek()}, null, null);
            }
            this.f24664b.customPageBegin(str);
            synchronized (this.f24665f) {
                this.f24665f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f24663a.push(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void mo23854b() {
        String str;
        synchronized (this.f24665f) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f24665f.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    long longValue = entry.getValue().longValue();
                    str = entry.getKey();
                    j = longValue;
                }
            }
        }
        if (str != null) {
            mo23855b(str);
        }
    }

    /* renamed from: b */
    public void mo23855b(String str) {
        Long l;
        Context appContext;
        if (!TextUtils.isEmpty(str)) {
            if (!this.f24665f.containsKey(str)) {
                if (!UMConfigure.isDebugLog() || this.f24663a.size() != 0) {
                    return;
                }
                UMLog.m28904aq(C6545j.f24470G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            synchronized (this.f24665f) {
                l = this.f24665f.get(str);
                this.f24665f.remove(str);
            }
            if (l == null) {
                return;
            }
            if (UMConfigure.isDebugLog() && this.f24663a.size() > 0 && str.equals(this.f24663a.peek())) {
                this.f24663a.pop();
            }
            long currentTimeMillis = System.currentTimeMillis() - l.longValue();
            synchronized (f24662e) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6520d.f24364v, str);
                    jSONObject.put("duration", currentTimeMillis);
                    jSONObject.put(C6520d.f24366x, l);
                    jSONObject.put("type", mo23784a());
                    f24661d.put(jSONObject);
                    if (f24661d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                        UMWorkDispatch.sendEvent(appContext, C6553o.C6555a.f24594c, CoreProtocol.getInstance(appContext), null);
                    }
                } catch (Throwable unused) {
                }
            }
            if (!UMConfigure.isDebugLog() || this.f24663a.size() == 0) {
                return;
            }
            UMLog.m28904aq(C6545j.f24468E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
        }
    }
}
