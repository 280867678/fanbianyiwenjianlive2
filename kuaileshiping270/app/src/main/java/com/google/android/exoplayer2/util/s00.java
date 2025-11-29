package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r00;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes5.dex */
public abstract class s00 extends q00 {
    public final void OooOoO(long j, r00.OooO0O0 oooO0O0) {
        if (c00.OooO00o()) {
            if (!(this != e00.OooOO0)) {
                throw new AssertionError();
            }
        }
        e00.OooOO0.Oooo0o0(j, oooO0O0);
    }

    public abstract Thread OooOoO0();

    public final void OooOoOO() {
        Thread OooOoO0 = OooOoO0();
        if (Thread.currentThread() != OooOoO0) {
            w10 OooO00o = x10.OooO00o();
            if (OooO00o != null) {
                OooO00o.OooO0Oo(OooOoO0);
            } else {
                LockSupport.unpark(OooOoO0);
            }
        }
    }
}
