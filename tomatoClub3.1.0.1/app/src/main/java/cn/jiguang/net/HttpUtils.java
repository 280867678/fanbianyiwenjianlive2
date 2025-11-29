package cn.jiguang.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import cn.jiguang.d.h.x;
import cn.jiguang.e.c;
import cn.jiguang.g.f;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class HttpUtils {
    public static final String ENCODING_UTF_8 = "UTF-8";
    public static final String EQUAL_SIGN = "=";
    public static final String HTTP_DEFUALT_PROXY = "10.0.0.172";
    public static final String PARAMETERS_SEPARATOR = "&";
    public static final String PATHS_SEPARATOR = "/";
    public static final String URL_AND_PARA_SEPARATOR = "?";

    /* loaded from: classes.dex */
    public abstract class HttpListener {
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0204, code lost:
        if (r9 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0206, code lost:
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017e, code lost:
        if (r9 == null) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103 A[Catch: all -> 0x0139, StackOverflowError -> 0x013e, Exception -> 0x0142, IOException -> 0x0147, MalformedURLException -> 0x014d, TryCatch #11 {MalformedURLException -> 0x014d, IOException -> 0x0147, Exception -> 0x0142, StackOverflowError -> 0x013e, all -> 0x0139, blocks: (B:39:0x00d1, B:52:0x00f3, B:54:0x00f9, B:56:0x0103, B:58:0x010f), top: B:142:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f A[Catch: all -> 0x0139, StackOverflowError -> 0x013e, Exception -> 0x0142, IOException -> 0x0147, MalformedURLException -> 0x014d, TRY_LEAVE, TryCatch #11 {MalformedURLException -> 0x014d, IOException -> 0x0147, Exception -> 0x0142, StackOverflowError -> 0x013e, all -> 0x0139, blocks: (B:39:0x00d1, B:52:0x00f3, B:54:0x00f9, B:56:0x0103, B:58:0x010f), top: B:142:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static HttpResponse a(Context context, HttpRequest httpRequest, boolean z) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream;
        InputStream inputStream2;
        IOException e;
        InputStream inputStream3;
        String str;
        Exception e2;
        InputStream inputStream4;
        HttpURLConnection httpURLConnectionWithProxy;
        HttpsURLConnection httpsURLConnection;
        HostnameVerifier defaultHostVerifier;
        int responseCode;
        byte[] bArr;
        InputStream inputStream5 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        r0 = null;
        InputStream inputStream6 = null;
        inputStream5 = null;
        r0 = null;
        inputStream5 = null;
        r0 = null;
        inputStream5 = null;
        InputStream inputStream7 = null;
        inputStream5 = null;
        HttpURLConnection httpURLConnection3 = null;
        InputStream inputStream8 = null;
        if (httpRequest == null) {
            return null;
        }
        HttpResponse httpResponse = new HttpResponse(httpRequest.getUrl());
        try {
            try {
                httpURLConnectionWithProxy = getHttpURLConnectionWithProxy(context, httpRequest.getUrl());
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpRequest;
            }
        } catch (StackOverflowError unused) {
            inputStream4 = null;
            httpURLConnection2 = null;
        } catch (MalformedURLException unused2) {
            inputStream = null;
            httpURLConnection2 = null;
        } catch (IOException e3) {
            e = e3;
            inputStream3 = null;
            inputStream2 = null;
        } catch (Exception e4) {
            e2 = e4;
            context = 0;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            context = 0;
            httpURLConnection = 0;
        }
        try {
            httpURLConnectionWithProxy.getURL().getPort();
            if (!(httpRequest == null || httpURLConnectionWithProxy == null)) {
                setURLConnection(httpRequest.getRequestProperties(), httpURLConnectionWithProxy);
                if (httpRequest.getConnectTimeout() >= 0) {
                    httpURLConnectionWithProxy.setConnectTimeout(httpRequest.getConnectTimeout());
                }
                if (httpRequest.getReadTimeout() >= 0) {
                    httpURLConnectionWithProxy.setReadTimeout(httpRequest.getReadTimeout());
                }
            }
            if (httpURLConnectionWithProxy instanceof HttpsURLConnection) {
                try {
                    if (httpRequest.getSslTrustManager() != null) {
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, new TrustManager[]{httpRequest.getSslTrustManager()}, new SecureRandom());
                        if (sSLContext != null) {
                            ((HttpsURLConnection) httpURLConnectionWithProxy).setSSLSocketFactory(sSLContext.getSocketFactory());
                        }
                    }
                    if (httpRequest.getHostnameVerifier() != null) {
                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionWithProxy;
                        defaultHostVerifier = httpRequest.getHostnameVerifier();
                    } else {
                        httpsURLConnection = (HttpsURLConnection) httpURLConnectionWithProxy;
                        defaultHostVerifier = new DefaultHostVerifier(httpURLConnectionWithProxy.getURL().getHost());
                    }
                    httpsURLConnection.setHostnameVerifier(defaultHostVerifier);
                } catch (Throwable th4) {
                    c.c("HttpUtils", "set ssl config error:" + th4.getMessage());
                }
            }
            if (z) {
                httpURLConnectionWithProxy.setRequestMethod("POST");
                httpURLConnectionWithProxy.setDoOutput(true);
                httpURLConnectionWithProxy.setDoInput(true);
                byte[] paras = httpRequest.getParas();
                if (paras != null) {
                    httpURLConnectionWithProxy.getOutputStream().write(paras);
                }
            }
            responseCode = httpURLConnectionWithProxy.getResponseCode();
            httpResponse.setResponseCode(responseCode);
            try {
                inputStream2 = httpURLConnectionWithProxy.getInputStream();
            } catch (Throwable unused3) {
                inputStream2 = null;
            }
        } catch (MalformedURLException unused4) {
            httpURLConnection2 = httpURLConnectionWithProxy;
            inputStream = null;
        } catch (IOException e5) {
            e = e5;
            inputStream2 = null;
            httpURLConnection3 = httpURLConnectionWithProxy;
            inputStream3 = null;
        } catch (Exception e6) {
            e2 = e6;
            httpURLConnection = httpURLConnectionWithProxy;
            context = 0;
        } catch (StackOverflowError unused5) {
            httpURLConnection2 = httpURLConnectionWithProxy;
            inputStream4 = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = httpURLConnectionWithProxy;
            context = 0;
            f.a((Closeable) inputStream5);
            f.a((Closeable) context);
            if (httpURLConnection != 0) {
            }
            throw th;
        }
        try {
        } catch (MalformedURLException unused6) {
            httpURLConnection2 = httpURLConnectionWithProxy;
            inputStream = inputStream6;
            inputStream8 = inputStream2;
            httpResponse.setResponseCode(3004);
            httpResponse.setResponseBody("MalformedURLException");
            f.a((Closeable) inputStream8);
            f.a((Closeable) inputStream);
        } catch (IOException e7) {
            e = e7;
            inputStream3 = inputStream6;
            httpURLConnection3 = httpURLConnectionWithProxy;
            try {
                httpResponse.setResponseCode(HttpConstants.NET_ERROR_CODE);
                httpResponse.setResponseBody("网络错误");
                if (e instanceof SocketTimeoutException) {
                    httpResponse.setResponseCode(3001);
                    str = "请求超时";
                } else if (e instanceof UnknownHostException) {
                    httpResponse.setResponseCode(3003);
                    str = "域名无效";
                } else {
                    if (e instanceof SSLHandshakeException) {
                        httpResponse.setResponseCode(3005);
                        str = "SSL失败";
                    }
                    f.a((Closeable) inputStream2);
                    f.a((Closeable) inputStream3);
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                    return httpResponse;
                }
                httpResponse.setResponseBody(str);
                f.a((Closeable) inputStream2);
                f.a((Closeable) inputStream3);
                if (httpURLConnection3 != null) {
                }
                return httpResponse;
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection = httpURLConnection3;
                context = inputStream3;
                inputStream5 = inputStream2;
                f.a((Closeable) inputStream5);
                f.a((Closeable) context);
                if (httpURLConnection != 0) {
                }
                throw th;
            }
        } catch (Exception e8) {
            e2 = e8;
            httpURLConnection = httpURLConnectionWithProxy;
            context = inputStream6;
            inputStream5 = inputStream2;
            try {
                httpResponse.setResponseCode(HttpConstants.UNKNOW_EXECPTION);
                httpResponse.setResponseBody("UNKnow execption" + e2.getMessage());
                f.a((Closeable) inputStream5);
                f.a((Closeable) context);
                if (httpURLConnection != 0) {
                    httpURLConnection.disconnect();
                }
                return httpResponse;
            } catch (Throwable th7) {
                th = th7;
                f.a((Closeable) inputStream5);
                f.a((Closeable) context);
                if (httpURLConnection != 0) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (StackOverflowError unused7) {
            httpURLConnection2 = httpURLConnectionWithProxy;
            inputStream4 = inputStream6;
            inputStream7 = inputStream2;
            httpResponse.setResponseCode(HttpConstants.STACK_OVER_EXECPTION);
            httpResponse.setResponseBody("StackOverflowError");
            f.a((Closeable) inputStream7);
            f.a((Closeable) inputStream4);
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = httpURLConnectionWithProxy;
            context = inputStream6;
            inputStream5 = inputStream2;
            f.a((Closeable) inputStream5);
            f.a((Closeable) context);
            if (httpURLConnection != 0) {
            }
            throw th;
        }
        if (httpRequest.isHaveRspData() && inputStream2 != null) {
            try {
                bArr = readInputStream(inputStream2);
                if (bArr != null) {
                    try {
                        if (httpRequest.isRspDatazip()) {
                            bArr = x.b(bArr);
                        }
                    } catch (Throwable unused8) {
                    }
                }
            } catch (Throwable unused9) {
            }
            if (bArr == null && responseCode != 200 && httpRequest.isNeedErrorInput()) {
                inputStream6 = httpURLConnectionWithProxy.getErrorStream();
                bArr = readInputStream(inputStream6);
            }
            if (bArr != null) {
                httpResponse.setResponseBody(new String(bArr, "UTF-8"));
            }
            if (httpURLConnectionWithProxy != null) {
                httpResponse.setResponseCode(httpURLConnectionWithProxy.getResponseCode());
                httpResponse.setResponseHeader(HttpConstants.EXPIRES, httpURLConnectionWithProxy.getHeaderField("Expires"));
                httpResponse.setResponseHeader(HttpConstants.CACHE_CONTROL, httpURLConnectionWithProxy.getHeaderField("Cache-Control"));
            }
            f.a((Closeable) inputStream2);
            f.a((Closeable) inputStream6);
            if (httpURLConnectionWithProxy != null) {
                httpURLConnectionWithProxy.disconnect();
            }
            return httpResponse;
        }
        bArr = null;
        if (bArr == null) {
            inputStream6 = httpURLConnectionWithProxy.getErrorStream();
            bArr = readInputStream(inputStream6);
        }
        if (bArr != null) {
        }
        if (httpURLConnectionWithProxy != null) {
        }
        f.a((Closeable) inputStream2);
        f.a((Closeable) inputStream6);
        if (httpURLConnectionWithProxy != null) {
        }
        return httpResponse;
    }

    public static String appendParaToUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!str.contains(URL_AND_PARA_SEPARATOR)) {
            sb.append(URL_AND_PARA_SEPARATOR);
        } else {
            sb.append(PARAMETERS_SEPARATOR);
        }
        sb.append(str2);
        sb.append(EQUAL_SIGN);
        sb.append(str3);
        return sb.toString();
    }

    public static HttpURLConnection getHttpURLConnectionWithProxy(Context context, String str) {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        URL url = new URL(str);
        if (context != null) {
            try {
                if (!(context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0 || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null || (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap")))) {
                    return (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(HTTP_DEFUALT_PROXY, 80)));
                }
            } catch (Throwable unused) {
            }
        }
        return (HttpURLConnection) url.openConnection();
    }

    public static String getUrlWithParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String joinParas = joinParas(map);
        if (!TextUtils.isEmpty(joinParas)) {
            sb.append(URL_AND_PARA_SEPARATOR);
            sb.append(joinParas);
        }
        return sb.toString();
    }

    public static String getUrlWithValueEncodeParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String joinParasWithEncodedValue = joinParasWithEncodedValue(map);
        if (!TextUtils.isEmpty(joinParasWithEncodedValue)) {
            sb.append(URL_AND_PARA_SEPARATOR);
            sb.append(joinParasWithEncodedValue);
        }
        return sb.toString();
    }

    public static HttpResponse httpGet(Context context, HttpRequest httpRequest) {
        return a(context, httpRequest, false);
    }

    public static HttpResponse httpGet(Context context, String str) {
        return httpGet(context, new HttpRequest(str));
    }

    public static void httpGet(Context context, HttpRequest httpRequest, HttpListener httpListener) {
        new a(context, httpListener).execute(httpRequest);
    }

    public static void httpGet(Context context, String str, HttpListener httpListener) {
        new b(httpListener, context).execute(str);
    }

    public static String httpGetString(Context context, HttpRequest httpRequest) {
        HttpResponse httpGet = httpGet(context, httpRequest);
        if (httpGet == null) {
            return null;
        }
        return httpGet.getResponseBody();
    }

    public static String httpGetString(Context context, String str) {
        HttpResponse httpGet = httpGet(context, new HttpRequest(str));
        if (httpGet == null) {
            return null;
        }
        return httpGet.getResponseBody();
    }

    public static HttpResponse httpPost(Context context, HttpRequest httpRequest) {
        return a(context, httpRequest, true);
    }

    public static HttpResponse httpPost(Context context, String str) {
        return httpPost(context, new HttpRequest(str));
    }

    public static String httpPostString(Context context, String str) {
        HttpResponse httpPost = httpPost(context, new HttpRequest(str));
        if (httpPost == null) {
            return null;
        }
        return httpPost.getResponseBody();
    }

    public static String httpPostString(Context context, String str, Map<String, String> map) {
        HttpResponse httpPost = httpPost(context, new HttpRequest(str, map));
        if (httpPost == null) {
            return null;
        }
        return httpPost.getResponseBody();
    }

    public static String joinParas(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<String, String> next = it2.next();
            sb.append(next.getKey());
            sb.append(EQUAL_SIGN);
            sb.append(next.getValue());
            if (it2.hasNext()) {
                sb.append(PARAMETERS_SEPARATOR);
            }
        }
        return sb.toString();
    }

    public static String joinParasWithEncodedValue(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, String>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                try {
                    Map.Entry<String, String> next = it2.next();
                    sb.append(next.getKey());
                    sb.append(EQUAL_SIGN);
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    if (it2.hasNext()) {
                        sb.append(PARAMETERS_SEPARATOR);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return sb.toString();
    }

    public static long parseGmtTime(String str) {
        try {
            return cn.jiguang.d.h.c.a("EEE, d MMM yyyy HH:mm:ss z").parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static byte[] readInputStream(InputStream inputStream) {
        return f.a(inputStream);
    }

    public static void setURLConnection(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (!(map == null || map.size() == 0 || httpURLConnection == null)) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
