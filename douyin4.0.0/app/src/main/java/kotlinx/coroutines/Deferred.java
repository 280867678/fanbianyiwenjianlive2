package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Deferred.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0011\u0010\u0007\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u00028\u0000H'¢\u0006\u0002\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\fH'R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m3940d2 = {"Lkotlinx/coroutines/Deferred;", ExifInterface.f6164ex, "Lkotlinx/coroutines/Job;", "onAwait", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnAwait", "()Lkotlinx/coroutines/selects/SelectClause1;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompleted", "()Ljava/lang/Object;", "getCompletionExceptionOrNull", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.aw  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface Deferred<T> extends Job {

    /* compiled from: Deferred.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.aw$a */
    /* loaded from: classes2.dex */
    public static final class C7027a {
        /* renamed from: a */
        public static <T, R> R m3818a(Deferred<? extends T> awVar, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return (R) Job.C7047a.m3689a(awVar, r, operation);
        }

        @Nullable
        /* renamed from: a */
        public static <T, E extends CoroutineContext.Element> E m3817a(Deferred<? extends T> awVar, @NotNull CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return (E) Job.C7047a.m3686a(awVar, key);
        }

        @NotNull
        /* renamed from: a */
        public static <T> CoroutineContext m3816a(Deferred<? extends T> awVar, @NotNull CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return Job.C7047a.m3685a(awVar, context);
        }

        @Annotations(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: a */
        public static <T> Job m3815a(Deferred<? extends T> awVar, @NotNull Job other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            return Job.C7047a.m3684a((Job) awVar, other);
        }

        @NotNull
        /* renamed from: b */
        public static <T> CoroutineContext m3814b(Deferred<? extends T> awVar, @NotNull CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Job.C7047a.m3682b(awVar, key);
        }
    }

    @Nullable
    /* renamed from: a */
    Object mo1954a(@NotNull Continuation<? super T> continuation);

    @NotNull
    SelectClause1<T> ae_();

    @ExperimentalCoroutinesApi
    /* renamed from: b */
    T mo1952b();

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: f */
    Throwable m3820f();
}
