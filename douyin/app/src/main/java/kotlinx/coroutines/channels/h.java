package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.c;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.selects.f;
import kotlinx.coroutines.selects.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayChannel.kt */
/* loaded from: classes2.dex */
public class h<E> extends a<E> {
    private final ReentrantLock q0;
    private Object[] r0;
    private int s0;
    private volatile int size;
    private final int t0;

    public h(int i) {
        this.t0 = i;
        if (this.t0 < 1 ? false : true) {
            this.q0 = new ReentrantLock();
            this.r0 = new Object[Math.min(this.t0, 8)];
            return;
        }
        throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + this.t0 + " was specified").toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object a(E e, @NotNull f<?> select) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            int i = this.size;
            s<?> l = l();
            if (l != null) {
                return l;
            }
            if (i >= this.t0) {
                return b.e;
            }
            this.size = i + 1;
            if (i == 0) {
                c.e<E> c2 = c((h<E>) e);
                Object a2 = select.a(c2);
                if (a2 == null) {
                    this.size = i;
                    d0<? super E> c3 = c2.c();
                    Object obj = c2.f9851d;
                    if (s0.a()) {
                        if (!(obj != null)) {
                            throw new AssertionError();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    if (c3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    c3.c(obj);
                    if (c3 == null) {
                        Intrinsics.throwNpe();
                    }
                    return c3.d();
                } else if (a2 != b.e) {
                    if (a2 != g.f() && !(a2 instanceof s)) {
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + a2).toString());
                    }
                    this.size = i;
                    return a2;
                }
            }
            if (!select.b(null)) {
                this.size = i;
                return g.f();
            }
            a(i);
            this.r0[(this.s0 + i) % this.r0.length] = e;
            return b.f9850d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object d(E e) {
        d0<E> p;
        Object b2;
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            int i = this.size;
            s<?> l = l();
            if (l != null) {
                return l;
            }
            if (i >= this.t0) {
                return b.e;
            }
            this.size = i + 1;
            if (i == 0) {
                do {
                    p = p();
                    if (p != null) {
                        if (p instanceof s) {
                            this.size = i;
                            if (p == null) {
                                Intrinsics.throwNpe();
                            }
                            return p;
                        }
                        if (p == null) {
                            Intrinsics.throwNpe();
                        }
                        b2 = p.b(e, null);
                    }
                } while (b2 == null);
                this.size = i;
                Unit unit = Unit.INSTANCE;
                if (p == null) {
                    Intrinsics.throwNpe();
                }
                p.c(b2);
                if (p == null) {
                    Intrinsics.throwNpe();
                }
                return p.d();
            }
            a(i);
            this.r0[(this.s0 + i) % this.r0.length] = e;
            return b.f9850d;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean n() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean o() {
        return this.size == this.t0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Finally extract failed */
    @Override // kotlinx.coroutines.channels.a
    public void r() {
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            int i = this.size;
            for (int i2 = 0; i2 < i; i2++) {
                this.r0[this.s0] = 0;
                this.s0 = (this.s0 + 1) % this.r0.length;
            }
            this.size = 0;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            super.r();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean u() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean v() {
        return this.size == 0;
    }

    @Override // kotlinx.coroutines.channels.a
    @Nullable
    protected Object y() {
        Object obj;
        f0 f0Var;
        ReentrantLock reentrantLock = this.q0;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object l = l();
                if (l == null) {
                    l = b.f;
                }
                return l;
            }
            Object obj2 = this.r0[this.s0];
            this.r0[this.s0] = null;
            this.size = i - 1;
            Object obj3 = b.f;
            if (i == this.t0) {
                f0Var = null;
                obj = null;
                while (true) {
                    f0 q = q();
                    if (q == null) {
                        break;
                    }
                    if (q == null) {
                        Intrinsics.throwNpe();
                    }
                    obj = q.e((Object) null);
                    if (obj != null) {
                        if (q == null) {
                            Intrinsics.throwNpe();
                        }
                        obj3 = q.r();
                        f0Var = q;
                    } else {
                        f0Var = q;
                    }
                }
            } else {
                f0Var = null;
                obj = null;
            }
            if (obj3 != b.f && !(obj3 instanceof s)) {
                this.size = i;
                this.r0[(this.s0 + i) % this.r0.length] = obj3;
            }
            this.s0 = (this.s0 + 1) % this.r0.length;
            Unit unit = Unit.INSTANCE;
            if (obj != null) {
                if (f0Var == null) {
                    Intrinsics.throwNpe();
                }
                f0Var.d(obj);
            }
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int z() {
        return this.t0;
    }

    private final void a(int i) {
        Object[] objArr = this.r0;
        if (i >= objArr.length) {
            Object[] objArr2 = new Object[Math.min(objArr.length * 2, this.t0)];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.r0;
                objArr2[i2] = objArr3[(this.s0 + i2) % objArr3.length];
            }
            this.r0 = objArr2;
            this.s0 = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3 A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #0 {all -> 0x00ec, blocks: (B:3:0x000a, B:5:0x000e, B:8:0x0015, B:11:0x001b, B:13:0x0033, B:15:0x003d, B:22:0x0053, B:23:0x0058, B:25:0x005b, B:26:0x005e, B:27:0x0063, B:30:0x0068, B:32:0x006e, B:35:0x007a, B:37:0x007e, B:38:0x0089, B:39:0x00a3, B:41:0x00a7, B:43:0x00ab, B:45:0x00af, B:46:0x00bd, B:48:0x00c3, B:51:0x00d3), top: B:61:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    @Override // kotlinx.coroutines.channels.a
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.f<?> r10) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.h.a(kotlinx.coroutines.selects.f):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.c
    @NotNull
    protected String a() {
        return "(buffer:capacity=" + this.t0 + ",size=" + this.size + ')';
    }
}
