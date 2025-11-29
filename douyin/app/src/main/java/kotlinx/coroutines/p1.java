package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.kt */
/* loaded from: classes2.dex */
public final class p1 {
    @NotNull
    public static final m1 a() {
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
        return new f(currentThread);
    }

    @InternalCoroutinesApi
    public static final long b() {
        m1 a2 = k3.f10217b.a();
        if (a2 != null) {
            return a2.f0();
        }
        return Long.MAX_VALUE;
    }
}
