package okhttp3.internal.http;

import com.tencent.smtt.sdk.TbsListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.http2.ConnectionShutdownException;

/* loaded from: classes3.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f41880a;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        this.f41880a = okHttpClient;
    }

    /* renamed from: a */
    public final boolean m2851a(IOException iOException, Transmitter transmitter, boolean z, Request request) {
        if (!this.f41880a.m3217A()) {
            return false;
        }
        return (!z || !m2852a(iOException, request)) && m2850a(iOException, z) && transmitter.m2896b();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Exchange a;
        Request a2;
        Request y = chain.mo2856y();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Transmitter f = realInterceptorChain.m2857f();
        Response response = null;
        int i = 0;
        while (true) {
            f.m2899a(y);
            if (!f.m2891f()) {
                try {
                    try {
                        Response a3 = realInterceptorChain.m2862a(y, f, null);
                        if (response != null) {
                            a3 = a3.m3124i().m3105d(response.m3124i().m3111a((ResponseBody) null).m3122a()).m3122a();
                        }
                        response = a3;
                        a = Internal.f41690a.mo3075a(response);
                        a2 = m2848a(response, a != null ? a.m2970b().m2929g() : null);
                    } catch (IOException e) {
                        if (!m2851a(e, f, !(e instanceof ConnectionShutdownException), y)) {
                            throw e;
                        }
                    } catch (RouteException e2) {
                        if (!m2851a(e2.m2915c(), f, false, y)) {
                            throw e2.m2916b();
                        }
                    }
                    if (a2 == null) {
                        if (a != null && a.m2965f()) {
                            f.m2889h();
                        }
                        return response;
                    }
                    RequestBody a4 = a2.m3165a();
                    if (a4 != null && a4.m3139d()) {
                        return response;
                    }
                    Util.m3071a(response.m3134a());
                    if (f.m2892e()) {
                        a.m2968c();
                    }
                    i++;
                    if (i <= 20) {
                        y = a2;
                    } else {
                        throw new ProtocolException("Too many follow-up requests: " + i);
                    }
                } finally {
                    f.m2893d();
                }
            } else {
                throw new IOException("Canceled");
            }
        }
    }

    /* renamed from: a */
    public final boolean m2852a(IOException iOException, Request request) {
        RequestBody a = request.m3165a();
        return (a != null && a.m3139d()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: a */
    public final boolean m2850a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* renamed from: a */
    public final Request m2848a(Response response, Route route) throws IOException {
        String a;
        HttpUrl f;
        Proxy proxy;
        if (response != null) {
            int c = response.m3130c();
            String e = response.m3136U().m3158e();
            RequestBody requestBody = null;
            if (c == 307 || c == 308) {
                if (!e.equals("GET") && !e.equals("HEAD")) {
                    return null;
                }
            } else if (c == 401) {
                return this.f41880a.m3213a().mo3425a(route, response);
            } else {
                if (c != 503) {
                    if (c == 407) {
                        if (route != null) {
                            proxy = route.m3094b();
                        } else {
                            proxy = this.f41880a.m3192u();
                        }
                        if (proxy.type() == Proxy.Type.HTTP) {
                            return this.f41880a.m3191v().mo3425a(route, response);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    } else if (c != 408) {
                        switch (c) {
                            case 300:
                            case 301:
                            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                            case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                                break;
                            default:
                                return null;
                        }
                    } else if (!this.f41880a.m3217A()) {
                        return null;
                    } else {
                        RequestBody a2 = response.m3136U().m3165a();
                        if (a2 != null && a2.m3139d()) {
                            return null;
                        }
                        if ((response.m3123j() == null || response.m3123j().m3130c() != 408) && m2849a(response, 0) <= 0) {
                            return response.m3136U();
                        }
                        return null;
                    }
                } else if ((response.m3123j() == null || response.m3123j().m3130c() != 503) && m2849a(response, Integer.MAX_VALUE) == 0) {
                    return response.m3136U();
                } else {
                    return null;
                }
            }
            if (!this.f41880a.m3201l() || (a = response.m3133a("Location")) == null || (f = response.m3136U().m3156g().m3265f(a)) == null) {
                return null;
            }
            if (!f.m3257n().equals(response.m3136U().m3156g().m3257n()) && !this.f41880a.m3200m()) {
                return null;
            }
            Request.Builder f2 = response.m3136U().m3157f();
            if (HttpMethod.m2868b(e)) {
                boolean d = HttpMethod.m2866d(e);
                if (HttpMethod.m2867c(e)) {
                    f2.m3151a("GET", (RequestBody) null);
                } else {
                    if (d) {
                        requestBody = response.m3136U().m3165a();
                    }
                    f2.m3151a(e, requestBody);
                }
                if (!d) {
                    f2.m3153a("Transfer-Encoding");
                    f2.m3153a("Content-Length");
                    f2.m3153a("Content-Type");
                }
            }
            if (!Util.m3052a(response.m3136U().m3156g(), f)) {
                f2.m3153a("Authorization");
            }
            return f2.m3148a(f).m3155a();
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public final int m2849a(Response response, int i) {
        String a = response.m3133a("Retry-After");
        if (a == null) {
            return i;
        }
        if (a.matches("\\d+")) {
            return Integer.valueOf(a).intValue();
        }
        return Integer.MAX_VALUE;
    }
}
