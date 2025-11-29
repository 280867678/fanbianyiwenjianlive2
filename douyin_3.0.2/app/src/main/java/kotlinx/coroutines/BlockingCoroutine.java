package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Builders.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u000b\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0015"}, m3936d2 = {"Lkotlinx/coroutines/BlockingCoroutine;", ExifInterface.f4753er, "Lkotlinx/coroutines/AbstractCoroutine;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "blockedThread", "Ljava/lang/Thread;", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/EventLoop;)V", "isScopedCoroutine", "", "()Z", "afterCompletionInternal", "", "state", "", "mode", "", "joinBlocking", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class BlockingCoroutine<T> extends AbstractCoroutine<T> {

    /* renamed from: c */
    private final Thread f32164c;

    /* renamed from: d */
    private final EventLoop f32165d;

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: i */
    protected boolean mo2257i() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingCoroutine(@NotNull CoroutineContext parentContext, @NotNull Thread blockedThread, @Nullable EventLoop bmVar) {
        super(parentContext, true);
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(blockedThread, "blockedThread");
        this.f32164c = blockedThread;
        this.f32165d = bmVar;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: a */
    protected void mo2259a(@Nullable Object obj, int i) {
        if (!Intrinsics.areEqual(Thread.currentThread(), this.f32164c)) {
            LockSupport.unpark(this.f32164c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final T m2908j() {
        TimeSource a = C6088do.m2927a();
        if (a != null) {
            a.m2929e();
        }
        try {
            EventLoop bmVar = this.f32165d;
            CompletedExceptionally abVar = null;
            if (bmVar != null) {
                EventLoop.m3744a(bmVar, false, 1, null);
            }
            while (!Thread.interrupted()) {
                EventLoop bmVar2 = this.f32165d;
                long c = bmVar2 != null ? bmVar2.mo3726c() : Long.MAX_VALUE;
                if (am_()) {
                    EventLoop bmVar3 = this.f32165d;
                    if (bmVar3 != null) {
                        EventLoop.m3742b(bmVar3, false, 1, null);
                    }
                    T t = (T) C6077cl.m3011b(m3026r());
                    if (t instanceof CompletedExceptionally) {
                        abVar = t;
                    }
                    CompletedExceptionally abVar2 = abVar;
                    if (abVar2 == null) {
                        return t;
                    }
                    throw abVar2.f31873a;
                }
                TimeSource a2 = C6088do.m2927a();
                if (a2 != null) {
                    a2.m2935a(this, c);
                } else {
                    LockSupport.parkNanos(this, c);
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m3036e((Throwable) interruptedException);
            throw interruptedException;
        } finally {
            TimeSource a3 = C6088do.m2927a();
            if (a3 != null) {
                a3.m2928f();
            }
        }
    }
}
