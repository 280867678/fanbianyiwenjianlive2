package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public class c30 {
    public volatile Object _next = this;
    public volatile Object _prev = this;
    public volatile Object _removedRef = null;
    public static final AtomicReferenceFieldUpdater OooO0Oo = AtomicReferenceFieldUpdater.newUpdater(c30.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater OooO0o0 = AtomicReferenceFieldUpdater.newUpdater(c30.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater OooO0o = AtomicReferenceFieldUpdater.newUpdater(c30.class, Object.class, "_removedRef");

    /* loaded from: classes5.dex */
    public static abstract class OooO00o extends t20<c30> {
        public c30 OooO0O0;
        public final c30 OooO0OO;

        public OooO00o(c30 c30Var) {
            this.OooO0OO = c30Var;
        }

        /* renamed from: OooO0oo */
        public void OooO0Oo(c30 c30Var, Object obj) {
            boolean z = obj == null;
            c30 c30Var2 = z ? this.OooO0OO : this.OooO0O0;
            if (c30Var2 != null && c30.OooO0Oo.compareAndSet(c30Var, this, c30Var2) && z) {
                c30 c30Var3 = this.OooO0OO;
                c30 c30Var4 = this.OooO0O0;
                C1907tw.OooO0OO(c30Var4);
                c30Var3.OooO(c30Var4);
            }
        }
    }

    public final void OooO(c30 c30Var) {
        c30 c30Var2;
        do {
            c30Var2 = (c30) c30Var._prev;
            if (OooOO0() != c30Var) {
                return;
            }
        } while (!OooO0o0.compareAndSet(c30Var, c30Var2, this));
        if (OooOOO0()) {
            c30Var.OooO0oO(null);
        }
    }

    public final boolean OooO0o(c30 c30Var) {
        OooO0o0.lazySet(c30Var, this);
        OooO0Oo.lazySet(c30Var, this);
        while (OooOO0() == this) {
            if (OooO0Oo.compareAndSet(this, this, c30Var)) {
                c30Var.OooO(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (com.google.android.exoplayer2.util.c30.OooO0Oo.compareAndSet(r3, r2, ((com.google.android.exoplayer2.util.j30) r4).OooO00o) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.exoplayer2.util.c30 OooO0oO(com.google.android.exoplayer2.util.i30 r7) {
        /*
            r6 = this;
        L0:
            java.lang.Object r0 = r6._prev
            com.google.android.exoplayer2.util.c30 r0 = (com.google.android.exoplayer2.util.c30) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            if (r4 != r6) goto L18
            if (r0 != r2) goto Le
            return r2
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = com.google.android.exoplayer2.util.c30.OooO0o0
            boolean r0 = r1.compareAndSet(r6, r0, r2)
            if (r0 != 0) goto L17
            goto L0
        L17:
            return r2
        L18:
            boolean r5 = r6.OooOOO0()
            if (r5 == 0) goto L1f
            return r1
        L1f:
            if (r4 != r7) goto L22
            return r2
        L22:
            boolean r5 = r4 instanceof com.google.android.exoplayer2.util.i30
            if (r5 == 0) goto L38
            if (r7 == 0) goto L32
            r0 = r4
            com.google.android.exoplayer2.util.i30 r0 = (com.google.android.exoplayer2.util.i30) r0
            boolean r0 = r7.OooO0O0(r0)
            if (r0 == 0) goto L32
            return r1
        L32:
            com.google.android.exoplayer2.util.i30 r4 = (com.google.android.exoplayer2.util.i30) r4
            r4.OooO0OO(r2)
            goto L0
        L38:
            boolean r5 = r4 instanceof com.google.android.exoplayer2.util.j30
            if (r5 == 0) goto L52
            if (r3 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = com.google.android.exoplayer2.util.c30.OooO0Oo
            com.google.android.exoplayer2.util.j30 r4 = (com.google.android.exoplayer2.util.j30) r4
            com.google.android.exoplayer2.util.c30 r4 = r4.OooO00o
            boolean r2 = r5.compareAndSet(r3, r2, r4)
            if (r2 != 0) goto L4b
            goto L0
        L4b:
            r2 = r3
            goto L6
        L4d:
            java.lang.Object r2 = r2._prev
            com.google.android.exoplayer2.util.c30 r2 = (com.google.android.exoplayer2.util.c30) r2
            goto L7
        L52:
            if (r4 == 0) goto L59
            com.google.android.exoplayer2.util.c30 r4 = (com.google.android.exoplayer2.util.c30) r4
            r3 = r2
            r2 = r4
            goto L7
        L59:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
        */
        //  java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.c30.OooO0oO(com.google.android.exoplayer2.util.i30):com.google.android.exoplayer2.util.c30");
    }

    public final c30 OooO0oo(c30 c30Var) {
        while (c30Var.OooOOO0()) {
            c30Var = (c30) c30Var._prev;
        }
        return c30Var;
    }

    public final Object OooOO0() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof i30)) {
                return obj;
            }
            ((i30) obj).OooO0OO(this);
        }
    }

    public final c30 OooOO0O() {
        return b30.OooO0O0(OooOO0());
    }

    public final c30 OooOO0o() {
        c30 OooO0oO = OooO0oO(null);
        return OooO0oO != null ? OooO0oO : OooO0oo((c30) this._prev);
    }

    public boolean OooOOO() {
        return OooOOOO() == null;
    }

    public boolean OooOOO0() {
        return OooOO0() instanceof j30;
    }

    public final c30 OooOOOO() {
        Object OooOO0;
        c30 c30Var;
        do {
            OooOO0 = OooOO0();
            if (OooOO0 instanceof j30) {
                return ((j30) OooOO0).OooO00o;
            }
            if (OooOO0 == this) {
                return (c30) OooOO0;
            }
            if (OooOO0 != null) {
                c30Var = (c30) OooOO0;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!OooO0Oo.compareAndSet(this, OooOO0, c30Var.OooOOOo()));
        c30Var.OooO0oO(null);
        return null;
    }

    public final j30 OooOOOo() {
        j30 j30Var = (j30) this._removedRef;
        if (j30Var != null) {
            return j30Var;
        }
        j30 j30Var2 = new j30(this);
        OooO0o.lazySet(this, j30Var2);
        return j30Var2;
    }

    public final int OooOOo0(c30 c30Var, c30 c30Var2, OooO00o oooO00o) {
        OooO0o0.lazySet(c30Var, this);
        OooO0Oo.lazySet(c30Var, c30Var2);
        oooO00o.OooO0O0 = c30Var2;
        if (!OooO0Oo.compareAndSet(this, c30Var2, oooO00o)) {
            return 0;
        }
        return oooO00o.OooO0OO(this) == null ? 1 : 2;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }
}
