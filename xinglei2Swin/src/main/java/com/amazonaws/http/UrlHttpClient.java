package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public class UrlHttpClient implements HttpClient {
    private static final int BUFFER_SIZE_MULTIPLIER = 8;
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private static final String TAG = "amazonaws";
    private static final Log log = LogFactory.getLog(UrlHttpClient.class);
    private final ClientConfiguration config;
    private SSLContext sc = null;

    protected final class CurlBuilder {
        private String content = null;
        private boolean contentOverflow = null;
        private final HashMap<String, String> headers = new HashMap();
        private String method = null;
        private final URL url;

        public CurlBuilder(URL url) {
            if (url != null) {
                this.url = url;
                return;
            }
            throw new IllegalArgumentException("Must have a valid url");
        }

        public CurlBuilder setMethod(String str) {
            this.method = str;
            return this;
        }

        public CurlBuilder setHeaders(Map<String, String> map) {
            this.headers.clear();
            this.headers.putAll(map);
            return this;
        }

        public CurlBuilder setContent(String str) {
            this.content = str;
            return this;
        }

        public CurlBuilder setContentOverflow(boolean z) {
            this.contentOverflow = z;
            return this;
        }

        public boolean isValid() {
            return this.contentOverflow ^ 1;
        }

        public String build() {
            if (isValid()) {
                StringBuilder stringBuilder = new StringBuilder("curl");
                if (this.method != null) {
                    stringBuilder.append(" -X ");
                    stringBuilder.append(this.method);
                }
                for (Entry entry : this.headers.entrySet()) {
                    stringBuilder.append(" -H \"");
                    stringBuilder.append((String) entry.getKey());
                    stringBuilder.append(":");
                    stringBuilder.append((String) entry.getValue());
                    stringBuilder.append("\"");
                }
                if (this.content != null) {
                    stringBuilder.append(" -d '");
                    stringBuilder.append(this.content);
                    stringBuilder.append("'");
                }
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(this.url.toString());
                return stringBuilder.toString();
            }
            throw new IllegalStateException("Invalid state, cannot create curl command");
        }
    }

    public void shutdown() {
    }

    public UrlHttpClient(ClientConfiguration clientConfiguration) {
        this.config = clientConfiguration;
    }

    public HttpResponse execute(HttpRequest httpRequest) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) httpRequest.getUri().toURL().openConnection();
        CurlBuilder curlBuilder = this.config.isCurlLogging() ? new CurlBuilder(httpRequest.getUri().toURL()) : null;
        configureConnection(httpRequest, httpURLConnection);
        applyHeadersAndMethod(httpRequest, httpURLConnection, curlBuilder);
        writeContentToConnection(httpRequest, httpURLConnection, curlBuilder);
        if (curlBuilder != null) {
            if (curlBuilder.isValid()) {
                printToLog(curlBuilder.build());
            } else {
                printToLog("Failed to create curl, content too long");
            }
        }
        return createHttpResponse(httpRequest, httpURLConnection);
    }

    com.amazonaws.http.HttpResponse createHttpResponse(com.amazonaws.http.HttpRequest r5, java.net.HttpURLConnection r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r6.getResponseMessage();
        r1 = r6.getResponseCode();
        r2 = r6.getErrorStream();
        if (r2 != 0) goto L_0x001e;
    L_0x000e:
        r5 = r5.getMethod();
        r3 = "HEAD";
        r5 = r3.equals(r5);
        if (r5 != 0) goto L_0x001e;
    L_0x001a:
        r2 = r6.getInputStream();	 Catch:{ IOException -> 0x001e }
    L_0x001e:
        r5 = com.amazonaws.http.HttpResponse.builder();
        r5 = r5.statusCode(r1);
        r5 = r5.statusText(r0);
        r5 = r5.content(r2);
        r6 = r6.getHeaderFields();
        r6 = r6.entrySet();
        r6 = r6.iterator();
    L_0x003a:
        r0 = r6.hasNext();
        if (r0 == 0) goto L_0x0064;
    L_0x0040:
        r0 = r6.next();
        r0 = (java.util.Map.Entry) r0;
        r1 = r0.getKey();
        if (r1 != 0) goto L_0x004d;
    L_0x004c:
        goto L_0x003a;
    L_0x004d:
        r1 = r0.getKey();
        r1 = (java.lang.String) r1;
        r0 = r0.getValue();
        r0 = (java.util.List) r0;
        r2 = 0;
        r0 = r0.get(r2);
        r0 = (java.lang.String) r0;
        r5.header(r1, r0);
        goto L_0x003a;
    L_0x0064:
        r5 = r5.build();
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.UrlHttpClient.createHttpResponse(com.amazonaws.http.HttpRequest, java.net.HttpURLConnection):com.amazonaws.http.HttpResponse");
    }

    void writeContentToConnection(HttpRequest httpRequest, HttpURLConnection httpURLConnection) throws IOException {
        writeContentToConnection(httpRequest, httpURLConnection, null);
    }

    void writeContentToConnection(HttpRequest httpRequest, HttpURLConnection httpURLConnection, CurlBuilder curlBuilder) throws IOException {
        if (httpRequest.getContent() != null && httpRequest.getContentLength() >= 0) {
            httpURLConnection.setDoOutput(true);
            if (!httpRequest.isStreaming()) {
                httpURLConnection.setFixedLengthStreamingMode((int) httpRequest.getContentLength());
            }
            httpURLConnection = httpURLConnection.getOutputStream();
            ByteBuffer byteBuffer = null;
            if (curlBuilder != null) {
                if (httpRequest.getContentLength() < 2147483647L) {
                    byteBuffer = ByteBuffer.allocate((int) httpRequest.getContentLength());
                } else {
                    curlBuilder.setContentOverflow(true);
                }
            }
            write(httpRequest.getContent(), httpURLConnection, curlBuilder, byteBuffer);
            if (!(curlBuilder == null || byteBuffer == null || byteBuffer.position() == null)) {
                curlBuilder.setContent(new String(byteBuffer.array(), "UTF-8"));
            }
            httpURLConnection.flush();
            httpURLConnection.close();
        }
    }

    HttpURLConnection applyHeadersAndMethod(HttpRequest httpRequest, HttpURLConnection httpURLConnection) throws ProtocolException {
        return applyHeadersAndMethod(httpRequest, httpURLConnection, null);
    }

    HttpURLConnection applyHeadersAndMethod(HttpRequest httpRequest, HttpURLConnection httpURLConnection, CurlBuilder curlBuilder) throws ProtocolException {
        if (!(httpRequest.getHeaders() == null || httpRequest.getHeaders().isEmpty())) {
            if (curlBuilder != null) {
                curlBuilder.setHeaders(httpRequest.getHeaders());
            }
            for (Entry entry : httpRequest.getHeaders().entrySet()) {
                String str = (String) entry.getKey();
                if (!str.equals("Content-Length")) {
                    if (!str.equals("Host")) {
                        str.equals("Expect");
                        httpURLConnection.setRequestProperty(str, (String) entry.getValue());
                    }
                }
            }
        }
        httpRequest = httpRequest.getMethod();
        httpURLConnection.setRequestMethod(httpRequest);
        if (curlBuilder != null) {
            curlBuilder.setMethod(httpRequest);
        }
        return httpURLConnection;
    }

    protected void printToLog(String str) {
        log.debug(str);
    }

    protected HttpURLConnection getUrlConnection(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    private void write(java.io.InputStream r5, java.io.OutputStream r6, com.amazonaws.http.UrlHttpClient.CurlBuilder r7, java.nio.ByteBuffer r8) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r0 = new byte[r0];
    L_0x0004:
        r1 = r5.read(r0);
        r2 = -1;
        if (r1 == r2) goto L_0x001a;
    L_0x000b:
        r2 = 0;
        if (r8 == 0) goto L_0x0016;
    L_0x000e:
        r8.put(r0, r2, r1);	 Catch:{ BufferOverflowException -> 0x0012 }
        goto L_0x0016;
    L_0x0012:
        r3 = 1;
        r7.setContentOverflow(r3);
    L_0x0016:
        r6.write(r0, r2, r1);
        goto L_0x0004;
    L_0x001a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.UrlHttpClient.write(java.io.InputStream, java.io.OutputStream, com.amazonaws.http.UrlHttpClient$CurlBuilder, java.nio.ByteBuffer):void");
    }

    void configureConnection(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(this.config.getConnectionTimeout());
        httpURLConnection.setReadTimeout(this.config.getSocketTimeout());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        if (httpRequest.isStreaming() != null) {
            httpURLConnection.setChunkedStreamingMode(0);
        }
        if ((httpURLConnection instanceof HttpsURLConnection) != null) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            if (this.config.getTrustManager() != null) {
                enableCustomTrustManager(httpsURLConnection);
            }
        }
    }

    private void enableCustomTrustManager(HttpsURLConnection httpsURLConnection) {
        if (this.sc == null) {
            TrustManager[] trustManagerArr = new TrustManager[]{this.config.getTrustManager()};
            try {
                this.sc = SSLContext.getInstance("TLS");
                this.sc.init(null, trustManagerArr, null);
            } catch (HttpsURLConnection httpsURLConnection2) {
                throw new RuntimeException(httpsURLConnection2);
            }
        }
        httpsURLConnection2.setSSLSocketFactory(this.sc.getSocketFactory());
    }
}
