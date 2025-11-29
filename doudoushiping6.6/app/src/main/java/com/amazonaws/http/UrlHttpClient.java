package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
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

/* loaded from: classes2.dex */
public class UrlHttpClient implements HttpClient {

    /* renamed from: a */
    private static final String f6325a = "amazonaws";

    /* renamed from: b */
    private static final Log f6326b = LogFactory.m65837a(UrlHttpClient.class);

    /* renamed from: c */
    private static final int f6327c = 1024;

    /* renamed from: d */
    private static final int f6328d = 8;

    /* renamed from: e */
    private final ClientConfiguration f6329e;

    /* renamed from: f */
    private SSLContext f6330f = null;

    @Override // com.amazonaws.http.HttpClient
    /* renamed from: a */
    public void mo65936a() {
    }

    public UrlHttpClient(ClientConfiguration clientConfiguration) {
        this.f6329e = clientConfiguration;
    }

    @Override // com.amazonaws.http.HttpClient
    /* renamed from: a */
    public HttpResponse mo65935a(HttpRequest httpRequest) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) httpRequest.m65971b().toURL().openConnection();
        CurlBuilder curlBuilder = this.f6329e.m66338t() ? new CurlBuilder(httpRequest.m65971b().toURL()) : null;
        m65925d(httpRequest, httpURLConnection);
        m65927b(httpRequest, httpURLConnection, curlBuilder);
        m65933a(httpRequest, httpURLConnection, curlBuilder);
        if (curlBuilder != null) {
            if (curlBuilder.m65924a()) {
                m65931a(curlBuilder.m65920b());
            } else {
                m65931a("Failed to create curl, content too long");
            }
        }
        return m65934a(httpRequest, httpURLConnection);
    }

    /* renamed from: a */
    HttpResponse m65934a(HttpRequest httpRequest, HttpURLConnection httpURLConnection) throws IOException {
        String responseMessage = httpURLConnection.getResponseMessage();
        int responseCode = httpURLConnection.getResponseCode();
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null && !"HEAD".equals(httpRequest.m65974a())) {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
            }
        }
        HttpResponse.Builder a = HttpResponse.m65958f().m65956a(responseCode).m65954a(responseMessage).m65955a(errorStream);
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            if (entry.getKey() != null) {
                a.m65953a(entry.getKey(), entry.getValue().get(0));
            }
        }
        return a.m65957a();
    }

    /* renamed from: b */
    void m65928b(HttpRequest httpRequest, HttpURLConnection httpURLConnection) throws IOException {
        m65933a(httpRequest, httpURLConnection, null);
    }

    /* renamed from: a */
    void m65933a(HttpRequest httpRequest, HttpURLConnection httpURLConnection, CurlBuilder curlBuilder) throws IOException {
        if (httpRequest.m65969d() != null && httpRequest.m65968e() >= 0) {
            httpURLConnection.setDoOutput(true);
            if (!httpRequest.m65967f()) {
                httpURLConnection.setFixedLengthStreamingMode((int) httpRequest.m65968e());
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            ByteBuffer byteBuffer = null;
            if (curlBuilder != null) {
                if (httpRequest.m65968e() < 2147483647L) {
                    byteBuffer = ByteBuffer.allocate((int) httpRequest.m65968e());
                } else {
                    curlBuilder.m65921a(true);
                }
            }
            m65932a(httpRequest.m65969d(), outputStream, curlBuilder, byteBuffer);
            if (!(curlBuilder == null || byteBuffer == null || byteBuffer.position() == 0)) {
                curlBuilder.m65919b(new String(byteBuffer.array(), "UTF-8"));
            }
            outputStream.flush();
            outputStream.close();
        }
    }

    /* renamed from: c */
    HttpURLConnection m65926c(HttpRequest httpRequest, HttpURLConnection httpURLConnection) throws ProtocolException {
        return m65927b(httpRequest, httpURLConnection, null);
    }

    /* renamed from: b */
    HttpURLConnection m65927b(HttpRequest httpRequest, HttpURLConnection httpURLConnection, CurlBuilder curlBuilder) throws ProtocolException {
        if (httpRequest.m65970c() != null && !httpRequest.m65970c().isEmpty()) {
            if (curlBuilder != null) {
                curlBuilder.m65922a(httpRequest.m65970c());
            }
            for (Map.Entry<String, String> entry : httpRequest.m65970c().entrySet()) {
                String key = entry.getKey();
                if (!key.equals("Content-Length") && !key.equals("Host")) {
                    key.equals("Expect");
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        String a = httpRequest.m65974a();
        httpURLConnection.setRequestMethod(a);
        if (curlBuilder != null) {
            curlBuilder.m65923a(a);
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    protected void m65931a(String str) {
        f6326b.mo65850b(str);
    }

    /* renamed from: a */
    protected HttpURLConnection m65930a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a */
    private void m65932a(InputStream inputStream, OutputStream outputStream, CurlBuilder curlBuilder, ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                if (byteBuffer != null) {
                    try {
                        byteBuffer.put(bArr, 0, read);
                    } catch (BufferOverflowException unused) {
                        curlBuilder.m65921a(true);
                    }
                }
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    void m65925d(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(this.f6329e.m66345n());
        httpURLConnection.setReadTimeout(this.f6329e.m66347m());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        if (httpRequest.m65967f()) {
            httpURLConnection.setChunkedStreamingMode(0);
        }
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            if (this.f6329e.m66339s() != null) {
                m65929a(httpsURLConnection);
            }
        }
    }

    /* renamed from: a */
    private void m65929a(HttpsURLConnection httpsURLConnection) {
        if (this.f6330f == null) {
            TrustManager[] trustManagerArr = {this.f6329e.m66339s()};
            try {
                this.f6330f = SSLContext.getInstance("TLS");
                this.f6330f.init(null, trustManagerArr, null);
            } catch (GeneralSecurityException e) {
                throw new RuntimeException(e);
            }
        }
        httpsURLConnection.setSSLSocketFactory(this.f6330f.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public final class CurlBuilder {

        /* renamed from: b */
        private final URL f6332b;

        /* renamed from: c */
        private String f6333c = null;

        /* renamed from: d */
        private final HashMap<String, String> f6334d = new HashMap<>();

        /* renamed from: e */
        private String f6335e = null;

        /* renamed from: f */
        private boolean f6336f = false;

        public CurlBuilder(URL url) {
            if (url != null) {
                this.f6332b = url;
                return;
            }
            throw new IllegalArgumentException("Must have a valid url");
        }

        /* renamed from: a */
        public CurlBuilder m65923a(String str) {
            this.f6333c = str;
            return this;
        }

        /* renamed from: a */
        public CurlBuilder m65922a(Map<String, String> map) {
            this.f6334d.clear();
            this.f6334d.putAll(map);
            return this;
        }

        /* renamed from: b */
        public CurlBuilder m65919b(String str) {
            this.f6335e = str;
            return this;
        }

        /* renamed from: a */
        public CurlBuilder m65921a(boolean z) {
            this.f6336f = z;
            return this;
        }

        /* renamed from: a */
        public boolean m65924a() {
            return !this.f6336f;
        }

        /* renamed from: b */
        public String m65920b() {
            if (m65924a()) {
                StringBuilder sb = new StringBuilder("curl");
                if (this.f6333c != null) {
                    sb.append(" -X ");
                    sb.append(this.f6333c);
                }
                for (Map.Entry<String, String> entry : this.f6334d.entrySet()) {
                    sb.append(" -H \"");
                    sb.append(entry.getKey());
                    sb.append(C16737c.f52579I);
                    sb.append(entry.getValue());
                    sb.append("\"");
                }
                if (this.f6335e != null) {
                    sb.append(" -d '");
                    sb.append(this.f6335e);
                    sb.append("'");
                }
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f6332b.toString());
                return sb.toString();
            }
            throw new IllegalStateException("Invalid state, cannot create curl command");
        }
    }
}
