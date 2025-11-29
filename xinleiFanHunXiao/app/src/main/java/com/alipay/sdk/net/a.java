package com.alipay.sdk.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.i;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.analytics.AopConstants;
import io.reactivex.annotations.SchedulerSupport;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;

/* loaded from: classes.dex */
public final class a {
    private static final String a = "msp";
    private static final String b = "application/octet-stream;binary/octet-stream";
    private static final CookieManager c = new CookieManager();

    /* renamed from: com.alipay.sdk.net.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0013a {
        public final String a;
        public final byte[] b;
        public final Map<String, String> c;

        public C0013a(String str, Map<String, String> map, byte[] bArr) {
            this.a = str;
            this.b = bArr;
            this.c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.a, this.c);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final Map<String, List<String>> a;
        public final String b;
        public final byte[] c;

        public b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.a = map;
            this.b = str;
            this.c = bArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(Context context, C0013a aVar) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream2;
        URL url;
        if (context == null) {
            return null;
        }
        try {
            c.b(com.alipay.sdk.cons.a.x, "conn config: " + aVar);
            url = new URL(aVar.a);
            Proxy a2 = a(context);
            c.b(com.alipay.sdk.cons.a.x, "conn proxy: " + a2);
            if (a2 != null) {
                httpURLConnection = (HttpURLConnection) url.openConnection(a2);
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
            bufferedOutputStream2 = null;
        }
        try {
            System.setProperty("http.keepAlive", "false");
            if (httpURLConnection instanceof HttpsURLConnection) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            }
            if (c.getCookieStore().getCookies().size() > 0) {
                httpURLConnection.setRequestProperty(HttpHeaders.COOKIE, TextUtils.join(i.b, c.getCookieStore().getCookies()));
            }
            httpURLConnection.setConnectTimeout(BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
            httpURLConnection.setReadTimeout(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty("User-Agent", a);
            if (aVar.b == null || aVar.b.length <= 0) {
                httpURLConnection.setRequestMethod(HttpMethods.GET);
            } else {
                httpURLConnection.setRequestMethod(HttpMethods.POST);
                httpURLConnection.setRequestProperty("Content-Type", b);
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                httpURLConnection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
                httpURLConnection.setRequestProperty(HttpHeaders.KEEP_ALIVE, "timeout=180, max=100");
            }
            if (aVar.c != null) {
                for (Map.Entry<String, String> entry : aVar.c.entrySet()) {
                    if (entry.getKey() != null) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
            }
            httpURLConnection.setDoInput(true);
            if (HttpMethods.POST.equals(httpURLConnection.getRequestMethod())) {
                httpURLConnection.setDoOutput(true);
            }
            if (HttpMethods.POST.equals(httpURLConnection.getRequestMethod())) {
                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                try {
                    bufferedOutputStream.write(aVar.b);
                    bufferedOutputStream.flush();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = 0;
                    try {
                        c.a(th);
                        if (httpURLConnection != null) {
                        }
                        if (bufferedInputStream != 0) {
                        }
                        if (bufferedOutputStream != null) {
                        }
                        return null;
                    } catch (Throwable th4) {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable unused) {
                            }
                        }
                        if (bufferedInputStream != 0) {
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        throw th4;
                    }
                }
            } else {
                bufferedOutputStream = null;
            }
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                byte[] a3 = a(bufferedInputStream2);
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                String join = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(",", headerFields.get(null));
                List<String> list = headerFields.get(HttpHeaders.SET_COOKIE);
                if (list != null) {
                    for (String str : list) {
                        List<HttpCookie> parse = HttpCookie.parse(str);
                        if (parse != null && !parse.isEmpty()) {
                            c.getCookieStore().add(url.toURI(), parse.get(0));
                        }
                    }
                }
                b bVar = new b(headerFields, join, a3);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused4) {
                    }
                }
                try {
                    bufferedInputStream2.close();
                } catch (Throwable unused5) {
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused6) {
                    }
                }
                return bVar;
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = bufferedInputStream2;
                bufferedOutputStream = bufferedOutputStream;
                c.a(th);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused7) {
                    }
                }
                if (bufferedInputStream != 0) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable unused8) {
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused9) {
                    }
                }
                return null;
            }
        } catch (Throwable th6) {
            th = th6;
            bufferedOutputStream2 = null;
            bufferedOutputStream = bufferedOutputStream2;
            bufferedInputStream = bufferedOutputStream2;
            c.a(th);
            if (httpURLConnection != null) {
            }
            if (bufferedInputStream != 0) {
            }
            if (bufferedOutputStream != null) {
            }
            return null;
        }
    }

    private static Proxy a(Context context) {
        String c2 = c(context);
        if (c2 != null && !c2.contains("wap")) {
            return null;
        }
        try {
            String property = System.getProperty("https.proxyHost");
            String property2 = System.getProperty("https.proxyPort");
            if (!TextUtils.isEmpty(property)) {
                return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, Integer.parseInt(property2)));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static NetworkInfo b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(Context context) {
        try {
            NetworkInfo b2 = b(context);
            if (b2 != null && b2.isAvailable()) {
                return b2.getType() == 1 ? AopConstants.WIFI : b2.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return SchedulerSupport.NONE;
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, bArr.length);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
