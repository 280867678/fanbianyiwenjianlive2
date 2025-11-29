package f.d.g;

import f.b.c.e;
import f.d.b;
import f.d.e;
import f.d.h.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.domain.d;
import mtopsdk.network.domain.f;
import mtopsdk.network.domain.h;

/* compiled from: DefaultCallImpl.java */
/* loaded from: classes.dex */
public class c extends b {

    /* renamed from: i  reason: collision with root package name */
    private static final String f11677i = "mtopsdk.DefaultCallImpl";

    /* renamed from: h  reason: collision with root package name */
    ExecutorService f11678h;

    /* compiled from: DefaultCallImpl.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        d f11679a;

        /* renamed from: b  reason: collision with root package name */
        e f11680b;

        public a(d dVar, e eVar) {
            this.f11679a = dVar;
            this.f11680b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (((b) c.this).f11667c) {
                    f.b.c.e.a(c.f11677i, ((b) c.this).f11669e, "call task is canceled.");
                    this.f11680b.a(c.this);
                    return;
                }
                h V = c.this.V();
                if (V == null) {
                    this.f11680b.a(c.this, new Exception("response is null"));
                } else {
                    this.f11680b.a(c.this, V);
                }
            } catch (InterruptedException unused) {
                this.f11680b.a(c.this);
            } catch (CancellationException unused2) {
                this.f11680b.a(c.this);
            } catch (Exception e2) {
                this.f11680b.a(c.this, e2);
                f.b.c.e.a(c.f11677i, ((b) c.this).f11669e, "do call.execute failed.", e2);
            }
        }
    }

    public c(d dVar, ExecutorService executorService) {
        super(dVar, null);
        this.f11678h = executorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3 A[LOOP:0: B:35:0x0043->B:34:0x00a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093 A[EDGE_INSN: B:38:0x0093->B:31:0x0093 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // f.d.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public mtopsdk.network.domain.h V() throws java.lang.InterruptedException {
        /*
            r8 = this;
            mtopsdk.network.domain.d r1 = r8.W()
            boolean r0 = f.d.b.isDebugApk
            if (r0 == 0) goto L_0x003f
            boolean r0 = f.d.b.isOpenMock
            if (r0 == 0) goto L_0x003f
            java.lang.String r0 = r1.o
            f.c.d.k r0 = r8.a(r0)
            if (r0 == 0) goto L_0x003f
            int r2 = r0.f11548b
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r0.f11549c
            byte[] r5 = r0.f11550d
            f.b.c.e$a r3 = f.b.c.e.a.InfoEnable
            boolean r3 = f.b.c.e.a(r3)
            if (r3 == 0) goto L_0x0037
            java.lang.String r3 = r8.f11669e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "[execute]get MockResponse succeed.mockResponse="
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            java.lang.String r6 = "mtopsdk.DefaultCallImpl"
            f.b.c.e.c(r6, r3, r0)
        L_0x0037:
            r3 = 0
            r6 = 0
            r0 = r8
            mtopsdk.network.domain.h r0 = r0.a(r1, r2, r3, r4, r5, r6)
            return r0
        L_0x003f:
            r0 = 0
            r2 = 0
            r4 = r2
            r3 = 0
        L_0x0043:
            java.net.HttpURLConnection r5 = r8.a(r1)     // Catch: Exception -> 0x004f, ConnectException -> 0x0058, SSLException -> 0x0061, SSLHandshakeException -> 0x006a, ConnectTimeoutException -> 0x0073, SocketTimeoutException -> 0x007c, UnknownHostException -> 0x0085
            r8.a(r5, r1)     // Catch: Exception -> 0x004f, ConnectException -> 0x0058, SSLException -> 0x0061, SSLHandshakeException -> 0x006a, ConnectTimeoutException -> 0x0073, SocketTimeoutException -> 0x007c, UnknownHostException -> 0x0085
            mtopsdk.network.domain.h r2 = r8.b(r5, r1)     // Catch: Exception -> 0x004f, ConnectException -> 0x0058, SSLException -> 0x0061, SSLHandshakeException -> 0x006a, ConnectTimeoutException -> 0x0073, SocketTimeoutException -> 0x007c, UnknownHostException -> 0x0085
            goto L_0x0093
        L_0x004f:
            r3 = move-exception
            r4 = -7
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -7
            goto L_0x008d
        L_0x0058:
            r3 = move-exception
            r4 = -6
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -6
            goto L_0x008d
        L_0x0061:
            r3 = move-exception
            r4 = -5
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -5
            goto L_0x008d
        L_0x006a:
            r3 = move-exception
            r4 = -4
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -4
            goto L_0x008d
        L_0x0073:
            r3 = move-exception
            r4 = -3
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -3
            goto L_0x008d
        L_0x007c:
            r3 = move-exception
            r4 = -2
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -2
            goto L_0x008d
        L_0x0085:
            r3 = move-exception
            r4 = -1
            java.lang.String r3 = r3.getMessage()
            r4 = r3
            r3 = -1
        L_0x008d:
            int r5 = r0 + 1
            int r6 = r1.f12940h
            if (r0 < r6) goto L_0x00a3
        L_0x0093:
            if (r2 != 0) goto L_0x00a2
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r8
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            mtopsdk.network.domain.h r2 = r0.a(r1, r2, r3, r4, r5, r6)
        L_0x00a2:
            return r2
        L_0x00a3:
            r0 = r5
            goto L_0x0043
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.g.c.V():mtopsdk.network.domain.h");
    }

    @Override // f.d.d
    public boolean a(int i2) {
        return i2 == -1 || i2 == -2 || i2 == -3;
    }

    @Override // f.d.c
    public void a(e eVar) {
        ExecutorService executorService = this.f11678h;
        if (executorService != null) {
            try {
                this.f11668d = executorService.submit(new a(W(), eVar));
            } catch (Exception e2) {
                eVar.a(this, e2);
            }
        } else {
            eVar.a(this, new Exception("miss executorService in CallImpl "));
        }
    }

    h b(HttpURLConnection httpURLConnection, d dVar) throws IOException {
        InputStream inputStream;
        if (!Thread.currentThread().isInterrupted()) {
            int responseCode = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            if (responseMessage == null) {
                responseMessage = "";
            }
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            a(dVar.f12933a, headerFields);
            if (f.b.c.e.a(e.a.InfoEnable)) {
                String str = dVar.f12937e;
                f.b.c.e.c(f11677i, str, "response headers:" + headerFields);
            }
            String contentType = httpURLConnection.getContentType();
            int contentLength = httpURLConnection.getContentLength();
            boolean a2 = f.d.h.b.a(headerFields);
            if (responseCode >= 400) {
                inputStream = httpURLConnection.getErrorStream();
            } else if (a2) {
                inputStream = new GZIPInputStream(httpURLConnection.getInputStream());
            } else {
                inputStream = httpURLConnection.getInputStream();
            }
            b bVar = new b(this, contentType, contentLength, inputStream);
            if (!Thread.currentThread().isInterrupted()) {
                bVar.d();
                return new h.a().a(dVar).a(responseCode).a(responseMessage).a(com.taobao.tao.remotebusiness.b.a(headerFields)).a(bVar).a();
            }
            f.b.c.e.a(f11677i, this.f11669e, "[readResponse]call task is canceled.");
            throw new CancellationException("call canceled");
        }
        f.b.c.e.a(f11677i, this.f11669e, "[readResponse]call task is canceled.");
        throw new CancellationException("call canceled");
    }

    HttpURLConnection a(d dVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(dVar.f12933a).openConnection();
        httpURLConnection.setConnectTimeout(dVar.f12938f);
        httpURLConnection.setReadTimeout(dVar.f12939g);
        return httpURLConnection;
    }

    void a(HttpURLConnection httpURLConnection, d dVar) throws IOException {
        httpURLConnection.setRequestMethod(dVar.f12934b);
        for (Map.Entry<String, String> entry : dVar.f12935c.entrySet()) {
            if (!entry.getKey().equalsIgnoreCase("Cookie")) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (!f.b.c.d.a(f.d.f.a.a(dVar.f12933a))) {
            httpURLConnection.addRequestProperty("Cookie", f.d.f.a.a(dVar.f12933a));
        }
        if (f.b.c.e.a(e.a.InfoEnable)) {
            String str = dVar.f12937e;
            f.b.c.e.c(f11677i, str, "request url =" + dVar.f12933a);
            String str2 = dVar.f12937e;
            f.b.c.e.c(f11677i, str2, "request headers =" + httpURLConnection.getRequestProperties());
        }
        if (a.b.POST.equalsIgnoreCase(dVar.f12934b)) {
            httpURLConnection.setDoOutput(true);
        }
        f fVar = dVar.f12936d;
        if (fVar != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", fVar.b());
            long a2 = fVar.a();
            if (a2 != -1) {
                httpURLConnection.setFixedLengthStreamingMode((int) a2);
                httpURLConnection.addRequestProperty(a.b.CONTENT_LENGTH, String.valueOf(a2));
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                fVar.a(outputStream);
            } catch (Exception e2) {
                f.b.c.e.a(f11677i, "write outputstream error.", e2);
            } finally {
                f.d.h.b.a(outputStream);
            }
        }
    }

    public void a(String str, Map<String, List<String>> map) {
        if (str != null && map != null) {
            try {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && (key.equalsIgnoreCase("Set-Cookie") || key.equalsIgnoreCase("Set-Cookie2"))) {
                        for (String str2 : entry.getValue()) {
                            f.d.f.a.a(str, str2);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
