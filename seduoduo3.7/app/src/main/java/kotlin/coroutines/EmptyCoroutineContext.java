package kotlin.coroutines;

import java.io.Serializable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes.dex */
public final class EmptyCoroutineContext implements CoroutineContext, Serializable {
    @NotNull

    /* renamed from: a */
    public static final EmptyCoroutineContext f40429a = new EmptyCoroutineContext();

    @Override // kotlin.coroutines.CoroutineContext
    /* renamed from: a */
    public <R> R mo4019a(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.m3923c(operation, "operation");
        return r;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    /* renamed from: a */
    public <E extends CoroutineContext.Element> E mo4018a(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.m3923c(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    /* renamed from: b */
    public CoroutineContext mo4017b(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.m3923c(key, "key");
        return this;
    }

    public int hashCode() {
        return 0;
    }

    @NotNull
    public String toString() {
        return "EmptyCoroutineContext";
    }
}
