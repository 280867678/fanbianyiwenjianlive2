package com.youdao.sdk.p449a;

import android.content.Context;
import android.net.http.AndroidHttpClient;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.youdao.sdk.app.other.C17342j;
import com.youdao.sdk.app.other.C17344l;
import com.youdao.sdk.app.other.C17346n;
import com.youdao.sdk.app.other.C17356w;
import com.youdao.sdk.app.other.EnumC17357x;
import com.youdao.sdk.app.other.RunnableC17343k;
import com.youdao.sdk.app.other.RunnableC17345m;
import com.youdao.sdk.app.other.RunnableC17347o;
import java.util.Arrays;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* renamed from: com.youdao.sdk.a.e */
/* loaded from: classes5.dex */
public class C17313e {

    /* renamed from: a */
    private static final int f55045a = 10000;

    /* renamed from: b */
    private static final int f55046b = 10000;

    /* renamed from: c */
    private static String f55047c;

    /* renamed from: a */
    public static AndroidHttpClient m18807a() {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(C17356w.m18619a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, 10000);
        HttpConnectionParams.setSoTimeout(params, 10000);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }

    /* renamed from: a */
    public static AndroidHttpClient m18806a(int i) {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(C17356w.m18619a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i);
        HttpConnectionParams.setSoTimeout(params, i);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }

    /* renamed from: a */
    public static HttpGet m18803a(String str, Context context) {
        HttpGet httpGet = new HttpGet(str);
        if (m18801b() == null && context != null) {
            m18804a(new WebView(context).getSettings().getUserAgentString());
        }
        String b = m18801b();
        if (b != null) {
            httpGet.addHeader(EnumC17357x.USER_AGENT.getKey(), b);
        }
        return httpGet;
    }

    /* renamed from: b */
    public static HttpPost m18800b(String str, Context context) {
        HttpPost httpPost = new HttpPost(str);
        if (m18801b() == null && context != null) {
            m18804a(new WebView(context).getSettings().getUserAgentString());
        }
        String b = m18801b();
        if (b != null) {
            httpPost.addHeader(EnumC17357x.USER_AGENT.getKey(), b);
        }
        return httpPost;
    }

    /* renamed from: a */
    public static void m18805a(Iterable<String> iterable, Context context) {
        if (iterable != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC17343k(iterable, context.getApplicationContext(), new C17342j()));
        }
    }

    /* renamed from: c */
    public static void m18798c(String str, Context context) {
        m18805a(Arrays.asList(str), context);
    }

    /* renamed from: a */
    public static void m18802a(String str, Context context, Map<String, String> map) {
        if (str != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC17345m(str, context.getApplicationContext(), map, new C17344l()));
        }
    }

    /* renamed from: b */
    public static void m18799b(String str, Context context, Map<String, String> map) {
        if (str != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC17347o(str, context.getApplicationContext(), map, new C17346n()));
        }
    }

    /* renamed from: b */
    public static synchronized String m18801b() {
        String str;
        synchronized (C17313e.class) {
            str = f55047c;
        }
        return str;
    }

    /* renamed from: a */
    public static synchronized void m18804a(String str) {
        synchronized (C17313e.class) {
            f55047c = str;
        }
    }
}
