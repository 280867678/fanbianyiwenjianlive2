package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f10245a = "DefaultDispatcher";
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public static final long f10246b;
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public static final int f10247c;
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public static final int f10248d;
    @JvmField
    public static final int e;
    @JvmField
    public static final int f;
    @JvmField
    public static final long g;
    @JvmField
    @NotNull
    public static l h = f.f10244a;

    static {
        long a2;
        int a3;
        int a4;
        int coerceAtLeast;
        int a5;
        int coerceIn;
        int a6;
        long a7;
        a2 = e0.a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);
        f10246b = a2;
        a3 = e0.a("kotlinx.coroutines.scheduler.offload.threshold", 96, 0, 128, 4, (Object) null);
        f10247c = a3;
        a4 = e0.a("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, (Object) null);
        f10248d = a4;
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c0.a(), 2);
        a5 = e0.a("kotlinx.coroutines.scheduler.core.pool.size", coerceAtLeast, 1, 0, 8, (Object) null);
        e = a5;
        coerceIn = RangesKt___RangesKt.coerceIn(c0.a() * 128, e, (int) CoroutineScheduler.O0);
        a6 = e0.a("kotlinx.coroutines.scheduler.max.pool.size", coerceIn, 0, (int) CoroutineScheduler.O0, 4, (Object) null);
        f = a6;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a7 = e0.a("kotlinx.coroutines.scheduler.keep.alive.sec", 5L, 0L, 0L, 12, (Object) null);
        g = timeUnit.toNanos(a7);
    }
}
