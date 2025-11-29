package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.internal.ThreadContext;
import org.jetbrains.annotations.NotNull;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a-\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0016\u001a-\u0010\u0017\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0016\u001a(\u0010\u0018\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\u001a(\u0010\u001b\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0018\u0010\f\u001a\u00020\r*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e\"\u0018\u0010\u000f\u001a\u00020\r*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, m3936d2 = {"MODE_ATOMIC_DEFAULT", "", "MODE_ATOMIC_DEFAULT$annotations", "()V", "MODE_CANCELLABLE", "MODE_CANCELLABLE$annotations", "MODE_DIRECT", "MODE_DIRECT$annotations", "MODE_IGNORE", "MODE_IGNORE$annotations", "MODE_UNDISPATCHED", "MODE_UNDISPATCHED$annotations", "isCancellableMode", "", "(I)Z", "isDispatchedMode", "resumeMode", "", ExifInterface.f4753er, "Lkotlin/coroutines/Continuation;", "value", "mode", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;I)V", "resumeUninterceptedMode", "resumeUninterceptedWithExceptionMode", "exception", "", "resumeWithExceptionMode", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.cx */
/* loaded from: classes2.dex */
public final class ResumeMode {

    /* renamed from: a */
    public static final int f32140a = 0;

    /* renamed from: b */
    public static final int f32141b = 1;

    /* renamed from: c */
    public static final int f32142c = 2;

    /* renamed from: d */
    public static final int f32143d = 3;

    /* renamed from: e */
    public static final int f32144e = 4;

    @PublishedApi
    /* renamed from: a */
    public static /* synthetic */ void m2981a() {
    }

    /* renamed from: a */
    public static final boolean m2980a(int i) {
        return i == 1;
    }

    @PublishedApi
    /* renamed from: b */
    public static /* synthetic */ void m2977b() {
    }

    /* renamed from: b */
    public static final boolean m2976b(int i) {
        return i == 0 || i == 1;
    }

    @PublishedApi
    /* renamed from: c */
    public static /* synthetic */ void m2973c() {
    }

    @PublishedApi
    /* renamed from: d */
    public static /* synthetic */ void m2972d() {
    }

    @PublishedApi
    /* renamed from: e */
    public static /* synthetic */ void m2971e() {
    }

    /* renamed from: a */
    public static final <T> void m2979a(@NotNull Continuation<? super T> resumeMode, T t, int i) {
        Intrinsics.checkParameterIsNotNull(resumeMode, "$this$resumeMode");
        switch (i) {
            case 0:
                Result.Companion companion = Result.Companion;
                resumeMode.resumeWith(Result.m39008constructorimpl(t));
                return;
            case 1:
                Dispatched.m3770a(resumeMode, t);
                return;
            case 2:
                Dispatched.m3759b(resumeMode, t);
                return;
            case 3:
                DispatchedContinuation baVar = (DispatchedContinuation) resumeMode;
                CoroutineContext context = baVar.getContext();
                Object a = ThreadContext.m2420a(context, baVar.f31940b);
                try {
                    Continuation<T> continuation = baVar.f31942d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(t));
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    ThreadContext.m2419b(context, a);
                }
            case 4:
                return;
            default:
                throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    /* renamed from: a */
    public static final <T> void m2978a(@NotNull Continuation<? super T> resumeWithExceptionMode, @NotNull Throwable exception, int i) {
        Intrinsics.checkParameterIsNotNull(resumeWithExceptionMode, "$this$resumeWithExceptionMode");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        switch (i) {
            case 0:
                Result.Companion companion = Result.Companion;
                resumeWithExceptionMode.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(exception)));
                return;
            case 1:
                Dispatched.m3769a((Continuation) resumeWithExceptionMode, exception);
                return;
            case 2:
                Dispatched.m3758b((Continuation) resumeWithExceptionMode, exception);
                return;
            case 3:
                DispatchedContinuation baVar = (DispatchedContinuation) resumeWithExceptionMode;
                CoroutineContext context = baVar.getContext();
                Object a = ThreadContext.m2420a(context, baVar.f31940b);
                try {
                    Continuation<T> continuation = baVar.f31942d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, (Continuation<?>) continuation))));
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    ThreadContext.m2419b(context, a);
                }
            case 4:
                return;
            default:
                throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    /* renamed from: b */
    public static final <T> void m2975b(@NotNull Continuation<? super T> resumeUninterceptedMode, T t, int i) {
        Intrinsics.checkParameterIsNotNull(resumeUninterceptedMode, "$this$resumeUninterceptedMode");
        switch (i) {
            case 0:
                Continuation intercepted = IntrinsicsKt.intercepted(resumeUninterceptedMode);
                Result.Companion companion = Result.Companion;
                intercepted.resumeWith(Result.m39008constructorimpl(t));
                return;
            case 1:
                Dispatched.m3770a(IntrinsicsKt.intercepted(resumeUninterceptedMode), t);
                return;
            case 2:
                Result.Companion companion2 = Result.Companion;
                resumeUninterceptedMode.resumeWith(Result.m39008constructorimpl(t));
                return;
            case 3:
                CoroutineContext context = resumeUninterceptedMode.getContext();
                Object a = ThreadContext.m2420a(context, null);
                try {
                    Result.Companion companion3 = Result.Companion;
                    resumeUninterceptedMode.resumeWith(Result.m39008constructorimpl(t));
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    ThreadContext.m2419b(context, a);
                }
            case 4:
                return;
            default:
                throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }

    /* renamed from: b */
    public static final <T> void m2974b(@NotNull Continuation<? super T> resumeUninterceptedWithExceptionMode, @NotNull Throwable exception, int i) {
        Intrinsics.checkParameterIsNotNull(resumeUninterceptedWithExceptionMode, "$this$resumeUninterceptedWithExceptionMode");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        switch (i) {
            case 0:
                Continuation intercepted = IntrinsicsKt.intercepted(resumeUninterceptedWithExceptionMode);
                Result.Companion companion = Result.Companion;
                intercepted.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(exception)));
                return;
            case 1:
                Dispatched.m3769a(IntrinsicsKt.intercepted(resumeUninterceptedWithExceptionMode), exception);
                return;
            case 2:
                Result.Companion companion2 = Result.Companion;
                resumeUninterceptedWithExceptionMode.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(exception)));
                return;
            case 3:
                CoroutineContext context = resumeUninterceptedWithExceptionMode.getContext();
                Object a = ThreadContext.m2420a(context, null);
                try {
                    Result.Companion companion3 = Result.Companion;
                    resumeUninterceptedWithExceptionMode.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(exception)));
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    ThreadContext.m2419b(context, a);
                }
            case 4:
                return;
            default:
                throw new IllegalStateException(("Invalid mode " + i).toString());
        }
    }
}
