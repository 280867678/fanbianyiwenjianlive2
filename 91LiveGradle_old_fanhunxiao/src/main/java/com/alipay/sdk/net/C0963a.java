package com.alipay.sdk.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.alipay.sdk.util.C0986c;
import com.bumptech.glide.load.Key;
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

/* renamed from: com.alipay.sdk.net.a */
public final class C0963a {

    /* renamed from: c */
    private static final CookieManager f1002c = new CookieManager();

    /* renamed from: com.alipay.sdk.net.a$a */
    public static final class C0964a {

        /* renamed from: a */
        public final String f1003a;

        /* renamed from: b */
        public final byte[] f1004b;

        /* renamed from: c */
        public final Map<String, String> f1005c;

        public C0964a(String str, Map<String, String> map, byte[] bArr) {
            this.f1003a = str;
            this.f1004b = bArr;
            this.f1005c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f1003a, this.f1005c);
        }
    }

    /* renamed from: com.alipay.sdk.net.a$b */
    public static final class C0965b {

        /* renamed from: a */
        public final Map<String, List<String>> f1006a;

        /* renamed from: c */
        public final byte[] f1007c;

        public C0965b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f1006a = map;
            this.f1007c = bArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARNING: Can't wrap try/catch for region: R(11:41|42|(1:47)(1:46)|48|(3:50|(4:53|(1:115)(2:55|(2:57|116)(2:58|117))|113|51)|114)|59|(2:61|62)|63|64|(2:67|68)|69) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x019d */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01e2 A[SYNTHETIC, Splitter:B:105:0x01e2] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01a4 A[SYNTHETIC, Splitter:B:67:0x01a4] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01bf A[SYNTHETIC, Splitter:B:83:0x01bf] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01c6 A[SYNTHETIC, Splitter:B:87:0x01c6] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01cd A[SYNTHETIC, Splitter:B:91:0x01cd] */
    /* renamed from: a */
    public static C0965b m1200a(Context context, C0964a aVar) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream2;
        BufferedOutputStream bufferedOutputStream3;
        if (context == null) {
            return null;
        }
        try {
            C0986c.m1319b("mspl", "conn config: " + aVar);
            URL url = new URL(aVar.f1003a);
            Proxy a = m1201a(context);
            C0986c.m1319b("mspl", "conn proxy: " + a);
            if (a != null) {
                httpURLConnection = (HttpURLConnection) url.openConnection(a);
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            try {
                System.setProperty("http.keepAlive", "false");
                if (httpURLConnection instanceof HttpsURLConnection) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                }
                if (f1002c.getCookieStore().getCookies().size() > 0) {
                    httpURLConnection.setRequestProperty("Cookie", TextUtils.join(";", f1002c.getCookieStore().getCookies()));
                }
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "msp");
                if (aVar.f1004b == null || aVar.f1004b.length <= 0) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream;binary/octet-stream");
                    httpURLConnection.setRequestProperty("Accept-Charset", Key.STRING_CHARSET_NAME);
                    httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    httpURLConnection.setRequestProperty("Keep-Alive", "timeout=180, max=100");
                }
                if (aVar.f1005c != null) {
                    for (Map.Entry<String, String> entry : aVar.f1005c.entrySet()) {
                        if (entry.getKey() != null) {
                            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                }
                httpURLConnection.setDoInput(true);
                if ("POST".equals(httpURLConnection.getRequestMethod())) {
                    httpURLConnection.setDoOutput(true);
                }
                if ("POST".equals(httpURLConnection.getRequestMethod())) {
                    bufferedOutputStream3 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                    try {
                        bufferedOutputStream3.write(aVar.f1004b);
                        bufferedOutputStream3.flush();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream3;
                        bufferedInputStream = 0;
                        try {
                            C0986c.m1317a(th);
                            if (httpURLConnection != null) {
                            }
                            if (bufferedInputStream != 0) {
                            }
                            if (bufferedOutputStream != null) {
                            }
                            return null;
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    bufferedOutputStream3 = null;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] a2 = m1202a(bufferedInputStream2);
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    String join = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(",", headerFields.get(null));
                    List<String> list = headerFields.get("Set-Cookie");
                    if (list != null) {
                        for (String str : list) {
                            List<HttpCookie> parse = HttpCookie.parse(str);
                            if (parse != null) {
                                if (!parse.isEmpty()) {
                                    f1002c.getCookieStore().add(url.toURI(), parse.get(0));
                                }
                            }
                        }
                    }
                    C0965b bVar = new C0965b(headerFields, join, a2);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    bufferedInputStream2.close();
                    if (bufferedOutputStream3 != null) {
                        try {
                            bufferedOutputStream3.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return bVar;
                } catch (Throwable th3) {
                    bufferedInputStream = bufferedInputStream2;
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream3;
                    C0986c.m1317a(th);
                    if (httpURLConnection != null) {
                    }
                    if (bufferedInputStream != 0) {
                    }
                    if (bufferedOutputStream != null) {
                    }
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream2 = null;
                bufferedOutputStream = bufferedOutputStream2;
                bufferedInputStream = bufferedOutputStream2;
                C0986c.m1317a(th);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused3) {
                    }
                }
                if (bufferedInputStream != 0) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused5) {
                    }
                }
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            bufferedOutputStream2 = null;
            bufferedOutputStream = bufferedOutputStream2;
            bufferedInputStream = bufferedOutputStream2;
            C0986c.m1317a(th);
            if (httpURLConnection != null) {
            }
            if (bufferedInputStream != 0) {
            }
            if (bufferedOutputStream != null) {
            }
            return null;
        }
        if (bufferedOutputStream != null) {
            bufferedOutputStream.close();
        }
        throw th;
        throw th;
        if (bufferedInputStream != 0) {
            bufferedInputStream.close();
        }
        if (bufferedOutputStream != null) {
        }
        throw th;
    }

    /* renamed from: a */
    private static Proxy m1201a(Context context) {
        String c = m1204c(context);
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
    private static NetworkInfo m1203b(Context context) {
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
    private static String m1204c(Context context) {
        try {
            NetworkInfo b = m1203b(context);
            if (b != null && b.isAvailable()) {
                if (b.getType() == 1) {
                    return "wifi";
                }
                return b.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return "none";
    }

    /* renamed from: a */
    private static byte[] m1202a(InputStream inputStream) throws IOException {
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
