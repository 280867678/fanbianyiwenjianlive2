package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public final class j40 {
    public static final AtomicReferenceFieldUpdater OooO0O0 = AtomicReferenceFieldUpdater.newUpdater(j40.class, Object.class, "lastScheduledTask");
    public static final AtomicIntegerFieldUpdater OooO0OO = AtomicIntegerFieldUpdater.newUpdater(j40.class, "producerIndex");
    public static final AtomicIntegerFieldUpdater OooO0Oo = AtomicIntegerFieldUpdater.newUpdater(j40.class, "consumerIndex");
    public static final AtomicIntegerFieldUpdater OooO0o0 = AtomicIntegerFieldUpdater.newUpdater(j40.class, "blockingTasksInBuffer");
    public final AtomicReferenceArray<e40> OooO00o = new AtomicReferenceArray<>(128);
    public volatile Object lastScheduledTask = null;
    public volatile int producerIndex = 0;
    public volatile int consumerIndex = 0;
    public volatile int blockingTasksInBuffer = 0;

    public static /* synthetic */ e40 OooO0O0(j40 j40Var, e40 e40Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return j40Var.OooO00o(e40Var, z);
    }

    public final e40 OooO() {
        e40 andSet;
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & 127;
            if (OooO0Oo.compareAndSet(this, i, i + 1) && (andSet = this.OooO00o.getAndSet(i2, null)) != null) {
                OooO0Oo(andSet);
                return andSet;
            }
        }
    }

    public final e40 OooO00o(e40 e40Var, boolean z) {
        if (z) {
            return OooO0OO(e40Var);
        }
        e40 e40Var2 = (e40) OooO0O0.getAndSet(this, e40Var);
        if (e40Var2 != null) {
            return OooO0OO(e40Var2);
        }
        return null;
    }

    public final e40 OooO0OO(e40 e40Var) {
        boolean z = true;
        if (e40Var.OooO0o0.OooO0oo() != 1) {
            z = false;
        }
        if (z) {
            OooO0o0.incrementAndGet(this);
        }
        if (OooO0o0() == 127) {
            return e40Var;
        }
        int i = this.producerIndex & 127;
        while (this.OooO00o.get(i) != null) {
            Thread.yield();
        }
        this.OooO00o.lazySet(i, e40Var);
        OooO0OO.incrementAndGet(this);
        return null;
    }

    public final void OooO0Oo(e40 e40Var) {
        if (e40Var != null) {
            boolean z = false;
            if (e40Var.OooO0o0.OooO0oo() == 1) {
                int decrementAndGet = OooO0o0.decrementAndGet(this);
                if (c00.OooO00o()) {
                    if (decrementAndGet >= 0) {
                        z = true;
                    }
                    if (!z) {
                        throw new AssertionError();
                    }
                }
            }
        }
    }

    public final int OooO0o() {
        return this.lastScheduledTask != null ? OooO0o0() + 1 : OooO0o0();
    }

    public final int OooO0o0() {
        return this.producerIndex - this.consumerIndex;
    }

    public final void OooO0oO(a40 a40Var) {
        e40 e40Var = (e40) OooO0O0.getAndSet(this, null);
        if (e40Var != null) {
            a40Var.OooO00o(e40Var);
        }
        do {
        } while (OooOO0(a40Var));
    }

    public final e40 OooO0oo() {
        e40 e40Var = (e40) OooO0O0.getAndSet(this, null);
        return e40Var != null ? e40Var : OooO();
    }

    public final boolean OooOO0(a40 a40Var) {
        e40 OooO = OooO();
        if (OooO == null) {
            return false;
        }
        a40Var.OooO00o(OooO);
        return true;
    }

    public final long OooOO0O(j40 j40Var) {
        if (c00.OooO00o()) {
            if (!(OooO0o0() == 0)) {
                throw new AssertionError();
            }
        }
        int i = j40Var.producerIndex;
        AtomicReferenceArray<e40> atomicReferenceArray = j40Var.OooO00o;
        for (int i2 = j40Var.consumerIndex; i2 != i; i2++) {
            int i3 = i2 & 127;
            if (j40Var.blockingTasksInBuffer == 0) {
                break;
            }
            e40 e40Var = atomicReferenceArray.get(i3);
            if (e40Var != null) {
                if ((e40Var.OooO0o0.OooO0oo() == 1) && atomicReferenceArray.compareAndSet(i3, e40Var, null)) {
                    OooO0o0.decrementAndGet(j40Var);
                    OooO0O0(this, e40Var, false, 2, null);
                    return -1L;
                }
            }
        }
        return OooOOO0(j40Var, true);
    }

    public final long OooOO0o(j40 j40Var) {
        boolean z = true;
        if (c00.OooO00o()) {
            if (!(OooO0o0() == 0)) {
                throw new AssertionError();
            }
        }
        e40 OooO = j40Var.OooO();
        if (OooO == null) {
            return OooOOO0(j40Var, false);
        }
        e40 OooO0O02 = OooO0O0(this, OooO, false, 2, null);
        if (!c00.OooO00o()) {
            return -1L;
        }
        if (OooO0O02 != null) {
            z = false;
        }
        if (z) {
            return -1L;
        }
        throw new AssertionError();
    }

    public final long OooOOO0(j40 j40Var, boolean z) {
        e40 e40Var;
        do {
            e40Var = (e40) j40Var.lastScheduledTask;
            if (e40Var == null) {
                return -2L;
            }
            if (z) {
                boolean z2 = true;
                if (e40Var.OooO0o0.OooO0oo() != 1) {
                    z2 = false;
                }
                if (!z2) {
                    return -2L;
                }
            }
            long OooO00o = h40.OooO0o0.OooO00o() - e40Var.OooO0Oo;
            long j = h40.OooO00o;
            if (OooO00o < j) {
                return j - OooO00o;
            }
        } while (!OooO0O0.compareAndSet(j40Var, e40Var, null));
        OooO0O0(this, e40Var, false, 2, null);
        return -1L;
    }
}
