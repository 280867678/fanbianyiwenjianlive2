package kotlinx.coroutines;

import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletableJob.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m3940d2 = {"Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/Job;", "complete", "", "completeExceptionally", "exception", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.aa  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface CompletableJob extends Job {

    /* compiled from: CompletableJob.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.aa$a */
    /* loaded from: classes2.dex */
    public static final class C7010a {
        /* renamed from: a */
        public static <R> R m3894a(CompletableJob aaVar, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return (R) Job.C7047a.m3689a(aaVar, r, operation);
        }

        @Nullable
        /* renamed from: a */
        public static <E extends CoroutineContext.Element> E m3893a(CompletableJob aaVar, @NotNull CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return (E) Job.C7047a.m3686a(aaVar, key);
        }

        @NotNull
        /* renamed from: a */
        public static CoroutineContext m3892a(CompletableJob aaVar, @NotNull CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return Job.C7047a.m3685a(aaVar, context);
        }

        @Annotations(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: a */
        public static Job m3891a(CompletableJob aaVar, @NotNull Job other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            return Job.C7047a.m3684a((Job) aaVar, other);
        }

        @NotNull
        /* renamed from: b */
        public static CoroutineContext m3890b(CompletableJob aaVar, @NotNull CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Job.C7047a.m3682b(aaVar, key);
        }
    }

    /* renamed from: a */
    boolean mo3681a(@NotNull Throwable th);

    /* renamed from: b */
    boolean mo3680b();
}
