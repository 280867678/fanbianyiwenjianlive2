package e.a.m;

import com.amazonaws.logging.LogFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import e.a.d;
import e.a.m.f;
import e.a.o.c;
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

/* compiled from: UrlHttpClient.java */
/* loaded from: classes.dex */
public class h implements c {

    /* renamed from: c  reason: collision with root package name */
    public static final c f7623c = LogFactory.a(h.class);

    /* renamed from: a  reason: collision with root package name */
    public final d f7624a;

    /* renamed from: b  reason: collision with root package name */
    public SSLContext f7625b = null;

    /* compiled from: UrlHttpClient.java */
    /* loaded from: classes.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public final URL f7626a;

        /* renamed from: b  reason: collision with root package name */
        public String f7627b = null;

        /* renamed from: c  reason: collision with root package name */
        public final HashMap<String, String> f7628c = new HashMap<>();

        /* renamed from: d  reason: collision with root package name */
        public String f7629d = null;

        /* renamed from: e  reason: collision with root package name */
        public boolean f7630e = false;

        public a(h hVar, URL url) {
            if (url != null) {
                this.f7626a = url;
                return;
            }
            throw new IllegalArgumentException("Must have a valid url");
        }

        public a a(Map<String, String> map) {
            this.f7628c.clear();
            this.f7628c.putAll(map);
            return this;
        }

        public a b(String str) {
            this.f7627b = str;
            return this;
        }

        public boolean b() {
            return !this.f7630e;
        }

        public a a(String str) {
            this.f7629d = str;
            return this;
        }

        public a a(boolean z) {
            this.f7630e = z;
            return this;
        }

        public String a() {
            if (b()) {
                StringBuilder sb = new StringBuilder("curl");
                if (this.f7627b != null) {
                    sb.append(" -X ");
                    sb.append(this.f7627b);
                }
                for (Map.Entry<String, String> entry : this.f7628c.entrySet()) {
                    sb.append(" -H \"");
                    sb.append(entry.getKey());
                    sb.append(":");
                    sb.append(entry.getValue());
                    sb.append("\"");
                }
                if (this.f7629d != null) {
                    sb.append(" -d '");
                    sb.append(this.f7629d);
                    sb.append("'");
                }
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f7626a.toString());
                return sb.toString();
            }
            throw new IllegalStateException("Invalid state, cannot create curl command");
        }
    }

    public h(d dVar) {
        this.f7624a = dVar;
    }

    @Override // e.a.m.c
    public f a(d dVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) dVar.e().toURL().openConnection();
        a aVar = this.f7624a.i() ? new a(this, dVar.e().toURL()) : null;
        a(dVar, httpURLConnection);
        a(dVar, httpURLConnection, aVar);
        b(dVar, httpURLConnection, aVar);
        if (aVar != null) {
            if (aVar.b()) {
                a(aVar.a());
            } else {
                a("Failed to create curl, content too long");
            }
        }
        return b(dVar, httpURLConnection);
    }

    public f b(d dVar, HttpURLConnection httpURLConnection) throws IOException {
        String responseMessage = httpURLConnection.getResponseMessage();
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null && !"HEAD".equals(dVar.d())) {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
            }
        }
        f.b f2 = f.f();
        f2.a(responseCode);
        f2.a(responseMessage);
        f2.a(errorStream);
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                f2.a(entry.getKey(), entry.getValue().get(0));
            }
        }
        return f2.a();
    }

    @Override // e.a.m.c
    public void shutdown() {
    }

    public HttpURLConnection a(d dVar, HttpURLConnection httpURLConnection, a aVar) throws ProtocolException {
        if (dVar.c() != null && !dVar.c().isEmpty()) {
            if (aVar != null) {
                aVar.a(dVar.c());
            }
            for (Map.Entry<String, String> entry : dVar.c().entrySet()) {
                String key = entry.getKey();
                if (!key.equals("Content-Length") && !key.equals(HttpConstants.Header.HOST)) {
                    key.equals(HttpConstants.Header.EXPECT);
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        String d2 = dVar.d();
        httpURLConnection.setRequestMethod(d2);
        if (aVar != null) {
            aVar.b(d2);
        }
        return httpURLConnection;
    }

    public void b(d dVar, HttpURLConnection httpURLConnection, a aVar) throws IOException {
        if (dVar.a() != null && dVar.b() >= 0) {
            httpURLConnection.setDoOutput(true);
            if (!dVar.f()) {
                httpURLConnection.setFixedLengthStreamingMode((int) dVar.b());
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            ByteBuffer byteBuffer = null;
            if (aVar != null) {
                if (dVar.b() < 2147483647L) {
                    byteBuffer = ByteBuffer.allocate((int) dVar.b());
                } else {
                    aVar.a(true);
                }
            }
            a(dVar.a(), outputStream, aVar, byteBuffer);
            if (!(aVar == null || byteBuffer == null || byteBuffer.position() == 0)) {
                aVar.a(new String(byteBuffer.array(), "UTF-8"));
            }
            outputStream.flush();
            outputStream.close();
        }
    }

    public void a(String str) {
        f7623c.a(str);
    }

    public final void a(InputStream inputStream, OutputStream outputStream, a aVar, ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                if (byteBuffer != null) {
                    try {
                        byteBuffer.put(bArr, 0, read);
                    } catch (BufferOverflowException unused) {
                        aVar.a(true);
                    }
                }
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public void a(d dVar, HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(this.f7624a.a());
        httpURLConnection.setReadTimeout(this.f7624a.f());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        if (dVar.f()) {
            httpURLConnection.setChunkedStreamingMode(0);
        }
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            if (this.f7624a.g() != null) {
                a(httpsURLConnection);
            }
        }
    }

    public final void a(HttpsURLConnection httpsURLConnection) {
        if (this.f7625b == null) {
            TrustManager[] trustManagerArr = {this.f7624a.g()};
            try {
                this.f7625b = SSLContext.getInstance("TLS");
                this.f7625b.init(null, trustManagerArr, null);
            } catch (GeneralSecurityException e2) {
                throw new RuntimeException(e2);
            }
        }
        httpsURLConnection.setSSLSocketFactory(this.f7625b.getSocketFactory());
    }
}
