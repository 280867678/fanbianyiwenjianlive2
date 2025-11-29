package tencent.p469ob;

import java.util.Objects;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p456nt.RealInterceptorChain;

/* renamed from: tencent.ob.a */
/* loaded from: classes.dex */
public class DownloadInterceptor implements Interceptor {

    /* renamed from: a */
    public DownloadProgressListener f16367a;

    public DownloadInterceptor(DownloadProgressListener bVar) {
        this.f16367a = bVar;
    }

    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public C2793i0 mo61a(Interceptor.AbstractC2808a aVar) {
        C2793i0 a = ((RealInterceptorChain) aVar).m6688a(((RealInterceptorChain) aVar).f15039e);
        Objects.requireNonNull(a);
        C2793i0.C2794a aVar2 = new C2793i0.C2794a(a);
        aVar2.f12191g = new C4103d(a.f12177g, this.f16367a);
        return aVar2.m7641a();
    }
}
