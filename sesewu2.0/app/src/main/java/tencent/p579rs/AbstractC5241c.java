package tencent.p579rs;

import tencent.p517ps.Continuation;
import tencent.p517ps.ContinuationInterceptor;
import tencent.p517ps.CoroutineContext;
import tencent.p703vs.C5964j;

/* compiled from: ContinuationImpl.kt */
/* renamed from: tencent.rs.c */
/* loaded from: classes.dex */
public abstract class AbstractC5241c extends ContinuationImpl {
    private final CoroutineContext _context;

    /* renamed from: a */
    public transient Continuation<Object> f20059a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC5241c(Continuation<Object> aVar) {
        super(aVar);
        CoroutineContext c = aVar == null ? null : aVar.mo3702c();
        this._context = c;
    }

    @Override // tencent.p517ps.Continuation
    /* renamed from: c */
    public CoroutineContext mo3702c() {
        CoroutineContext cVar = this._context;
        C5964j.m2155c(cVar);
        return cVar;
    }

    @Override // tencent.p579rs.ContinuationImpl
    /* renamed from: d */
    public void mo3701d() {
        Continuation<?> aVar = this.f20059a;
        if (!(aVar == null || aVar == this)) {
            CoroutineContext cVar = this._context;
            C5964j.m2155c(cVar);
            int i = ContinuationInterceptor.f17377a;
            CoroutineContext.AbstractC4393a c = cVar.m4888c(ContinuationInterceptor.C4392a.f17378a);
            C5964j.m2155c(c);
            ((ContinuationInterceptor) c).m4890a(aVar);
        }
        this.f20059a = C5240b.f20058a;
    }

    /* renamed from: e */
    public final Continuation<Object> m3700e() {
        Continuation<Object> aVar = this.f20059a;
        if (aVar == null) {
            CoroutineContext cVar = this._context;
            C5964j.m2155c(cVar);
            int i = ContinuationInterceptor.f17377a;
            ContinuationInterceptor bVar = (ContinuationInterceptor) cVar.m4888c(ContinuationInterceptor.C4392a.f17378a);
            aVar = bVar == null ? this : bVar.m4889b(this);
            this.f20059a = aVar;
        }
        return aVar;
    }
}
