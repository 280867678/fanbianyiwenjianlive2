package com.gen.p031mh.webapps.utils;

import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.OkUrlFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.eclipse.jetty.http.HttpMethods;

/* renamed from: com.gen.mh.webapps.utils.Request */
/* loaded from: classes7.dex */
public class Request {
    static ExecutorService fixedThreadPool = new ThreadPoolExecutor(50, 100, 60, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    static OkHttpClient okHttpClient = new OkHttpClient();
    Body body;
    URL directURL;
    Map<String, String> requestHeaders;
    RequestListener requestListener;
    private URL url;
    int timeout = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;
    String method = HttpMethods.GET;
    AtomicBoolean loading = new AtomicBoolean(false);
    AtomicBoolean canceled = new AtomicBoolean(false);

    /* renamed from: com.gen.mh.webapps.utils.Request$Body */
    /* loaded from: classes7.dex */
    public static class Body {
        public long contentLength;
        public String contentType;
        public InputStream inputStream;
    }

    /* renamed from: com.gen.mh.webapps.utils.Request$RequestListener */
    /* loaded from: classes7.dex */
    public interface RequestListener {
        void onComplete(int i, byte[] bArr);

        void onFail(int i, String str);

        void onProgress(long j, long j2);

        boolean onReceiveResponse(Response response);
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public URL getUrl() {
        return this.url;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void start() {
        if (!this.loading.get()) {
            fixedThreadPool.execute(new NetWorkThread());
        }
    }

    public String getMethod() {
        return this.method;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public Body getBody() {
        return this.body;
    }

    /* renamed from: com.gen.mh.webapps.utils.Request$Response */
    /* loaded from: classes7.dex */
    public class Response {
        public int contentLength;
        public Map<String, List<String>> headers;
        public URL responseUrl;
        public int statusCode;

        public Response(HttpURLConnection httpURLConnection) throws IOException {
            this.statusCode = httpURLConnection.getResponseCode();
            this.contentLength = httpURLConnection.getContentLength();
            this.headers = httpURLConnection.getHeaderFields();
        }
    }

    public void cancel() {
        this.canceled.set(true);
    }

    public void setRequestHeaders(String str, String str2) {
        if (this.requestHeaders == null) {
            this.requestHeaders = new HashMap();
        }
        this.requestHeaders.put(str, str2);
    }

    public void setRequestHeaders(Map<String, String> map) {
        if (this.requestHeaders == null) {
            this.requestHeaders = new HashMap();
        }
        if (map != null) {
            this.requestHeaders.putAll(map);
        }
    }

    public String getRequestHeader(String str) {
        Map<String, String> map = this.requestHeaders;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void setRequestListener(RequestListener requestListener) {
        this.requestListener = requestListener;
    }

    public RequestListener getRequestListener() {
        return this.requestListener;
    }

    /* renamed from: com.gen.mh.webapps.utils.Request$NetWorkThread */
    /* loaded from: classes7.dex */
    class NetWorkThread extends Thread {
        OutputStream outputStream;

        NetWorkThread() {
        }

        void processBody(HttpURLConnection httpURLConnection) {
            Body body = Request.this.body;
            if (body != null) {
                httpURLConnection.setRequestProperty("Content-Type", body.contentType);
                httpURLConnection.setRequestProperty("Content-Length", "" + Request.this.body.contentLength);
                try {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = Request.this.body.inputStream.read(bArr);
                        if (read != -1) {
                            outputStream.write(bArr, 0, read);
                        } else {
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:129:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:132:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:138:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b3, code lost:
            if (r3.statusCode != 304) goto L_0x00d0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
            if (r13.this$0.requestListener == null) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
            if (r13.this$0.canceled.get() != false) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
            r13.this$0.requestListener.onComplete(r3.statusCode, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00d5, code lost:
            if (r3.statusCode == 200) goto L_0x0119;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00db, code lost:
            if (r3.statusCode != 206) goto L_0x00de;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
            r2 = r1.getErrorStream();
            r3 = new java.io.ByteArrayOutputStream();
            r4 = new byte[1024];
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00eb, code lost:
            r5 = r2.read(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
            if (r5 == (-1)) goto L_0x00f6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00f2, code lost:
            r3.write(r4, 0, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00f6, code lost:
            r2 = r3.toString("UTF-8");
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0100, code lost:
            if (r13.this$0.requestListener == null) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
            if (r13.this$0.canceled.get() != false) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x010c, code lost:
            r13.this$0.requestListener.onFail(r1.getResponseCode(), r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0119, code lost:
            r1 = r1.getInputStream();
            r2 = r13.outputStream;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
            if (r2 != null) goto L_0x0127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
            r2 = new java.io.ByteArrayOutputStream();
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x012b, code lost:
            if (r3.contentLength <= 4096) goto L_0x0133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x012d, code lost:
            r4 = new byte[40960];
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0133, code lost:
            r4 = new byte[4096];
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0135, code lost:
            r7 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0136, code lost:
            r8 = r1.read(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x013a, code lost:
            if (r8 <= 0) goto L_0x0196;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0144, code lost:
            if (r13.this$0.canceled.get() == false) goto L_0x0157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x014a, code lost:
            if (r13.this$0.requestListener == null) goto L_0x0157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x014c, code lost:
            r13.this$0.requestListener.onFail(102, "Request canceled");
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0157, code lost:
            r2.write(r4, 0, r8);
            r7 = r7 + r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x015f, code lost:
            if (r13.this$0.requestListener == null) goto L_0x0136;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0169, code lost:
            if (r13.this$0.canceled.get() != false) goto L_0x0136;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
            r13.this$0.requestListener.onProgress(r7, r3.contentLength);
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0177, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0178, code lost:
            r1.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x017f, code lost:
            if (r13.this$0.requestListener != null) goto L_0x0181;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x018b, code lost:
            r13.this$0.requestListener.onFail(104, r1.toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0198, code lost:
            if (r13.outputStream == null) goto L_0x019a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x019e, code lost:
            if (r13.this$0.requestListener == null) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x01aa, code lost:
            r13.this$0.requestListener.onComplete(r3.statusCode, ((java.io.ByteArrayOutputStream) r2).toByteArray());
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x01bf, code lost:
            if (r13.this$0.requestListener == null) goto L_?;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x01cb, code lost:
            r13.this$0.requestListener.onComplete(r3.statusCode, null);
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
                Request.this.directURL = Request.this.url;
                HttpURLConnection open = new OkUrlFactory(Request.okHttpClient).open(Request.this.directURL);
                open.setConnectTimeout(Request.this.timeout);
                open.setReadTimeout(Request.this.timeout);
                open.setRequestMethod(Request.this.method);
                open.setInstanceFollowRedirects(true);
                if (open instanceof HttpsURLConnection) {
                    Request.trustAllHttpsCertificates((HttpsURLConnection) open);
                }
                if (Request.this.requestHeaders != null) {
                    for (String str : Request.this.requestHeaders.keySet()) {
                        open.setRequestProperty(str, Request.this.requestHeaders.get(str));
                    }
                }
                processBody(open);
                Response response = new Response(open);
                response.responseUrl = Request.this.directURL;
                if (Request.this.requestListener == null || Request.this.canceled.get() || Request.this.requestListener.onReceiveResponse(response)) {
                    while (true) {
                        if (!(response.statusCode == 302 || response.statusCode == 301)) {
                            break;
                        }
                        Request.this.directURL = new URL(open.getHeaderField("Location"));
                        open = (HttpURLConnection) Request.this.directURL.openConnection();
                        open.setConnectTimeout(Request.this.timeout);
                        open.setReadTimeout(Request.this.timeout);
                        open.setRequestMethod(Request.this.method);
                        open.setInstanceFollowRedirects(true);
                        if (Request.this.requestHeaders != null) {
                            for (String str2 : Request.this.requestHeaders.keySet()) {
                                open.setRequestProperty(str2, Request.this.requestHeaders.get(str2));
                            }
                        }
                        processBody(open);
                        response = new Response(open);
                        response.responseUrl = Request.this.directURL;
                        if (!(Request.this.requestListener == null || Request.this.canceled.get() || Request.this.requestListener.onReceiveResponse(response))) {
                            Request.this.requestListener.onFail(101, "User canceled");
                            return;
                        }
                    }
                } else {
                    Request.this.requestListener.onFail(101, "User canceled");
                }
            } catch (Exception e) {
                Logger.m1534i(Request.this.directURL);
                e.printStackTrace();
                Request request = Request.this;
                if (!(request.requestListener == null || request.canceled.get())) {
                    Request.this.requestListener.onFail(104, "网络异常");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.utils.Request$miTM */
    /* loaded from: classes7.dex */
    public static class miTM implements TrustManager, X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public boolean isClientTrusted(X509Certificate[] x509CertificateArr) {
            return true;
        }

        public boolean isServerTrusted(X509Certificate[] x509CertificateArr) {
            return true;
        }

        miTM() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trustAllHttpsCertificates(HttpsURLConnection httpsURLConnection) throws Exception {
        TrustManager[] trustManagerArr = {new miTM()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        httpsURLConnection.setSSLSocketFactory(instance.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.gen.mh.webapps.utils.Request.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        });
    }
}
