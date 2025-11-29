package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Delay.kt */
@InternalCoroutinesApi
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0016J\u001e\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fH&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m3936d2 = {"Lkotlinx/coroutines/Delay;", "", "delay", "", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.ay  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface Delay {
    @Nullable
    /* renamed from: a */
    Object mo2266a(long j, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    /* renamed from: a */
    DisposableHandle mo2267a(long j, @NotNull Runnable runnable);

    /* renamed from: a */
    void mo2265a(long j, @NotNull CancellableContinuation<? super Unit> nVar);

    /* compiled from: Delay.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.ay$a */
    /* loaded from: classes2.dex */
    public static final class C5961a {
        @Nullable
        /* renamed from: a */
        public static Object m3813a(Delay ayVar, long j, @NotNull Continuation<? super Unit> continuation) {
            if (j <= 0) {
                return Unit.INSTANCE;
            }
            CancellableContinuationImpl oVar = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            ayVar.mo2265a(j, (CancellableContinuation<? super Unit>) oVar);
            Object g = oVar.m2216g();
            if (g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbes.probeCoroutineSuspended(continuation);
            }
            return g;
        }

        @NotNull
        /* renamed from: a */
        public static DisposableHandle m3814a(Delay ayVar, long j, @NotNull Runnable block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            return C5958av.m3823a().mo2267a(j, block);
        }
    }
}
