package kotlinx.coroutines;

import com.lzy.okgo.model.HttpHeaders;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadPoolDispatcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/ThreadPoolDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcherBase;", "nThreads", "", "name", "", "(ILjava/lang/String;)V", "executor", "Ljava/util/concurrent/Executor;", "getExecutor", "()Ljava/util/concurrent/Executor;", "threadNo", "Ljava/util/concurrent/atomic/AtomicInteger;", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "", "toString", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class l3 extends t1 {
    private final AtomicInteger p0 = new AtomicInteger();
    @NotNull
    private final Executor q0;
    private final int r0;
    private final String s0;

    /* compiled from: ThreadPoolDispatcher.kt */
    /* loaded from: classes2.dex */
    static final class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final u2 newThread(Runnable target) {
            String str;
            l3 l3Var = l3.this;
            Intrinsics.checkExpressionValueIsNotNull(target, "target");
            if (l3.this.r0 == 1) {
                str = l3.this.s0;
            } else {
                str = l3.this.s0 + "-" + l3.this.p0.incrementAndGet();
            }
            return new u2(l3Var, target, str);
        }
    }

    public l3(int i, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.r0 = i;
        this.s0 = name;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(this.r0, new a());
        Intrinsics.checkExpressionValueIsNotNull(newScheduledThreadPool, "Executors.newScheduledTh….incrementAndGet())\n    }");
        this.q0 = newScheduledThreadPool;
        c0();
    }

    @Override // kotlinx.coroutines.s1
    @NotNull
    public Executor b0() {
        return this.q0;
    }

    @Override // kotlinx.coroutines.t1, kotlinx.coroutines.s1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor b0 = b0();
        if (b0 != null) {
            ((ExecutorService) b0).shutdown();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
    }

    @Override // kotlinx.coroutines.t1, kotlinx.coroutines.k0
    @NotNull
    public String toString() {
        return "ThreadPoolDispatcher[" + this.r0 + ", " + this.s0 + ']';
    }
}
