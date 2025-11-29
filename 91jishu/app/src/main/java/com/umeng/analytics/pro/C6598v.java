package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6568i;
import com.umeng.analytics.pro.C6580o;
import com.umeng.analytics.vshelper.AbstractC6616a;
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
public class C6598v {

    /* renamed from: c */
    private static final int f26821c = 5;

    /* renamed from: d */
    private static JSONArray f26822d = new JSONArray();

    /* renamed from: e */
    private static Object f26823e = new Object();

    /* renamed from: f */
    private final Map<String, Long> f26826f = new HashMap();

    /* renamed from: a */
    Stack<String> f26824a = new Stack<>();

    /* renamed from: b */
    AbstractC6616a f26825b = PageNameMonitor.getInstance();

    /* renamed from: a */
    public static void m3496a(Context context) {
        String jSONArray;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f26823e) {
                    jSONArray = f26822d.toString();
                    f26822d = new JSONArray();
                }
                if (jSONArray.length() <= 0) {
                    return;
                }
                jSONObject.put("__a", new JSONArray(jSONArray));
                if (jSONObject.length() <= 0) {
                    return;
                }
                C6568i.m3673a(context).m3667a(C6595u.m3516a().m3504c(), jSONObject, C6568i.EnumC6570a.PAGE);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    protected int mo3497a() {
        return 2;
    }

    /* renamed from: a */
    public void m3495a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog() && this.f26824a.size() != 0) {
                UMLog.m3363aq(C6572j.f26630F, 0, "\\|", new String[]{"@"}, new String[]{this.f26824a.peek()}, null, null);
            }
            this.f26825b.customPageBegin(str);
            synchronized (this.f26826f) {
                this.f26826f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f26824a.push(str);
                }
            }
        }
    }

    /* renamed from: b */
    public void m3494b() {
        String str;
        synchronized (this.f26826f) {
            str = null;
            long j = 0;
            for (Map.Entry<String, Long> entry : this.f26826f.entrySet()) {
                if (entry.getValue().longValue() > j) {
                    long longValue = entry.getValue().longValue();
                    str = entry.getKey();
                    j = longValue;
                }
            }
        }
        if (str != null) {
            m3493b(str);
        }
    }

    /* renamed from: b */
    public void m3493b(String str) {
        Long l;
        Context appContext;
        if (!TextUtils.isEmpty(str)) {
            if (!this.f26826f.containsKey(str)) {
                if (!UMConfigure.isDebugLog() || this.f26824a.size() != 0) {
                    return;
                }
                UMLog.m3363aq(C6572j.f26631G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            synchronized (this.f26826f) {
                l = this.f26826f.get(str);
                this.f26826f.remove(str);
            }
            if (l == null) {
                return;
            }
            if (UMConfigure.isDebugLog() && this.f26824a.size() > 0 && str.equals(this.f26824a.peek())) {
                this.f26824a.pop();
            }
            long currentTimeMillis = System.currentTimeMillis() - l.longValue();
            synchronized (f26823e) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C6547d.f26525v, str);
                    jSONObject.put("duration", currentTimeMillis);
                    jSONObject.put(C6547d.f26527x, l);
                    jSONObject.put("type", mo3497a());
                    f26822d.put(jSONObject);
                    if (f26822d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                        UMWorkDispatch.sendEvent(appContext, C6580o.C6582a.f26755c, CoreProtocol.getInstance(appContext), null);
                    }
                } catch (Throwable unused) {
                }
            }
            if (!UMConfigure.isDebugLog() || this.f26824a.size() == 0) {
                return;
            }
            UMLog.m3363aq(C6572j.f26629E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
        }
    }
}
