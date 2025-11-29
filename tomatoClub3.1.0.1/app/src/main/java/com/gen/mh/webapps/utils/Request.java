package com.gen.mh.webapps.utils;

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
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class Request {
    Body body;
    URL directURL;
    Map<String, String> requestHeaders;
    RequestListener requestListener;
    private URL url;
    int timeout = 15000;
    String method = "GET";
    AtomicBoolean loading = new AtomicBoolean(false);
    AtomicBoolean canceled = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class Body {
        public long contentLength;
        public String contentType;
        public InputStream inputStream;
    }

    /* loaded from: classes.dex */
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
        /* JADX WARN: Code restructure failed: missing block: B:134:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a8, code lost:
            if (r3.statusCode != 304) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
            if (r14.this$0.requestListener == null) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
            if (r14.this$0.canceled.get() != false) goto L130;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
            r1 = r14.this$0.requestListener;
            r2 = r3.statusCode;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
            r1.onComplete(r2, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00cb, code lost:
            if (r3.statusCode == 200) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
            if (r3.statusCode != 206) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
            r2 = r1.getErrorStream();
            r3 = new java.io.ByteArrayOutputStream();
            r4 = new byte[1024];
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
            r5 = r2.read(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00e5, code lost:
            if (r5 == (-1)) goto L120;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00e7, code lost:
            r3.write(r4, 0, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00eb, code lost:
            r2 = r3.toString("UTF-8");
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
            if (r14.this$0.requestListener == null) goto L132;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ff, code lost:
            if (r14.this$0.canceled.get() != false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0101, code lost:
            r14.this$0.requestListener.onFail(r1.getResponseCode(), r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
            r1 = r1.getInputStream();
            r2 = r14.outputStream;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0114, code lost:
            if (r2 != null) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0116, code lost:
            r2 = new java.io.ByteArrayOutputStream();
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0120, code lost:
            if (r3.contentLength <= 4096) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
            r4 = new byte[40960];
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
            r4 = new byte[4096];
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x012a, code lost:
            r8 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x012b, code lost:
            r9 = r1.read(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x012f, code lost:
            if (r9 == (-1)) goto L122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0139, code lost:
            if (r14.this$0.canceled.get() == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x013f, code lost:
            if (r14.this$0.requestListener == null) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0141, code lost:
            r14.this$0.requestListener.onFail(102, "Request canceled");
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x014c, code lost:
            r2.write(r4, 0, r9);
            r8 = r8 + r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
            if (r14.this$0.requestListener == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x015e, code lost:
            if (r14.this$0.canceled.get() != false) goto L126;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0160, code lost:
            r14.this$0.requestListener.onProgress(r8, r3.contentLength);
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x016c, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x016d, code lost:
            r1.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0174, code lost:
            if (r14.this$0.requestListener != null) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0180, code lost:
            r14.this$0.requestListener.onFail(104, r1.toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x018d, code lost:
            if (r14.outputStream == null) goto L76;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0193, code lost:
            if (r14.this$0.requestListener == null) goto L135;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x019f, code lost:
            r14.this$0.requestListener.onComplete(r3.statusCode, ((java.io.ByteArrayOutputStream) r2).toByteArray());
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x01b4, code lost:
            if (r14.this$0.requestListener == null) goto L138;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x01c0, code lost:
            r1 = r14.this$0.requestListener;
            r2 = r3.statusCode;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
                Request.this.directURL = Request.this.url;
                HttpURLConnection httpURLConnection = (HttpURLConnection) Request.this.directURL.openConnection();
                httpURLConnection.setConnectTimeout(Request.this.timeout);
                httpURLConnection.setReadTimeout(Request.this.timeout);
                httpURLConnection.setRequestMethod(Request.this.method);
                httpURLConnection.setInstanceFollowRedirects(true);
                if (httpURLConnection instanceof HttpsURLConnection) {
                    Request.trustAllHttpsCertificates((HttpsURLConnection) httpURLConnection);
                }
                if (Request.this.requestHeaders != null) {
                    for (String str : Request.this.requestHeaders.keySet()) {
                        httpURLConnection.setRequestProperty(str, Request.this.requestHeaders.get(str));
                    }
                }
                processBody(httpURLConnection);
                Response response = new Response(httpURLConnection);
                if (Request.this.requestListener == null || Request.this.canceled.get() || Request.this.requestListener.onReceiveResponse(response)) {
                    while (true) {
                        if (!(response.statusCode == 302 || response.statusCode == 301)) {
                            break;
                        }
                        Request.this.directURL = new URL(httpURLConnection.getHeaderField("Location"));
                        httpURLConnection = (HttpURLConnection) Request.this.directURL.openConnection();
                        httpURLConnection.setConnectTimeout(Request.this.timeout);
                        httpURLConnection.setReadTimeout(Request.this.timeout);
                        httpURLConnection.setRequestMethod(Request.this.method);
                        httpURLConnection.setInstanceFollowRedirects(true);
                        if (Request.this.requestHeaders != null) {
                            for (String str2 : Request.this.requestHeaders.keySet()) {
                                httpURLConnection.setRequestProperty(str2, Request.this.requestHeaders.get(str2));
                            }
                        }
                        processBody(httpURLConnection);
                        response = new Response(httpURLConnection);
                        if (!(Request.this.requestListener == null || Request.this.canceled.get() || Request.this.requestListener.onReceiveResponse(response))) {
                            Request.this.requestListener.onFail(101, "User canceled");
                            return;
                        }
                    }
                } else {
                    Request.this.requestListener.onFail(101, "User canceled");
                }
            } catch (Exception e) {
                Logger.e(Request.this.directURL);
                e.printStackTrace();
                Request request = Request.this;
                if (!(request.requestListener == null || request.canceled.get())) {
                    Request.this.requestListener.onFail(104, "网络异常");
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface RequestListener {
        void onComplete(int i, byte[] bArr);

        void onFail(int i, String str);

        void onProgress(long j, long j2);

        boolean onReceiveResponse(Response response);
    }

    /* loaded from: classes.dex */
    public class Response {
        public int contentLength;
        public Map<String, List<String>> headers;
        public int statusCode;

        public Response(HttpURLConnection httpURLConnection) throws IOException {
            this.statusCode = httpURLConnection.getResponseCode();
            this.contentLength = httpURLConnection.getContentLength();
            this.headers = httpURLConnection.getHeaderFields();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class miTM implements TrustManager, X509TrustManager {
        miTM() {
        }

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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trustAllHttpsCertificates(HttpsURLConnection httpsURLConnection) throws Exception {
        TrustManager[] trustManagerArr = {new miTM()};
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, trustManagerArr, null);
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.gen.mh.webapps.utils.Request.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        });
    }

    public void cancel() {
        this.canceled.set(true);
    }

    public Body getBody() {
        return this.body;
    }

    public String getMethod() {
        return this.method;
    }

    public String getRequestHeader(String str) {
        Map<String, String> map = this.requestHeaders;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public RequestListener getRequestListener() {
        return this.requestListener;
    }

    public URL getUrl() {
        return this.url;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setRequestHeaders(String str, String str2) {
        if (this.requestHeaders == null) {
            this.requestHeaders = new HashMap();
        }
        this.requestHeaders.put(str, str2);
    }

    public void setRequestListener(RequestListener requestListener) {
        this.requestListener = requestListener;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public void start() {
        if (!this.loading.get()) {
            new NetWorkThread().start();
        }
    }
}
