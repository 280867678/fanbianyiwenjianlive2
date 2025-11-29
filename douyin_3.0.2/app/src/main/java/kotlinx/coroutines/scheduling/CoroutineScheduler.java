package kotlinx.coroutines.scheduling;

import androidx.work.WorkRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.HttpHeaders;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.C6088do;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.DebugStrings;
import kotlinx.coroutines.TimeSource;
import kotlinx.coroutines.internal.C6333af;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineScheduler.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0000\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0003UVWB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u001c\u001a\u00020\u00192\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001f\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b!\u0010\u0011J\u0010\u0010\"\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\"\u0010\u0013J-\u0010%\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u000f2\n\u0010'\u001a\u00060\u0014j\u0002`\u0015H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b*\u0010\u0011J\u0010\u0010+\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b+\u0010\u0013J\u001b\u0010-\u001a\u00020\u00032\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b/\u0010 J\u001b\u00100\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101J+\u00104\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u00002\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u0010\u0011J\u0017\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\r\u001a\u00020\u00038Â\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0017\u0010\u001d\u001a\u00020\u00038Â\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0013R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0016\u0010M\u001a\u00020#8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010BR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\"\u0010S\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u001eR\u00020\u00000R8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "state", "blockingWorkers", "(J)I", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "()V", "createNewWorker", "()I", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "Lkotlinx/coroutines/scheduling/Task;", "createTask$kotlinx_coroutines_core", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "createTask", "createdWorkers", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "currentWorker", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "decrementBlockingWorkers", "decrementCreatedWorkers", "", "fair", "dispatch", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", "command", "execute", "(Ljava/lang/Runnable;)V", "incrementBlockingWorkers", "incrementCreatedWorkers", "worker", "parkedWorkersStackNextIndex", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "parkedWorkersStackPop", "parkedWorkersStackPush", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)V", "oldIndex", "newIndex", "parkedWorkersStackTopUpdate", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", "requestCpuWorker", "task", "runSafely", "(Lkotlinx/coroutines/scheduling/Task;)V", "timeout", "shutdown", "(J)V", "submitToLocalQueue", "(Lkotlinx/coroutines/scheduling/Task;Z)I", "toString", "()Ljava/lang/String;", "tryUnpark", "()Z", "getBlockingWorkers", "I", "Ljava/util/concurrent/Semaphore;", "cpuPermits", "Ljava/util/concurrent/Semaphore;", "getCreatedWorkers", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "J", "isTerminated", "Ljava/util/Random;", "random", "Ljava/util/Random;", "Ljava/lang/String;", "", "workers", "[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CoroutineScheduler implements Closeable, Executor {

    /* renamed from: A */
    private static final long f32625A = 2097151;

    /* renamed from: B */
    private static final long f32626B = 4398044413952L;

    /* renamed from: C */
    private static final long f32627C = 2097151;

    /* renamed from: D */
    private static final long f32628D = -2097152;

    /* renamed from: E */
    private static final long f32629E = 2097152;

    /* renamed from: b */
    public static final int f32631b = 1;

    /* renamed from: c */
    public static final int f32632c = 2097150;

    /* renamed from: o */
    private static final int f32636o;

    /* renamed from: p */
    private static final int f32637p;

    /* renamed from: t */
    private static final int f32641t = -1;

    /* renamed from: u */
    private static final int f32642u = 0;

    /* renamed from: v */
    private static final int f32643v = 1;

    /* renamed from: w */
    private static final int f32644w = -1;

    /* renamed from: x */
    private static final int f32645x = 0;

    /* renamed from: y */
    private static final int f32646y = 1;

    /* renamed from: z */
    private static final int f32647z = 21;
    private volatile int _isTerminated;
    volatile long controlState;

    /* renamed from: e */
    private final GlobalQueue f32648e;

    /* renamed from: f */
    private final Semaphore f32649f;

    /* renamed from: h */
    private final C6356b[] f32650h;

    /* renamed from: i */
    private final Random f32651i;

    /* renamed from: k */
    private final int f32652k;

    /* renamed from: l */
    private final int f32653l;

    /* renamed from: m */
    private final long f32654m;

    /* renamed from: n */
    private final String f32655n;
    private volatile long parkedWorkersStack;

    /* renamed from: d */
    public static final C6355a f32633d = new C6355a(null);

    /* renamed from: q */
    private static final int f32638q = (int) TimeUnit.SECONDS.toNanos(1);

    /* renamed from: r */
    private static final int f32639r = (int) RangesKt.coerceAtMost(RangesKt.coerceAtLeast(C6358k.f32686b / 4, 10L), f32638q);

    /* renamed from: s */
    private static final Symbol f32640s = new Symbol("NOT_IN_STACK");

    /* renamed from: g */
    private static final AtomicLongFieldUpdater f32634g = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* renamed from: a */
    static final AtomicLongFieldUpdater f32630a = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* renamed from: j */
    private static final AtomicIntegerFieldUpdater f32635j = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "RETIRING", "TERMINATED", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        RETIRING,
        TERMINATED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final int m2184b(long j) {
        return (int) (j & 2097151);
    }

    /* renamed from: c */
    private final int m2180c(long j) {
        return (int) ((j & f32626B) >> 21);
    }

    public CoroutineScheduler(int i, int i2, long j, @NotNull String schedulerName) {
        Intrinsics.checkParameterIsNotNull(schedulerName, "schedulerName");
        this.f32652k = i;
        this.f32653l = i2;
        this.f32654m = j;
        this.f32655n = schedulerName;
        if (this.f32652k >= 1) {
            if (this.f32653l >= this.f32652k) {
                if (this.f32653l <= 2097150) {
                    if (this.f32654m > 0) {
                        this.f32648e = new GlobalQueue();
                        this.f32649f = new Semaphore(this.f32652k, false);
                        this.parkedWorkersStack = 0L;
                        this.f32650h = new C6356b[this.f32653l + 1];
                        this.controlState = 0L;
                        this.f32651i = new Random();
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + this.f32654m + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + this.f32653l + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + this.f32653l + " should be greater than or equals to core pool size " + this.f32652k).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + this.f32652k + " should be at least 1").toString());
    }

    public /* synthetic */ CoroutineScheduler(int i, int i2, long j, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? C6358k.f32691g : j, (i3 & 8) != 0 ? C6358k.f32685a : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m2195a(C6356b bVar) {
        long j;
        long j2;
        int a;
        if (bVar.m2137g() == f32640s) {
            do {
                j = this.parkedWorkersStack;
                int i = (int) (2097151 & j);
                j2 = (2097152 + j) & f32628D;
                a = bVar.m2152a();
                if (Debug.m3839a()) {
                    if (!(a != 0)) {
                        throw new AssertionError();
                    }
                }
                bVar.m2149a(this.f32650h[i]);
            } while (!f32634g.compareAndSet(this, j, a | j2));
        }
    }

    /* renamed from: b */
    private final int m2183b(C6356b bVar) {
        Object g = bVar.m2137g();
        while (g != f32640s) {
            if (g == null) {
                return 0;
            }
            C6356b bVar2 = (C6356b) g;
            int a = bVar2.m2152a();
            if (a != 0) {
                return a;
            }
            g = bVar2.m2137g();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final int m2172g() {
        return (int) (this.controlState & 2097151);
    }

    /* renamed from: h */
    private final int m2170h() {
        return (int) ((this.controlState & f32626B) >> 21);
    }

    /* renamed from: i */
    private final int m2168i() {
        return (int) (f32630a.incrementAndGet(this) & 2097151);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final int m2166j() {
        return (int) (f32630a.getAndDecrement(this) & 2097151);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final void m2164k() {
        f32630a.addAndGet(this, 2097152L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final void m2162l() {
        f32630a.addAndGet(this, f32628D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public final boolean m2160m() {
        return this._isTerminated != 0;
    }

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0002R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u000e\u0010\u0013\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "()V", "ADDED", "", "ADDED_REQUIRES_HELP", "ALLOWED", "BLOCKING_MASK", "", "BLOCKING_SHIFT", "CREATED_MASK", "FORBIDDEN", "MAX_PARK_TIME_NS", "MAX_PARK_TIME_NS$annotations", "MAX_SPINS", "MAX_SUPPORTED_POOL_SIZE", "MAX_YIELDS", "MIN_PARK_TIME_NS", "MIN_PARK_TIME_NS$annotations", "MIN_SUPPORTED_POOL_SIZE", "NOT_ADDED", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "PARKED_INDEX_MASK", "PARKED_VERSION_INC", "PARKED_VERSION_MASK", "TERMINATED", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$a */
    /* loaded from: classes2.dex */
    public static final class C6355a {
        @JvmStatic
        /* renamed from: a */
        private static /* synthetic */ void m2154a() {
        }

        @JvmStatic
        /* renamed from: b */
        private static /* synthetic */ void m2153b() {
        }

        private C6355a() {
        }

        public /* synthetic */ C6355a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int a;
        int a2;
        a = C6333af.m2425a("kotlinx.coroutines.scheduler.spins", 1000, 1, 0, 8, (Object) null);
        f32636o = a;
        int i = f32636o;
        a2 = C6333af.m2425a("kotlinx.coroutines.scheduler.yields", 0, 0, 0, 8, (Object) null);
        f32637p = i + a2;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        m2191a(this, command, null, false, 6, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2198a(WorkRequest.f8541e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
        if (r9 != null) goto L_0x0078;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2198a(long r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.f32635j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            kotlinx.coroutines.scheduling.CoroutineScheduler$b r0 = r8.m2155q()
            kotlinx.coroutines.scheduling.CoroutineScheduler$b[] r3 = r8.f32650h
            monitor-enter(r3)
            long r4 = r8.controlState     // Catch: all -> 0x00a8
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r3)
            if (r2 > r5) goto L_0x0062
            r3 = 1
        L_0x001d:
            kotlinx.coroutines.scheduling.CoroutineScheduler$b[] r4 = r8.f32650h
            r4 = r4[r3]
            if (r4 != 0) goto L_0x0026
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x0026:
            if (r4 == r0) goto L_0x005d
        L_0x0028:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L_0x0038
            r6 = r4
            java.lang.Thread r6 = (java.lang.Thread) r6
            java.util.concurrent.locks.LockSupport.unpark(r6)
            r4.join(r9)
            goto L_0x0028
        L_0x0038:
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r6 = r4.m2140d()
            boolean r7 = kotlinx.coroutines.Debug.m3839a()
            if (r7 == 0) goto L_0x0054
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r7 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            if (r6 != r7) goto L_0x0048
            r6 = 1
            goto L_0x0049
        L_0x0048:
            r6 = 0
        L_0x0049:
            if (r6 == 0) goto L_0x004c
            goto L_0x0054
        L_0x004c:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L_0x0054:
            kotlinx.coroutines.scheduling.m r4 = r4.m2141c()
            kotlinx.coroutines.scheduling.d r6 = r8.f32648e
            r4.m2104a(r6)
        L_0x005d:
            if (r3 == r5) goto L_0x0062
            int r3 = r3 + 1
            goto L_0x001d
        L_0x0062:
            kotlinx.coroutines.scheduling.d r9 = r8.f32648e
            r9.m2296c()
        L_0x0067:
            if (r0 == 0) goto L_0x0070
            kotlinx.coroutines.scheduling.h r9 = r0.m2133k()
            if (r9 == 0) goto L_0x0070
            goto L_0x0078
        L_0x0070:
            kotlinx.coroutines.scheduling.d r9 = r8.f32648e
            java.lang.Object r9 = r9.m2295d()
            kotlinx.coroutines.scheduling.h r9 = (kotlinx.coroutines.scheduling.Task) r9
        L_0x0078:
            if (r9 == 0) goto L_0x007e
            r8.m2187a(r9)
            goto L_0x0067
        L_0x007e:
            if (r0 == 0) goto L_0x0085
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r9 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r0.m2143b(r9)
        L_0x0085:
            boolean r9 = kotlinx.coroutines.Debug.m3839a()
            if (r9 == 0) goto L_0x00a1
            java.util.concurrent.Semaphore r9 = r8.f32649f
            int r9 = r9.availablePermits()
            int r10 = r8.f32652k
            if (r9 != r10) goto L_0x0096
            r1 = 1
        L_0x0096:
            if (r1 == 0) goto L_0x0099
            goto L_0x00a1
        L_0x0099:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L_0x00a1:
            r9 = 0
            r8.parkedWorkersStack = r9
            r8.controlState = r9
            return
        L_0x00a8:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.m2198a(long):void");
    }

    /* renamed from: a */
    public static /* synthetic */ void m2191a(CoroutineScheduler coroutineScheduler, Runnable runnable, TaskContext iVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = NonBlockingContext.f32680a;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        coroutineScheduler.m2196a(runnable, iVar, z);
    }

    /* renamed from: a */
    public final void m2196a(@NotNull Runnable block, @NotNull TaskContext taskContext, boolean z) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        TimeSource a = C6088do.m2927a();
        if (a != null) {
            a.m2931c();
        }
        Task a2 = m2197a(block, taskContext);
        int a3 = m2186a(a2, z);
        if (a3 == -1) {
            return;
        }
        if (a3 != 1) {
            m2158n();
        } else if (this.f32648e.m2300a((GlobalQueue) a2)) {
            m2158n();
        } else {
            throw new RejectedExecutionException(this.f32655n + " was terminated");
        }
    }

    @NotNull
    /* renamed from: a */
    public final Task m2197a(@NotNull Runnable block, @NotNull TaskContext taskContext) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        long a = C6358k.f32692h.mo2108a();
        if (!(block instanceof Task)) {
            return new TaskImpl(block, a, taskContext);
        }
        Task hVar = (Task) block;
        hVar.f32682f = a;
        hVar.f32683g = taskContext;
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public final void m2158n() {
        if (this.f32649f.availablePermits() == 0) {
            m2157o();
        } else if (!m2157o()) {
            long j = this.controlState;
            if (((int) (2097151 & j)) - ((int) ((j & f32626B) >> 21)) < this.f32652k) {
                int p = m2156p();
                if (p == 1 && this.f32652k > 1) {
                    m2156p();
                }
                if (p > 0) {
                    return;
                }
            }
            m2157o();
        }
    }

    /* renamed from: o */
    private final boolean m2157o() {
        while (true) {
            C6356b f = m2174f();
            if (f == null) {
                return false;
            }
            f.m2134j();
            boolean e = f.m2139e();
            LockSupport.unpark(f);
            if (e && f.m2136h()) {
                return true;
            }
        }
    }

    /* renamed from: p */
    private final int m2156p() {
        synchronized (this.f32650h) {
            if (m2160m()) {
                return -1;
            }
            long j = this.controlState;
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & f32626B) >> 21));
            boolean z = false;
            if (i2 >= this.f32652k) {
                return 0;
            }
            if (i < this.f32653l && this.f32649f.availablePermits() != 0) {
                int i3 = ((int) (this.controlState & 2097151)) + 1;
                if (i3 > 0 && this.f32650h[i3] == null) {
                    C6356b bVar = new C6356b(this, i3);
                    bVar.start();
                    if (i3 == ((int) (2097151 & f32630a.incrementAndGet(this)))) {
                        z = true;
                    }
                    if (z) {
                        this.f32650h[i3] = bVar;
                        return i2 + 1;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            return 0;
        }
    }

    /* renamed from: a */
    private final int m2186a(Task hVar, boolean z) {
        boolean z2;
        C6356b q = m2155q();
        if (q == null || q.m2140d() == WorkerState.TERMINATED) {
            return 1;
        }
        int i = -1;
        if (hVar.m2111j() == Tasks.NON_BLOCKING) {
            if (q.m2138f()) {
                i = 0;
            } else if (!q.m2135i()) {
                return 1;
            }
        }
        if (z) {
            z2 = q.m2141c().m2095b(hVar, this.f32648e);
        } else {
            z2 = q.m2141c().m2101a(hVar, this.f32648e);
        }
        if (!z2 || q.m2141c().m2107a() > C6358k.f32687c) {
            return 0;
        }
        return i;
    }

    /* renamed from: q */
    private final C6356b m2155q() {
        Thread currentThread = Thread.currentThread();
        if (!(currentThread instanceof C6356b)) {
            currentThread = null;
        }
        C6356b bVar = (C6356b) currentThread;
        if (bVar == null || !Intrinsics.areEqual(bVar.m2145b(), this)) {
            return null;
        }
        return bVar;
    }

    @NotNull
    public String toString() {
        C6356b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (C6356b bVar : this.f32650h) {
            if (bVar != null) {
                int c = bVar.m2141c().m2094c();
                switch (bVar.m2140d()) {
                    case PARKING:
                        i3++;
                        continue;
                    case BLOCKING:
                        i2++;
                        arrayList.add(String.valueOf(c) + "b");
                        continue;
                    case CPU_ACQUIRED:
                        i++;
                        arrayList.add(String.valueOf(c) + "c");
                        continue;
                    case RETIRING:
                        i4++;
                        if (c > 0) {
                            arrayList.add(String.valueOf(c) + "r");
                            break;
                        } else {
                            continue;
                        }
                    case TERMINATED:
                        i5++;
                        continue;
                }
            }
        }
        long j = this.controlState;
        return this.f32655n + '@' + DebugStrings.m3833a(this) + "[Pool Size {core = " + this.f32652k + ", max = " + this.f32653l + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", retired = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global queue size = " + this.f32648e.m2298b() + ", Control State Workers {created = " + ((int) (2097151 & j)) + ", blocking = " + ((int) ((j & f32626B) >> 21)) + "}]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m2187a(Task hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread thread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(thread, "thread");
                thread.getUncaughtExceptionHandler().uncaughtException(thread, th);
                TimeSource a = C6088do.m2927a();
                if (a == null) {
                }
            } finally {
                TimeSource a2 = C6088do.m2927a();
                if (a2 != null) {
                    a2.m2930d();
                }
            }
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010\u0014J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0014J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\u0012J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0012J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010\u001bJ\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0014R*\u0010/\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0013\u00105\u001a\u00020\u00108F@\u0006¢\u0006\u0006\u001a\u0004\b5\u0010\u0012R\u0013\u00106\u001a\u00020\u00108F@\u0006¢\u0006\u0006\u001a\u0004\b6\u0010\u0012R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u0019\u0010;\u001a\u00020:8\u0006@\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00100R\u0016\u0010G\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00100R\u0013\u0010K\u001a\u00020H8F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00100R\"\u0010M\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00108¨\u0006T"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "", FirebaseAnalytics.C4012b.f22911Y, "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "Lkotlinx/coroutines/scheduling/TaskMode;", "taskMode", "", "afterTask", "(Lkotlinx/coroutines/scheduling/TaskMode;)V", "", "taskSubmissionTime", "beforeTask", "(Lkotlinx/coroutines/scheduling/TaskMode;J)V", "", "blockingQuiescence", "()Z", "blockingWorkerIdle", "()V", "cpuWorkerIdle", "nanos", "doPark", "(J)Z", "Lkotlinx/coroutines/scheduling/Task;", "findTask$kotlinx_coroutines_core", "()Lkotlinx/coroutines/scheduling/Task;", "findTask", "findTaskWithCpuPermit", "mode", "idleReset", "idleResetBeforeUnpark", "upperBound", "nextInt$kotlinx_coroutines_core", "(I)I", "nextInt", "run", "tryAcquireCpuPermit", "tryForbidTermination", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "newState", "tryReleaseCpu$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z", "tryReleaseCpu", "trySteal", "tryTerminateWorker", "indexInArray", "I", "getIndexInArray", "()I", "setIndexInArray", "(I)V", "isBlocking", "isParking", "lastExhaustionTime", "J", "lastStealIndex", "Lkotlinx/coroutines/scheduling/WorkQueue;", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "getLocalQueue", "()Lkotlinx/coroutines/scheduling/WorkQueue;", "", "nextParkedWorker", "Ljava/lang/Object;", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "parkTimeNs", "rngState", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "scheduler", "spins", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "getState", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "setState", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)V", "terminationDeadline", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$b */
    /* loaded from: classes2.dex */
    public final class C6356b extends Thread {

        /* renamed from: c */
        private static final AtomicIntegerFieldUpdater f32657c = AtomicIntegerFieldUpdater.newUpdater(C6356b.class, "terminationState");
        @NotNull

        /* renamed from: b */
        private final WorkQueue f32659b;

        /* renamed from: d */
        private long f32660d;

        /* renamed from: e */
        private long f32661e;

        /* renamed from: f */
        private int f32662f;

        /* renamed from: g */
        private int f32663g;

        /* renamed from: h */
        private int f32664h;
        private volatile int indexInArray;
        @Nullable
        private volatile Object nextParkedWorker;
        private volatile int spins;
        @NotNull
        private volatile WorkerState state;
        private volatile int terminationState;

        private C6356b() {
            setDaemon(true);
            this.f32659b = new WorkQueue();
            this.state = WorkerState.RETIRING;
            this.terminationState = 0;
            this.nextParkedWorker = CoroutineScheduler.f32640s;
            this.f32662f = CoroutineScheduler.f32639r;
            this.f32663g = CoroutineScheduler.this.f32651i.nextInt();
        }

        /* renamed from: a */
        public final int m2152a() {
            return this.indexInArray;
        }

        /* renamed from: a */
        public final void m2151a(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.f32655n);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public C6356b(CoroutineScheduler coroutineScheduler, int i) {
            this();
            m2151a(i);
        }

        @NotNull
        /* renamed from: b */
        public final CoroutineScheduler m2145b() {
            return CoroutineScheduler.this;
        }

        @NotNull
        /* renamed from: c */
        public final WorkQueue m2141c() {
            return this.f32659b;
        }

        /* renamed from: a */
        public final void m2148a(@NotNull WorkerState workerState) {
            Intrinsics.checkParameterIsNotNull(workerState, "<set-?>");
            this.state = workerState;
        }

        @NotNull
        /* renamed from: d */
        public final WorkerState m2140d() {
            return this.state;
        }

        /* renamed from: e */
        public final boolean m2139e() {
            return this.state == WorkerState.PARKING;
        }

        /* renamed from: f */
        public final boolean m2138f() {
            return this.state == WorkerState.BLOCKING;
        }

        /* renamed from: a */
        public final void m2149a(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        @Nullable
        /* renamed from: g */
        public final Object m2137g() {
            return this.nextParkedWorker;
        }

        /* renamed from: h */
        public final boolean m2136h() {
            int i = this.terminationState;
            if (i == 1 || i == -1) {
                return false;
            }
            if (i == 0) {
                return f32657c.compareAndSet(this, 0, -1);
            }
            throw new IllegalStateException(("Invalid terminationState = " + i).toString());
        }

        /* renamed from: i */
        public final boolean m2135i() {
            if (this.state == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            if (!CoroutineScheduler.this.f32649f.tryAcquire()) {
                return false;
            }
            this.state = WorkerState.CPU_ACQUIRED;
            return true;
        }

        /* renamed from: b */
        public final boolean m2143b(@NotNull WorkerState newState) {
            Intrinsics.checkParameterIsNotNull(newState, "newState");
            WorkerState workerState = this.state;
            boolean z = workerState == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.this.f32649f.release();
            }
            if (workerState != newState) {
                this.state = newState;
            }
            return z;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z = false;
            while (!CoroutineScheduler.this.m2160m() && this.state != WorkerState.TERMINATED) {
                Task k = m2133k();
                if (k == null) {
                    if (this.state == WorkerState.CPU_ACQUIRED) {
                        m2132l();
                    } else {
                        m2131m();
                    }
                    z = true;
                } else {
                    Tasks j = k.m2111j();
                    if (z) {
                        m2142b(j);
                        z = false;
                    }
                    m2146a(j, k.f32682f);
                    CoroutineScheduler.this.m2187a(k);
                    m2147a(j);
                }
            }
            m2143b(WorkerState.TERMINATED);
        }

        /* renamed from: a */
        private final void m2146a(Tasks taskMode, long j) {
            if (taskMode != Tasks.NON_BLOCKING) {
                CoroutineScheduler.f32630a.addAndGet(CoroutineScheduler.this, 2097152L);
                if (m2143b(WorkerState.BLOCKING)) {
                    CoroutineScheduler.this.m2158n();
                }
            } else if (CoroutineScheduler.this.f32649f.availablePermits() != 0) {
                long a = C6358k.f32692h.mo2108a();
                if (a - j >= C6358k.f32686b && a - this.f32661e >= C6358k.f32686b * 5) {
                    this.f32661e = a;
                    CoroutineScheduler.this.m2158n();
                }
            }
        }

        /* renamed from: a */
        private final void m2147a(Tasks taskMode) {
            if (taskMode != Tasks.NON_BLOCKING) {
                CoroutineScheduler.f32630a.addAndGet(CoroutineScheduler.this, CoroutineScheduler.f32628D);
                WorkerState workerState = this.state;
                if (workerState != WorkerState.TERMINATED) {
                    if (Debug.m3839a()) {
                        if (!(workerState == WorkerState.BLOCKING)) {
                            throw new AssertionError();
                        }
                    }
                    this.state = WorkerState.RETIRING;
                }
            }
        }

        /* renamed from: b */
        public final int m2144b(int i) {
            int i2 = this.f32663g;
            this.f32663g = i2 ^ (i2 << 13);
            int i3 = this.f32663g;
            this.f32663g = i3 ^ (i3 >> 17);
            int i4 = this.f32663g;
            this.f32663g = i4 ^ (i4 << 5);
            int i5 = i - 1;
            if ((i5 & i) == 0) {
                return this.f32663g & i5;
            }
            return (this.f32663g & Integer.MAX_VALUE) % i;
        }

        /* renamed from: l */
        private final void m2132l() {
            int i = this.spins;
            if (i <= CoroutineScheduler.f32637p) {
                this.spins = i + 1;
                if (i >= CoroutineScheduler.f32636o) {
                    Thread.yield();
                    return;
                }
                return;
            }
            if (this.f32662f < CoroutineScheduler.f32638q) {
                this.f32662f = RangesKt.coerceAtMost((this.f32662f * 3) >>> 1, CoroutineScheduler.f32638q);
            }
            m2143b(WorkerState.PARKING);
            m2150a(this.f32662f);
        }

        /* renamed from: m */
        private final void m2131m() {
            m2143b(WorkerState.PARKING);
            if (m2129o()) {
                this.terminationState = 0;
                if (this.f32660d == 0) {
                    this.f32660d = System.nanoTime() + CoroutineScheduler.this.f32654m;
                }
                if (m2150a(CoroutineScheduler.this.f32654m) && System.nanoTime() - this.f32660d >= 0) {
                    this.f32660d = 0L;
                    m2130n();
                }
            }
        }

        /* renamed from: a */
        private final boolean m2150a(long j) {
            CoroutineScheduler.this.m2195a(this);
            if (!m2129o()) {
                return false;
            }
            LockSupport.parkNanos(j);
            return true;
        }

        /* renamed from: n */
        private final void m2130n() {
            synchronized (CoroutineScheduler.this.f32650h) {
                if (!CoroutineScheduler.this.m2160m()) {
                    if (CoroutineScheduler.this.m2172g() > CoroutineScheduler.this.f32652k) {
                        if (m2129o()) {
                            if (f32657c.compareAndSet(this, 0, 1)) {
                                int i = this.indexInArray;
                                m2151a(0);
                                CoroutineScheduler.this.m2194a(this, i, 0);
                                int andDecrement = (int) (CoroutineScheduler.f32630a.getAndDecrement(CoroutineScheduler.this) & 2097151);
                                if (andDecrement != i) {
                                    C6356b bVar = CoroutineScheduler.this.f32650h[andDecrement];
                                    if (bVar == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    CoroutineScheduler.this.f32650h[i] = bVar;
                                    bVar.m2151a(i);
                                    CoroutineScheduler.this.m2194a(bVar, andDecrement, i);
                                }
                                CoroutineScheduler.this.f32650h[andDecrement] = null;
                                Unit unit = Unit.INSTANCE;
                                this.state = WorkerState.TERMINATED;
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: o */
        private final boolean m2129o() {
            Task a = CoroutineScheduler.this.f32648e.m2115a(Tasks.PROBABLY_BLOCKING);
            if (a == null) {
                return true;
            }
            this.f32659b.m2101a(a, CoroutineScheduler.this.f32648e);
            return false;
        }

        /* renamed from: b */
        private final void m2142b(Tasks taskMode) {
            this.f32660d = 0L;
            this.f32664h = 0;
            if (this.state == WorkerState.PARKING) {
                if (Debug.m3839a()) {
                    if (!(taskMode == Tasks.PROBABLY_BLOCKING)) {
                        throw new AssertionError();
                    }
                }
                this.state = WorkerState.BLOCKING;
                this.f32662f = CoroutineScheduler.f32639r;
            }
            this.spins = 0;
        }

        /* renamed from: j */
        public final void m2134j() {
            this.f32662f = CoroutineScheduler.f32639r;
            this.spins = 0;
        }

        @Nullable
        /* renamed from: k */
        public final Task m2133k() {
            if (m2135i()) {
                return m2128p();
            }
            Task b = this.f32659b.m2097b();
            return b != null ? b : CoroutineScheduler.this.f32648e.m2115a(Tasks.PROBABLY_BLOCKING);
        }

        /* renamed from: p */
        private final Task m2128p() {
            Task d;
            Task a;
            boolean z = m2144b(CoroutineScheduler.this.f32652k * 2) == 0;
            if (z && (a = CoroutineScheduler.this.f32648e.m2115a(Tasks.NON_BLOCKING)) != null) {
                return a;
            }
            Task b = this.f32659b.m2097b();
            return b != null ? b : (z || (d = CoroutineScheduler.this.f32648e.m2295d()) == null) ? m2127q() : d;
        }

        /* renamed from: q */
        private final Task m2127q() {
            int g = CoroutineScheduler.this.m2172g();
            if (g < 2) {
                return null;
            }
            int i = this.f32664h;
            if (i == 0) {
                i = m2144b(g);
            }
            int i2 = i + 1;
            if (i2 > g) {
                i2 = 1;
            }
            this.f32664h = i2;
            C6356b bVar = CoroutineScheduler.this.f32650h[i2];
            if (bVar == null || bVar == this || !this.f32659b.m2098a(bVar.f32659b, CoroutineScheduler.this.f32648e)) {
                return null;
            }
            return this.f32659b.m2097b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m2194a(C6356b bVar, int i, int i2) {
        int i3;
        while (true) {
            long j = this.parkedWorkersStack;
            int i4 = (int) (2097151 & j);
            long j2 = (2097152 + j) & f32628D;
            if (i4 == i) {
                i3 = i2 == 0 ? m2183b(bVar) : i2;
            } else {
                i3 = i4;
            }
            if (i3 >= 0 && f32634g.compareAndSet(this, j, j2 | i3)) {
                return;
            }
        }
    }

    /* renamed from: f */
    private final C6356b m2174f() {
        while (true) {
            long j = this.parkedWorkersStack;
            C6356b bVar = this.f32650h[(int) (2097151 & j)];
            if (bVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & f32628D;
            int b = m2183b(bVar);
            if (b >= 0 && f32634g.compareAndSet(this, j, b | j2)) {
                bVar.m2149a(f32640s);
                return bVar;
            }
        }
    }
}
