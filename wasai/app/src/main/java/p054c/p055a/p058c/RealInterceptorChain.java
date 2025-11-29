package p054c.p055a.p058c;

import java.io.IOException;
import java.util.List;
import p054c.Connection;
import p054c.Interceptor;
import p054c.Request;
import p054c.Response;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.StreamAllocation;

/* renamed from: c.a.c.g */
/* loaded from: classes.dex */
public final class RealInterceptorChain implements Interceptor.AbstractC0895a {

    /* renamed from: a */
    private final List<Interceptor> f4541a;

    /* renamed from: b */
    private final StreamAllocation f4542b;

    /* renamed from: c */
    private final HttpCodec f4543c;

    /* renamed from: d */
    private final RealConnection f4544d;

    /* renamed from: e */
    private final int f4545e;

    /* renamed from: f */
    private final Request f4546f;

    /* renamed from: g */
    private int f4547g;

    public RealInterceptorChain(List<Interceptor> list, StreamAllocation gVar, HttpCodec cVar, RealConnection cVar2, int i, Request aaVar) {
        this.f4541a = list;
        this.f4544d = cVar2;
        this.f4542b = gVar;
        this.f4543c = cVar;
        this.f4545e = i;
        this.f4546f = aaVar;
    }

    @Override // p054c.Interceptor.AbstractC0895a
    /* renamed from: b */
    public Connection mo20971b() {
        return this.f4544d;
    }

    /* renamed from: c */
    public StreamAllocation m21438c() {
        return this.f4542b;
    }

    /* renamed from: d */
    public HttpCodec m21437d() {
        return this.f4543c;
    }

    @Override // p054c.Interceptor.AbstractC0895a
    /* renamed from: a */
    public Request mo20973a() {
        return this.f4546f;
    }

    @Override // p054c.Interceptor.AbstractC0895a
    /* renamed from: a */
    public Response mo20972a(Request aaVar) throws IOException {
        return m21439a(aaVar, this.f4542b, this.f4543c, this.f4544d);
    }

    /* renamed from: a */
    public Response m21439a(Request aaVar, StreamAllocation gVar, HttpCodec cVar, RealConnection cVar2) throws IOException {
        if (this.f4545e < this.f4541a.size()) {
            this.f4547g++;
            if (this.f4543c != null && !this.f4544d.m21526a(aaVar.m21196a())) {
                throw new IllegalStateException("network interceptor " + this.f4541a.get(this.f4545e - 1) + " must retain the same host and port");
            } else if (this.f4543c == null || this.f4547g <= 1) {
                RealInterceptorChain gVar2 = new RealInterceptorChain(this.f4541a, gVar, cVar, cVar2, this.f4545e + 1, aaVar);
                Interceptor uVar = this.f4541a.get(this.f4545e);
                Response intercept = uVar.intercept(gVar2);
                if (cVar != null && this.f4545e + 1 < this.f4541a.size() && gVar2.f4547g != 1) {
                    throw new IllegalStateException("network interceptor " + uVar + " must call proceed() exactly once");
                } else if (intercept != null) {
                    return intercept;
                } else {
                    throw new NullPointerException("interceptor " + uVar + " returned null");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.f4541a.get(this.f4545e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
