package kotlinx.coroutines.internal;

import java.util.ArrayDeque;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: StackTraceRecovery.kt */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    private static final String f10208a = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";

    /* renamed from: b  reason: collision with root package name */
    private static final String f10209b = "kotlinx.coroutines.internal.StackTraceRecoveryKt";

    /* renamed from: c  reason: collision with root package name */
    private static final String f10210c;

    /* renamed from: d  reason: collision with root package name */
    private static final String f10211d;

    static {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            Class<?> cls = Class.forName(f10208a);
            Intrinsics.checkExpressionValueIsNotNull(cls, "Class.forName(baseContinuationImplClass)");
            obj = Result.m22constructorimpl(cls.getCanonicalName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m22constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m25exceptionOrNullimpl(obj) != null) {
            obj = f10208a;
        }
        f10210c = (String) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            Class<?> cls2 = Class.forName("kotlinx.coroutines.internal.z");
            Intrinsics.checkExpressionValueIsNotNull(cls2, "Class.forName(stackTraceRecoveryClass)");
            obj2 = Result.m22constructorimpl(cls2.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.m22constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m25exceptionOrNullimpl(obj2) != null) {
            obj2 = f10209b;
        }
        f10211d = (String) obj2;
    }

    public static /* synthetic */ void a() {
    }

    @NotNull
    public static final <E extends Throwable> E b(@NotNull E exception) {
        Throwable a2;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return (s0.d() && (a2 = ExceptionsConstuctorKt.a(exception)) != null) ? (E) c(a2) : exception;
    }

    public static /* synthetic */ void b() {
    }

    private static final <E extends Throwable> E c(@NotNull E e) {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = e.getStackTrace();
        int length = stackTrace.length;
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "stackTrace");
        String stackTraceRecoveryClassName = f10211d;
        Intrinsics.checkExpressionValueIsNotNull(stackTraceRecoveryClassName, "stackTraceRecoveryClassName");
        int a2 = a(stackTrace, stackTraceRecoveryClassName);
        int i = a2 + 1;
        String baseContinuationImplClassName = f10210c;
        Intrinsics.checkExpressionValueIsNotNull(baseContinuationImplClassName, "baseContinuationImplClassName");
        int a3 = a(stackTrace, baseContinuationImplClassName);
        int i2 = (length - a2) - (a3 == -1 ? 0 : length - a3);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 == 0) {
                stackTraceElement = a("Coroutine boundary");
            } else {
                stackTraceElement = stackTrace[(i + i3) - 1];
            }
            stackTraceElementArr[i3] = stackTraceElement;
        }
        e.setStackTrace(stackTraceElementArr);
        return e;
    }

    @NotNull
    public static final <E extends Throwable> E d(@NotNull E exception) {
        E e;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (s0.d() && (e = (E) exception.getCause()) != null) {
            boolean z = true;
            if (!(!Intrinsics.areEqual(e.getClass(), exception.getClass()))) {
                StackTraceElement[] stackTrace = exception.getStackTrace();
                Intrinsics.checkExpressionValueIsNotNull(stackTrace, "exception.stackTrace");
                int length = stackTrace.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    StackTraceElement it = stackTrace[i];
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (a(it)) {
                        break;
                    }
                    i++;
                }
                if (z) {
                    return e;
                }
            }
        }
        return exception;
    }

    private static final <E extends Throwable> E a(E e, E e2, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(a("Coroutine boundary"));
        StackTraceElement[] causeTrace = e.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(causeTrace, "causeTrace");
        String baseContinuationImplClassName = f10210c;
        Intrinsics.checkExpressionValueIsNotNull(baseContinuationImplClassName, "baseContinuationImplClassName");
        int a2 = a(causeTrace, baseContinuationImplClassName);
        int i = 0;
        if (a2 == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            if (array != null) {
                e2.setStackTrace((StackTraceElement[]) array);
                return e2;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + a2];
        for (int i2 = 0; i2 < a2; i2++) {
            stackTraceElementArr[i2] = causeTrace[i2];
        }
        for (StackTraceElement stackTraceElement : arrayDeque) {
            stackTraceElementArr[a2 + i] = stackTraceElement;
            i++;
        }
        e2.setStackTrace(stackTraceElementArr);
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> E b(E e, CoroutineStackFrame coroutineStackFrame) {
        Pair a2 = a(e);
        Throwable th = (Throwable) a2.component1();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) a2.component2();
        Throwable a3 = ExceptionsConstuctorKt.a(th);
        if (a3 == null) {
            return e;
        }
        ArrayDeque<StackTraceElement> a4 = a(coroutineStackFrame);
        if (a4.isEmpty()) {
            return e;
        }
        if (th != e) {
            a(stackTraceElementArr, a4);
        }
        return (E) a(th, a3, a4);
    }

    @Nullable
    private static final Object b(@NotNull Throwable th, @NotNull Continuation continuation) {
        if (s0.d()) {
            InlineMarker.mark(0);
            if (!(continuation instanceof CoroutineStackFrame)) {
                throw th;
            }
            throw b(th, (CoroutineStackFrame) continuation);
        }
        throw th;
    }

    @NotNull
    public static final <E extends Throwable> E c(@NotNull E exception, @NotNull Continuation<?> continuation) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        return (!s0.d() || !(continuation instanceof CoroutineStackFrame)) ? exception : (E) b(exception, (CoroutineStackFrame) continuation);
    }

    private static final <E extends Throwable> Pair<E, StackTraceElement[]> a(@NotNull E e) {
        boolean z;
        Throwable cause = e.getCause();
        if (cause == null || !Intrinsics.areEqual(cause.getClass(), e.getClass())) {
            return TuplesKt.to(e, new StackTraceElement[0]);
        }
        StackTraceElement[] currentTrace = e.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(currentTrace, "currentTrace");
        int length = currentTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            StackTraceElement it = currentTrace[i];
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            if (a(it)) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return TuplesKt.to(cause, currentTrace);
        }
        return TuplesKt.to(e, new StackTraceElement[0]);
    }

    @Nullable
    public static final Object a(@NotNull Throwable th, @NotNull Continuation<?> continuation) {
        if (!s0.d()) {
            throw th;
        } else if (!(continuation instanceof CoroutineStackFrame)) {
            throw th;
        } else {
            throw b(th, (CoroutineStackFrame) continuation);
        }
    }

    private static final ArrayDeque<StackTraceElement> a(CoroutineStackFrame coroutineStackFrame) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = coroutineStackFrame.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            if (!(coroutineStackFrame instanceof CoroutineStackFrame)) {
                coroutineStackFrame = null;
            }
            if (coroutineStackFrame == null || (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) == null) {
                break;
            }
            StackTraceElement stackTraceElement2 = coroutineStackFrame.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
        return arrayDeque;
    }

    @InternalCoroutinesApi
    @NotNull
    public static final StackTraceElement a(@NotNull String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        return new StackTraceElement("\b\b\b(" + message, "\b", "\b", -1);
    }

    public static final boolean a(@NotNull StackTraceElement isArtificial) {
        boolean startsWith$default;
        Intrinsics.checkParameterIsNotNull(isArtificial, "$this$isArtificial");
        String className = isArtificial.getClassName();
        Intrinsics.checkExpressionValueIsNotNull(className, "className");
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(className, "\b\b\b", false, 2, null);
        return startsWith$default;
    }

    private static final boolean a(@NotNull StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && Intrinsics.areEqual(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && Intrinsics.areEqual(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && Intrinsics.areEqual(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final void a(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (a(stackTraceElementArr[i])) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (length2 >= i2) {
            while (true) {
                StackTraceElement stackTraceElement = stackTraceElementArr[length2];
                StackTraceElement last = arrayDeque.getLast();
                Intrinsics.checkExpressionValueIsNotNull(last, "result.last");
                if (a(stackTraceElement, last)) {
                    arrayDeque.removeLast();
                }
                arrayDeque.addFirst(stackTraceElementArr[length2]);
                if (length2 != i2) {
                    length2--;
                } else {
                    return;
                }
            }
        }
    }

    private static final int a(@NotNull StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }
}
