package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.coroutines.AbstractCoroutineContextElement */
/* loaded from: classes.dex */
public abstract class CoroutineContextImpl implements CoroutineContext.Element {
    @NotNull

    /* renamed from: a */
    public final CoroutineContext.Key<?> f40417a;

    @Override // kotlin.coroutines.CoroutineContext
    /* renamed from: a */
    public <R> R mo4019a(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.m3923c(operation, "operation");
        return (R) CoroutineContext.Element.DefaultImpls.m4022a(this, r, operation);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    /* renamed from: b */
    public CoroutineContext mo4017b(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.m3923c(key, "key");
        return CoroutineContext.Element.DefaultImpls.m4020b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.Key<?> getKey() {
        return this.f40417a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    /* renamed from: a */
    public <E extends CoroutineContext.Element> E mo4018a(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.m3923c(key, "key");
        return (E) CoroutineContext.Element.DefaultImpls.m4021a(this, key);
    }
}
