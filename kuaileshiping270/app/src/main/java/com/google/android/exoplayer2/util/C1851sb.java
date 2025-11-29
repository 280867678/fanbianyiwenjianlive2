package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1961vd;
import java.util.Timer;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.exoplayer2.util.sb */
/* loaded from: classes6.dex */
public final class C1851sb extends C1209ad {
    public Executor OooOO0;

    static {
        new Timer("ExecutorQueue Global Timer", true);
    }

    public C1851sb(Executor executor, String str) {
        super(str);
        this.OooOO0 = executor;
    }

    @Override // com.google.android.exoplayer2.util.C1818re
    public final synchronized boolean OooOOOO(AbstractC1961vd.OooO0O0 oooO0O0) {
        try {
            if (oooO0O0.OooO00o()) {
                oooO0O0.run();
            } else {
                this.OooOO0.execute(oooO0O0);
            }
        } catch (Exception unused) {
            return false;
        }
        return true;
    }
}
