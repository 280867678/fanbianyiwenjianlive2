package com.youdao.sdk.common;

import android.content.Context;
import android.net.http.AndroidHttpClient;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.youdao.sdk.app.other.C8942j;
import com.youdao.sdk.app.other.C8944l;
import com.youdao.sdk.app.other.C8946n;
import com.youdao.sdk.app.other.C8956w;
import com.youdao.sdk.app.other.EnumC8957x;
import com.youdao.sdk.app.other.RunnableC8943k;
import com.youdao.sdk.app.other.RunnableC8945m;
import com.youdao.sdk.app.other.RunnableC8947o;
import java.util.Arrays;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes10.dex */
public class HttpClient {
    private static final int CONNECTION_TIMEOUT = 10000;
    private static final int SOCKET_TIMEOUT = 10000;
    private static String sWebViewUserAgent;

    public static AndroidHttpClient getHttpClient() {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(C8956w.m167a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, 10000);
        HttpConnectionParams.setSoTimeout(params, 10000);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }

    public static AndroidHttpClient getHttpClient(int i) {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(C8956w.m167a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i);
        HttpConnectionParams.setSoTimeout(params, i);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }

    public static HttpGet initializeHttpGet(String str, Context context) {
        HttpGet httpGet = new HttpGet(str);
        if (getWebViewUserAgent() == null && context != null) {
            setWebViewUserAgent(new WebView(context).getSettings().getUserAgentString());
        }
        String webViewUserAgent = getWebViewUserAgent();
        if (webViewUserAgent != null) {
            httpGet.addHeader(EnumC8957x.USER_AGENT.getKey(), webViewUserAgent);
        }
        return httpGet;
    }

    public static HttpPost initializeHttpPost(String str, Context context) {
        HttpPost httpPost = new HttpPost(str);
        if (getWebViewUserAgent() == null && context != null) {
            setWebViewUserAgent(new WebView(context).getSettings().getUserAgentString());
        }
        String webViewUserAgent = getWebViewUserAgent();
        if (webViewUserAgent != null) {
            httpPost.addHeader(EnumC8957x.USER_AGENT.getKey(), webViewUserAgent);
        }
        return httpPost;
    }

    public static void makeTrackingHttpRequest(Iterable<String> iterable, Context context) {
        if (iterable != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC8943k(iterable, context.getApplicationContext(), new C8942j()));
        }
    }

    public static void makeTrackingHttpRequest(String str, Context context) {
        makeTrackingHttpRequest(Arrays.asList(str), context);
    }

    public static void makeTrackingHttpRequestByPost(String str, Context context, Map<String, String> map) {
        if (str != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC8945m(str, context.getApplicationContext(), map, new C8944l()));
        }
    }

    public static void makeOffLineBrandTrackingHttpRequestByPost(String str, Context context, Map<String, String> map) {
        if (str != null && context != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC8947o(str, context.getApplicationContext(), map, new C8946n()));
        }
    }

    public static synchronized String getWebViewUserAgent() {
        String str;
        synchronized (HttpClient.class) {
            str = sWebViewUserAgent;
        }
        return str;
    }

    public static synchronized void setWebViewUserAgent(String str) {
        synchronized (HttpClient.class) {
            sWebViewUserAgent = str;
        }
    }
}
