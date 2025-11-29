package com.alipay.sdk.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1047i;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.seven.movie.commonres.utils.CommonUtils;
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

/* renamed from: com.alipay.sdk.net.a */
/* loaded from: classes.dex */
public final class C1015a {

    /* renamed from: a */
    private static final String f518a = "msp";

    /* renamed from: b */
    private static final String f519b = "application/octet-stream;binary/octet-stream";

    /* renamed from: c */
    private static final CookieManager f520c = new CookieManager();

    /* renamed from: com.alipay.sdk.net.a$a */
    /* loaded from: classes.dex */
    public static final class C1016a {

        /* renamed from: a */
        public final String f521a;

        /* renamed from: b */
        public final byte[] f522b;

        /* renamed from: c */
        public final Map<String, String> f523c;

        public C1016a(String str, Map<String, String> map, byte[] bArr) {
            this.f521a = str;
            this.f522b = bArr;
            this.f523c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f521a, this.f523c);
        }
    }

    /* renamed from: com.alipay.sdk.net.a$b */
    /* loaded from: classes.dex */
    public static final class C1017b {

        /* renamed from: a */
        public final Map<String, List<String>> f524a;

        /* renamed from: b */
        public final String f525b;

        /* renamed from: c */
        public final byte[] f526c;

        public C1017b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f524a = map;
            this.f525b = str;
            this.f526c = bArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1017b m2149a(Context context, C1016a aVar) {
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
            C1040c.m2030b(C1001a.f431x, "conn config: " + aVar);
            url = new URL(aVar.f521a);
            Proxy a = m2150a(context);
            C1040c.m2030b(C1001a.f431x, "conn proxy: " + a);
            if (a != null) {
                httpURLConnection = (HttpURLConnection) url.openConnection(a);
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
            if (f520c.getCookieStore().getCookies().size() > 0) {
                httpURLConnection.setRequestProperty(HttpHeaders.COOKIE, TextUtils.join(C1047i.f649b, f520c.getCookieStore().getCookies()));
            }
            httpURLConnection.setConnectTimeout(BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
            httpURLConnection.setReadTimeout(HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty("User-Agent", f518a);
            if (aVar.f522b == null || aVar.f522b.length <= 0) {
                httpURLConnection.setRequestMethod(HttpMethods.GET);
            } else {
                httpURLConnection.setRequestMethod(HttpMethods.POST);
                httpURLConnection.setRequestProperty("Content-Type", f519b);
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
                httpURLConnection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
                httpURLConnection.setRequestProperty(HttpHeaders.KEEP_ALIVE, "timeout=180, max=100");
            }
            if (aVar.f523c != null) {
                for (Map.Entry<String, String> entry : aVar.f523c.entrySet()) {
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
                    bufferedOutputStream.write(aVar.f522b);
                    bufferedOutputStream.flush();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = 0;
                    try {
                        C1040c.m2031a(th);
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
                byte[] a2 = m2148a(bufferedInputStream2);
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                String join = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(CommonUtils.COMMA_STR, headerFields.get(null));
                List<String> list = headerFields.get(HttpHeaders.SET_COOKIE);
                if (list != null) {
                    for (String str : list) {
                        List<HttpCookie> parse = HttpCookie.parse(str);
                        if (parse != null && !parse.isEmpty()) {
                            f520c.getCookieStore().add(url.toURI(), parse.get(0));
                        }
                    }
                }
                C1017b bVar = new C1017b(headerFields, join, a2);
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
                C1040c.m2031a(th);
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
            C1040c.m2031a(th);
            if (httpURLConnection != null) {
            }
            if (bufferedInputStream != 0) {
            }
            if (bufferedOutputStream != null) {
            }
            return null;
        }
    }

    /* renamed from: a */
    private static Proxy m2150a(Context context) {
        String c = m2146c(context);
        if (c != null && !c.contains("wap")) {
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

    /* renamed from: b */
    private static NetworkInfo m2147b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static String m2146c(Context context) {
        try {
            NetworkInfo b = m2147b(context);
            if (b != null && b.isAvailable()) {
                return b.getType() == 1 ? AopConstants.WIFI : b.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return SchedulerSupport.NONE;
    }

    /* renamed from: a */
    private static byte[] m2148a(InputStream inputStream) throws IOException {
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
