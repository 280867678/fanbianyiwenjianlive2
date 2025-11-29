package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.internal.InlineOnly;
import org.jetbrains.annotations.Nullable;

/* compiled from: TimeSource.kt */
/* loaded from: classes2.dex */
public final class o3 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private static n3 f10224a;

    public static final void a(@Nullable n3 n3Var) {
        f10224a = n3Var;
    }

    @Nullable
    public static final n3 b() {
        return f10224a;
    }

    @InlineOnly
    private static final long c() {
        n3 b2 = b();
        return b2 != null ? b2.c() : System.nanoTime();
    }

    @InlineOnly
    private static final void d() {
        n3 b2 = b();
        if (b2 != null) {
            b2.a();
        }
    }

    @InlineOnly
    private static final void e() {
        n3 b2 = b();
        if (b2 != null) {
            b2.f();
        }
    }

    @InlineOnly
    private static final void f() {
        n3 b2 = b();
        if (b2 != null) {
            b2.d();
        }
    }

    @InlineOnly
    private static final void g() {
        n3 b2 = b();
        if (b2 != null) {
            b2.e();
        }
    }

    @InlineOnly
    private static final long a() {
        n3 b2 = b();
        return b2 != null ? b2.b() : System.currentTimeMillis();
    }

    @InlineOnly
    private static final Runnable a(Runnable runnable) {
        Runnable a2;
        n3 b2 = b();
        return (b2 == null || (a2 = b2.a(runnable)) == null) ? runnable : a2;
    }

    @InlineOnly
    private static final void a(Object obj, long j) {
        n3 b2 = b();
        if (b2 != null) {
            b2.a(obj, j);
        } else {
            LockSupport.parkNanos(obj, j);
        }
    }

    @InlineOnly
    private static final void a(Thread thread) {
        n3 b2 = b();
        if (b2 != null) {
            b2.a(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }
}
