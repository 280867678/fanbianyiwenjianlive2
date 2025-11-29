package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import org.jetbrains.annotations.Nullable;

/* compiled from: TimeSource.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\t\u0010\u0006\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\b\u001a\u00020\u0007H\u0081\b\u001a\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\u000e\u001a\u00020\nH\u0081\b\u001a\t\u0010\u000f\u001a\u00020\nH\u0081\b\u001a\t\u0010\u0010\u001a\u00020\nH\u0081\b\u001a\u0011\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0081\b\u001a\t\u0010\u0014\u001a\u00020\nH\u0081\b\u001a\u0019\u0010\u0015\u001a\u00060\u0016j\u0002`\u00172\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017H\u0081\b\"\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0019"}, m3940d2 = {"timeSource", "Lkotlinx/coroutines/TimeSource;", "getTimeSource", "()Lkotlinx/coroutines/TimeSource;", "setTimeSource", "(Lkotlinx/coroutines/TimeSource;)V", "currentTimeMillis", "", "nanoTime", "parkNanos", "", "blocker", "", "nanos", "registerTimeLoopThread", "trackTask", "unTrackTask", "unpark", "thread", "Ljava/lang/Thread;", "unregisterTimeLoopThread", "wrapTask", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.do */
/* loaded from: classes2.dex */
public final class C7156do {
    @Nullable

    /* renamed from: a */
    private static TimeSource f35678a;

    @Nullable
    /* renamed from: a */
    public static final TimeSource m2926a() {
        return f35678a;
    }

    /* renamed from: a */
    public static final void m2922a(@Nullable TimeSource dnVar) {
        f35678a = dnVar;
    }

    @InlineOnly
    /* renamed from: b */
    private static final long m2921b() {
        TimeSource a = m2926a();
        return a != null ? a.m2935a() : System.currentTimeMillis();
    }

    @InlineOnly
    /* renamed from: c */
    private static final long m2920c() {
        TimeSource a = m2926a();
        return a != null ? a.m2931b() : System.nanoTime();
    }

    @InlineOnly
    /* renamed from: a */
    private static final Runnable m2924a(Runnable runnable) {
        Runnable a;
        TimeSource a2 = m2926a();
        return (a2 == null || (a = a2.m2933a(runnable)) == null) ? runnable : a;
    }

    @InlineOnly
    /* renamed from: d */
    private static final void m2919d() {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2930c();
        }
    }

    @InlineOnly
    /* renamed from: e */
    private static final void m2918e() {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2929d();
        }
    }

    @InlineOnly
    /* renamed from: f */
    private static final void m2917f() {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2928e();
        }
    }

    @InlineOnly
    /* renamed from: g */
    private static final void m2916g() {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2927f();
        }
    }

    @InlineOnly
    /* renamed from: a */
    private static final void m2925a(Object obj, long j) {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2934a(obj, j);
        } else {
            LockSupport.parkNanos(obj, j);
        }
    }

    @InlineOnly
    /* renamed from: a */
    private static final void m2923a(Thread thread) {
        TimeSource a = m2926a();
        if (a != null) {
            a.m2932a(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }
}
