package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final class f extends y<g> implements e {

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f10272d = AtomicIntegerFieldUpdater.newUpdater(f.class, "_availablePermits");
    static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(f.class, "enqIdx");
    private static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(f.class, "deqIdx");
    private volatile int _availablePermits;

    /* renamed from: c  reason: collision with root package name */
    private final int f10273c;
    private volatile long deqIdx;
    volatile long enqIdx;

    public f(int i, int i2) {
        this.f10273c = i;
        boolean z = true;
        if (this.f10273c > 0) {
            if ((i2 < 0 || this.f10273c < i2) ? false : z) {
                this._availablePermits = this.f10273c - i2;
                this.enqIdx = 0L;
                this.deqIdx = 0L;
                return;
            }
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + this.f10273c).toString());
        }
        throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + this.f10273c).toString());
    }

    public static final /* synthetic */ g a(f fVar, g gVar, long j) {
        return fVar.a((f) gVar, j);
    }

    @Override // kotlinx.coroutines.sync.e
    public boolean b() {
        int i;
        do {
            i = this._availablePermits;
            if (i <= 0) {
                return false;
            }
        } while (!f10272d.compareAndSet(this, i, i - 1));
        return true;
    }

    public final int e() {
        int i;
        do {
            i = this._availablePermits;
            if (!(i < this.f10273c)) {
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f10273c).toString());
            }
        } while (!f10272d.compareAndSet(this, i, i + 1));
        return i;
    }

    public final void f() {
        int i;
        int i2;
        a0 a0Var;
        a0 a0Var2;
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            i = SemaphoreKt.f10263c;
            g b2 = b(c(), andIncrement / i);
            if (b2 != null) {
                i2 = SemaphoreKt.f10263c;
                int i3 = (int) (andIncrement % i2);
                a0Var = SemaphoreKt.f10261a;
                Object andSet = b2.f10274d.getAndSet(i3, a0Var);
                if (andSet != null) {
                    a0Var2 = SemaphoreKt.f10262b;
                    if (andSet != a0Var2) {
                        Unit unit = Unit.INSTANCE;
                        Result.Companion companion = Result.Companion;
                        ((n) andSet).resumeWith(Result.m22constructorimpl(unit));
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.e
    public void release() {
        if (e() < 0) {
            f();
        }
    }

    public static final /* synthetic */ g a(f fVar) {
        return fVar.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            kotlinx.coroutines.o r0 = new kotlinx.coroutines.o
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
            r2 = 0
            r0.<init>(r1, r2)
            kotlinx.coroutines.sync.g r1 = a(r6)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.sync.f.e
            long r2 = r2.getAndIncrement(r6)
            int r4 = kotlinx.coroutines.sync.SemaphoreKt.f()
            long r4 = (long) r4
            long r4 = r2 / r4
            kotlinx.coroutines.sync.g r1 = a(r6, r1, r4)
            int r4 = kotlinx.coroutines.sync.SemaphoreKt.f()
            long r4 = (long) r4
            long r2 = r2 % r4
            int r3 = (int) r2
            if (r1 == 0) goto L_0x0047
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r1.f10274d
            java.lang.Object r2 = r2.get(r3)
            kotlinx.coroutines.internal.a0 r4 = kotlinx.coroutines.sync.SemaphoreKt.e()
            if (r2 == r4) goto L_0x0047
            r2 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r1.f10274d
            boolean r2 = r4.compareAndSet(r3, r2, r0)
            if (r2 != 0) goto L_0x003e
            goto L_0x0047
        L_0x003e:
            kotlinx.coroutines.sync.a r2 = new kotlinx.coroutines.sync.a
            r2.<init>(r6, r1, r3)
            r0.a(r2)
            goto L_0x0052
        L_0x0047:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.Result.m22constructorimpl(r1)
            r0.resumeWith(r1)
        L_0x0052:
            java.lang.Object r0 = r0.e()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L_0x005f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L_0x005f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.f.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public g a(long j, @Nullable g gVar) {
        return new g(j, gVar);
    }

    @Override // kotlinx.coroutines.sync.e
    public int a() {
        return Math.max(this._availablePermits, 0);
    }

    @Override // kotlinx.coroutines.sync.e
    @Nullable
    public Object a(@NotNull Continuation<? super Unit> continuation) {
        if (f10272d.getAndDecrement(this) > 0) {
            return Unit.INSTANCE;
        }
        return b(continuation);
    }
}
