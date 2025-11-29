package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AbstractCoroutine.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public abstract class a<T> extends k2 implements d2, Continuation<T>, p0 {
    @NotNull
    private final CoroutineContext p0;
    @JvmField
    @NotNull
    protected final CoroutineContext q0;

    public /* synthetic */ a(CoroutineContext coroutineContext, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, (i & 2) != 0 ? true : z);
    }

    public static /* synthetic */ void z() {
    }

    protected void a(@NotNull Throwable cause, boolean z) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
    }

    public final void a(@NotNull CoroutineStart start, @NotNull Function1<? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        x();
        start.invoke(block, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.k2
    protected final void e(@Nullable Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            a(b0Var.f9837a, b0Var.a());
            return;
        }
        f((a<T>) obj);
    }

    @Override // kotlinx.coroutines.p0
    @NotNull
    public CoroutineContext f() {
        return this.p0;
    }

    protected void f(T t) {
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public final CoroutineContext getContext() {
        return this.p0;
    }

    @Override // kotlinx.coroutines.k2
    public final void i(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        m0.a(this.p0, exception);
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.d2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(@NotNull Object obj) {
        b(c0.a(obj), w());
    }

    @Override // kotlinx.coroutines.k2
    @NotNull
    public String t() {
        String a2 = j0.a(this.p0);
        if (a2 == null) {
            return super.t();
        }
        return Typography.quote + a2 + "\":" + super.t();
    }

    @Override // kotlinx.coroutines.k2
    public final void u() {
        y();
    }

    public int w() {
        return 0;
    }

    public final void x() {
        b((d2) this.q0.get(d2.y));
    }

    protected void y() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull CoroutineContext parentContext, boolean z) {
        super(z);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        this.q0 = parentContext;
        this.p0 = this.q0.plus(this);
    }

    public final <R> void a(@NotNull CoroutineStart start, R r, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        x();
        start.invoke(block, r, this);
    }
}
