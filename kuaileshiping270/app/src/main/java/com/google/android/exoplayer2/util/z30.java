package com.google.android.exoplayer2.util;

import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes5.dex */
public class z30 extends v00 {
    public x30 OooO0Oo;
    public final int OooO0o;
    public final int OooO0o0;
    public final long OooO0oO;
    public final String OooO0oo;

    public z30(int i, int i2, long j, String str) {
        this.OooO0o0 = i;
        this.OooO0o = i2;
        this.OooO0oO = j;
        this.OooO0oo = str;
        this.OooO0Oo = OooOOOo();
    }

    public final x30 OooOOOo() {
        return new x30(this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo);
    }

    public final void OooOOo0(Runnable runnable, f40 f40Var, boolean z) {
        try {
            this.OooO0Oo.OooO0oo(runnable, f40Var, z);
        } catch (RejectedExecutionException unused) {
            e00.OooOO0.OooOooo(this.OooO0Oo.OooO0Oo(runnable, f40Var));
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        try {
            x30.OooOO0(this.OooO0Oo, runnable, null, false, 6, null);
        } catch (RejectedExecutionException unused) {
            e00.OooOO0.dispatch(kuVar, runnable);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatchYield(AbstractC1582ku kuVar, Runnable runnable) {
        try {
            x30.OooOO0(this.OooO0Oo, runnable, null, true, 2, null);
        } catch (RejectedExecutionException unused) {
            e00.OooOO0.dispatchYield(kuVar, runnable);
        }
    }

    public /* synthetic */ z30(int i, int i2, String str, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? h40.OooO0O0 : i, (i3 & 2) != 0 ? h40.OooO0OO : i2, (i3 & 4) != 0 ? "DefaultDispatcher" : str);
    }

    public z30(int i, int i2, String str) {
        this(i, i2, h40.OooO0Oo, str);
    }
}
