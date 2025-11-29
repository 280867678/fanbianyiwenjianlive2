package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletableDeferred.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m3940d2 = {"Lkotlinx/coroutines/CompletableDeferred;", ExifInterface.f6164ex, "Lkotlinx/coroutines/Deferred;", "complete", "", "value", "(Ljava/lang/Object;)Z", "completeExceptionally", "exception", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.x  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface CompletableDeferred<T> extends Deferred<T> {

    /* compiled from: CompletableDeferred.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.x$a */
    /* loaded from: classes2.dex */
    public static final class C7454a {
        /* renamed from: a */
        public static <T, R> R m1961a(CompletableDeferred<T> xVar, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return (R) Deferred.C7027a.m3818a(xVar, r, operation);
        }

        @Nullable
        /* renamed from: a */
        public static <T, E extends CoroutineContext.Element> E m1960a(CompletableDeferred<T> xVar, @NotNull CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return (E) Deferred.C7027a.m3817a(xVar, key);
        }

        @NotNull
        /* renamed from: a */
        public static <T> CoroutineContext m1959a(CompletableDeferred<T> xVar, @NotNull CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return Deferred.C7027a.m3816a(xVar, context);
        }

        @Annotations(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: a */
        public static <T> Job m1958a(CompletableDeferred<T> xVar, @NotNull Job other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            return Deferred.C7027a.m3815a((Deferred) xVar, other);
        }

        @NotNull
        /* renamed from: b */
        public static <T> CoroutineContext m1957b(CompletableDeferred<T> xVar, @NotNull CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Deferred.C7027a.m3814b(xVar, key);
        }
    }

    /* renamed from: a */
    boolean mo1956a(T t);

    /* renamed from: a */
    boolean mo1955a(@NotNull Throwable th);
}
