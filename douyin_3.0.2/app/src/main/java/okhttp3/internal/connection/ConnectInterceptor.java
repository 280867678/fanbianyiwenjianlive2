package okhttp3.internal.connection;

import java.io.IOException;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.internal.p322c.RealInterceptorChain;

/* renamed from: okhttp3.internal.connection.a */
/* loaded from: classes2.dex */
public final class ConnectInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f33285a;

    public ConnectInterceptor(OkHttpClient zVar) {
        this.f33285a = zVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        C6410ab a = gVar.mo951a();
        StreamAllocation g = gVar.m1574g();
        return gVar.m1575a(a, g, g.m1514a(this.f33285a, aVar, !a.m1889b().equals("GET")), g.m1509c());
    }
}
