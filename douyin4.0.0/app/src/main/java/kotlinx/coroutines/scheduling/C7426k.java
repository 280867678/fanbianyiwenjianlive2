package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.C7400ad;
import kotlinx.coroutines.internal.C7401af;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\b\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\t\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0012\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m3940d2 = {"BLOCKING_DEFAULT_PARALLELISM", "", "CORE_POOL_SIZE", "DEFAULT_SCHEDULER_NAME", "", "IDLE_WORKER_KEEP_ALIVE_NS", "", "MAX_POOL_SIZE", "QUEUE_SIZE_OFFLOAD_THRESHOLD", "WORK_STEALING_TIME_RESOLUTION_NS", "schedulerTimeSource", "Lkotlinx/coroutines/scheduling/TimeSource;", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.scheduling.k */
/* loaded from: classes2.dex */
public final class C7426k {
    @NotNull

    /* renamed from: a */
    public static final String f36203a = "DefaultDispatcher";
    @JvmPlatformAnnotations

    /* renamed from: b */
    public static final long f36204b;
    @JvmPlatformAnnotations

    /* renamed from: c */
    public static final int f36205c;
    @JvmPlatformAnnotations

    /* renamed from: d */
    public static final int f36206d;
    @JvmPlatformAnnotations

    /* renamed from: e */
    public static final int f36207e;
    @JvmPlatformAnnotations

    /* renamed from: f */
    public static final int f36208f;
    @JvmPlatformAnnotations

    /* renamed from: g */
    public static final long f36209g;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: h */
    public static TimeSource f36210h = NanoTimeSource.f36197a;

    static {
        long a;
        int a2;
        int a3;
        int a4;
        int a5;
        long a6;
        a = C7401af.m2422a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);
        f36204b = a;
        a2 = C7401af.m2424a("kotlinx.coroutines.scheduler.offload.threshold", 96, 0, 128, 4, (Object) null);
        f36205c = a2;
        a3 = C7401af.m2424a("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, (Object) null);
        f36206d = a3;
        a4 = C7401af.m2424a("kotlinx.coroutines.scheduler.core.pool.size", RangesKt.coerceAtLeast(C7400ad.m2434a(), 2), 1, 0, 8, (Object) null);
        f36207e = a4;
        a5 = C7401af.m2424a("kotlinx.coroutines.scheduler.max.pool.size", RangesKt.coerceIn(C7400ad.m2434a() * 128, f36207e, (int) CoroutineScheduler.f36150c), 0, (int) CoroutineScheduler.f36150c, 4, (Object) null);
        f36208f = a5;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a6 = C7401af.m2422a("kotlinx.coroutines.scheduler.keep.alive.sec", 5L, 0L, 0L, 12, (Object) null);
        f36209g = timeUnit.toNanos(a6);
    }
}
