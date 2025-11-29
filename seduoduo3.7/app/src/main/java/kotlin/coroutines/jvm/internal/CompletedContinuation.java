package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes.dex */
public final class CompletedContinuation implements Continuation<Object> {
    @NotNull

    /* renamed from: a */
    public static final CompletedContinuation f40452a = new CompletedContinuation();

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @NotNull
    public String toString() {
        return "This continuation is already complete";
    }
}
