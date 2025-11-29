package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes.dex */
public abstract class SuspendLambda extends ContinuationImpl implements FunctionBase<Object>, SuspendFunction {

    /* renamed from: d */
    public final int f40463d;

    @Override // kotlin.jvm.internal.FunctionBase
    /* renamed from: d */
    public int mo3917d() {
        return this.f40463d;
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
