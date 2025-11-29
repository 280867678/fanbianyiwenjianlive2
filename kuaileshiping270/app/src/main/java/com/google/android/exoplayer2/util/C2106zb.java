package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.AbstractC1961vd;
import java.util.concurrent.Future;

/* renamed from: com.google.android.exoplayer2.util.zb */
/* loaded from: classes6.dex */
public class C2106zb extends C1818re {
    public static final ThreadLocal<C2106zb> OooOO0O = new ThreadLocal<>();
    public Thread OooOO0;

    public C2106zb(String str, AbstractC1961vd vdVar) {
        super(str, vdVar, false);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1961vd
    public void OooOO0(Runnable runnable) {
        if (Thread.currentThread() == this.OooOO0) {
            runnable.run();
        }
    }

    @Override // com.google.android.exoplayer2.util.C1818re, com.google.android.exoplayer2.util.AbstractC1961vd
    public Future<Void> OooOO0O(Runnable runnable) {
        return super.OooOO0O(runnable);
    }

    @Override // com.google.android.exoplayer2.util.C1818re, com.google.android.exoplayer2.util.AbstractC1961vd
    public void OooOO0o(Runnable runnable) {
        synchronized (this) {
            if (this.OooOO0 == Thread.currentThread()) {
                if (!(runnable instanceof AbstractC1961vd.OooO0O0)) {
                    runnable.run();
                } else if (this.OooO0Oo != null) {
                    this.OooO0Oo.OooOO0o(runnable);
                }
                return;
            }
            super.OooOO0o(runnable);
        }
    }

    @Override // com.google.android.exoplayer2.util.C1818re, com.google.android.exoplayer2.util.AbstractC1961vd
    public boolean OooOOO(Runnable runnable) {
        C2106zb zbVar;
        Thread thread;
        synchronized (this) {
            zbVar = OooOO0O.get();
            OooOO0O.set(this);
            thread = this.OooOO0;
            this.OooOO0 = Thread.currentThread();
        }
        try {
            OooOOO0(runnable);
            synchronized (this) {
                this.OooOO0 = thread;
                OooOO0O.set(zbVar);
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                this.OooOO0 = thread;
                OooOO0O.set(zbVar);
                throw th;
            }
        }
    }

    public void OooOOOo(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
