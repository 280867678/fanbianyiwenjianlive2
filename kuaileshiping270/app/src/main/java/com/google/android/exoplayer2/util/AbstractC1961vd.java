package com.google.android.exoplayer2.util;

import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: com.google.android.exoplayer2.util.vd */
/* loaded from: classes6.dex */
public abstract class AbstractC1961vd {
    public static Runnable OooO0oO = new OooO00o();
    public final AbstractC1961vd OooO0Oo;
    public final boolean OooO0o;
    public final boolean OooO0o0;

    /* renamed from: com.google.android.exoplayer2.util.vd$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.vd$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends FutureTask<Void> {
        public final AbstractC1961vd OooO0Oo;
        public int OooO0o;
        public TimerTask OooO0o0;

        public OooO0O0(AbstractC1961vd vdVar, AbstractC1961vd vdVar2, Runnable runnable) {
            super(runnable, null);
            this.OooO0Oo = vdVar2;
            if (runnable == AbstractC1961vd.OooO0oO) {
                this.OooO0o = 0;
            } else {
                this.OooO0o = 1;
            }
        }

        public final synchronized boolean OooO00o() {
            return this.OooO0o == 0;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
        public synchronized boolean cancel(boolean z) {
            super.cancel(z);
            if (this.OooO0o0 != null) {
                this.OooO0o0.cancel();
            }
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public synchronized void run() {
            if (this.OooO0o == 1) {
                this.OooO0o = 2;
                if (!this.OooO0Oo.OooOOO(this)) {
                    this.OooO0Oo.OooOOO0(this);
                }
                this.OooO0o = 1;
                return;
            }
            super.run();
        }
    }

    public AbstractC1961vd(String str, AbstractC1961vd vdVar, boolean z) {
        this(str, vdVar, z, vdVar == null ? false : vdVar.OooO0o);
    }

    public abstract void OooO(Runnable runnable);

    public void OooOO0(Runnable runnable) {
    }

    public abstract Future<Void> OooOO0O(Runnable runnable);

    public abstract void OooOO0o(Runnable runnable) throws CancellationException;

    public abstract boolean OooOOO(Runnable runnable);

    public final boolean OooOOO0(Runnable runnable) {
        for (AbstractC1961vd vdVar = this.OooO0Oo; vdVar != null; vdVar = vdVar.OooO0Oo) {
            if (vdVar.OooOOO(runnable)) {
                return true;
            }
        }
        runnable.run();
        return true;
    }

    public AbstractC1961vd(String str, AbstractC1961vd vdVar, boolean z, boolean z2) {
        this.OooO0Oo = vdVar;
        this.OooO0o0 = z;
        this.OooO0o = z2;
    }
}
