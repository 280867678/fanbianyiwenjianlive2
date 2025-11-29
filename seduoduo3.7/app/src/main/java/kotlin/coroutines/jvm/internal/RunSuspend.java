package kotlin.coroutines.jvm.internal;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RunSuspend.kt */
/* loaded from: classes.dex */
public final class RunSuspend implements Continuation<Unit> {
    @Nullable

    /* renamed from: a */
    public Result<Unit> f40462a;

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        synchronized (this) {
            this.f40462a = Result.m4418a(obj);
            notifyAll();
            Unit unit = Unit.f40224a;
        }
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        return EmptyCoroutineContext.f40429a;
    }
}
