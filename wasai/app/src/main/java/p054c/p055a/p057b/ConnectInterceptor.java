package p054c.p055a.p057b;

import java.io.IOException;
import p054c.Interceptor;
import p054c.OkHttpClient;
import p054c.Request;
import p054c.Response;
import p054c.p055a.p058c.RealInterceptorChain;

/* renamed from: c.a.b.a */
/* loaded from: classes.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f4473a;

    public ConnectInterceptor(OkHttpClient xVar) {
        this.f4473a = xVar;
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        Request a = gVar.mo20973a();
        StreamAllocation c = gVar.m21438c();
        return gVar.m21439a(a, c, c.m21495a(this.f4473a, !a.m21194b().equals("GET")), c.m21491b());
    }
}
