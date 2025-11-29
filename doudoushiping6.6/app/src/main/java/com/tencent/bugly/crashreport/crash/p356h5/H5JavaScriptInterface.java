package com.tencent.bugly.crashreport.crash.p356h5;

import android.webkit.JavascriptInterface;
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.inner.InnerApi;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.tencent.bugly.crashreport.crash.h5.H5JavaScriptInterface */
/* loaded from: classes5.dex */
public class H5JavaScriptInterface {

    /* renamed from: a */
    private static HashSet<Integer> f41658a = new HashSet<>();

    /* renamed from: b */
    private String f41659b = null;

    /* renamed from: c */
    private Thread f41660c = null;

    /* renamed from: d */
    private String f41661d = null;

    /* renamed from: e */
    private Map<String, String> f41662e = null;

    private H5JavaScriptInterface() {
    }

    public static H5JavaScriptInterface getInstance(CrashReport.WebViewInterface webViewInterface) {
        String str = null;
        if (webViewInterface == null || f41658a.contains(Integer.valueOf(webViewInterface.hashCode()))) {
            return null;
        }
        H5JavaScriptInterface h5JavaScriptInterface = new H5JavaScriptInterface();
        f41658a.add(Integer.valueOf(webViewInterface.hashCode()));
        h5JavaScriptInterface.f41660c = Thread.currentThread();
        Thread thread = h5JavaScriptInterface.f41660c;
        if (thread != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n");
            for (int i = 2; i < thread.getStackTrace().length; i++) {
                StackTraceElement stackTraceElement = thread.getStackTrace()[i];
                if (!stackTraceElement.toString().contains("crashreport")) {
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
            str = sb.toString();
        }
        h5JavaScriptInterface.f41661d = str;
        HashMap hashMap = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) webViewInterface.getContentDescription());
        hashMap.put("[WebView] ContentDescription", sb2.toString());
        h5JavaScriptInterface.f41662e = hashMap;
        return h5JavaScriptInterface;
    }

    /* renamed from: a */
    private static C12238a m30813a(String str) {
        String string;
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C12238a aVar = new C12238a();
                aVar.f41663a = jSONObject.getString("projectRoot");
                if (aVar.f41663a == null) {
                    return null;
                }
                aVar.f41664b = jSONObject.getString("context");
                if (aVar.f41664b == null) {
                    return null;
                }
                aVar.f41665c = jSONObject.getString("url");
                if (aVar.f41665c == null) {
                    return null;
                }
                aVar.f41666d = jSONObject.getString("userAgent");
                if (aVar.f41666d == null) {
                    return null;
                }
                aVar.f41667e = jSONObject.getString("language");
                if (aVar.f41667e == null) {
                    return null;
                }
                aVar.f41668f = jSONObject.getString("name");
                if (aVar.f41668f == null || aVar.f41668f.equals(Constants.f8361n) || (string = jSONObject.getString("stacktrace")) == null) {
                    return null;
                }
                int indexOf = string.indexOf("\n");
                if (indexOf < 0) {
                    C12296x.m30570d("H5 crash stack's format is wrong!", new Object[0]);
                    return null;
                }
                aVar.f41670h = string.substring(indexOf + 1);
                aVar.f41669g = string.substring(0, indexOf);
                int indexOf2 = aVar.f41669g.indexOf(C16737c.f52579I);
                if (indexOf2 > 0) {
                    aVar.f41669g = aVar.f41669g.substring(indexOf2 + 1);
                }
                aVar.f41671i = jSONObject.getString("file");
                if (aVar.f41668f == null) {
                    return null;
                }
                aVar.f41672j = jSONObject.getLong("lineNumber");
                if (aVar.f41672j < 0) {
                    return null;
                }
                aVar.f41673k = jSONObject.getLong("columnNumber");
                if (aVar.f41673k < 0) {
                    return null;
                }
                C12296x.m30576a("H5 crash information is following: ", new Object[0]);
                C12296x.m30576a("[projectRoot]: " + aVar.f41663a, new Object[0]);
                C12296x.m30576a("[context]: " + aVar.f41664b, new Object[0]);
                C12296x.m30576a("[url]: " + aVar.f41665c, new Object[0]);
                C12296x.m30576a("[userAgent]: " + aVar.f41666d, new Object[0]);
                C12296x.m30576a("[language]: " + aVar.f41667e, new Object[0]);
                C12296x.m30576a("[name]: " + aVar.f41668f, new Object[0]);
                C12296x.m30576a("[message]: " + aVar.f41669g, new Object[0]);
                C12296x.m30576a("[stacktrace]: \n" + aVar.f41670h, new Object[0]);
                C12296x.m30576a("[file]: " + aVar.f41671i, new Object[0]);
                C12296x.m30576a("[lineNumber]: " + aVar.f41672j, new Object[0]);
                C12296x.m30576a("[columnNumber]: " + aVar.f41673k, new Object[0]);
                return aVar;
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    @JavascriptInterface
    public void printLog(String str) {
        C12296x.m30570d("Log from js: %s", str);
    }

    @JavascriptInterface
    public void reportJSException(String str) {
        if (str == null) {
            C12296x.m30570d("Payload from JS is null.", new Object[0]);
            return;
        }
        String b = C12300z.m30512b(str.getBytes());
        String str2 = this.f41659b;
        if (str2 == null || !str2.equals(b)) {
            this.f41659b = b;
            C12296x.m30570d("Handling JS exception ...", new Object[0]);
            C12238a a = m30813a(str);
            if (a == null) {
                C12296x.m30570d("Failed to parse payload.", new Object[0]);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (a.f41663a != null) {
                linkedHashMap2.put("[JS] projectRoot", a.f41663a);
            }
            if (a.f41664b != null) {
                linkedHashMap2.put("[JS] context", a.f41664b);
            }
            if (a.f41665c != null) {
                linkedHashMap2.put("[JS] url", a.f41665c);
            }
            if (a.f41666d != null) {
                linkedHashMap2.put("[JS] userAgent", a.f41666d);
            }
            if (a.f41671i != null) {
                linkedHashMap2.put("[JS] file", a.f41671i);
            }
            if (a.f41672j != 0) {
                linkedHashMap2.put("[JS] lineNumber", Long.toString(a.f41672j));
            }
            linkedHashMap.putAll(linkedHashMap2);
            linkedHashMap.putAll(this.f41662e);
            linkedHashMap.put("Java Stack", this.f41661d);
            Thread thread = this.f41660c;
            if (a != null) {
                InnerApi.postH5CrashAsync(thread, a.f41668f, a.f41669g, a.f41670h, linkedHashMap);
                return;
            }
            return;
        }
        C12296x.m30570d("Same payload from js. Please check whether you've injected bugly.js more than one times.", new Object[0]);
    }
}
