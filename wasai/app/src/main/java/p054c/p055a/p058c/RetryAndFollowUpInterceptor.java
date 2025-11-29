package p054c.p055a.p058c;

import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import p054c.Address;
import p054c.CertificatePinner;
import p054c.HttpUrl;
import p054c.Interceptor;
import p054c.OkHttpClient;
import p054c.Request;
import p054c.RequestBody;
import p054c.Response;
import p054c.ResponseBody;
import p054c.Route;
import p054c.p055a.Util;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.RouteException;
import p054c.p055a.p057b.StreamAllocation;
import p054c.p055a.p060e.ConnectionShutdownException;

/* renamed from: c.a.c.j */
/* loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a */
    private final OkHttpClient f4550a;

    /* renamed from: b */
    private final boolean f4551b;

    /* renamed from: c */
    private StreamAllocation f4552c;

    /* renamed from: d */
    private Object f4553d;

    /* renamed from: e */
    private volatile boolean f4554e;

    public RetryAndFollowUpInterceptor(OkHttpClient xVar, boolean z) {
        this.f4550a = xVar;
        this.f4551b = z;
    }

    /* renamed from: a */
    public void m21433a() {
        this.f4554e = true;
        StreamAllocation gVar = this.f4552c;
        if (gVar != null) {
            gVar.m21486e();
        }
    }

    /* renamed from: b */
    public boolean m21426b() {
        return this.f4554e;
    }

    /* renamed from: a */
    public void m21427a(Object obj) {
        this.f4553d = obj;
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        Request a = aVar.mo20973a();
        this.f4552c = new StreamAllocation(this.f4550a.m20939o(), m21430a(a.m21196a()), this.f4553d);
        Response acVar = null;
        int i = 0;
        while (!this.f4554e) {
            try {
                try {
                    Response a2 = ((RealInterceptorChain) aVar).m21439a(a, this.f4552c, null, null);
                    acVar = acVar != null ? a2.m21166h().m21148c(acVar.m21166h().m21157a((ResponseBody) null).m21162a()).m21162a() : a2;
                    a = m21432a(acVar);
                } catch (RouteException e) {
                    if (!m21428a(e.m21514a(), false, a)) {
                        throw e.m21514a();
                    }
                } catch (IOException e2) {
                    if (!m21428a(e2, !(e2 instanceof ConnectionShutdownException), a)) {
                        throw e2;
                    }
                }
                if (a == null) {
                    if (!this.f4551b) {
                        this.f4552c.m21489c();
                    }
                    return acVar;
                }
                Util.m21479a(acVar.m21167g());
                i++;
                if (i > 20) {
                    this.f4552c.m21489c();
                    throw new ProtocolException("Too many follow-up requests: " + i);
                } else if (a.m21192d() instanceof UnrepeatableRequestBody) {
                    this.f4552c.m21489c();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", acVar.m21172b());
                } else if (!m21431a(acVar, a.m21196a())) {
                    this.f4552c.m21489c();
                    this.f4552c = new StreamAllocation(this.f4550a.m20939o(), m21430a(a.m21196a()), this.f4553d);
                } else if (this.f4552c.m21499a() != null) {
                    throw new IllegalStateException("Closing the body of " + acVar + " didn't close its backing stream. Bad interceptor?");
                }
            } catch (Throwable th) {
                this.f4552c.m21494a((IOException) null);
                this.f4552c.m21489c();
                throw th;
            }
        }
        this.f4552c.m21489c();
        throw new IOException("Canceled");
    }

    /* renamed from: a */
    private Address m21430a(HttpUrl tVar) {
        CertificatePinner gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (tVar.m21014d()) {
            sSLSocketFactory = this.f4550a.m20944j();
            hostnameVerifier = this.f4550a.m20943k();
            gVar = this.f4550a.m20942l();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new Address(tVar.m21009g(), tVar.m21008h(), this.f4550a.m20946h(), this.f4550a.m20945i(), sSLSocketFactory, hostnameVerifier, gVar, this.f4550a.m20940n(), this.f4550a.m20950d(), this.f4550a.m20934t(), this.f4550a.m20933u(), this.f4550a.m20949e());
    }

    /* renamed from: a */
    private boolean m21428a(IOException iOException, boolean z, Request aaVar) {
        this.f4552c.m21494a(iOException);
        if (!this.f4550a.m20936r()) {
            return false;
        }
        return (!z || !(aaVar.m21192d() instanceof UnrepeatableRequestBody)) && m21429a(iOException, z) && this.f4552c.m21485f();
    }

    /* renamed from: a */
    private boolean m21429a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private Request m21432a(Response acVar) throws IOException {
        String a;
        HttpUrl c;
        Proxy proxy;
        if (acVar != null) {
            RealConnection b = this.f4552c.m21491b();
            RequestBody abVar = null;
            Route a2 = b != null ? b.mo21103a() : null;
            int b2 = acVar.m21172b();
            String b3 = acVar.m21175a().m21194b();
            switch (b2) {
                case 300:
                case im_common.IMAGENT_MSF_TMP_MSG /* 301 */:
                case im_common.ADDRESS_LIST_TMP_MSG /* 302 */:
                case im_common.RICH_STATUS_TMP_MSG /* 303 */:
                    break;
                case im_common.ADD_FRIEND_MB_C2C_TMP_MSG /* 307 */:
                case im_common.CONTACTS_CIRCLE_C2C_TMP_MSG /* 308 */:
                    if (!b3.equals("GET") && !b3.equals("HEAD")) {
                        return null;
                    }
                    break;
                case 401:
                    return this.f4550a.m20941m().mo21131a(a2, acVar);
                case 407:
                    if (a2 != null) {
                        proxy = a2.m21136b();
                    } else {
                        proxy = this.f4550a.m20950d();
                    }
                    if (proxy.type() == Proxy.Type.HTTP) {
                        return this.f4550a.m20940n().mo21131a(a2, acVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                case 408:
                    if (acVar.m21175a().m21192d() instanceof UnrepeatableRequestBody) {
                        return null;
                    }
                    return acVar.m21175a();
                default:
                    return null;
            }
            if (!this.f4550a.m20937q() || (a = acVar.m21174a("Location")) == null || (c = acVar.m21175a().m21196a().m21015c(a)) == null) {
                return null;
            }
            if (!c.m21016c().equals(acVar.m21175a().m21196a().m21016c()) && !this.f4550a.m20938p()) {
                return null;
            }
            Request.C0872a f = acVar.m21175a().m21190f();
            if (HttpMethod.m21442c(b3)) {
                boolean d = HttpMethod.m21441d(b3);
                if (HttpMethod.m21440e(b3)) {
                    f.m21180a("GET", (RequestBody) null);
                } else {
                    if (d) {
                        abVar = acVar.m21175a().m21192d();
                    }
                    f.m21180a(b3, abVar);
                }
                if (!d) {
                    f.m21177b(HttpConstants.Header.TRANSFER_ENCODING);
                    f.m21177b(HttpConstants.Header.CONTENT_LENGTH);
                    f.m21177b(HttpConstants.Header.CONTENT_TYPE);
                }
            }
            if (!m21431a(acVar, c)) {
                f.m21177b(HttpConstants.Header.AUTHORIZATION);
            }
            return f.m21183a(c).m21178b();
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    private boolean m21431a(Response acVar, HttpUrl tVar) {
        HttpUrl a = acVar.m21175a().m21196a();
        return a.m21009g().equals(tVar.m21009g()) && a.m21008h() == tVar.m21008h() && a.m21016c().equals(tVar.m21016c());
    }
}
