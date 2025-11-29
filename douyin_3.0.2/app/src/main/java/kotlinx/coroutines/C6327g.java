package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"kotlinx/coroutines/BuildersKt__BuildersKt", "kotlinx/coroutines/BuildersKt__Builders_commonKt"}, m3935k = 4, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.g */
/* loaded from: classes2.dex */
public final class C6327g {
    /* renamed from: a */
    public static final <T> T m2481a(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) throws InterruptedException {
        return (T) C6328h.m2472a(coroutineContext, function2);
    }

    /* renamed from: a */
    public static /* synthetic */ Object m2480a(CoroutineContext coroutineContext, Function2 function2, int i, Object obj) throws InterruptedException {
        return C6328h.m2471a(coroutineContext, function2, i, obj);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2479a(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return C6329i.m2470a(coroutineContext, function2, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2478a(@NotNull CoroutineDispatcher akVar, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return C6329i.m2469a(akVar, (Function2) function2, (Continuation) continuation);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Deferred<T> m2477a(@NotNull CoroutineScope apVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        return C6329i.m2465b(apVar, coroutineContext, coroutineStart, function2);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m2475b(@NotNull CoroutineDispatcher akVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6329i.m2469a(akVar, function2, continuation);
    }

    @NotNull
    /* renamed from: b */
    public static final Job m2474b(@NotNull CoroutineScope apVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineStart coroutineStart, @NotNull Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return C6329i.m2468a(apVar, coroutineContext, coroutineStart, function2);
    }
}
