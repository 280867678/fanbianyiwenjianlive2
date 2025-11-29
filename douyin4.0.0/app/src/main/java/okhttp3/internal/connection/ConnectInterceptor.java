package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.internal.p349c.RealInterceptorChain;

/* renamed from: okhttp3.internal.connection.a */
/* loaded from: classes2.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f36803a;

    public ConnectInterceptor(OkHttpClient zVar) {
        this.f36803a = zVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        C7478ab a = gVar.mo951a();
        StreamAllocation g = gVar.m1574g();
        return gVar.m1575a(a, g, g.m1514a(this.f36803a, aVar, !a.m1889b().equals("GET")), g.m1509c());
    }
}
