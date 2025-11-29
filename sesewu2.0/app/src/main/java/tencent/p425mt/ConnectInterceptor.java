package tencent.p425mt;

import java.io.IOException;
import java.util.Objects;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Request;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.mt.b */
/* loaded from: classes.dex */
public final class ConnectInterceptor implements Interceptor {
    public ConnectInterceptor(OkHttpClient a0Var) {
    }

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        Request d0Var = fVar.f15039e;
        Transmitter kVar = fVar.f15036b;
        boolean z = !d0Var.f12099b.equals("GET");
        synchronized (kVar.f14060b) {
            if (kVar.f14073o) {
                throw new IllegalStateException("released");
            } else if (kVar.f14068j != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        ExchangeFinder eVar = kVar.f14066h;
        OkHttpClient a0Var = kVar.f14059a;
        Objects.requireNonNull(eVar);
        try {
            Exchange dVar = new Exchange(kVar, kVar.f14061c, kVar.f14062d, kVar.f14066h, eVar.m6971b(fVar.f15041g, fVar.f15042h, fVar.f15043i, a0Var.f12026B, a0Var.f12049w, z).m6962h(a0Var, aVar));
            synchronized (kVar.f14060b) {
                kVar.f14068j = dVar;
                kVar.f14069k = false;
                kVar.f14070l = false;
            }
            return fVar.m6687b(d0Var, kVar, dVar);
        } catch (IOException e) {
            eVar.m6968e();
            throw new RouteException(e);
        } catch (RouteException e2) {
            eVar.m6968e();
            throw e2;
        }
    }
}
