package okhttp3.internal.p349c;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC7499e;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.internal.C7516c;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.StreamAllocation;

/* renamed from: okhttp3.internal.c.g */
/* loaded from: classes2.dex */
public final class RealInterceptorChain implements Interceptor.AbstractC7583a {

    /* renamed from: a */
    private final List<Interceptor> f36776a;

    /* renamed from: b */
    private final StreamAllocation f36777b;

    /* renamed from: c */
    private final HttpCodec f36778c;

    /* renamed from: d */
    private final RealConnection f36779d;

    /* renamed from: e */
    private final int f36780e;

    /* renamed from: f */
    private final C7478ab f36781f;

    /* renamed from: g */
    private final AbstractC7499e f36782g;

    /* renamed from: h */
    private final EventListener f36783h;

    /* renamed from: i */
    private final int f36784i;

    /* renamed from: j */
    private final int f36785j;

    /* renamed from: k */
    private final int f36786k;

    /* renamed from: l */
    private int f36787l;

    public RealInterceptorChain(List<Interceptor> list, StreamAllocation fVar, HttpCodec cVar, RealConnection cVar2, int i, C7478ab abVar, AbstractC7499e eVar, EventListener rVar, int i2, int i3, int i4) {
        this.f36776a = list;
        this.f36779d = cVar2;
        this.f36777b = fVar;
        this.f36778c = cVar;
        this.f36780e = i;
        this.f36781f = abVar;
        this.f36782g = eVar;
        this.f36783h = rVar;
        this.f36784i = i2;
        this.f36785j = i3;
        this.f36786k = i4;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: b */
    public Connection mo948b() {
        return this.f36779d;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: d */
    public int mo944d() {
        return this.f36784i;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: a */
    public Interceptor.AbstractC7583a mo950a(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f36776a, this.f36777b, this.f36778c, this.f36779d, this.f36780e, this.f36781f, this.f36782g, this.f36783h, C7516c.m1633a("timeout", i, timeUnit), this.f36785j, this.f36786k);
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: e */
    public int mo943e() {
        return this.f36785j;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: b */
    public Interceptor.AbstractC7583a mo947b(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f36776a, this.f36777b, this.f36778c, this.f36779d, this.f36780e, this.f36781f, this.f36782g, this.f36783h, this.f36784i, C7516c.m1633a("timeout", i, timeUnit), this.f36786k);
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: f */
    public int mo942f() {
        return this.f36786k;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: c */
    public Interceptor.AbstractC7583a mo945c(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f36776a, this.f36777b, this.f36778c, this.f36779d, this.f36780e, this.f36781f, this.f36782g, this.f36783h, this.f36784i, this.f36785j, C7516c.m1633a("timeout", i, timeUnit));
    }

    /* renamed from: g */
    public StreamAllocation m1574g() {
        return this.f36777b;
    }

    /* renamed from: h */
    public HttpCodec m1573h() {
        return this.f36778c;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: c */
    public AbstractC7499e mo946c() {
        return this.f36782g;
    }

    /* renamed from: i */
    public EventListener m1572i() {
        return this.f36783h;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: a */
    public C7478ab mo951a() {
        return this.f36781f;
    }

    @Override // okhttp3.Interceptor.AbstractC7583a
    /* renamed from: a */
    public C7483ad mo949a(C7478ab abVar) throws IOException {
        return m1575a(abVar, this.f36777b, this.f36778c, this.f36779d);
    }

    /* renamed from: a */
    public C7483ad m1575a(C7478ab abVar, StreamAllocation fVar, HttpCodec cVar, RealConnection cVar2) throws IOException {
        if (this.f36780e < this.f36776a.size()) {
            this.f36787l++;
            if (this.f36778c != null && !this.f36779d.m1540a(abVar.m1892a())) {
                throw new IllegalStateException("network interceptor " + this.f36776a.get(this.f36780e - 1) + " must retain the same host and port");
            } else if (this.f36778c == null || this.f36787l <= 1) {
                RealInterceptorChain gVar = new RealInterceptorChain(this.f36776a, fVar, cVar, cVar2, this.f36780e + 1, abVar, this.f36782g, this.f36783h, this.f36784i, this.f36785j, this.f36786k);
                Interceptor wVar = this.f36776a.get(this.f36780e);
                C7483ad a = wVar.mo544a(gVar);
                if (cVar != null && this.f36780e + 1 < this.f36776a.size() && gVar.f36787l != 1) {
                    throw new IllegalStateException("network interceptor " + wVar + " must call proceed() exactly once");
                } else if (a == null) {
                    throw new NullPointerException("interceptor " + wVar + " returned null");
                } else if (a.m1846h() != null) {
                    return a;
                } else {
                    throw new IllegalStateException("interceptor " + wVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f36776a.get(this.f36780e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
