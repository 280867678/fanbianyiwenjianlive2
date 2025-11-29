package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.SegmentQueue;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Semaphore.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m3936d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlinx/coroutines/internal/SegmentQueue;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addToQueueAndSuspend", "incPermits", "()I", "", "id", "prev", "newSegment", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", "release", "()V", "resumeNextFromQueue$kotlinx_coroutines_core", "resumeNextFromQueue", "", "tryAcquire", "()Z", "getAvailablePermits", "availablePermits", "I", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.sync.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SemaphoreImpl extends SegmentQueue<SemaphoreSegment> implements Semaphore {
    private volatile int _availablePermits;

    /* renamed from: d */
    private final int f32750d;
    private volatile long deqIdx;
    volatile long enqIdx;

    /* renamed from: b */
    private static final AtomicIntegerFieldUpdater f32748b = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    /* renamed from: a */
    static final AtomicLongFieldUpdater f32747a = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");

    /* renamed from: c */
    private static final AtomicLongFieldUpdater f32749c = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");

    /* renamed from: a */
    public static final /* synthetic */ SemaphoreSegment m2004a(SemaphoreImpl gVar) {
        return gVar.m2245b();
    }

    /* renamed from: a */
    public static final /* synthetic */ SemaphoreSegment m2003a(SemaphoreImpl gVar, SemaphoreSegment iVar, long j) {
        return gVar.m2247a((SemaphoreImpl) iVar, j);
    }

    public SemaphoreImpl(int i, int i2) {
        this.f32750d = i;
        boolean z = true;
        if (this.f32750d > 0) {
            if ((i2 < 0 || this.f32750d < i2) ? false : z) {
                this._availablePermits = this.f32750d - i2;
                this.enqIdx = 0L;
                this.deqIdx = 0L;
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + this.f32750d).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + this.f32750d).toString());
    }

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SemaphoreSegment mo2007a(long j, @Nullable SemaphoreSegment iVar) {
        return new SemaphoreSegment(j, iVar);
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    /* renamed from: a */
    public int mo2008a() {
        return Math.max(this._availablePermits, 0);
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    @Nullable
    /* renamed from: a */
    public Object mo2005a(@NotNull Continuation<? super Unit> continuation) {
        if (f32748b.getAndDecrement(this) > 0) {
            return Unit.INSTANCE;
        }
        return m2002b(continuation);
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    /* renamed from: c */
    public void mo2001c() {
        if (m2000d() < 0) {
            m1999e();
        }
    }

    /* renamed from: e */
    public final void m1999e() {
        int i;
        int i2;
        Symbol abVar;
        Symbol abVar2;
        while (true) {
            long andIncrement = f32749c.getAndIncrement(this);
            i = C6381h.f32753c;
            SemaphoreSegment b = m2243b(ar_(), andIncrement / i);
            if (b != null) {
                i2 = C6381h.f32753c;
                int i3 = (int) (andIncrement % i2);
                abVar = C6381h.f32751a;
                Object andSet = b.f32755b.getAndSet(i3, abVar);
                if (andSet != null) {
                    abVar2 = C6381h.f32752b;
                    if (andSet != abVar2) {
                        Unit unit = Unit.INSTANCE;
                        Result.Companion companion = Result.Companion;
                        ((CancellableContinuation) andSet).resumeWith(Result.m39008constructorimpl(unit));
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public boolean aq_() {
        int i;
        do {
            i = this._availablePermits;
            if (i <= 0) {
                return false;
            }
        } while (!f32748b.compareAndSet(this, i, i - 1));
        return true;
    }

    /* renamed from: d */
    public final int m2000d() {
        int i;
        do {
            i = this._availablePermits;
            if (!(i < this.f32750d)) {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f32750d).toString());
            }
        } while (!f32748b.compareAndSet(this, i, i + 1));
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object m2002b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            kotlinx.coroutines.o r0 = new kotlinx.coroutines.o
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r8)
            r2 = 0
            r0.<init>(r1, r2)
            r1 = r0
            kotlinx.coroutines.n r1 = (kotlinx.coroutines.CancellableContinuation) r1
            kotlinx.coroutines.sync.i r2 = m2004a(r7)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = kotlinx.coroutines.sync.SemaphoreImpl.f32747a
            long r3 = r3.getAndIncrement(r7)
            int r5 = kotlinx.coroutines.sync.C6381h.m1998a()
            long r5 = (long) r5
            long r5 = r3 / r5
            kotlinx.coroutines.sync.i r2 = m2003a(r7, r2, r5)
            int r5 = kotlinx.coroutines.sync.C6381h.m1998a()
            long r5 = (long) r5
            long r3 = r3 % r5
            int r4 = (int) r3
            if (r2 == 0) goto L_0x004e
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r2.f32755b
            java.lang.Object r3 = r3.get(r4)
            kotlinx.coroutines.internal.ab r5 = kotlinx.coroutines.sync.C6381h.m1994b()
            if (r3 == r5) goto L_0x004e
            r3 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r5 = r2.f32755b
            boolean r3 = r5.compareAndSet(r4, r3, r1)
            if (r3 != 0) goto L_0x0041
            goto L_0x004e
        L_0x0041:
            kotlinx.coroutines.sync.a r3 = new kotlinx.coroutines.sync.a
            r3.<init>(r7, r2, r4)
            kotlinx.coroutines.m r3 = (kotlinx.coroutines.CancelHandlerBase) r3
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1.mo2230a(r3)
            goto L_0x005b
        L_0x004e:
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.Result.m39008constructorimpl(r2)
            r1.resumeWith(r2)
        L_0x005b:
            java.lang.Object r0 = r0.m2216g()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L_0x0068
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r8)
        L_0x0068:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.SemaphoreImpl.m2002b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
