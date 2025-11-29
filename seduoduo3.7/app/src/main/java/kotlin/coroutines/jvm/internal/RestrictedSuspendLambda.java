package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes.dex */
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements FunctionBase<Object>, SuspendFunction {

    /* renamed from: b */
    public final int f40461b;

    public RestrictedSuspendLambda(int i, @Nullable Continuation<Object> continuation) {
        super(continuation);
        this.f40461b = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    /* renamed from: d */
    public int mo3917d() {
        return this.f40461b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public String toString() {
        if (m4013e() != null) {
            return super.toString();
        }
        String a = Reflection.m3909a(this);
        Intrinsics.m3926b(a, "Reflection.renderLambdaToString(this)");
        return a;
    }
}
