package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {

    /* renamed from: b */
    public transient Continuation<Object> f40453b;

    /* renamed from: c */
    public final CoroutineContext f40454c;

    public ContinuationImpl(@Nullable Continuation<Object> continuation, @Nullable CoroutineContext coroutineContext) {
        super(continuation);
        this.f40454c = coroutineContext;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        CoroutineContext coroutineContext = this.f40454c;
        Intrinsics.m3934a(coroutineContext);
        return coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* renamed from: g */
    public void mo4010g() {
        Continuation<?> continuation = this.f40453b;
        if (!(continuation == null || continuation == this)) {
            CoroutineContext.Element a = mo3781c().mo4018a(ContinuationInterceptor.f40424c);
            Intrinsics.m3934a(a);
            ((ContinuationInterceptor) a).m4025a(continuation);
        }
        this.f40453b = CompletedContinuation.f40452a;
    }

    @NotNull
    /* renamed from: h */
    public final Continuation<Object> m4009h() {
        Continuation<Object> continuation = this.f40453b;
        if (continuation == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) mo3781c().mo4018a(ContinuationInterceptor.f40424c);
            if (continuationInterceptor == null || (continuation = continuationInterceptor.m4024b(this)) == null) {
                continuation = this;
            }
            this.f40453b = continuation;
        }
        return continuation;
    }

    public ContinuationImpl(@Nullable Continuation<Object> continuation) {
        this(continuation, continuation != null ? continuation.mo3781c() : null);
    }
}
