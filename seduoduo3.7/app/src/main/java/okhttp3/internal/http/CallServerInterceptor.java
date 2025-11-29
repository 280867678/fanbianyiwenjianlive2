package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okio.BufferedSink;
import okio.Okio;

/* loaded from: classes3.dex */
public final class CallServerInterceptor implements Interceptor {

    /* renamed from: a */
    public final boolean f41861a;

    public CallServerInterceptor(boolean z) {
        this.f41861a = z;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z;
        Response response;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange e = realInterceptorChain.m2858e();
        Request y = realInterceptorChain.mo2856y();
        long currentTimeMillis = System.currentTimeMillis();
        e.m2974a(y);
        Response.Builder builder = null;
        if (!HttpMethod.m2868b(y.m3158e()) || y.m3165a() == null) {
            e.m2962i();
            z = false;
        } else {
            if ("100-continue".equalsIgnoreCase(y.m3163a("Expect"))) {
                e.m2966e();
                e.m2961j();
                builder = e.m2971a(true);
                z = true;
            } else {
                z = false;
            }
            if (builder != null) {
                e.m2962i();
                if (!e.m2970b().m2931e()) {
                    e.m2963h();
                }
            } else if (y.m3165a().m3140c()) {
                e.m2966e();
                y.m3165a().mo188a(Okio.m2499a(e.m2973a(y, true)));
            } else {
                BufferedSink a = Okio.m2499a(e.m2973a(y, false));
                y.m3165a().mo188a(a);
                a.close();
            }
        }
        if (y.m3165a() == null || !y.m3165a().m3140c()) {
            e.m2967d();
        }
        if (!z) {
            e.m2961j();
        }
        if (builder == null) {
            builder = e.m2971a(false);
        }
        Response a2 = builder.m3113a(y).m3116a(e.m2970b().m2932d()).m3109b(currentTimeMillis).m3120a(System.currentTimeMillis()).m3122a();
        int c = a2.m3130c();
        if (c == 100) {
            a2 = e.m2971a(false).m3113a(y).m3116a(e.m2970b().m2932d()).m3109b(currentTimeMillis).m3120a(System.currentTimeMillis()).m3122a();
            c = a2.m3130c();
        }
        e.m2969b(a2);
        if (!this.f41861a || c != 101) {
            response = a2.m3124i().m3111a(e.m2972a(a2)).m3122a();
        } else {
            response = a2.m3124i().m3111a(Util.f41695d).m3122a();
        }
        if ("close".equalsIgnoreCase(response.m3136U().m3163a("Connection")) || "close".equalsIgnoreCase(response.m3133a("Connection"))) {
            e.m2963h();
        }
        if ((c != 204 && c != 205) || response.m3134a().mo224e() <= 0) {
            return response;
        }
        throw new ProtocolException("HTTP " + c + " had non-zero Content-Length: " + response.m3134a().mo224e());
    }
}
