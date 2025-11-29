package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.d2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Job.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u00052\u000e\b\u0004\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0087\b\u001a\u0012\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u0019\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\b\t\u001a\f\u0010\u000e\u001a\u00020\b*\u00020\u0002H\u0007\u001a\u0018\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u000e\u001a\u00020\b*\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\u001e\u0010\u000e\u001a\u00020\b*\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0017\u001a\u00020\b*\u00020\u0002H\u0007\u001a\u0018\u0010\u0017\u001a\u00020\b*\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u0017\u001a\u00020\b*\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\f\u0010\u0017\u001a\u00020\b*\u00020\fH\u0007\u001a\u0018\u0010\u0017\u001a\u00020\b*\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a\u001c\u0010\u0017\u001a\u00020\b*\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012\u001a\u0014\u0010\u0018\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\u0002\u001a\n\u0010\u001a\u001a\u00020\b*\u00020\f\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"isActive", "", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)Z", "DisposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "block", "Lkotlin/Function0;", "", "Job", "Lkotlinx/coroutines/CompletableJob;", "parent", "Lkotlinx/coroutines/Job;", "Job0", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "message", "", "cancelAndJoin", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelChildren", "disposeOnCompletion", "handle", "ensureActive", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/JobKt")
/* loaded from: classes2.dex */
public final /* synthetic */ class i2 {

    /* compiled from: Job.kt */
    /* loaded from: classes2.dex */
    public static final class a implements i1 {
        final /* synthetic */ Function0 o0;

        public a(Function0 function0) {
            this.o0 = function0;
        }

        @Override // kotlinx.coroutines.i1
        public void b() {
            this.o0.invoke();
        }
    }

    @NotNull
    public static final a0 a(@Nullable d2 d2Var) {
        return new f2(d2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void b(@NotNull d2 cancelChildren) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        g2.a(cancelChildren, (CancellationException) null);
    }

    public static final void c(@NotNull d2 ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        if (!ensureActive.isActive()) {
            throw ensureActive.T();
        }
    }

    public static final boolean d(@NotNull CoroutineContext isActive) {
        Intrinsics.checkParameterIsNotNull(isActive, "$this$isActive");
        d2 d2Var = (d2) isActive.get(d2.y);
        return d2Var != null && d2Var.isActive();
    }

    public static /* synthetic */ void b(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        g2.b(coroutineContext, cancellationException);
    }

    public static final void c(@NotNull CoroutineContext ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        d2 d2Var = (d2) ensureActive.get(d2.y);
        if (d2Var != null) {
            g2.c(d2Var);
            return;
        }
        throw new IllegalStateException(("Context cannot be checked for liveness because it does not have a job: " + ensureActive).toString());
    }

    public static final void b(@NotNull CoroutineContext cancelChildren, @Nullable CancellationException cancellationException) {
        Sequence<d2> R;
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        d2 d2Var = (d2) cancelChildren.get(d2.y);
        if (!(d2Var == null || (R = d2Var.R()) == null)) {
            for (d2 d2Var2 : R) {
                d2Var2.a(cancellationException);
            }
        }
    }

    @InternalCoroutinesApi
    @NotNull
    public static final i1 a(@NotNull Function0<Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return new a(block);
    }

    @NotNull
    public static final i1 a(@NotNull d2 disposeOnCompletion, @NotNull i1 handle) {
        Intrinsics.checkParameterIsNotNull(disposeOnCompletion, "$this$disposeOnCompletion");
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        return disposeOnCompletion.b(new k1(disposeOnCompletion, handle));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void b(@NotNull CoroutineContext cancelChildren) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        g2.b(cancelChildren, (CancellationException) null);
    }

    @Nullable
    public static final Object a(@NotNull d2 d2Var, @NotNull Continuation<? super Unit> continuation) {
        d2.a.a(d2Var, (CancellationException) null, 1, (Object) null);
        return d2Var.a(continuation);
    }

    public static /* synthetic */ void b(CoroutineContext coroutineContext, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        b(coroutineContext, th);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void b(@NotNull CoroutineContext cancelChildren, @Nullable Throwable th) {
        Sequence<d2> R;
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        d2 d2Var = (d2) cancelChildren.get(d2.y);
        if (!(d2Var == null || (R = d2Var.R()) == null)) {
            for (d2 d2Var2 : R) {
                if (!(d2Var2 instanceof k2)) {
                    d2Var2 = null;
                }
                k2 k2Var = (k2) d2Var2;
                if (k2Var != null) {
                    k2Var.a(th);
                }
            }
        }
    }

    public static /* synthetic */ void a(d2 d2Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        g2.a(d2Var, cancellationException);
    }

    public static final void a(@NotNull d2 cancelChildren, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        for (d2 d2Var : cancelChildren.R()) {
            d2Var.a(cancellationException);
        }
    }

    public static /* synthetic */ void a(d2 d2Var, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        a(d2Var, th);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void a(@NotNull d2 cancelChildren, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancelChildren, "$this$cancelChildren");
        for (d2 d2Var : cancelChildren.R()) {
            if (!(d2Var instanceof k2)) {
                d2Var = null;
            }
            k2 k2Var = (k2) d2Var;
            if (k2Var != null) {
                k2Var.a(th);
            }
        }
    }

    public static /* synthetic */ void a(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        g2.a(coroutineContext, cancellationException);
    }

    public static final void a(@NotNull CoroutineContext cancel, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        d2 d2Var = (d2) cancel.get(d2.y);
        if (d2Var != null) {
            d2Var.a(cancellationException);
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void a(@NotNull CoroutineContext cancel) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        g2.a(cancel, (CancellationException) null);
    }

    public static final void a(@NotNull d2 cancel, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Intrinsics.checkParameterIsNotNull(message, "message");
        cancel.a(r1.a(message, th));
    }

    public static /* synthetic */ void a(d2 d2Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        g2.a(d2Var, str, th);
    }

    public static /* synthetic */ boolean a(CoroutineContext coroutineContext, Throwable th, int i, Object obj) {
        boolean a2;
        if ((i & 1) != 0) {
            th = null;
        }
        a2 = a(coroutineContext, th);
        return a2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ boolean a(@NotNull CoroutineContext cancel, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        CoroutineContext.Element element = cancel.get(d2.y);
        if (!(element instanceof k2)) {
            element = null;
        }
        k2 k2Var = (k2) element;
        if (k2Var != null) {
            return k2Var.a(th);
        }
        return false;
    }
}
