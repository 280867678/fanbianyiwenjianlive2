package p067e.p068a.p072m;

import com.amazonaws.logging.LogFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.p072m.HttpResponse;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.m.h */
/* loaded from: classes.dex */
public class UrlHttpClient implements HttpClient {

    /* renamed from: c */
    public static final Log f11843c = LogFactory.m21444a(UrlHttpClient.class);

    /* renamed from: a */
    public final ClientConfiguration f11844a;

    /* renamed from: b */
    public SSLContext f11845b = null;

    /* compiled from: UrlHttpClient.java */
    /* renamed from: e.a.m.h$a */
    /* loaded from: classes.dex */
    public final class C3919a {

        /* renamed from: a */
        public final URL f11846a;

        /* renamed from: b */
        public String f11847b = null;

        /* renamed from: c */
        public final HashMap<String, String> f11848c = new HashMap<>();

        /* renamed from: d */
        public String f11849d = null;

        /* renamed from: e */
        public boolean f11850e = false;

        public C3919a(UrlHttpClient hVar, URL url) {
            if (url != null) {
                this.f11846a = url;
                return;
            }
            throw new IllegalArgumentException("Must have a valid url");
        }

        /* renamed from: a */
        public C3919a m10816a(Map<String, String> map) {
            this.f11848c.clear();
            this.f11848c.putAll(map);
            return this;
        }

        /* renamed from: b */
        public C3919a m10813b(String str) {
            this.f11847b = str;
            return this;
        }

        /* renamed from: b */
        public boolean m10814b() {
            return !this.f11850e;
        }

        /* renamed from: a */
        public C3919a m10817a(String str) {
            this.f11849d = str;
            return this;
        }

        /* renamed from: a */
        public C3919a m10815a(boolean z) {
            this.f11850e = z;
            return this;
        }

        /* renamed from: a */
        public String m10818a() {
            if (m10814b()) {
                StringBuilder sb = new StringBuilder("curl");
                if (this.f11847b != null) {
                    sb.append(" -X ");
                    sb.append(this.f11847b);
                }
                for (Map.Entry<String, String> entry : this.f11848c.entrySet()) {
                    sb.append(" -H \"");
                    sb.append(entry.getKey());
                    sb.append(":");
                    sb.append(entry.getValue());
                    sb.append("\"");
                }
                if (this.f11849d != null) {
                    sb.append(" -d '");
                    sb.append(this.f11849d);
                    sb.append("'");
                }
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f11846a.toString());
                return sb.toString();
            }
            throw new IllegalStateException("Invalid state, cannot create curl command");
        }
    }

    public UrlHttpClient(ClientConfiguration dVar) {
        this.f11844a = dVar;
    }

    @Override // p067e.p068a.p072m.HttpClient
    /* renamed from: a */
    public HttpResponse mo10826a(HttpRequest dVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) dVar.m10842e().toURL().openConnection();
        C3919a aVar = this.f11844a.m10989i() ? new C3919a(this, dVar.m10842e().toURL()) : null;
        m10825a(dVar, httpURLConnection);
        m10824a(dVar, httpURLConnection, aVar);
        m10819b(dVar, httpURLConnection, aVar);
        if (aVar != null) {
            if (aVar.m10814b()) {
                m10822a(aVar.m10818a());
            } else {
                m10822a("Failed to create curl, content too long");
            }
        }
        return m10820b(dVar, httpURLConnection);
    }

    /* renamed from: b */
    public HttpResponse m10820b(HttpRequest dVar, HttpURLConnection httpURLConnection) throws IOException {
        String responseMessage = httpURLConnection.getResponseMessage();
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null && !"HEAD".equals(dVar.m10843d())) {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
            }
        }
        HttpResponse.C3918b f = HttpResponse.m10832f();
        f.m10830a(responseCode);
        f.m10828a(responseMessage);
        f.m10829a(errorStream);
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                f.m10827a(entry.getKey(), entry.getValue().get(0));
            }
        }
        return f.m10831a();
    }

    @Override // p067e.p068a.p072m.HttpClient
    public void shutdown() {
    }

    /* renamed from: a */
    public HttpURLConnection m10824a(HttpRequest dVar, HttpURLConnection httpURLConnection, C3919a aVar) throws ProtocolException {
        if (dVar.m10844c() != null && !dVar.m10844c().isEmpty()) {
            if (aVar != null) {
                aVar.m10816a(dVar.m10844c());
            }
            for (Map.Entry<String, String> entry : dVar.m10844c().entrySet()) {
                String key = entry.getKey();
                if (!key.equals("Content-Length") && !key.equals(HttpConstants.Header.HOST)) {
                    key.equals(HttpConstants.Header.EXPECT);
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        String d = dVar.m10843d();
        httpURLConnection.setRequestMethod(d);
        if (aVar != null) {
            aVar.m10813b(d);
        }
        return httpURLConnection;
    }

    /* renamed from: b */
    public void m10819b(HttpRequest dVar, HttpURLConnection httpURLConnection, C3919a aVar) throws IOException {
        if (dVar.m10847a() != null && dVar.m10845b() >= 0) {
            httpURLConnection.setDoOutput(true);
            if (!dVar.m10841f()) {
                httpURLConnection.setFixedLengthStreamingMode((int) dVar.m10845b());
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            ByteBuffer byteBuffer = null;
            if (aVar != null) {
                if (dVar.m10845b() < 2147483647L) {
                    byteBuffer = ByteBuffer.allocate((int) dVar.m10845b());
                } else {
                    aVar.m10815a(true);
                }
            }
            m10823a(dVar.m10847a(), outputStream, aVar, byteBuffer);
            if (!(aVar == null || byteBuffer == null || byteBuffer.position() == 0)) {
                aVar.m10817a(new String(byteBuffer.array(), "UTF-8"));
            }
            outputStream.flush();
            outputStream.close();
        }
    }

    /* renamed from: a */
    public void m10822a(String str) {
        f11843c.mo10792a(str);
    }

    /* renamed from: a */
    public final void m10823a(InputStream inputStream, OutputStream outputStream, C3919a aVar, ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                if (byteBuffer != null) {
                    try {
                        byteBuffer.put(bArr, 0, read);
                    } catch (BufferOverflowException unused) {
                        aVar.m10815a(true);
                    }
                }
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public void m10825a(HttpRequest dVar, HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(this.f11844a.m11002a());
        httpURLConnection.setReadTimeout(this.f11844a.m10992f());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        if (dVar.m10841f()) {
            httpURLConnection.setChunkedStreamingMode(0);
        }
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            if (this.f11844a.m10991g() != null) {
                m10821a(httpsURLConnection);
            }
        }
    }

    /* renamed from: a */
    public final void m10821a(HttpsURLConnection httpsURLConnection) {
        if (this.f11845b == null) {
            TrustManager[] trustManagerArr = {this.f11844a.m10991g()};
            try {
                this.f11845b = SSLContext.getInstance("TLS");
                this.f11845b.init(null, trustManagerArr, null);
            } catch (GeneralSecurityException e) {
                throw new RuntimeException(e);
            }
        }
        httpsURLConnection.setSSLSocketFactory(this.f11845b.getSocketFactory());
    }
}
