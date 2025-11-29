package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.Transmitter;

/* loaded from: classes3.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* renamed from: a */
    public final List<Interceptor> f41867a;

    /* renamed from: b */
    public final Transmitter f41868b;

    /* renamed from: c */
    public final Exchange f41869c;

    /* renamed from: d */
    public final int f41870d;

    /* renamed from: e */
    public final Request f41871e;

    /* renamed from: f */
    public final Call f41872f;

    /* renamed from: g */
    public final int f41873g;

    /* renamed from: h */
    public final int f41874h;

    /* renamed from: i */
    public final int f41875i;

    /* renamed from: j */
    public int f41876j;

    public RealInterceptorChain(List<Interceptor> list, Transmitter transmitter, Exchange exchange, int i, Request request, Call call, int i2, int i3, int i4) {
        this.f41867a = list;
        this.f41868b = transmitter;
        this.f41869c = exchange;
        this.f41870d = i;
        this.f41871e = request;
        this.f41872f = call;
        this.f41873g = i2;
        this.f41874h = i3;
        this.f41875i = i4;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: a */
    public Connection mo2864a() {
        Exchange exchange = this.f41869c;
        if (exchange != null) {
            return exchange.m2970b();
        }
        return null;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: b */
    public int mo2861b() {
        return this.f41874h;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: c */
    public int mo2860c() {
        return this.f41875i;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: d */
    public int mo2859d() {
        return this.f41873g;
    }

    /* renamed from: e */
    public Exchange m2858e() {
        Exchange exchange = this.f41869c;
        if (exchange != null) {
            return exchange;
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    public Transmitter m2857f() {
        return this.f41868b;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: y */
    public Request mo2856y() {
        return this.f41871e;
    }

    @Override // okhttp3.Interceptor.Chain
    /* renamed from: a */
    public Response mo2863a(Request request) throws IOException {
        return m2862a(request, this.f41868b, this.f41869c);
    }

    /* renamed from: a */
    public Response m2862a(Request request, Transmitter transmitter, Exchange exchange) throws IOException {
        if (this.f41870d < this.f41867a.size()) {
            this.f41876j++;
            Exchange exchange2 = this.f41869c;
            if (exchange2 != null && !exchange2.m2970b().m2940a(request.m3156g())) {
                throw new IllegalStateException("network interceptor " + this.f41867a.get(this.f41870d - 1) + " must retain the same host and port");
            } else if (this.f41869c == null || this.f41876j <= 1) {
                RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.f41867a, transmitter, exchange, this.f41870d + 1, request, this.f41872f, this.f41873g, this.f41874h, this.f41875i);
                Interceptor interceptor = this.f41867a.get(this.f41870d);
                Response intercept = interceptor.intercept(realInterceptorChain);
                if (exchange != null && this.f41870d + 1 < this.f41867a.size() && realInterceptorChain.f41876j != 1) {
                    throw new IllegalStateException("network interceptor " + interceptor + " must call proceed() exactly once");
                } else if (intercept == null) {
                    throw new NullPointerException("interceptor " + interceptor + " returned null");
                } else if (intercept.m3134a() != null) {
                    return intercept;
                } else {
                    throw new IllegalStateException("interceptor " + interceptor + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f41867a.get(this.f41870d - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
