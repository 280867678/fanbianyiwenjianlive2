package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public final class e30<E> {
    public final int OooO00o;
    public AtomicReferenceArray OooO0O0;
    public final int OooO0OO;
    public final boolean OooO0Oo;
    public volatile Object _next = null;
    public volatile long _state = 0;
    public static final OooO00o OooO0oo = new OooO00o(null);
    public static final m30 OooO0oO = new m30("REMOVE_FROZEN");
    public static final AtomicReferenceFieldUpdater OooO0o0 = AtomicReferenceFieldUpdater.newUpdater(e30.class, Object.class, "_next");
    public static final AtomicLongFieldUpdater OooO0o = AtomicLongFieldUpdater.newUpdater(e30.class, "_state");

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final int OooO00o(long j) {
            return (j & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long OooO0O0(long j, int i) {
            return OooO0Oo(j, 1073741823L) | (i << 0);
        }

        public final long OooO0OO(long j, int i) {
            return OooO0Oo(j, 1152921503533105152L) | (i << 30);
        }

        public final long OooO0Oo(long j, long j2) {
            return j & (~j2);
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 {
        public final int OooO00o;

        public OooO0O0(int i) {
            this.OooO00o = i;
        }
    }

    public e30(int i, boolean z) {
        this.OooO0OO = i;
        this.OooO0Oo = z;
        boolean z2 = true;
        this.OooO00o = i - 1;
        this.OooO0O0 = new AtomicReferenceArray(this.OooO0OO);
        if (this.OooO00o <= 1073741823) {
            if (!((this.OooO0OO & this.OooO00o) != 0 ? false : z2)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final e30<E> OooO() {
        return OooO0OO(OooO0oo());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int OooO00o(E r13) {
        /*
            r12 = this;
        L0:
            long r2 = r12._state
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 == 0) goto L12
            com.google.android.exoplayer2.util.e30$OooO00o r13 = com.google.android.exoplayer2.util.e30.OooO0oo
            int r13 = r13.OooO00o(r2)
            return r13
        L12:
            r0 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r0 = r0 & r2
            r8 = 0
            long r0 = r0 >> r8
            int r1 = (int) r0
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r0 = 30
            long r4 = r4 >> r0
            int r9 = (int) r4
            int r10 = r12.OooO00o
            int r0 = r9 + 2
            r0 = r0 & r10
            r4 = r1 & r10
            r5 = 1
            if (r0 != r4) goto L2e
            return r5
        L2e:
            boolean r0 = r12.OooO0Oo
            r4 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 != 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.OooO0O0
            r11 = r9 & r10
            java.lang.Object r0 = r0.get(r11)
            if (r0 == 0) goto L4d
            int r0 = r12.OooO0OO
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 < r2) goto L4c
            int r9 = r9 - r1
            r1 = r9 & r4
            int r0 = r0 >> 1
            if (r1 <= r0) goto L0
        L4c:
            return r5
        L4d:
            int r0 = r9 + 1
            r0 = r0 & r4
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = com.google.android.exoplayer2.util.e30.OooO0o
            com.google.android.exoplayer2.util.e30$OooO00o r4 = com.google.android.exoplayer2.util.e30.OooO0oo
            long r4 = r4.OooO0OO(r2, r0)
            r0 = r1
            r1 = r12
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.OooO0O0
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L68:
            long r1 = r0._state
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L72
            goto L7d
        L72:
            com.google.android.exoplayer2.util.e30 r0 = r0.OooO()
            com.google.android.exoplayer2.util.e30 r0 = r0.OooO0o0(r9, r13)
            if (r0 == 0) goto L7d
            goto L68
        L7d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.e30.OooO00o(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e30<E> OooO0O0(long j) {
        e30<E> e30Var = new e30<>(this.OooO0OO * 2, this.OooO0Oo);
        int i = (int) ((1073741823 & j) >> 0);
        int i2 = (int) ((1152921503533105152L & j) >> 30);
        while (true) {
            int i3 = this.OooO00o;
            if ((i & i3) != (i2 & i3)) {
                Object obj = this.OooO0O0.get(i3 & i);
                if (obj == null) {
                    obj = new OooO0O0(i);
                }
                e30Var.OooO0O0.set(e30Var.OooO00o & i, obj);
                i++;
            } else {
                e30Var._state = OooO0oo.OooO0Oo(j, 1152921504606846976L);
                return e30Var;
            }
        }
    }

    public final e30<E> OooO0OO(long j) {
        while (true) {
            e30<E> e30Var = (e30) this._next;
            if (e30Var != null) {
                return e30Var;
            }
            OooO0o0.compareAndSet(this, null, OooO0O0(j));
        }
    }

    public final boolean OooO0Oo() {
        long j;
        do {
            j = this._state;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!OooO0o.compareAndSet(this, j, j | 2305843009213693952L));
        return true;
    }

    public final int OooO0o() {
        long j = this._state;
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j) >> 0)));
    }

    public final e30<E> OooO0o0(int i, E e) {
        Object obj = this.OooO0O0.get(this.OooO00o & i);
        if (!(obj instanceof OooO0O0) || ((OooO0O0) obj).OooO00o != i) {
            return null;
        }
        this.OooO0O0.set(i & this.OooO00o, e);
        return this;
    }

    public final boolean OooO0oO() {
        long j = this._state;
        return ((int) ((1073741823 & j) >> 0)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final long OooO0oo() {
        long j;
        long j2;
        do {
            j = this._state;
            if ((j & 1152921504606846976L) != 0) {
                return j;
            }
            j2 = j | 1152921504606846976L;
        } while (!OooO0o.compareAndSet(this, j, j2));
        return j2;
    }

    public final Object OooOO0() {
        while (true) {
            long j = this._state;
            if ((1152921504606846976L & j) != 0) {
                return OooO0oO;
            }
            int i = (int) ((1073741823 & j) >> 0);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.OooO00o;
            if ((i2 & i3) == (i & i3)) {
                return null;
            }
            Object obj = this.OooO0O0.get(i3 & i);
            if (obj == null) {
                if (this.OooO0Oo) {
                    return null;
                }
            } else if (obj instanceof OooO0O0) {
                return null;
            } else {
                int i4 = (i + 1) & 1073741823;
                if (OooO0o.compareAndSet(this, j, OooO0oo.OooO0O0(j, i4))) {
                    this.OooO0O0.set(this.OooO00o & i, null);
                    return obj;
                } else if (this.OooO0Oo) {
                    e30<E> e30Var = this;
                    do {
                        e30Var = e30Var.OooOO0O(i, i4);
                    } while (e30Var != null);
                    return obj;
                }
            }
        }
    }

    public final e30<E> OooOO0O(int i, int i2) {
        long j;
        int i3;
        do {
            j = this._state;
            boolean z = false;
            i3 = (int) ((1073741823 & j) >> 0);
            if (c00.OooO00o()) {
                if (i3 == i) {
                    z = true;
                }
                if (!z) {
                    throw new AssertionError();
                }
            }
            if ((1152921504606846976L & j) != 0) {
                return OooO();
            }
        } while (!OooO0o.compareAndSet(this, j, OooO0oo.OooO0O0(j, i2)));
        this.OooO0O0.set(this.OooO00o & i3, null);
        return null;
    }
}
