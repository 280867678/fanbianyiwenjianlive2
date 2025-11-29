package tencent.p517ps;

import tencent.p517ps.CoroutineContext;

/* renamed from: tencent.ps.b */
/* loaded from: classes.dex */
public interface ContinuationInterceptor extends CoroutineContext.AbstractC4393a {

    /* renamed from: a */
    public static final /* synthetic */ int f17377a = 0;

    /* compiled from: ContinuationInterceptor.kt */
    /* renamed from: tencent.ps.b$a */
    /* loaded from: classes.dex */
    public static final class C4392a implements CoroutineContext.AbstractC4394b<ContinuationInterceptor> {

        /* renamed from: a */
        public static final /* synthetic */ C4392a f17378a = new C4392a();
    }

    /* renamed from: a */
    void m4890a(Continuation<?> aVar);

    /* renamed from: b */
    <T> Continuation<T> m4889b(Continuation<? super T> aVar);
}
