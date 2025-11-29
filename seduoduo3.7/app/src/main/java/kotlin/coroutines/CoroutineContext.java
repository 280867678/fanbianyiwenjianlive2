package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes.dex */
public interface CoroutineContext {

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
    }

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes.dex */
    public interface Element extends CoroutineContext {

        /* compiled from: CoroutineContext.kt */
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            @Nullable
            /* renamed from: a */
            public static <E extends Element> E m4021a(@NotNull Element element, @NotNull Key<E> key) {
                Intrinsics.m3923c(key, "key");
                if (!Intrinsics.m3933a(element.getKey(), key)) {
                    return null;
                }
                if (element != 0) {
                    return element;
                }
                throw new NullPointerException("null cannot be cast to non-null type E");
            }

            @NotNull
            /* renamed from: b */
            public static CoroutineContext m4020b(@NotNull Element element, @NotNull Key<?> key) {
                Intrinsics.m3923c(key, "key");
                return Intrinsics.m3933a(element.getKey(), key) ? EmptyCoroutineContext.f40429a : element;
            }

            /* renamed from: a */
            public static <R> R m4022a(@NotNull Element element, R r, @NotNull Function2<? super R, ? super Element, ? extends R> operation) {
                Intrinsics.m3923c(operation, "operation");
                return operation.mo3665b(r, element);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        @Nullable
        /* renamed from: a */
        <E extends Element> E mo4018a(@NotNull Key<E> key);

        @NotNull
        Key<?> getKey();
    }

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes.dex */
    public interface Key<E extends Element> {
    }

    /* renamed from: a */
    <R> R mo4019a(R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2);

    @Nullable
    /* renamed from: a */
    <E extends Element> E mo4018a(@NotNull Key<E> key);

    @NotNull
    /* renamed from: b */
    CoroutineContext mo4017b(@NotNull Key<?> key);
}
