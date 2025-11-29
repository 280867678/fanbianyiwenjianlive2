package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationInterceptor.kt */
/* loaded from: classes.dex */
public interface ContinuationInterceptor extends CoroutineContext.Element {
    @NotNull

    /* renamed from: c */
    public static final Key f40424c = Key.f40425a;

    /* compiled from: ContinuationInterceptor.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
    }

    /* compiled from: ContinuationInterceptor.kt */
    /* loaded from: classes.dex */
    public static final class Key implements CoroutineContext.Key<ContinuationInterceptor> {

        /* renamed from: a */
        public static final /* synthetic */ Key f40425a = new Key();
    }

    /* renamed from: a */
    void m4025a(@NotNull Continuation<?> continuation);

    @NotNull
    /* renamed from: b */
    <T> Continuation<T> m4024b(@NotNull Continuation<? super T> continuation);
}
