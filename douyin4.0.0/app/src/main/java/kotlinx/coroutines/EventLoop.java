package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ArrayQueue;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: EventLoop.common.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0010J\u0010\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0004J\b\u0010\u0019\u001a\u00020\nH\u0016J\u0006\u0010\u001a\u001a\u00020\u0004J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0014R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m3940d2 = {"Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/CoroutineDispatcher;", "()V", "isActive", "", "()Z", "isEmpty", "isUnconfinedLoopActive", "isUnconfinedQueueEmpty", "nextTime", "", "getNextTime", "()J", "shared", "unconfinedQueue", "Lkotlinx/coroutines/internal/ArrayQueue;", "Lkotlinx/coroutines/DispatchedTask;", "useCount", "decrementUseCount", "", "unconfined", "delta", "dispatchUnconfined", "task", "incrementUseCount", "processNextEvent", "processUnconfinedEvent", "shouldBeProcessedFromContext", "shutdown", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bm  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class EventLoop extends CoroutineDispatcher {

    /* renamed from: a */
    private long f35475a;

    /* renamed from: b */
    private boolean f35476b;

    /* renamed from: c */
    private ArrayQueue<DispatchedTask<?>> f35477c;

    /* renamed from: c */
    private final long m3738c(boolean z) {
        if (z) {
            return IjkMediaMeta.f37939Z;
        }
        return 1L;
    }

    /* renamed from: g */
    public boolean mo3736g() {
        return false;
    }

    /* renamed from: k */
    protected void mo3720k() {
    }

    /* renamed from: c */
    public long mo3724c() {
        if (!m3737f()) {
            return Long.MAX_VALUE;
        }
        return mo3721e();
    }

    /* renamed from: d */
    protected boolean mo3722d() {
        return m3733j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public long mo3721e() {
        ArrayQueue<DispatchedTask<?>> aVar = this.f35477c;
        return (aVar == null || aVar.m2461a()) ? Long.MAX_VALUE : 0L;
    }

    /* renamed from: f */
    public final boolean m3737f() {
        DispatchedTask<?> b;
        ArrayQueue<DispatchedTask<?>> aVar = this.f35477c;
        if (aVar == null || (b = aVar.m2459b()) == null) {
            return false;
        }
        b.run();
        return true;
    }

    /* renamed from: a */
    public final void m3743a(@NotNull DispatchedTask<?> task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        ArrayQueue<DispatchedTask<?>> aVar = this.f35477c;
        if (aVar == null) {
            aVar = new ArrayQueue<>();
            this.f35477c = aVar;
        }
        aVar.m2460a(task);
    }

    /* renamed from: h */
    public final boolean m3735h() {
        return this.f35475a > 0;
    }

    /* renamed from: i */
    public final boolean m3734i() {
        return this.f35475a >= m3738c(true);
    }

    /* renamed from: j */
    public final boolean m3733j() {
        ArrayQueue<DispatchedTask<?>> aVar = this.f35477c;
        if (aVar != null) {
            return aVar.m2461a();
        }
        return true;
    }

    /* renamed from: a */
    public static /* synthetic */ void m3742a(EventLoop bmVar, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            bmVar.m3741a(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    /* renamed from: a */
    public final void m3741a(boolean z) {
        this.f35475a += m3738c(z);
        if (!z) {
            this.f35476b = true;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m3740b(EventLoop bmVar, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            bmVar.m3739b(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    /* renamed from: b */
    public final void m3739b(boolean z) {
        this.f35475a -= m3738c(z);
        if (this.f35475a <= 0) {
            if (C7025as.m3837a()) {
                if (!(this.f35475a == 0)) {
                    throw new AssertionError();
                }
            }
            if (this.f35476b) {
                mo3720k();
            }
        }
    }
}
