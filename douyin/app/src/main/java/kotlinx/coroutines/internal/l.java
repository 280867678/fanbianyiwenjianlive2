package kotlinx.coroutines.internal;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeTaskQueue.kt */
/* loaded from: classes2.dex */
public class l<E> {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10188a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur$internal");
    public volatile /* synthetic */ Object _cur$internal;

    public l(boolean z) {
        this._cur$internal = new m(8, z);
    }

    @NotNull
    public final <R> List<R> a(@NotNull Function1<? super E, ? extends R> transform) {
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return ((m) this._cur$internal).a((Function1) transform);
    }

    public final int b() {
        return ((m) this._cur$internal).b();
    }

    public final boolean c() {
        return ((m) this._cur$internal).c();
    }

    public final boolean d() {
        return ((m) this._cur$internal).d();
    }

    @Nullable
    public final E e() {
        E e;
        Object obj;
        while (true) {
            m mVar = (m) this._cur$internal;
            while (true) {
                long j = mVar._state$internal;
                e = null;
                if ((m.o & j) == 0) {
                    m.a aVar = m.w;
                    int i = (int) ((m.k & j) >> 0);
                    if ((mVar.f10192a & ((int) ((m.m & j) >> 30))) == (mVar.f10192a & i)) {
                        break;
                    }
                    obj = mVar.f10193b.get(mVar.f10192a & i);
                    if (obj != null) {
                        if (!(obj instanceof m.b)) {
                            int i2 = (i + 1) & m.i;
                            if (!m.f.compareAndSet(mVar, j, m.w.a(j, i2))) {
                                if (mVar.f10195d) {
                                    m mVar2 = mVar;
                                    do {
                                        mVar2 = mVar2.a(i, i2);
                                    } while (mVar2 != null);
                                    break;
                                }
                            } else {
                                mVar.f10193b.set(mVar.f10192a & i, null);
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (mVar.f10195d) {
                        break;
                    }
                } else {
                    e = (E) m.s;
                    break;
                }
            }
            e = (E) obj;
            if (e != m.s) {
                return e;
            }
            f10188a.compareAndSet(this, mVar, mVar.e());
        }
    }

    public final void a() {
        while (true) {
            m mVar = (m) this._cur$internal;
            if (!mVar.a()) {
                f10188a.compareAndSet(this, mVar, mVar.e());
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
        r7 = (E) r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final E b(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r12) {
        /*
            r11 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r12, r0)
        L_0x0005:
            java.lang.Object r0 = r11._cur$internal
            kotlinx.coroutines.internal.m r0 = (kotlinx.coroutines.internal.m) r0
        L_0x0009:
            long r3 = r0._state$internal
            r1 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            r5 = 0
            r7 = 0
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 == 0) goto L_0x0019
            kotlinx.coroutines.internal.a0 r7 = kotlinx.coroutines.internal.m.s
            goto L_0x0090
        L_0x0019:
            kotlinx.coroutines.internal.m$a r1 = kotlinx.coroutines.internal.m.w
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            r5 = 0
            long r1 = r1 >> r5
            int r8 = (int) r1
            r1 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r1 = r1 & r3
            r5 = 30
            long r1 = r1 >> r5
            int r2 = (int) r1
            int r1 = kotlinx.coroutines.internal.m.a(r0)
            r1 = r1 & r2
            int r2 = kotlinx.coroutines.internal.m.a(r0)
            r2 = r2 & r8
            if (r1 != r2) goto L_0x0039
            goto L_0x0090
        L_0x0039:
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f10193b
            int r2 = kotlinx.coroutines.internal.m.a(r0)
            r2 = r2 & r8
            java.lang.Object r9 = r1.get(r2)
            if (r9 != 0) goto L_0x004d
            boolean r1 = kotlinx.coroutines.internal.m.b(r0)
            if (r1 == 0) goto L_0x0009
            goto L_0x0090
        L_0x004d:
            boolean r1 = r9 instanceof kotlinx.coroutines.internal.m.b
            if (r1 == 0) goto L_0x0052
            goto L_0x0090
        L_0x0052:
            java.lang.Object r1 = r12.invoke(r9)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x005f
            goto L_0x0090
        L_0x005f:
            int r1 = r8 + 1
            r2 = 1073741823(0x3fffffff, float:1.9999999)
            r10 = r1 & r2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.internal.m.f
            kotlinx.coroutines.internal.m$a r2 = kotlinx.coroutines.internal.m.w
            long r5 = r2.a(r3, r10)
            r2 = r0
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L_0x0080
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f10193b
            int r2 = kotlinx.coroutines.internal.m.a(r0)
            r2 = r2 & r8
            r1.set(r2, r7)
            goto L_0x008f
        L_0x0080:
            boolean r1 = kotlinx.coroutines.internal.m.b(r0)
            if (r1 != 0) goto L_0x0087
            goto L_0x0009
        L_0x0087:
            r1 = r0
        L_0x0088:
            kotlinx.coroutines.internal.m r1 = kotlinx.coroutines.internal.m.a(r1, r8, r10)
            if (r1 == 0) goto L_0x008f
            goto L_0x0088
        L_0x008f:
            r7 = r9
        L_0x0090:
            kotlinx.coroutines.internal.a0 r1 = kotlinx.coroutines.internal.m.s
            if (r7 == r1) goto L_0x0095
            return r7
        L_0x0095:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.l.f10188a
            kotlinx.coroutines.internal.m r2 = r0.e()
            r1.compareAndSet(r11, r0, r2)
            goto L_0x0005
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.l.b(kotlin.jvm.functions.Function1):java.lang.Object");
    }

    public final boolean a(@NotNull E element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        while (true) {
            m mVar = (m) this._cur$internal;
            int a2 = mVar.a((m) element);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                f10188a.compareAndSet(this, mVar, mVar.e());
            } else if (a2 == 2) {
                return false;
            }
        }
    }
}
