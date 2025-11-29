package okhttp3.internal.p322c;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC6431e;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.internal.C6448c;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;

/* renamed from: okhttp3.internal.c.g */
/* loaded from: classes2.dex */
public final class RealInterceptorChain implements Interceptor.AbstractC6515a {

    /* renamed from: a */
    private final List<Interceptor> f33258a;

    /* renamed from: b */
    private final StreamAllocation f33259b;

    /* renamed from: c */
    private final HttpCodec f33260c;

    /* renamed from: d */
    private final RealConnection f33261d;

    /* renamed from: e */
    private final int f33262e;

    /* renamed from: f */
    private final C6410ab f33263f;

    /* renamed from: g */
    private final AbstractC6431e f33264g;

    /* renamed from: h */
    private final EventListener f33265h;

    /* renamed from: i */
    private final int f33266i;

    /* renamed from: j */
    private final int f33267j;

    /* renamed from: k */
    private final int f33268k;

    /* renamed from: l */
    private int f33269l;

    public RealInterceptorChain(List<Interceptor> list, StreamAllocation fVar, HttpCodec cVar, RealConnection cVar2, int i, C6410ab abVar, AbstractC6431e eVar, EventListener rVar, int i2, int i3, int i4) {
        this.f33258a = list;
        this.f33261d = cVar2;
        this.f33259b = fVar;
        this.f33260c = cVar;
        this.f33262e = i;
        this.f33263f = abVar;
        this.f33264g = eVar;
        this.f33265h = rVar;
        this.f33266i = i2;
        this.f33267j = i3;
        this.f33268k = i4;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: b */
    public Connection mo948b() {
        return this.f33261d;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: d */
    public int mo944d() {
        return this.f33266i;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: a */
    public Interceptor.AbstractC6515a mo950a(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f33258a, this.f33259b, this.f33260c, this.f33261d, this.f33262e, this.f33263f, this.f33264g, this.f33265h, C6448c.m1633a("timeout", i, timeUnit), this.f33267j, this.f33268k);
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: e */
    public int mo943e() {
        return this.f33267j;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: b */
    public Interceptor.AbstractC6515a mo947b(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f33258a, this.f33259b, this.f33260c, this.f33261d, this.f33262e, this.f33263f, this.f33264g, this.f33265h, this.f33266i, C6448c.m1633a("timeout", i, timeUnit), this.f33268k);
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: f */
    public int mo942f() {
        return this.f33268k;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: c */
    public Interceptor.AbstractC6515a mo945c(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f33258a, this.f33259b, this.f33260c, this.f33261d, this.f33262e, this.f33263f, this.f33264g, this.f33265h, this.f33266i, this.f33267j, C6448c.m1633a("timeout", i, timeUnit));
    }

    /* renamed from: g */
    public StreamAllocation m1574g() {
        return this.f33259b;
    }

    /* renamed from: h */
    public HttpCodec m1573h() {
        return this.f33260c;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: c */
    public AbstractC6431e mo946c() {
        return this.f33264g;
    }

    /* renamed from: i */
    public EventListener m1572i() {
        return this.f33265h;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: a */
    public C6410ab mo951a() {
        return this.f33263f;
    }

    @Override // okhttp3.Interceptor.AbstractC6515a
    /* renamed from: a */
    public C6415ad mo949a(C6410ab abVar) throws IOException {
        return m1575a(abVar, this.f33259b, this.f33260c, this.f33261d);
    }

    /* renamed from: a */
    public C6415ad m1575a(C6410ab abVar, StreamAllocation fVar, HttpCodec cVar, RealConnection cVar2) throws IOException {
        if (this.f33262e < this.f33258a.size()) {
            this.f33269l++;
            if (this.f33260c != null && !this.f33261d.m1540a(abVar.m1892a())) {
                throw new IllegalStateException("network interceptor " + this.f33258a.get(this.f33262e - 1) + " must retain the same host and port");
            } else if (this.f33260c == null || this.f33269l <= 1) {
                RealInterceptorChain gVar = new RealInterceptorChain(this.f33258a, fVar, cVar, cVar2, this.f33262e + 1, abVar, this.f33264g, this.f33265h, this.f33266i, this.f33267j, this.f33268k);
                Interceptor wVar = this.f33258a.get(this.f33262e);
                C6415ad a = wVar.mo544a(gVar);
                if (cVar != null && this.f33262e + 1 < this.f33258a.size() && gVar.f33269l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (a == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (a.m1846h() != null) {
                    return a;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f33258a.get(this.f33262e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
