package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Timeout.kt */
/* loaded from: classes2.dex */
public class p3<U, T extends U> extends a<T> implements Runnable, Continuation<T>, CoroutineStackFrame {
    @JvmField
    public final long r0;
    @JvmField
    @NotNull
    public final Continuation<U> s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p3(long j, @NotNull Continuation<? super U> uCont) {
        super(uCont.getContext(), true);
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.r0 = j;
        this.s0 = uCont;
    }

    @Override // kotlinx.coroutines.k2
    protected void a(@Nullable Object obj, int i) {
        if (obj instanceof b0) {
            x2.a((Continuation) this.s0, ((b0) obj).f9837a, i);
        } else {
            x2.b((Continuation<? super Object>) this.s0, obj, i);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<U> continuation = this.s0;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        e((Throwable) q3.a(this.r0, this));
    }

    @Override // kotlinx.coroutines.k2
    protected boolean s() {
        return true;
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.k2
    @NotNull
    public String t() {
        return super.t() + "(timeMillis=" + this.r0 + ')';
    }

    @Override // kotlinx.coroutines.a
    public int w() {
        return 2;
    }
}
