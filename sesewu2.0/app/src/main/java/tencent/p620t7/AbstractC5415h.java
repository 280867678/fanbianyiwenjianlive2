package tencent.p620t7;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.h */
/* loaded from: classes.dex */
public abstract class AbstractC5415h<TResult> {
    /* renamed from: a */
    public AbstractC5415h<TResult> mo3380a(Executor executor, AbstractC5407c cVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    /* renamed from: b */
    public abstract AbstractC5415h<TResult> mo3379b(Executor executor, AbstractC5409d dVar);

    /* renamed from: c */
    public abstract AbstractC5415h<TResult> mo3378c(Executor executor, AbstractC5411e<? super TResult> eVar);

    /* renamed from: d */
    public <TContinuationResult> AbstractC5415h<TContinuationResult> mo3377d(AbstractC5403a<TResult, TContinuationResult> aVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    /* renamed from: e */
    public <TContinuationResult> AbstractC5415h<TContinuationResult> mo3376e(Executor executor, AbstractC5403a<TResult, TContinuationResult> aVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    /* renamed from: f */
    public <TContinuationResult> AbstractC5415h<TContinuationResult> mo3375f(Executor executor, AbstractC5403a<TResult, AbstractC5415h<TContinuationResult>> aVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    /* renamed from: g */
    public abstract Exception mo3374g();

    /* renamed from: h */
    public abstract TResult mo3373h();

    /* renamed from: i */
    public abstract boolean mo3372i();

    /* renamed from: j */
    public abstract boolean mo3371j();

    /* renamed from: k */
    public abstract boolean mo3370k();

    /* renamed from: l */
    public <TContinuationResult> AbstractC5415h<TContinuationResult> mo3369l(Executor executor, AbstractC5414g<TResult, TContinuationResult> gVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
