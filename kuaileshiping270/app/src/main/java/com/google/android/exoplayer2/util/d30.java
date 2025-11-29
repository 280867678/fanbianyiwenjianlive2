package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public class d30<E> {
    public static final AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(d30.class, Object.class, "_cur");
    public volatile Object _cur;

    public d30(boolean z) {
        this._cur = new e30(8, z);
    }

    public final boolean OooO00o(E e) {
        while (true) {
            e30 e30Var = (e30) this._cur;
            int OooO00o2 = e30Var.OooO00o(e);
            if (OooO00o2 == 0) {
                return true;
            }
            if (OooO00o2 == 1) {
                OooO00o.compareAndSet(this, e30Var, e30Var.OooO());
            } else if (OooO00o2 == 2) {
                return false;
            }
        }
    }

    public final void OooO0O0() {
        while (true) {
            e30 e30Var = (e30) this._cur;
            if (!e30Var.OooO0Oo()) {
                OooO00o.compareAndSet(this, e30Var, e30Var.OooO());
            } else {
                return;
            }
        }
    }

    public final int OooO0OO() {
        return ((e30) this._cur).OooO0o();
    }

    public final E OooO0Oo() {
        while (true) {
            e30 e30Var = (e30) this._cur;
            E e = (E) e30Var.OooOO0();
            if (e != e30.OooO0oO) {
                return e;
            }
            OooO00o.compareAndSet(this, e30Var, e30Var.OooO());
        }
    }
}
