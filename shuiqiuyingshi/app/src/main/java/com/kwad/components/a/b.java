package com.kwad.components.a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.google.common.net.HttpHeaders;
import com.kwad.components.a.b.b;
import com.kwad.components.a.b.c;
import com.kwad.sdk.crash.utils.g;
import com.kwad.sdk.utils.o;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, com.kwad.components.a.kwai.b> f1363a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, String> f1364b = new ConcurrentHashMap();

    public static WebResourceResponse a(Context context, String str, com.kwad.sdk.e.kwai.b bVar, b.a aVar, boolean z) {
        com.kwad.components.a.kwai.b bVar2;
        try {
            bVar2 = a(context, bVar, str);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            aVar.f1367a = "获取配置文件失败" + Log.getStackTraceString(e);
            bVar2 = null;
        }
        if (bVar2 == null) {
            a(z, "获取配置文件失败");
            aVar.f1367a = "获取配置文件失败";
            return null;
        } else if (TextUtils.isEmpty(bVar2.f)) {
            a(z, "getResource [" + str + "] getFilePath from url fail");
            aVar.f1367a = "getFilePath from url fail";
            return null;
        } else if (!c.a(bVar2.d)) {
            a(z, "mimetype为: " + bVar2.d + "不在拦截范围的文件");
            aVar.f1367a = "mimetype为: " + bVar2.d + "不在拦截范围的文件";
            return null;
        } else {
            BufferedInputStream a2 = o.a(bVar2.f);
            if (a2 != null) {
                return a(a2, bVar2);
            }
            a(z, "getResource [" + str + "] inputStream is null");
            StringBuilder sb = new StringBuilder("inputStream is null,本地加载路径：");
            sb.append(bVar2.f);
            aVar.f1367a = sb.toString();
            return null;
        }
    }

    private static WebResourceResponse a(InputStream inputStream, com.kwad.components.a.kwai.b bVar) {
        String str = bVar.d;
        if (Build.VERSION.SDK_INT >= 21) {
            HashMap hashMap = new HashMap();
            hashMap.put(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, bVar.e.f1369a);
            hashMap.put(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, "true");
            hashMap.put(HttpHeaders.TIMING_ALLOW_ORIGIN, bVar.e.f1370b);
            hashMap.put("content-type", str);
            hashMap.put("Date", bVar.e.d);
            hashMap.put("union-cache ", "1");
            return new WebResourceResponse(bVar.d, "", bVar.f1371a, "OK", hashMap, inputStream);
        }
        return new WebResourceResponse(str, "UTF-8", inputStream);
    }

    private static com.kwad.components.a.kwai.b a(Context context, com.kwad.sdk.e.kwai.b bVar, String str) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream = null;
        try {
            String b2 = b(bVar.f3610a);
            com.kwad.components.a.kwai.b a2 = !TextUtils.isEmpty(b2) ? a(a(b2, str)) : null;
            if (a2 != null) {
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                return a2;
            }
            String d = com.kwad.components.a.b.a.d(context, bVar.f3611b);
            if (d == null) {
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                return null;
            }
            File file = new File(d);
            if (!file.exists()) {
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                com.kwad.sdk.crash.utils.b.a((Closeable) null);
                return null;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                inputStreamReader = null;
            }
            try {
                String a3 = g.a(inputStreamReader);
                if (TextUtils.isEmpty(a3)) {
                    com.kwad.sdk.crash.utils.b.a(fileInputStream2);
                    com.kwad.sdk.crash.utils.b.a(inputStreamReader);
                    return null;
                }
                JSONObject jSONObject = new JSONObject(a3);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    com.kwad.components.a.kwai.b bVar2 = new com.kwad.components.a.kwai.b();
                    bVar2.parseJson(jSONObject2);
                    String host = Uri.parse("https://" + next).getHost();
                    bVar2.g = host;
                    bVar2.f = com.kwad.components.a.b.a.c(context, bVar.f3611b) + "/" + next;
                    if (TextUtils.isEmpty(bVar2.d)) {
                        bVar2.d = URLConnection.getFileNameMap().getContentTypeFor(bVar2.f);
                    }
                    a(next, bVar2);
                    b2 = host;
                }
                b(bVar.f3610a, b2);
                com.kwad.components.a.kwai.b a4 = a(a(b2, str));
                com.kwad.sdk.crash.utils.b.a(fileInputStream2);
                com.kwad.sdk.crash.utils.b.a(inputStreamReader);
                return a4;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                com.kwad.sdk.crash.utils.b.a(fileInputStream);
                com.kwad.sdk.crash.utils.b.a(inputStreamReader);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }

    private static com.kwad.components.a.kwai.b a(String str) {
        return f1363a.get(String.valueOf(str.hashCode()));
    }

    private static String a(String str, String str2) {
        return str + Uri.parse(str2).getPath();
    }

    private static void a(String str, com.kwad.components.a.kwai.b bVar) {
        f1363a.put(String.valueOf(str.hashCode()), bVar);
    }

    private static void a(boolean z, String str) {
        if (z) {
            return;
        }
        com.kwad.sdk.core.d.b.a("HybridResourceManager", str);
    }

    private static String b(String str) {
        return f1364b.get(str);
    }

    private static void b(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        f1364b.put(str, str2);
    }
}
