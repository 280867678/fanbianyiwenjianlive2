package d.g.a.a;

import android.util.Log;
import java.io.IOException;
import java.net.MalformedURLException;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.protocol.HttpContext;

/* compiled from: AsyncHttpRequest.java */
/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractHttpClient f9391a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpContext f9392b;

    /* renamed from: c  reason: collision with root package name */
    private final HttpUriRequest f9393c;

    /* renamed from: d  reason: collision with root package name */
    private final u f9394d;

    /* renamed from: e  reason: collision with root package name */
    private int f9395e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9396f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f9397g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9398h = false;

    public b(AbstractHttpClient abstractHttpClient, HttpContext httpContext, HttpUriRequest httpUriRequest, u uVar) {
        this.f9391a = abstractHttpClient;
        this.f9392b = httpContext;
        this.f9393c = httpUriRequest;
        this.f9394d = uVar;
    }

    private void c() throws IOException {
        u uVar;
        if (!a()) {
            if (this.f9393c.getURI().getScheme() != null) {
                HttpResponse execute = this.f9391a.execute(this.f9393c, this.f9392b);
                if (!a() && (uVar = this.f9394d) != null) {
                    uVar.a(execute);
                    return;
                }
                return;
            }
            throw new MalformedURLException("No valid URI scheme was provided");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d() throws java.io.IOException {
        /*
            r7 = this;
            org.apache.http.impl.client.AbstractHttpClient r0 = r7.f9391a
            org.apache.http.client.HttpRequestRetryHandler r0 = r0.getHttpRequestRetryHandler()
            r1 = 1
            r2 = 0
            r3 = r2
            r2 = 1
        L_0x000a:
            if (r2 == 0) goto L_0x00b0
            r7.c()     // Catch: Exception -> 0x0010, IOException -> 0x0013, NullPointerException -> 0x002a, UnknownHostException -> 0x0051
            return
        L_0x0010:
            r0 = move-exception
            goto L_0x008f
        L_0x0013:
            r2 = move-exception
            boolean r3 = r7.a()     // Catch: Exception -> 0x0010
            if (r3 == 0) goto L_0x001b
            return
        L_0x001b:
            int r3 = r7.f9395e     // Catch: Exception -> 0x0010
            int r3 = r3 + r1
            r7.f9395e = r3     // Catch: Exception -> 0x0010
            org.apache.http.protocol.HttpContext r4 = r7.f9392b     // Catch: Exception -> 0x0010
            boolean r3 = r0.retryRequest(r2, r3, r4)     // Catch: Exception -> 0x0010
            r6 = r3
            r3 = r2
            r2 = r6
            goto L_0x0080
        L_0x002a:
            r2 = move-exception
            java.io.IOException r3 = new java.io.IOException     // Catch: Exception -> 0x0010
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x0010
            r4.<init>()     // Catch: Exception -> 0x0010
            java.lang.String r5 = "NPE in HttpClient: "
            r4.append(r5)     // Catch: Exception -> 0x0010
            java.lang.String r2 = r2.getMessage()     // Catch: Exception -> 0x0010
            r4.append(r2)     // Catch: Exception -> 0x0010
            java.lang.String r2 = r4.toString()     // Catch: Exception -> 0x0010
            r3.<init>(r2)     // Catch: Exception -> 0x0010
            int r2 = r7.f9395e     // Catch: Exception -> 0x0010
            int r2 = r2 + r1
            r7.f9395e = r2     // Catch: Exception -> 0x0010
            org.apache.http.protocol.HttpContext r4 = r7.f9392b     // Catch: Exception -> 0x0010
            boolean r2 = r0.retryRequest(r3, r2, r4)     // Catch: Exception -> 0x0010
            goto L_0x0080
        L_0x0051:
            r2 = move-exception
            java.io.IOException r3 = new java.io.IOException     // Catch: Exception -> 0x0010
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x0010
            r4.<init>()     // Catch: Exception -> 0x0010
            java.lang.String r5 = "UnknownHostException exception: "
            r4.append(r5)     // Catch: Exception -> 0x0010
            java.lang.String r2 = r2.getMessage()     // Catch: Exception -> 0x0010
            r4.append(r2)     // Catch: Exception -> 0x0010
            java.lang.String r2 = r4.toString()     // Catch: Exception -> 0x0010
            r3.<init>(r2)     // Catch: Exception -> 0x0010
            int r2 = r7.f9395e     // Catch: Exception -> 0x0010
            if (r2 <= 0) goto L_0x007f
            int r2 = r7.f9395e     // Catch: Exception -> 0x0010
            int r2 = r2 + r1
            r7.f9395e = r2     // Catch: Exception -> 0x0010
            org.apache.http.protocol.HttpContext r4 = r7.f9392b     // Catch: Exception -> 0x0010
            boolean r2 = r0.retryRequest(r3, r2, r4)     // Catch: Exception -> 0x0010
            if (r2 == 0) goto L_0x007f
            r2 = 1
            goto L_0x0080
        L_0x007f:
            r2 = 0
        L_0x0080:
            if (r2 == 0) goto L_0x000a
            d.g.a.a.u r4 = r7.f9394d     // Catch: Exception -> 0x0010
            if (r4 == 0) goto L_0x000a
            d.g.a.a.u r4 = r7.f9394d     // Catch: Exception -> 0x0010
            int r5 = r7.f9395e     // Catch: Exception -> 0x0010
            r4.a(r5)     // Catch: Exception -> 0x0010
            goto L_0x000a
        L_0x008f:
            java.lang.String r1 = "AsyncHttpRequest"
            java.lang.String r2 = "Unhandled exception origin cause"
            android.util.Log.e(r1, r2, r0)
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unhandled exception: "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
        L_0x00b0:
            goto L_0x00b2
        L_0x00b1:
            throw r3
        L_0x00b2:
            goto L_0x00b1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.g.a.a.b.d():void");
    }

    private synchronized void e() {
        if (!this.f9398h && this.f9396f && !this.f9397g) {
            this.f9397g = true;
            if (this.f9394d != null) {
                this.f9394d.e();
            }
        }
    }

    public boolean a() {
        if (this.f9396f) {
            e();
        }
        return this.f9396f;
    }

    public boolean b() {
        return a() || this.f9398h;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar;
        if (!a()) {
            u uVar2 = this.f9394d;
            if (uVar2 != null) {
                uVar2.c();
            }
            if (!a()) {
                try {
                    d();
                } catch (IOException e2) {
                    if (a() || (uVar = this.f9394d) == null) {
                        Log.e("AsyncHttpRequest", "makeRequestWithRetries returned error, but handler is null", e2);
                    } else {
                        uVar.a(0, null, null, e2);
                    }
                }
                if (!a()) {
                    u uVar3 = this.f9394d;
                    if (uVar3 != null) {
                        uVar3.d();
                    }
                    this.f9398h = true;
                }
            }
        }
    }

    public boolean a(boolean z) {
        this.f9396f = true;
        this.f9393c.abort();
        return a();
    }
}
