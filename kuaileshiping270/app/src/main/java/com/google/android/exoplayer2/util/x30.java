package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes5.dex */
public final class x30 implements Executor, Closeable {
    public final long OooO;
    public final a40 OooO0Oo;
    public final AtomicReferenceArray<OooO00o> OooO0o;
    public final a40 OooO0o0;
    public final int OooO0oO;
    public final int OooO0oo;
    public final String OooOO0;
    public volatile int _isTerminated;
    public volatile long controlState;
    public volatile long parkedWorkersStack;
    public static final m30 OooOOO = new m30("NOT_IN_STACK");
    public static final AtomicLongFieldUpdater OooOO0O = AtomicLongFieldUpdater.newUpdater(x30.class, "parkedWorkersStack");
    public static final AtomicLongFieldUpdater OooOO0o = AtomicLongFieldUpdater.newUpdater(x30.class, "controlState");
    public static final AtomicIntegerFieldUpdater OooOOO0 = AtomicIntegerFieldUpdater.newUpdater(x30.class, "_isTerminated");

    /* loaded from: classes5.dex */
    public enum OooO0O0 {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public x30(int i, int i2, long j, String str) {
        this.OooO0oO = i;
        this.OooO0oo = i2;
        this.OooO = j;
        this.OooOO0 = str;
        if (i >= 1) {
            if (this.OooO0oo >= this.OooO0oO) {
                if (this.OooO0oo <= 2097150) {
                    if (this.OooO > 0) {
                        this.OooO0Oo = new a40();
                        this.OooO0o0 = new a40();
                        this.parkedWorkersStack = 0L;
                        this.OooO0o = new AtomicReferenceArray<>(this.OooO0oo + 1);
                        this.controlState = this.OooO0oO << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + this.OooO + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + this.OooO0oo + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + this.OooO0oo + " should be greater than or equals to core pool size " + this.OooO0oO).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + this.OooO0oO + " should be at least 1").toString());
    }

    public static /* synthetic */ void OooOO0(x30 x30Var, Runnable runnable, f40 f40Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            f40Var = d40.OooO0o0;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        x30Var.OooO0oo(runnable, f40Var, z);
    }

    public static /* synthetic */ boolean OooOo0o(x30 x30Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = x30Var.controlState;
        }
        return x30Var.OooOo0O(j);
    }

    public final boolean OooO0O0(e40 e40Var) {
        boolean z = true;
        if (e40Var.OooO0o0.OooO0oo() != 1) {
            z = false;
        }
        if (z) {
            return this.OooO0o0.OooO00o(e40Var);
        }
        return this.OooO0Oo.OooO00o(e40Var);
    }

    public final int OooO0OO() {
        synchronized (this.OooO0o) {
            if (isTerminated()) {
                return -1;
            }
            long j = this.controlState;
            int i = (int) (j & 2097151);
            boolean z = false;
            int OooO00o2 = C1550jx.OooO00o(i - ((int) ((j & 4398044413952L) >> 21)), 0);
            if (OooO00o2 >= this.OooO0oO) {
                return 0;
            }
            if (i >= this.OooO0oo) {
                return 0;
            }
            int i2 = ((int) (this.controlState & 2097151)) + 1;
            if (i2 > 0 && this.OooO0o.get(i2) == null) {
                OooO00o oooO00o = new OooO00o(this, i2);
                this.OooO0o.set(i2, oooO00o);
                if (i2 == ((int) (2097151 & OooOO0o.incrementAndGet(this)))) {
                    z = true;
                }
                if (z) {
                    oooO00o.start();
                    return OooO00o2 + 1;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final e40 OooO0Oo(Runnable runnable, f40 f40Var) {
        long OooO00o2 = h40.OooO0o0.OooO00o();
        if (!(runnable instanceof e40)) {
            return new g40(runnable, OooO00o2, f40Var);
        }
        e40 e40Var = (e40) runnable;
        e40Var.OooO0Oo = OooO00o2;
        e40Var.OooO0o0 = f40Var;
        return e40Var;
    }

    public final OooO00o OooO0o0() {
        Thread currentThread = Thread.currentThread();
        if (!(currentThread instanceof OooO00o)) {
            currentThread = null;
        }
        OooO00o oooO00o = (OooO00o) currentThread;
        if (oooO00o == null || !C1907tw.OooO00o(x30.this, this)) {
            return null;
        }
        return oooO00o;
    }

    public final void OooO0oo(Runnable runnable, f40 f40Var, boolean z) {
        w10 OooO00o2 = x10.OooO00o();
        if (OooO00o2 != null) {
            OooO00o2.OooO0oO();
        }
        e40 OooO0Oo = OooO0Oo(runnable, f40Var);
        OooO00o OooO0o0 = OooO0o0();
        e40 OooOo0 = OooOo0(OooO0o0, OooO0Oo, z);
        if (OooOo0 == null || OooO0O0(OooOo0)) {
            boolean z2 = z && OooO0o0 != null;
            if (OooO0Oo.OooO0o0.OooO0oo() != 0) {
                OooOOoo(z2);
            } else if (!z2) {
                OooOo00();
            }
        } else {
            throw new RejectedExecutionException(this.OooOO0 + " was terminated");
        }
    }

    public final int OooOO0o() {
        return (int) (this.controlState & 2097151);
    }

    public final OooO00o OooOOO() {
        while (true) {
            long j = this.parkedWorkersStack;
            OooO00o oooO00o = this.OooO0o.get((int) (2097151 & j));
            if (oooO00o == null) {
                return null;
            }
            long j2 = (CacheDataSink.MIN_RECOMMENDED_FRAGMENT_SIZE + j) & (-2097152);
            int OooOOO02 = OooOOO0(oooO00o);
            if (OooOOO02 >= 0 && OooOO0O.compareAndSet(this, j, OooOOO02 | j2)) {
                oooO00o.OooOOOO(OooOOO);
                return oooO00o;
            }
        }
    }

    public final int OooOOO0(OooO00o oooO00o) {
        Object OooO0oO = oooO00o.OooO0oO();
        while (OooO0oO != OooOOO) {
            if (OooO0oO == null) {
                return 0;
            }
            OooO00o oooO00o2 = (OooO00o) OooO0oO;
            int OooO0o = oooO00o2.OooO0o();
            if (OooO0o != 0) {
                return OooO0o;
            }
            OooO0oO = oooO00o2.OooO0oO();
        }
        return -1;
    }

    public final boolean OooOOOO(OooO00o oooO00o) {
        long j;
        long j2;
        int OooO0o;
        if (oooO00o.OooO0oO() != OooOOO) {
            return false;
        }
        do {
            j = this.parkedWorkersStack;
            int i = (int) (2097151 & j);
            j2 = (CacheDataSink.MIN_RECOMMENDED_FRAGMENT_SIZE + j) & (-2097152);
            OooO0o = oooO00o.OooO0o();
            if (c00.OooO00o()) {
                if (!(OooO0o != 0)) {
                    throw new AssertionError();
                }
            }
            oooO00o.OooOOOO(this.OooO0o.get(i));
        } while (!OooOO0O.compareAndSet(this, j, OooO0o | j2));
        return true;
    }

    public final void OooOOOo(OooO00o oooO00o, int i, int i2) {
        while (true) {
            long j = this.parkedWorkersStack;
            int i3 = (int) (2097151 & j);
            long j2 = (CacheDataSink.MIN_RECOMMENDED_FRAGMENT_SIZE + j) & (-2097152);
            if (i3 == i) {
                i3 = i2 == 0 ? OooOOO0(oooO00o) : i2;
            }
            if (i3 >= 0 && OooOO0O.compareAndSet(this, j, j2 | i3)) {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
        if (r9 != null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooOOo(long r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = com.google.android.exoplayer2.util.x30.OooOOO0
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            com.google.android.exoplayer2.util.x30$OooO00o r0 = r8.OooO0o0()
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.android.exoplayer2.util.x30$OooO00o> r3 = r8.OooO0o
            monitor-enter(r3)
            long r4 = r8.controlState     // Catch: java.lang.Throwable -> Lb5
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r3)
            if (r2 > r5) goto L5b
            r3 = 1
        L1d:
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.android.exoplayer2.util.x30$OooO00o> r4 = r8.OooO0o
            java.lang.Object r4 = r4.get(r3)
            com.google.android.exoplayer2.util.C1907tw.OooO0OO(r4)
            com.google.android.exoplayer2.util.x30$OooO00o r4 = (com.google.android.exoplayer2.util.x30.OooO00o) r4
            if (r4 == r0) goto L56
        L2a:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L37
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r9)
            goto L2a
        L37:
            com.google.android.exoplayer2.util.x30$OooO0O0 r6 = r4.OooO0o0
            boolean r7 = com.google.android.exoplayer2.util.c00.OooO00o()
            if (r7 == 0) goto L4f
            com.google.android.exoplayer2.util.x30$OooO0O0 r7 = com.google.android.exoplayer2.util.x30.OooO0O0.TERMINATED
            if (r6 != r7) goto L45
            r6 = 1
            goto L46
        L45:
            r6 = 0
        L46:
            if (r6 == 0) goto L49
            goto L4f
        L49:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L4f:
            com.google.android.exoplayer2.util.j40 r4 = r4.OooO0Oo
            com.google.android.exoplayer2.util.a40 r6 = r8.OooO0o0
            r4.OooO0oO(r6)
        L56:
            if (r3 == r5) goto L5b
            int r3 = r3 + 1
            goto L1d
        L5b:
            com.google.android.exoplayer2.util.a40 r9 = r8.OooO0o0
            r9.OooO0O0()
            com.google.android.exoplayer2.util.a40 r9 = r8.OooO0Oo
            r9.OooO0O0()
        L65:
            if (r0 == 0) goto L6e
            com.google.android.exoplayer2.util.e40 r9 = r0.OooO0o0(r2)
            if (r9 == 0) goto L6e
            goto L76
        L6e:
            com.google.android.exoplayer2.util.a40 r9 = r8.OooO0Oo
            java.lang.Object r9 = r9.OooO0Oo()
            com.google.android.exoplayer2.util.e40 r9 = (com.google.android.exoplayer2.util.e40) r9
        L76:
            if (r9 == 0) goto L79
            goto L81
        L79:
            com.google.android.exoplayer2.util.a40 r9 = r8.OooO0o0
            java.lang.Object r9 = r9.OooO0Oo()
            com.google.android.exoplayer2.util.e40 r9 = (com.google.android.exoplayer2.util.e40) r9
        L81:
            if (r9 == 0) goto L87
            r8.OooOOo0(r9)
            goto L65
        L87:
            if (r0 == 0) goto L8e
            com.google.android.exoplayer2.util.x30$OooO0O0 r9 = com.google.android.exoplayer2.util.x30.OooO0O0.TERMINATED
            r0.OooOOo(r9)
        L8e:
            boolean r9 = com.google.android.exoplayer2.util.c00.OooO00o()
            if (r9 == 0) goto Lae
            long r9 = r8.controlState
            r3 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r9 = r9 & r3
            r0 = 42
            long r9 = r9 >> r0
            int r10 = (int) r9
            int r9 = r8.OooO0oO
            if (r10 != r9) goto La5
            r1 = 1
        La5:
            if (r1 == 0) goto La8
            goto Lae
        La8:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        Lae:
            r9 = 0
            r8.parkedWorkersStack = r9
            r8.controlState = r9
            return
        Lb5:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.x30.OooOOo(long):void");
    }

    public final void OooOOo0(e40 e40Var) {
        try {
            e40Var.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                w10 OooO00o2 = x10.OooO00o();
                if (OooO00o2 == null) {
                }
            } finally {
                w10 OooO00o3 = x10.OooO00o();
                if (OooO00o3 != null) {
                    OooO00o3.OooO0OO();
                }
            }
        }
    }

    public final void OooOOoo(boolean z) {
        long addAndGet = OooOO0o.addAndGet(this, CacheDataSink.MIN_RECOMMENDED_FRAGMENT_SIZE);
        if (!z && !OooOo() && !OooOo0O(addAndGet)) {
            OooOo();
        }
    }

    public final boolean OooOo() {
        OooO00o OooOOO2;
        do {
            OooOOO2 = OooOOO();
            if (OooOOO2 == null) {
                return false;
            }
        } while (!OooO00o.OooOO0O.compareAndSet(OooOOO2, -1, 0));
        LockSupport.unpark(OooOOO2);
        return true;
    }

    public final e40 OooOo0(OooO00o oooO00o, e40 e40Var, boolean z) {
        if (oooO00o == null || oooO00o.OooO0o0 == OooO0O0.TERMINATED) {
            return e40Var;
        }
        if (e40Var.OooO0o0.OooO0oo() == 0 && oooO00o.OooO0o0 == OooO0O0.BLOCKING) {
            return e40Var;
        }
        oooO00o.OooO = true;
        return oooO00o.OooO0Oo.OooO00o(e40Var, z);
    }

    public final void OooOo00() {
        if (!OooOo() && !OooOo0o(this, 0L, 1, null)) {
            OooOo();
        }
    }

    public final boolean OooOo0O(long j) {
        if (C1550jx.OooO00o(((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21)), 0) < this.OooO0oO) {
            int OooO0OO = OooO0OO();
            if (OooO0OO == 1 && this.OooO0oO > 1) {
                OooO0OO();
            }
            if (OooO0OO > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OooOOo(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        OooOO0(this, runnable, null, false, 6, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int length = this.OooO0o.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < length; i6++) {
            OooO00o oooO00o = this.OooO0o.get(i6);
            if (oooO00o != null) {
                int OooO0o = oooO00o.OooO0Oo.OooO0o();
                int i7 = w30.OooO00o[oooO00o.OooO0o0.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    arrayList.add(String.valueOf(OooO0o) + WebvttCueParser.TAG_BOLD);
                } else if (i7 == 3) {
                    i++;
                    arrayList.add(String.valueOf(OooO0o) + "c");
                } else if (i7 == 4) {
                    i4++;
                    if (OooO0o > 0) {
                        arrayList.add(String.valueOf(OooO0o) + "d");
                    }
                } else if (i7 == 5) {
                    i5++;
                }
            }
        }
        long j = this.controlState;
        return this.OooOO0 + '@' + d00.OooO0O0(this) + "[Pool Size {core = " + this.OooO0oO + ", max = " + this.OooO0oo + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.OooO0Oo.OooO0OO() + ", global blocking queue size = " + this.OooO0o0.OooO0OO() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((4398044413952L & j) >> 21)) + ", CPUs acquired = " + (this.OooO0oO - ((int) ((9223367638808264704L & j) >> 42))) + "}]";
    }

    /* loaded from: classes5.dex */
    public final class OooO00o extends Thread {
        public static final AtomicIntegerFieldUpdater OooOO0O = AtomicIntegerFieldUpdater.newUpdater(OooO00o.class, "workerCtl");
        public boolean OooO;
        public final j40 OooO0Oo;
        public long OooO0o;
        public OooO0O0 OooO0o0;
        public long OooO0oO;
        public int OooO0oo;
        public volatile int indexInArray;
        public volatile Object nextParkedWorker;
        public volatile int workerCtl;

        public OooO00o() {
            setDaemon(true);
            this.OooO0Oo = new j40();
            this.OooO0o0 = OooO0O0.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = x30.OooOOO;
            this.OooO0oo = AbstractC1302cx.OooO0o0.OooO0OO();
        }

        public final boolean OooO() {
            return this.nextParkedWorker != x30.OooOOO;
        }

        public final void OooO00o(int i) {
            if (i != 0) {
                x30.OooOO0o.addAndGet(x30.this, -2097152L);
                OooO0O0 oooO0O0 = this.OooO0o0;
                if (oooO0O0 != OooO0O0.TERMINATED) {
                    if (c00.OooO00o()) {
                        if (!(oooO0O0 == OooO0O0.BLOCKING)) {
                            throw new AssertionError();
                        }
                    }
                    this.OooO0o0 = OooO0O0.DORMANT;
                }
            }
        }

        public final void OooO0O0(int i) {
            if (i != 0 && OooOOo(OooO0O0.BLOCKING)) {
                x30.this.OooOo00();
            }
        }

        public final void OooO0OO(e40 e40Var) {
            int OooO0oo = e40Var.OooO0o0.OooO0oo();
            OooO0oo(OooO0oo);
            OooO0O0(OooO0oo);
            x30.this.OooOOo0(e40Var);
            OooO00o(OooO0oo);
        }

        public final e40 OooO0Oo(boolean z) {
            e40 OooOO0o;
            e40 OooOO0o2;
            if (z) {
                boolean z2 = OooOO0(x30.this.OooO0oO * 2) == 0;
                if (z2 && (OooOO0o2 = OooOO0o()) != null) {
                    return OooOO0o2;
                }
                e40 OooO0oo = this.OooO0Oo.OooO0oo();
                if (OooO0oo != null) {
                    return OooO0oo;
                }
                if (!z2 && (OooOO0o = OooOO0o()) != null) {
                    return OooOO0o;
                }
            } else {
                e40 OooOO0o3 = OooOO0o();
                if (OooOO0o3 != null) {
                    return OooOO0o3;
                }
            }
            return OooOOoo(false);
        }

        public final int OooO0o() {
            return this.indexInArray;
        }

        public final e40 OooO0o0(boolean z) {
            e40 e40Var;
            if (OooOOOo()) {
                return OooO0Oo(z);
            }
            if (z) {
                e40Var = this.OooO0Oo.OooO0oo();
                if (e40Var == null) {
                    e40Var = x30.this.OooO0o0.OooO0Oo();
                }
            } else {
                e40Var = x30.this.OooO0o0.OooO0Oo();
            }
            return e40Var != null ? e40Var : OooOOoo(true);
        }

        public final Object OooO0oO() {
            return this.nextParkedWorker;
        }

        public final void OooO0oo(int i) {
            this.OooO0o = 0L;
            if (this.OooO0o0 == OooO0O0.PARKING) {
                if (c00.OooO00o()) {
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    if (!z) {
                        throw new AssertionError();
                    }
                }
                this.OooO0o0 = OooO0O0.BLOCKING;
            }
        }

        public final int OooOO0(int i) {
            int i2 = this.OooO0oo;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.OooO0oo = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final void OooOO0O() {
            if (this.OooO0o == 0) {
                this.OooO0o = System.nanoTime() + x30.this.OooO;
            }
            LockSupport.parkNanos(x30.this.OooO);
            if (System.nanoTime() - this.OooO0o >= 0) {
                this.OooO0o = 0L;
                OooOo00();
            }
        }

        public final e40 OooOO0o() {
            if (OooOO0(2) == 0) {
                e40 OooO0Oo = x30.this.OooO0Oo.OooO0Oo();
                return OooO0Oo != null ? OooO0Oo : x30.this.OooO0o0.OooO0Oo();
            }
            e40 OooO0Oo2 = x30.this.OooO0o0.OooO0Oo();
            return OooO0Oo2 != null ? OooO0Oo2 : x30.this.OooO0Oo.OooO0Oo();
        }

        public final void OooOOO(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(x30.this.OooOO0);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void OooOOO0() {
            loop0: while (true) {
                boolean z = false;
                while (!x30.this.isTerminated() && this.OooO0o0 != OooO0O0.TERMINATED) {
                    e40 OooO0o0 = OooO0o0(this.OooO);
                    if (OooO0o0 != null) {
                        this.OooO0oO = 0L;
                        OooO0OO(OooO0o0);
                    } else {
                        this.OooO = false;
                        if (this.OooO0oO == 0) {
                            OooOOo0();
                        } else if (!z) {
                            z = true;
                        } else {
                            OooOOo(OooO0O0.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.OooO0oO);
                            this.OooO0oO = 0L;
                        }
                    }
                }
            }
            OooOOo(OooO0O0.TERMINATED);
        }

        public final void OooOOOO(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean OooOOOo() {
            boolean z;
            if (this.OooO0o0 != OooO0O0.CPU_ACQUIRED) {
                x30 x30Var = x30.this;
                while (true) {
                    long j = x30Var.controlState;
                    if (((int) ((9223367638808264704L & j) >> 42)) != 0) {
                        if (x30.OooOO0o.compareAndSet(x30Var, j, j - 4398046511104L)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    return false;
                }
                this.OooO0o0 = OooO0O0.CPU_ACQUIRED;
            }
            return true;
        }

        public final boolean OooOOo(OooO0O0 oooO0O0) {
            OooO0O0 oooO0O02 = this.OooO0o0;
            boolean z = oooO0O02 == OooO0O0.CPU_ACQUIRED;
            if (z) {
                x30.OooOO0o.addAndGet(x30.this, 4398046511104L);
            }
            if (oooO0O02 != oooO0O0) {
                this.OooO0o0 = oooO0O0;
            }
            return z;
        }

        public final void OooOOo0() {
            if (!OooO()) {
                x30.this.OooOOOO(this);
                return;
            }
            if (c00.OooO00o()) {
                if (!(this.OooO0Oo.OooO0o() == 0)) {
                    throw new AssertionError();
                }
            }
            this.workerCtl = -1;
            while (OooO() && !x30.this.isTerminated() && this.OooO0o0 != OooO0O0.TERMINATED) {
                OooOOo(OooO0O0.PARKING);
                Thread.interrupted();
                OooOO0O();
            }
        }

        public final e40 OooOOoo(boolean z) {
            long j;
            if (c00.OooO00o()) {
                if (!(this.OooO0Oo.OooO0o() == 0)) {
                    throw new AssertionError();
                }
            }
            int OooOO0o = x30.this.OooOO0o();
            if (OooOO0o < 2) {
                return null;
            }
            int OooOO0 = OooOO0(OooOO0o);
            long j2 = Long.MAX_VALUE;
            for (int i = 0; i < OooOO0o; i++) {
                OooOO0++;
                if (OooOO0 > OooOO0o) {
                    OooOO0 = 1;
                }
                OooO00o oooO00o = x30.this.OooO0o.get(OooOO0);
                if (!(oooO00o == null || oooO00o == this)) {
                    if (c00.OooO00o()) {
                        if (!(this.OooO0Oo.OooO0o() == 0)) {
                            throw new AssertionError();
                        }
                    }
                    if (z) {
                        j = this.OooO0Oo.OooOO0O(oooO00o.OooO0Oo);
                    } else {
                        j = this.OooO0Oo.OooOO0o(oooO00o.OooO0Oo);
                    }
                    if (j == -1) {
                        return this.OooO0Oo.OooO0oo();
                    }
                    if (j > 0) {
                        j2 = Math.min(j2, j);
                    }
                }
            }
            if (j2 == Long.MAX_VALUE) {
                j2 = 0;
            }
            this.OooO0oO = j2;
            return null;
        }

        public final void OooOo00() {
            synchronized (x30.this.OooO0o) {
                if (!x30.this.isTerminated()) {
                    if (x30.this.OooOO0o() > x30.this.OooO0oO) {
                        if (OooOO0O.compareAndSet(this, -1, 1)) {
                            int i = this.indexInArray;
                            OooOOO(0);
                            x30.this.OooOOOo(this, i, 0);
                            int andDecrement = (int) (x30.OooOO0o.getAndDecrement(x30.this) & 2097151);
                            if (andDecrement != i) {
                                OooO00o oooO00o = x30.this.OooO0o.get(andDecrement);
                                C1907tw.OooO0OO(oooO00o);
                                OooO00o oooO00o2 = oooO00o;
                                x30.this.OooO0o.set(i, oooO00o2);
                                oooO00o2.OooOOO(i);
                                x30.this.OooOOOo(oooO00o2, andDecrement, i);
                            }
                            x30.this.OooO0o.set(andDecrement, null);
                            C2122zs zsVar = C2122zs.OooO00o;
                            this.OooO0o0 = OooO0O0.TERMINATED;
                        }
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            OooOOO0();
        }

        public OooO00o(x30 x30Var, int i) {
            this();
            OooOOO(i);
        }
    }
}
