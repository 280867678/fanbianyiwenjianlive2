package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes.dex */
public abstract class BaseContinuationImpl implements Continuation<Object>, CoroutineStackFrame, Serializable {
    @Nullable

    /* renamed from: a */
    public final Continuation<Object> f40451a;

    public BaseContinuationImpl(@Nullable Continuation<Object> continuation) {
        this.f40451a = continuation;
    }

    @Override // kotlin.coroutines.Continuation
    /* renamed from: a */
    public final void mo3783a(@NotNull Object obj) {
        Object obj2 = obj;
        BaseContinuationImpl baseContinuationImpl = this;
        while (true) {
            DebugProbes.m3998b(baseContinuationImpl);
            Continuation<Object> continuation = baseContinuationImpl.f40451a;
            Intrinsics.m3934a(continuation);
            try {
                obj2 = baseContinuationImpl.mo236b(obj2);
            } catch (Throwable th) {
                Result.Companion companion = Result.f40189a;
                obj2 = ResultKt.m4411a(th);
                Result.m4415b(obj2);
            }
            if (obj2 != IntrinsicsKt__IntrinsicsKt.m4014a()) {
                Result.Companion companion2 = Result.f40189a;
                Result.m4415b(obj2);
                baseContinuationImpl.mo4010g();
                if (continuation instanceof BaseContinuationImpl) {
                    baseContinuationImpl = (BaseContinuationImpl) continuation;
                } else {
                    continuation.mo3783a(obj2);
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public abstract Object mo236b(@NotNull Object obj);

    @Nullable
    /* renamed from: e */
    public final Continuation<Object> m4013e() {
        return this.f40451a;
    }

    @Nullable
    /* renamed from: f */
    public StackTraceElement m4012f() {
        return DebugMetadataKt.m4000c(this);
    }

    /* renamed from: g */
    public void mo4010g() {
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object f = m4012f();
        if (f == null) {
            f = getClass().getName();
        }
        sb.append(f);
        return sb.toString();
    }

    @NotNull
    /* renamed from: a */
    public Continuation<Unit> mo3755a(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.m3923c(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
