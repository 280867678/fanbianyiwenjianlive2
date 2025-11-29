package d.c.b.a.e;

import a.b.a.w0;
import android.text.TextUtils;
import d.c.b.a.c;
import f.d.h.a;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: HurlStack.java */
/* loaded from: classes.dex */
public class k implements d.c.b.a.g.a {

    /* renamed from: a  reason: collision with root package name */
    private final b f7437a;

    /* renamed from: b  reason: collision with root package name */
    private final SSLSocketFactory f7438b;

    /* compiled from: HurlStack.java */
    /* loaded from: classes.dex */
    static class a extends FilterInputStream {

        /* renamed from: a  reason: collision with root package name */
        private final HttpURLConnection f7439a;

        a(HttpURLConnection httpURLConnection) {
            super(k.c(httpURLConnection));
            this.f7439a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f7439a.disconnect();
        }
    }

    /* compiled from: HurlStack.java */
    /* loaded from: classes.dex */
    public interface b {
        String a(String str);
    }

    public k() {
        this(null);
    }

    @w0
    static List<d.c.b.a.e.a> a(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    arrayList.add(new d.c.b.a.e.a(entry.getKey(), str));
                }
            }
        }
        return arrayList;
    }

    private static boolean a(int i2, int i3) {
        return (i2 == 4 || (100 <= i3 && i3 < 200) || i3 == 204 || i3 == 304) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(HttpURLConnection httpURLConnection) {
        return false;
    }

    @Override // d.c.b.a.g.a
    public d.c.b.a.e.b performRequest(c<?> cVar, Map<String, String> map) throws IOException, d.c.b.a.f.a {
        String str;
        String url = cVar.getUrl();
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(cVar.getUserAgent())) {
            hashMap.put("User-Agent", cVar.getUserAgent());
        }
        hashMap.putAll(map);
        hashMap.putAll(cVar.getHeaders());
        b bVar = this.f7437a;
        if (bVar != null) {
            str = bVar.a(url);
            if (str == null) {
                throw new IOException("URL blocked by rewriter: " + url);
            }
        } else {
            str = url;
        }
        HttpURLConnection a2 = a(new URL(str), cVar);
        try {
            for (String str2 : hashMap.keySet()) {
                a2.setRequestProperty(str2, (String) hashMap.get(str2));
            }
            a(a2, cVar);
            int responseCode = a2.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            } else if (a(cVar.getMethod(), responseCode)) {
                return new d.c.b.a.e.b(responseCode, a(a2.getHeaderFields()), a2.getContentLength(), new a(a2));
            } else {
                d.c.b.a.e.b bVar2 = new d.c.b.a.e.b(responseCode, a(a2.getHeaderFields()));
                a2.disconnect();
                return bVar2;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                a2.disconnect();
            }
            throw th;
        }
    }

    public k(b bVar) {
        this(bVar, null);
    }

    private static void b(HttpURLConnection httpURLConnection, c<?> cVar) throws IOException, d.c.b.a.f.b {
        byte[] body = cVar.getBody();
        if (body != null) {
            a(httpURLConnection, cVar, body);
        }
    }

    public k(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f7437a = bVar;
        this.f7438b = sSLSocketFactory;
    }

    protected HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection;
        String str = null;
        if (url == null) {
            return null;
        }
        String host = url.getHost();
        q qVar = c.f7362a;
        if (qVar != null) {
            str = qVar.a(host);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(url.toString().replaceFirst(host, str)).openConnection();
                httpURLConnection.setRequestProperty("Host", host);
                if (httpURLConnection == null) {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
            } catch (Exception unused) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    private HttpURLConnection a(URL url, c<?> cVar) throws IOException {
        HttpURLConnection a2 = a(url);
        int timeoutMs = cVar.getTimeoutMs();
        a2.setConnectTimeout(timeoutMs);
        a2.setReadTimeout(timeoutMs);
        a2.setUseCaches(false);
        a2.setDoInput(true);
        if (e.a.a.d.c.b.SCHEME_HTTPS_TAG.equals(url.getProtocol())) {
            if (a(a2)) {
                r.b("connection verify by inner", new Object[0]);
            } else {
                SSLSocketFactory sSLSocketFactory = this.f7438b;
                if (sSLSocketFactory == null) {
                    d.c.b.a.d.a.a();
                } else {
                    ((HttpsURLConnection) a2).setSSLSocketFactory(sSLSocketFactory);
                }
            }
        }
        return a2;
    }

    static void a(HttpURLConnection httpURLConnection, c<?> cVar) throws IOException, d.c.b.a.f.b {
        switch (cVar.getMethod()) {
            case -1:
                byte[] postBody = cVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod(a.b.POST);
                    a(httpURLConnection, cVar, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod(a.b.POST);
                b(httpURLConnection, cVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                b(httpURLConnection, cVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                b(httpURLConnection, cVar);
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    private static void a(HttpURLConnection httpURLConnection, c<?> cVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", cVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }
}
