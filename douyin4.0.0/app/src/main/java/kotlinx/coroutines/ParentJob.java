package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Job.kt */
@Annotations(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@InternalCoroutinesApi
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H'¨\u0006\u0005"}, m3940d2 = {"Lkotlinx/coroutines/ParentJob;", "Lkotlinx/coroutines/Job;", "getChildJobCancellationCause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.ct  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface ParentJob extends Job {

    /* compiled from: Job.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ct$a */
    /* loaded from: classes2.dex */
    public static final class C7146a {
        /* renamed from: a */
        public static <R> R m2985a(ParentJob ctVar, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return (R) Job.C7047a.m3689a(ctVar, r, operation);
        }

        @Nullable
        /* renamed from: a */
        public static <E extends CoroutineContext.Element> E m2984a(ParentJob ctVar, @NotNull CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return (E) Job.C7047a.m3686a(ctVar, key);
        }

        @NotNull
        /* renamed from: a */
        public static CoroutineContext m2983a(ParentJob ctVar, @NotNull CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return Job.C7047a.m3685a(ctVar, context);
        }

        @Annotations(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: a */
        public static Job m2982a(ParentJob ctVar, @NotNull Job other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            return Job.C7047a.m3684a((Job) ctVar, other);
        }

        @NotNull
        /* renamed from: b */
        public static CoroutineContext m2981b(ParentJob ctVar, @NotNull CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Job.C7047a.m3682b(ctVar, key);
        }
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: u */
    CancellationException mo2987u();
}
