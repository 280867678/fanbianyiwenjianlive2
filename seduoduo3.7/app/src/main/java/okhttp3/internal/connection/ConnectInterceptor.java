package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes3.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f41778a;

    public ConnectInterceptor(OkHttpClient okHttpClient) {
        this.f41778a = okHttpClient;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request y = realInterceptorChain.mo2856y();
        Transmitter f = realInterceptorChain.m2857f();
        return realInterceptorChain.m2862a(y, f, f.m2900a(chain, !y.m3158e().equals("GET")));
    }
}
