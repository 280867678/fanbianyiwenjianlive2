package com.gen.p060mh.webapps.utils;

import com.bumptech.glide.load.Key;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.OkUrlFactory;
import java.io.ByteArrayOutputStream;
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

/* renamed from: com.gen.mh.webapps.utils.Request */
public class Request {
    static ExecutorService fixedThreadPool = new ThreadPoolExecutor(50, 100, 60, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    static OkHttpClient okHttpClient = new OkHttpClient();
    Body body;
    AtomicBoolean canceled = new AtomicBoolean(false);
    URL directURL;
    AtomicBoolean loading = new AtomicBoolean(false);
    String method = "GET";
    Map<String, String> requestHeaders;
    RequestListener requestListener;
    int timeout = 30000;
    private URL url;

    /* renamed from: com.gen.mh.webapps.utils.Request$Body */
    public static class Body {
        public long contentLength;
        public String contentType;
        public InputStream inputStream;
    }

    /* renamed from: com.gen.mh.webapps.utils.Request$RequestListener */
    public interface RequestListener {
        void onComplete(int i, byte[] bArr);

        void onFail(int i, String str);

        void onProgress(long j, long j2);

        boolean onReceiveResponse(Response response);
    }

    public void setUrl(URL url2) {
        this.url = url2;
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

    public void setBody(Body body2) {
        this.body = body2;
    }

    public Body getBody() {
        return this.body;
    }

    /* renamed from: com.gen.mh.webapps.utils.Request$Response */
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

    public void setRequestListener(RequestListener requestListener2) {
        this.requestListener = requestListener2;
    }

    public RequestListener getRequestListener() {
        return this.requestListener;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.utils.Request$NetWorkThread */
    public class NetWorkThread extends Thread {
        OutputStream outputStream;

        NetWorkThread() {
        }

        /* access modifiers changed from: package-private */
        public void processBody(HttpURLConnection httpURLConnection) {
            Body body = Request.this.body;
            if (body != null) {
                httpURLConnection.setRequestProperty("Content-Type", body.contentType);
                httpURLConnection.setRequestProperty("Content-Length", "" + Request.this.body.contentLength);
                try {
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = Request.this.body.inputStream.read(bArr);
                        if (read != -1) {
                            outputStream2.write(bArr, 0, read);
                        } else {
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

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
                        if (response.statusCode == 302 || response.statusCode == 301) {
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
                        } else if (response.statusCode == 304) {
                            if (!(Request.this.requestListener == null || Request.this.canceled.get())) {
                                Request.this.requestListener.onComplete(response.statusCode, null);
                                return;
                            }
                            return;
                        } else if (response.statusCode == 200 || response.statusCode == 206) {
                            InputStream inputStream = open.getInputStream();
                            OutputStream outputStream2 = this.outputStream;
                            if (outputStream2 == null) {
                                try {
                                    outputStream2 = new ByteArrayOutputStream();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    if (Request.this.requestListener != null && !Request.this.canceled.get()) {
                                        Request.this.requestListener.onFail(104, e.toString());
                                    }
                                }
                            }
                            byte[] bArr = response.contentLength > 4096 ? new byte[40960] : new byte[4096];
                            int i = 0;
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                if (Request.this.canceled.get() && Request.this.requestListener != null) {
                                    Request.this.requestListener.onFail(102, "Request canceled");
                                }
                                outputStream2.write(bArr, 0, read);
                                i += read;
                                if (Request.this.requestListener != null && !Request.this.canceled.get()) {
                                    Request.this.requestListener.onProgress((long) i, (long) response.contentLength);
                                }
                            }
                            if (this.outputStream == null) {
                                if (!(Request.this.requestListener == null || Request.this.canceled.get())) {
                                    Request.this.requestListener.onComplete(response.statusCode, ((ByteArrayOutputStream) outputStream2).toByteArray());
                                    return;
                                }
                                return;
                            } else if (Request.this.requestListener != null && !Request.this.canceled.get()) {
                                Request.this.requestListener.onComplete(response.statusCode, null);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            InputStream errorStream = open.getErrorStream();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int read2 = errorStream.read(bArr2);
                                if (read2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, read2);
                            }
                            String byteArrayOutputStream2 = byteArrayOutputStream.toString(Key.STRING_CHARSET_NAME);
                            if (!(Request.this.requestListener == null || Request.this.canceled.get())) {
                                Request.this.requestListener.onFail(open.getResponseCode(), byteArrayOutputStream2);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    Request.this.requestListener.onFail(101, "User canceled");
                }
            } catch (Exception e2) {
                Logger.m1711i(Request.this.directURL);
                e2.printStackTrace();
                Request request = Request.this;
                if (!(request.requestListener == null || request.canceled.get())) {
                    Request.this.requestListener.onFail(104, "网络异常");
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapps.utils.Request$miTM */
    public static class miTM implements TrustManager, X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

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

    /* access modifiers changed from: private */
    public static void trustAllHttpsCertificates(HttpsURLConnection httpsURLConnection) throws Exception {
        TrustManager[] trustManagerArr = {new miTM()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        httpsURLConnection.setSSLSocketFactory(instance.getSocketFactory());
        httpsURLConnection.setHostnameVerifier(new HostnameVerifier() {
            /* class com.gen.p060mh.webapps.utils.Request.C18461 */

            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        });
    }
}
