package kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.DeepRecursiveScopeImpl$crossFunctionCompletion$$inlined$Continuation$1 */
/* loaded from: classes.dex */
public final class Continuation implements kotlin.coroutines.Continuation<Object> {

    /* renamed from: a */
    public final /* synthetic */ CoroutineContext f40161a;

    /* renamed from: b */
    public final /* synthetic */ Function3 f40162b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.coroutines.Continuation f40163c;
    public final /* synthetic */ DeepRecursiveScopeImpl this$0;

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public void mo3783a(@NotNull Object obj) {
        this.this$0.f40158a = this.f40162b;
        this.this$0.f40159b = this.f40163c;
        this.this$0.f40160c = obj;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: c */
    public CoroutineContext mo3781c() {
        return this.f40161a;
    }
}
