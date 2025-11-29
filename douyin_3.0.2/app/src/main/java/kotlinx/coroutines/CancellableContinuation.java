package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuation.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0014\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH'J\b\u0010\u000f\u001a\u00020\fH'J1\u0010\u0010\u001a\u00020\f2'\u0010\u0011\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f0\u0012j\u0002`\u0015H&J8\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00028\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f0\u0012H'¢\u0006\u0002\u0010\u0019J#\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0017\u001a\u00028\u00002\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\nH'J\u0019\u0010\u001f\u001a\u00020\f*\u00020 2\u0006\u0010\u0017\u001a\u00028\u0000H'¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020\f*\u00020 2\u0006\u0010\u001e\u001a\u00020\nH'R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006#"}, m3936d2 = {"Lkotlinx/coroutines/CancellableContinuation;", ExifInterface.f4753er, "Lkotlin/coroutines/Continuation;", "isActive", "", "()Z", "isCancelled", "isCompleted", "cancel", "cause", "", "completeResume", "", "token", "", "initCancellability", "invokeOnCancellation", "handler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "resume", "value", "onCancellation", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "tryResume", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryResumeWithException", "exception", "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface CancellableContinuation<T> extends Continuation<T> {
    @InternalCoroutinesApi
    @Nullable
    /* renamed from: a */
    Object mo2236a(T t, @Nullable Object obj);

    @InternalCoroutinesApi
    @Nullable
    /* renamed from: a */
    Object mo2233a(@NotNull Throwable th);

    @InternalCoroutinesApi
    /* renamed from: a */
    void mo2238a(@NotNull Object obj);

    @ExperimentalCoroutinesApi
    /* renamed from: a */
    void mo2234a(T t, @NotNull Function1<? super Throwable, Unit> function1);

    /* renamed from: a */
    void mo2230a(@NotNull Function1<? super Throwable, Unit> function1);

    @ExperimentalCoroutinesApi
    /* renamed from: a */
    void mo2228a(@NotNull CoroutineDispatcher akVar, T t);

    @ExperimentalCoroutinesApi
    /* renamed from: a */
    void mo2227a(@NotNull CoroutineDispatcher akVar, @NotNull Throwable th);

    /* renamed from: a */
    boolean mo2240a();

    /* renamed from: b */
    boolean mo2225b();

    /* renamed from: b */
    boolean mo2223b(@Nullable Throwable th);

    /* renamed from: c */
    boolean mo2221c();

    @Annotations(level = DeprecationLevel.HIDDEN, message = "This function is no longer used. It is left for binary compatibility with code compiled before kotlinx.coroutines 1.1.0. ")
    @InternalCoroutinesApi
    /* renamed from: d */
    /* synthetic */ void mo2219d();

    /* compiled from: CancellableContinuation.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.n$a */
    /* loaded from: classes2.dex */
    public static final class C6352a {
        /* renamed from: a */
        public static /* synthetic */ Object m2242a(CancellableContinuation nVar, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 == null) {
                if ((i & 2) != 0) {
                    obj2 = null;
                }
                return nVar.mo2236a((CancellableContinuation) obj, obj2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m2241a(CancellableContinuation nVar, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    th = null;
                }
                return nVar.mo2223b(th);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
    }
}
