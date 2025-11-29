package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public abstract class r00 extends s00 implements g00 {
    public static final AtomicReferenceFieldUpdater OooO0oO = AtomicReferenceFieldUpdater.newUpdater(r00.class, Object.class, "_queue");
    public static final AtomicReferenceFieldUpdater OooO0oo = AtomicReferenceFieldUpdater.newUpdater(r00.class, Object.class, "_delayed");
    public volatile Object _queue = null;
    public volatile Object _delayed = null;
    public volatile int _isCompleted = 0;

    /* loaded from: classes5.dex */
    public final class OooO00o extends OooO0O0 {
        public final AbstractC1230az<C2122zs> OooO0oO;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(long j, AbstractC1230az<? super C2122zs> azVar) {
            super(j);
            this.OooO0oO = azVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooO0oO.OooO0o(r00.this, C2122zs.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.r00.OooO0O0
        public String toString() {
            return super.toString() + this.OooO0oO.toString();
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class OooO0O0 implements Runnable, Comparable<OooO0O0>, m00, s30 {
        public Object OooO0Oo;
        public long OooO0o;
        public int OooO0o0 = -1;

        public OooO0O0(long j) {
            this.OooO0o = j;
        }

        public final boolean OooO(long j) {
            return j - this.OooO0o >= 0;
        }

        @Override // com.google.android.exoplayer2.util.s30
        public void OooO00o(r30<?> r30Var) {
            m30 m30Var;
            Object obj = this.OooO0Oo;
            m30Var = u00.OooO00o;
            if (obj != m30Var) {
                this.OooO0Oo = r30Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // com.google.android.exoplayer2.util.s30
        public r30<?> OooO0OO() {
            Object obj = this.OooO0Oo;
            if (!(obj instanceof r30)) {
                obj = null;
            }
            return (r30) obj;
        }

        @Override // com.google.android.exoplayer2.util.m00
        public final synchronized void OooO0Oo() {
            m30 m30Var;
            m30 m30Var2;
            Object obj = this.OooO0Oo;
            m30Var = u00.OooO00o;
            if (obj != m30Var) {
                if (!(obj instanceof OooO0OO)) {
                    obj = null;
                }
                OooO0OO oooO0OO = (OooO0OO) obj;
                if (oooO0OO != null) {
                    oooO0OO.OooO0oO(this);
                }
                m30Var2 = u00.OooO00o;
                this.OooO0Oo = m30Var2;
            }
        }

        @Override // com.google.android.exoplayer2.util.s30
        public int OooO0o0() {
            return this.OooO0o0;
        }

        /* renamed from: OooO0oO */
        public int compareTo(OooO0O0 oooO0O0) {
            int i = ((this.OooO0o - oooO0O0.OooO0o) > 0L ? 1 : ((this.OooO0o - oooO0O0.OooO0o) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i < 0 ? -1 : 0;
        }

        public final synchronized int OooO0oo(long j, OooO0OO oooO0OO, r00 r00Var) {
            m30 m30Var;
            Object obj = this.OooO0Oo;
            m30Var = u00.OooO00o;
            if (obj == m30Var) {
                return 2;
            }
            synchronized (oooO0OO) {
                OooO0O0 OooO0O0 = oooO0OO.OooO0O0();
                if (r00Var.Oooo00O()) {
                    return 1;
                }
                if (OooO0O0 == null) {
                    oooO0OO.OooO0O0 = j;
                } else {
                    long j2 = OooO0O0.OooO0o;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - oooO0OO.OooO0O0 > 0) {
                        oooO0OO.OooO0O0 = j;
                    }
                }
                if (this.OooO0o - oooO0OO.OooO0O0 < 0) {
                    this.OooO0o = oooO0OO.OooO0O0;
                }
                oooO0OO.OooO00o(this);
                return 0;
            }
        }

        @Override // com.google.android.exoplayer2.util.s30
        public void setIndex(int i) {
            this.OooO0o0 = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.OooO0o + ']';
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0OO extends r30<OooO0O0> {
        public long OooO0O0;

        public OooO0OO(long j) {
            this.OooO0O0 = j;
        }
    }

    @Override // com.google.android.exoplayer2.util.g00
    public void OooO00o(long j, AbstractC1230az<? super C2122zs> azVar) {
        long OooO0OO2 = u00.OooO0OO(j);
        if (OooO0OO2 < 4611686018427387903L) {
            w10 OooO00o2 = x10.OooO00o();
            long nanoTime = OooO00o2 != null ? OooO00o2.nanoTime() : System.nanoTime();
            OooO00o oooO00o = new OooO00o(OooO0OO2 + nanoTime, azVar);
            C1304cz.OooO00o(azVar, oooO00o);
            Oooo0o0(nanoTime, oooO00o);
        }
    }

    @Override // com.google.android.exoplayer2.util.q00
    public long OooOOoo() {
        OooO0O0 OooO0o0;
        m30 m30Var;
        if (super.OooOOoo() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof e30)) {
                m30Var = u00.OooO0O0;
                return obj == m30Var ? Long.MAX_VALUE : 0L;
            } else if (!((e30) obj).OooO0oO()) {
                return 0L;
            }
        }
        OooO0OO oooO0OO = (OooO0OO) this._delayed;
        if (oooO0OO == null || (OooO0o0 = oooO0OO.OooO0o0()) == null) {
            return Long.MAX_VALUE;
        }
        long j = OooO0o0.OooO0o;
        w10 OooO00o2 = x10.OooO00o();
        return C1550jx.OooO0O0(j - (OooO00o2 != null ? OooO00o2.nanoTime() : System.nanoTime()), 0L);
    }

    public final void OooOoo() {
        m30 m30Var;
        m30 m30Var2;
        if (!c00.OooO00o() || Oooo00O()) {
            while (true) {
                Object obj = this._queue;
                if (obj == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooO0oO;
                    m30Var = u00.OooO0O0;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, m30Var)) {
                        return;
                    }
                } else if (obj instanceof e30) {
                    ((e30) obj).OooO0Oo();
                    return;
                } else {
                    m30Var2 = u00.OooO0O0;
                    if (obj != m30Var2) {
                        e30 e30Var = new e30(8, true);
                        if (obj != null) {
                            e30Var.OooO00o((Runnable) obj);
                            if (OooO0oO.compareAndSet(this, obj, e30Var)) {
                                return;
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                        }
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    public final Runnable OooOooO() {
        m30 m30Var;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof e30)) {
                m30Var = u00.OooO0O0;
                if (obj == m30Var) {
                    return null;
                }
                if (OooO0oO.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) obj;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                e30 e30Var = (e30) obj;
                Object OooOO0 = e30Var.OooOO0();
                if (OooOO0 != e30.OooO0oO) {
                    return (Runnable) OooOO0;
                }
                OooO0oO.compareAndSet(this, obj, e30Var.OooO());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    public final void OooOooo(Runnable runnable) {
        if (Oooo000(runnable)) {
            OooOoOO();
        } else {
            e00.OooOO0.OooOooo(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long Oooo0() {
        /*
            r9 = this;
            boolean r0 = r9.OooOo()
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            java.lang.Object r0 = r9._delayed
            com.google.android.exoplayer2.util.r00$OooO0OO r0 = (com.google.android.exoplayer2.util.r00.OooO0OO) r0
            if (r0 == 0) goto L4d
            boolean r3 = r0.OooO0Oo()
            if (r3 != 0) goto L4d
            com.google.android.exoplayer2.util.w10 r3 = com.google.android.exoplayer2.util.x10.OooO00o()
            if (r3 == 0) goto L20
            long r3 = r3.nanoTime()
            goto L24
        L20:
            long r3 = java.lang.System.nanoTime()
        L24:
            monitor-enter(r0)
            com.google.android.exoplayer2.util.s30 r5 = r0.OooO0O0()     // Catch: java.lang.Throwable -> L4a
            r6 = 0
            if (r5 == 0) goto L44
            com.google.android.exoplayer2.util.r00$OooO0O0 r5 = (com.google.android.exoplayer2.util.r00.OooO0O0) r5     // Catch: java.lang.Throwable -> L4a
            boolean r7 = r5.OooO(r3)     // Catch: java.lang.Throwable -> L4a
            r8 = 0
            if (r7 == 0) goto L3a
            boolean r5 = r9.Oooo000(r5)     // Catch: java.lang.Throwable -> L4a
            goto L3b
        L3a:
            r5 = 0
        L3b:
            if (r5 == 0) goto L42
            com.google.android.exoplayer2.util.s30 r5 = r0.OooO0oo(r8)     // Catch: java.lang.Throwable -> L4a
            r6 = r5
        L42:
            monitor-exit(r0)
            goto L45
        L44:
            monitor-exit(r0)
        L45:
            com.google.android.exoplayer2.util.r00$OooO0O0 r6 = (com.google.android.exoplayer2.util.r00.OooO0O0) r6
            if (r6 == 0) goto L4d
            goto L24
        L4a:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L4d:
            java.lang.Runnable r0 = r9.OooOooO()
            if (r0 == 0) goto L57
            r0.run()
            return r1
        L57:
            long r0 = r9.OooOOoo()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.r00.Oooo0():long");
    }

    public final boolean Oooo000(Runnable runnable) {
        m30 m30Var;
        while (true) {
            Object obj = this._queue;
            if (Oooo00O()) {
                return false;
            }
            if (obj == null) {
                if (OooO0oO.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof e30)) {
                m30Var = u00.OooO0O0;
                if (obj == m30Var) {
                    return false;
                }
                e30 e30Var = new e30(8, true);
                if (obj != null) {
                    e30Var.OooO00o((Runnable) obj);
                    e30Var.OooO00o(runnable);
                    if (OooO0oO.compareAndSet(this, obj, e30Var)) {
                        return true;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                e30 e30Var2 = (e30) obj;
                int OooO00o2 = e30Var2.OooO00o(runnable);
                if (OooO00o2 == 0) {
                    return true;
                }
                if (OooO00o2 == 1) {
                    OooO0oO.compareAndSet(this, obj, e30Var2.OooO());
                } else if (OooO00o2 == 2) {
                    return false;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean Oooo00O() {
        return this._isCompleted;
    }

    public boolean Oooo00o() {
        m30 m30Var;
        if (!OooOo0o()) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) this._delayed;
        if (oooO0OO != null && !oooO0OO.OooO0Oo()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof e30) {
                return ((e30) obj).OooO0oO();
            }
            m30Var = u00.OooO0O0;
            if (obj != m30Var) {
                return false;
            }
        }
        return true;
    }

    public final void Oooo0O0() {
        OooO0O0 OooO;
        w10 OooO00o2 = x10.OooO00o();
        long nanoTime = OooO00o2 != null ? OooO00o2.nanoTime() : System.nanoTime();
        while (true) {
            OooO0OO oooO0OO = (OooO0OO) this._delayed;
            if (oooO0OO != null && (OooO = oooO0OO.OooO()) != null) {
                OooOoO(nanoTime, OooO);
            } else {
                return;
            }
        }
    }

    public final void Oooo0OO() {
        this._queue = null;
        this._delayed = null;
    }

    public final int Oooo0o(long j, OooO0O0 oooO0O0) {
        if (Oooo00O()) {
            return 1;
        }
        OooO0OO oooO0OO = (OooO0OO) this._delayed;
        if (oooO0OO == null) {
            OooO0oo.compareAndSet(this, null, new OooO0OO(j));
            Object obj = this._delayed;
            C1907tw.OooO0OO(obj);
            oooO0OO = (OooO0OO) obj;
        }
        return oooO0O0.OooO0oo(j, oooO0OO, this);
    }

    public final void Oooo0o0(long j, OooO0O0 oooO0O0) {
        int Oooo0o = Oooo0o(j, oooO0O0);
        if (Oooo0o != 0) {
            if (Oooo0o == 1) {
                OooOoO(j, oooO0O0);
            } else if (Oooo0o != 2) {
                throw new IllegalStateException("unexpected result".toString());
            }
        } else if (Oooo0oo(oooO0O0)) {
            OooOoOO();
        }
    }

    public final void Oooo0oO(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    public final boolean Oooo0oo(OooO0O0 oooO0O0) {
        OooO0OO oooO0OO = (OooO0OO) this._delayed;
        return (oooO0OO != null ? oooO0OO.OooO0o0() : null) == oooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public final void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        OooOooo(runnable);
    }

    @Override // com.google.android.exoplayer2.util.q00
    public void shutdown() {
        v10.OooO0O0.OooO0O0();
        Oooo0oO(true);
        OooOoo();
        do {
        } while (Oooo0() <= 0);
        Oooo0O0();
    }
}
