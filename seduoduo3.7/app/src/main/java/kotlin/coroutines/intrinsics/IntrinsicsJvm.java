package kotlin.coroutines.intrinsics;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt */
/* loaded from: classes.dex */
public class IntrinsicsJvm {
    @NotNull
    /* renamed from: a */
    public static final <R, T> Continuation<Unit> m4015a(@NotNull final Function2<? super R, ? super Continuation<? super T>, ? extends Object> createCoroutineUnintercepted, final R r, @NotNull final Continuation<? super T> completion) {
        Intrinsics.m3923c(createCoroutineUnintercepted, "$this$createCoroutineUnintercepted");
        Intrinsics.m3923c(completion, "completion");
        DebugProbes.m3999a(completion);
        if (createCoroutineUnintercepted instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) createCoroutineUnintercepted).mo3755a(r, completion);
        }
        final CoroutineContext c = completion.mo3781c();
        if (c == EmptyCoroutineContext.f40429a) {
            if (completion != null) {
                return new RestrictedContinuationImpl(completion) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3

                    /* renamed from: b */
                    public int f40440b;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    /* renamed from: b */
                    public Object mo236b(@NotNull Object obj) {
                        int i = this.f40440b;
                        if (i == 0) {
                            this.f40440b = 1;
                            ResultKt.m4412a(obj);
                            Function2 function2 = createCoroutineUnintercepted;
                            if (function2 != null) {
                                TypeIntrinsics.m3884a(function2, 2);
                                return function2.mo3665b(r, this);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                        } else if (i == 1) {
                            this.f40440b = 2;
                            ResultKt.m4412a(obj);
                            return obj;
                        } else {
                            throw new IllegalStateException("This coroutine had already completed");
                        }
                    }
                };
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        } else if (completion != null) {
            return new ContinuationImpl(completion, c) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4

                /* renamed from: d */
                public int f40443d;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /* renamed from: b */
                public Object mo236b(@NotNull Object obj) {
                    int i = this.f40443d;
                    if (i == 0) {
                        this.f40443d = 1;
                        ResultKt.m4412a(obj);
                        Function2 function2 = createCoroutineUnintercepted;
                        if (function2 != null) {
                            TypeIntrinsics.m3884a(function2, 2);
                            return function2.mo3665b(r, this);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                    } else if (i == 1) {
                        this.f40443d = 2;
                        ResultKt.m4412a(obj);
                        return obj;
                    } else {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                }
            };
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final <T> Continuation<T> m4016a(@NotNull Continuation<? super T> intercepted) {
        Continuation<T> continuation;
        Intrinsics.m3923c(intercepted, "$this$intercepted");
        ContinuationImpl continuationImpl = !(intercepted instanceof ContinuationImpl) ? null : intercepted;
        return (continuationImpl == null || (continuation = (Continuation<T>) continuationImpl.m4009h()) == null) ? intercepted : continuation;
    }
}
