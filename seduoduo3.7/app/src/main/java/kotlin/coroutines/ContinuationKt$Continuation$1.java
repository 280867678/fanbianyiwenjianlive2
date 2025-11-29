package kotlin.coroutines;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Continuation.kt */
/* loaded from: classes.dex */
public final class ContinuationKt$Continuation$1 implements Continuation<T> {

    /* renamed from: a */
    public final /* synthetic */ CoroutineContext f40426a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f40427b;

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        this.f40427b.mo238a(Result.m4418a(obj));
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        return this.f40426a;
    }
}
