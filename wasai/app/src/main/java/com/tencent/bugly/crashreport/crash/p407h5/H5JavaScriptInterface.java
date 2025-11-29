package com.tencent.bugly.crashreport.crash.p407h5;

import android.webkit.JavascriptInterface;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.inner.InnerApi;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.open.SocialConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.h5.H5JavaScriptInterface */
/* loaded from: classes.dex */
public class H5JavaScriptInterface {

    /* renamed from: a */
    private static HashSet<Integer> f18323a = new HashSet<>();

    /* renamed from: b */
    private String f18324b = null;

    /* renamed from: c */
    private Thread f18325c = null;

    /* renamed from: d */
    private String f18326d = null;

    /* renamed from: e */
    private Map<String, String> f18327e = null;

    private H5JavaScriptInterface() {
    }

    public static H5JavaScriptInterface getInstance(CrashReport.WebViewInterface webViewInterface) {
        String str = null;
        if (webViewInterface == null || f18323a.contains(Integer.valueOf(webViewInterface.hashCode()))) {
            return null;
        }
        H5JavaScriptInterface h5JavaScriptInterface = new H5JavaScriptInterface();
        f18323a.add(Integer.valueOf(webViewInterface.hashCode()));
        h5JavaScriptInterface.f18325c = Thread.currentThread();
        Thread thread = h5JavaScriptInterface.f18325c;
        if (thread != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            for (int i = 2; i < thread.getStackTrace().length; i++) {
                StackTraceElement stackTraceElement = thread.getStackTrace()[i];
                if (!stackTraceElement.toString().contains("crashreport")) {
                    sb.append(stackTraceElement.toString());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
            }
            str = sb.toString();
        }
        h5JavaScriptInterface.f18326d = str;
        HashMap hashMap = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) webViewInterface.getContentDescription());
        hashMap.put("[WebView] ContentDescription", sb2.toString());
        h5JavaScriptInterface.f18327e = hashMap;
        return h5JavaScriptInterface;
    }

    /* renamed from: a */
    private static C3917a m6085a(String str) {
        String string;
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C3917a aVar = new C3917a();
            aVar.f18328a = jSONObject.getString("projectRoot");
            if (aVar.f18328a == null) {
                return null;
            }
            aVar.f18329b = jSONObject.getString("context");
            if (aVar.f18329b == null) {
                return null;
            }
            aVar.f18330c = jSONObject.getString(SocialConstants.PARAM_URL);
            if (aVar.f18330c == null) {
                return null;
            }
            aVar.f18331d = jSONObject.getString("userAgent");
            if (aVar.f18331d == null) {
                return null;
            }
            aVar.f18332e = jSONObject.getString("language");
            if (aVar.f18332e == null) {
                return null;
            }
            aVar.f18333f = jSONObject.getString("name");
            if (aVar.f18333f == null || aVar.f18333f.equals("null") || (string = jSONObject.getString("stacktrace")) == null) {
                return null;
            }
            int indexOf = string.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
            if (indexOf < 0) {
                C3971x.m5865d("H5 crash stack's format is wrong!", new Object[0]);
                return null;
            }
            aVar.f18335h = string.substring(indexOf + 1);
            aVar.f18334g = string.substring(0, indexOf);
            int indexOf2 = aVar.f18334g.indexOf(":");
            if (indexOf2 > 0) {
                aVar.f18334g = aVar.f18334g.substring(indexOf2 + 1);
            }
            aVar.f18336i = jSONObject.getString("file");
            if (aVar.f18333f == null) {
                return null;
            }
            aVar.f18337j = jSONObject.getLong("lineNumber");
            if (aVar.f18337j < 0) {
                return null;
            }
            aVar.f18338k = jSONObject.getLong("columnNumber");
            if (aVar.f18338k < 0) {
                return null;
            }
            C3971x.m5871a("H5 crash information is following: ", new Object[0]);
            C3971x.m5871a("[projectRoot]: " + aVar.f18328a, new Object[0]);
            C3971x.m5871a("[context]: " + aVar.f18329b, new Object[0]);
            C3971x.m5871a("[url]: " + aVar.f18330c, new Object[0]);
            C3971x.m5871a("[userAgent]: " + aVar.f18331d, new Object[0]);
            C3971x.m5871a("[language]: " + aVar.f18332e, new Object[0]);
            C3971x.m5871a("[name]: " + aVar.f18333f, new Object[0]);
            C3971x.m5871a("[message]: " + aVar.f18334g, new Object[0]);
            C3971x.m5871a("[stacktrace]: \n" + aVar.f18335h, new Object[0]);
            C3971x.m5871a("[file]: " + aVar.f18336i, new Object[0]);
            C3971x.m5871a("[lineNumber]: " + aVar.f18337j, new Object[0]);
            C3971x.m5871a("[columnNumber]: " + aVar.f18338k, new Object[0]);
            return aVar;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    @JavascriptInterface
    public void printLog(String str) {
        C3971x.m5865d("Log from js: %s", str);
    }

    @JavascriptInterface
    public void reportJSException(String str) {
        if (str == null) {
            C3971x.m5865d("Payload from JS is null.", new Object[0]);
            return;
        }
        String a = C3975z.m5822a(str.getBytes());
        String str2 = this.f18324b;
        if (str2 == null || !str2.equals(a)) {
            this.f18324b = a;
            C3971x.m5865d("Handling JS exception ...", new Object[0]);
            C3917a a2 = m6085a(str);
            if (a2 == null) {
                C3971x.m5865d("Failed to parse payload.", new Object[0]);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (a2.f18328a != null) {
                linkedHashMap2.put("[JS] projectRoot", a2.f18328a);
            }
            if (a2.f18329b != null) {
                linkedHashMap2.put("[JS] context", a2.f18329b);
            }
            if (a2.f18330c != null) {
                linkedHashMap2.put("[JS] url", a2.f18330c);
            }
            if (a2.f18331d != null) {
                linkedHashMap2.put("[JS] userAgent", a2.f18331d);
            }
            if (a2.f18336i != null) {
                linkedHashMap2.put("[JS] file", a2.f18336i);
            }
            if (a2.f18337j != 0) {
                linkedHashMap2.put("[JS] lineNumber", Long.toString(a2.f18337j));
            }
            linkedHashMap.putAll(linkedHashMap2);
            linkedHashMap.putAll(this.f18327e);
            linkedHashMap.put("Java Stack", this.f18326d);
            Thread thread = this.f18325c;
            if (a2 != null) {
                InnerApi.postH5CrashAsync(thread, a2.f18333f, a2.f18334g, a2.f18335h, linkedHashMap);
                return;
            }
            return;
        }
        C3971x.m5865d("Same payload from js. Please check whether you've injected bugly.js more than one times.", new Object[0]);
    }
}
