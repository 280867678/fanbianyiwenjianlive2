package cn.jiguang.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.text.TextUtils;
import cn.jiguang.p116f.C1182b;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p136z.C1290a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpUtils {

    /* renamed from: a */
    public static final String f6251a = C1290a.m18826b(new byte[]{32, 0, 14, 41, 38, 38, 63, 1, 23, 43});

    /* loaded from: classes.dex */
    public static abstract class HttpListener {
        /* renamed from: a */
        protected void m19229a() {
        }

        /* renamed from: a */
        protected void m19228a(HttpResponse httpResponse) {
        }
    }

    /* renamed from: cn.jiguang.net.HttpUtils$a */
    /* loaded from: classes.dex */
    private static class AsyncTaskC1223a extends AsyncTask<HttpRequest, Void, HttpResponse> {

        /* renamed from: a */
        private HttpListener f6252a;

        /* renamed from: b */
        private Context f6253b;

        public AsyncTaskC1223a(Context context, HttpListener httpListener) {
            this.f6252a = httpListener;
            this.f6253b = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public HttpResponse doInBackground(HttpRequest... httpRequestArr) {
            if (httpRequestArr == null || httpRequestArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.f6253b, httpRequestArr[0]);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.f6252a;
            if (httpListener != null) {
                httpListener.m19228a(httpResponse);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            HttpListener httpListener = this.f6252a;
            if (httpListener != null) {
                httpListener.m19229a();
            }
        }
    }

    /* renamed from: cn.jiguang.net.HttpUtils$b */
    /* loaded from: classes.dex */
    private static class AsyncTaskC1224b extends AsyncTask<String, Void, HttpResponse> {

        /* renamed from: a */
        private HttpListener f6254a;

        /* renamed from: b */
        private Context f6255b;

        public AsyncTaskC1224b(HttpListener httpListener, Context context) {
            this.f6254a = httpListener;
            this.f6255b = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public HttpResponse doInBackground(String... strArr) {
            if (strArr == null || strArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.f6255b, strArr[0]);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.f6254a;
            if (httpListener != null) {
                httpListener.m19228a(httpResponse);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            HttpListener httpListener = this.f6254a;
            if (httpListener != null) {
                httpListener.m19229a();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:5|(3:123|6|(4:129|7|8|(6:119|10|(2:12|(1:14))|15|(1:17)(1:19)|18)))|(2:23|(16:25|127|26|28|121|29|124|33|(9:117|36|(3:115|38|(1:40))|(1:48)|(1:50)|51|52|(1:54)|108)|42|(3:44|46|48)|(0)|51|52|(0)|108))|27|28|121|29|124|33|(9:117|36|(0)|(0)|(0)|51|52|(0)|108)|42|(0)|(0)|51|52|(0)|108) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0223, code lost:
        if (r9 == null) goto L_0x025c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0257, code lost:
        if (r9 != null) goto L_0x0259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0259, code lost:
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0269, code lost:
        r9.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d5, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d6, code lost:
        cn.jiguang.p097bc.C1037c.m20344c("HttpUtils", "get input stream error:" + r3.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f0, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0140, code lost:
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
        r9 = r7;
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0146, code lost:
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0147, code lost:
        r9 = r7;
        r0 = r3;
        r2 = r2;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014c, code lost:
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014d, code lost:
        r9 = r7;
        r0 = r3;
        r2 = r2;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0152, code lost:
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0153, code lost:
        r9 = r7;
        r0 = r3;
        r2 = r2;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c7, code lost:
        if (r9 != null) goto L_0x0259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01dd, code lost:
        r1.setResponseCode(com.autonavi.amap.mapcore.tools.GLMapStaticValue.AM_PARAMETERNAME_PROCESS_REALCITY);
        r3 = "请求超时";
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ea, code lost:
        if ((r8 instanceof java.net.UnknownHostException) != false) goto L_0x01ec;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ec, code lost:
        r1.setResponseCode(com.autonavi.amap.mapcore.tools.GLMapStaticValue.AM_PARAMETERNAME_REALCITY_ANIMATE);
        r3 = "域名无效";
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f6, code lost:
        if ((r8 instanceof javax.net.ssl.SSLHandshakeException) != false) goto L_0x01f8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f8, code lost:
        r1.setResponseCode(3005);
        r3 = "SSL失败";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0123 A[Catch: all -> 0x0140, Throwable -> 0x0146, IOException -> 0x014c, MalformedURLException -> 0x0152, TryCatch #13 {MalformedURLException -> 0x0152, IOException -> 0x014c, all -> 0x0140, Throwable -> 0x0146, blocks: (B:33:0x00f1, B:46:0x0113, B:48:0x0119, B:50:0x0123, B:51:0x012d), top: B:124:0x00f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01dd A[Catch: all -> 0x025d, TryCatch #20 {all -> 0x025d, blocks: (B:83:0x018b, B:89:0x01d1, B:91:0x01dd, B:92:0x01e4, B:93:0x01e8, B:95:0x01ec, B:96:0x01f4, B:98:0x01f8, B:99:0x0200, B:104:0x022a), top: B:123:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e8 A[Catch: all -> 0x025d, TryCatch #20 {all -> 0x025d, blocks: (B:83:0x018b, B:89:0x01d1, B:91:0x01dd, B:92:0x01e4, B:93:0x01e8, B:95:0x01ec, B:96:0x01f4, B:98:0x01f8, B:99:0x0200, B:104:0x022a), top: B:123:0x000d }] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static cn.jiguang.net.HttpResponse m19232a(android.content.Context r7, cn.jiguang.net.HttpRequest r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.net.HttpUtils.m19232a(android.content.Context, cn.jiguang.net.HttpRequest, boolean):cn.jiguang.net.HttpResponse");
    }

    /* renamed from: a */
    private static void m19231a(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        if (httpRequest != null && httpURLConnection != null) {
            setURLConnection(httpRequest.getRequestProperties(), httpURLConnection);
            if (httpRequest.getConnectTimeout() >= 0) {
                httpURLConnection.setConnectTimeout(httpRequest.getConnectTimeout());
            }
            if (httpRequest.getReadTimeout() >= 0) {
                httpURLConnection.setReadTimeout(httpRequest.getReadTimeout());
            }
        }
    }

    /* renamed from: a */
    private static void m19230a(HttpURLConnection httpURLConnection, HttpResponse httpResponse) {
        if (httpResponse != null && httpURLConnection != null) {
            httpResponse.setResponseCode(httpURLConnection.getResponseCode());
            httpResponse.setResponseHeader("expires", httpURLConnection.getHeaderField(COSRequestHeaderKey.EXPIRES));
            httpResponse.setResponseHeader("cache-control", httpURLConnection.getHeaderField(COSRequestHeaderKey.CACHE_CONTROL));
        }
    }

    public static String appendParaToUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(!str.contains("?") ? "?" : ContainerUtils.FIELD_DELIMITER);
        sb.append(str2);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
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
                    return (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(f6251a, 80)));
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
            sb.append("?");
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
            sb.append("?");
            sb.append(joinParasWithEncodedValue);
        }
        return sb.toString();
    }

    public static HttpResponse httpGet(Context context, HttpRequest httpRequest) {
        return m19232a(context, httpRequest, false);
    }

    public static HttpResponse httpGet(Context context, String str) {
        return httpGet(context, new HttpRequest(str));
    }

    public static void httpGet(Context context, HttpRequest httpRequest, HttpListener httpListener) {
        new AsyncTaskC1223a(context, httpListener).execute(httpRequest);
    }

    public static void httpGet(Context context, String str, HttpListener httpListener) {
        new AsyncTaskC1224b(httpListener, context).execute(str);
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
        return m19232a(context, httpRequest, true);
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
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(next.getValue());
            if (it2.hasNext()) {
                sb.append(ContainerUtils.FIELD_DELIMITER);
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
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    if (it2.hasNext()) {
                        sb.append(ContainerUtils.FIELD_DELIMITER);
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
            return C1182b.m19465a("EEE, d MMM yyyy HH:mm:ss z").parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static byte[] readInputStream(InputStream inputStream) {
        return C1191i.m19393b(inputStream);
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
