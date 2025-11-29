package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6910i;
import com.umeng.analytics.pro.C6922o;
import com.umeng.analytics.vshelper.AbstractC6958a;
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
/* loaded from: classes2.dex */
public class C6940v {

    /* renamed from: c */
    private static final int f27579c = 5;

    /* renamed from: d */
    private static JSONArray f27580d = new JSONArray();

    /* renamed from: e */
    private static Object f27581e = new Object();

    /* renamed from: f */
    private final Map<String, Long> f27584f = new HashMap();

    /* renamed from: a */
    Stack<String> f27582a = new Stack<>();

    /* renamed from: b */
    AbstractC6958a f27583b = PageNameMonitor.getInstance();

    /* renamed from: a */
    public static void m3625a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f27581e) {
                    jSONArray = f27580d.toString();
                    f27580d = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put("__a", new JSONArray(jSONArray));
                if (jSONObject.length() <= 0) {
                    return;
                }
                C6910i.m3802a(context).m3796a(C6937u.m3645a().m3633c(), jSONObject, C6910i.EnumC6912a.PAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    protected int mo3626a() {
        return 2;
    }

    /* renamed from: a */
    public void m3624a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog() && this.f27582a.size() != 0) {
                UMLog.m3492aq(C6914j.f27388F, 0, "\\|", new String[]{"@"}, new String[]{this.f27582a.peek()}, null, null);
            }
            this.f27583b.customPageBegin(str);
            synchronized (this.f27584f) {
                this.f27584f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f27582a.push(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void m3623b() {
        String str;
        synchronized (this.f27584f) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f27584f.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    long longValue = entry.getValue().longValue();
                    str = entry.getKey();
                    j = longValue;
                }
            }
        }
        if (str != null) {
            m3622b(str);
        }
    }

    /* renamed from: b */
    public void m3622b(String str) {
        Long l;
        Context appContext;
        if (!TextUtils.isEmpty(str)) {
            if (!this.f27584f.containsKey(str)) {
                if (!UMConfigure.isDebugLog() || this.f27582a.size() != 0) {
                    return;
                }
                UMLog.m3492aq(C6914j.f27389G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            synchronized (this.f27584f) {
                l = this.f27584f.get(str);
                this.f27584f.remove(str);
            }
            if (l == null) {
                return;
            }
            if (UMConfigure.isDebugLog() && this.f27582a.size() > 0 && str.equals(this.f27582a.peek())) {
                this.f27582a.pop();
            }
            long currentTimeMillis = System.currentTimeMillis() - l.longValue();
            synchronized (f27581e) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6889d.f27283v, str);
                    jSONObject.put("duration", currentTimeMillis);
                    jSONObject.put(C6889d.f27285x, l);
                    jSONObject.put("type", mo3626a());
                    f27580d.put(jSONObject);
                    if (f27580d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                        UMWorkDispatch.sendEvent(appContext, C6922o.C6924a.f27513c, CoreProtocol.getInstance(appContext), null);
                    }
                } catch (Throwable unused) {
                }
            }
            if (!UMConfigure.isDebugLog() || this.f27582a.size() == 0) {
                return;
            }
            UMLog.m3492aq(C6914j.f27387E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
        }
    }
}
