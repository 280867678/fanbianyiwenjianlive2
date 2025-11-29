package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1961vd;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* renamed from: com.google.android.exoplayer2.util.re */
/* loaded from: classes6.dex */
public class C1818re extends AbstractC1961vd {
    public AbstractC1961vd.OooO0O0 OooO;
    public final Deque<AbstractC1961vd.OooO0O0> OooO0oo = new LinkedList();

    /* renamed from: com.google.android.exoplayer2.util.re$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractC1961vd.OooO0O0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C1818re reVar, C1818re reVar2, AbstractC1961vd vdVar, Runnable runnable) {
            super(reVar2, vdVar, runnable);
            reVar2.getClass();
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            this.OooO0Oo.OooO(this);
        }
    }

    public C1818re(String str, AbstractC1961vd vdVar, boolean z) {
        super(str, vdVar, z);
    }

    /* renamed from: a */
    private synchronized void m955a() {
        if (this.OooO0o0) {
            while (this.OooO0oo.size() > 0) {
                AbstractC1961vd.OooO0O0 remove = this.OooO0oo.remove();
                if (!remove.isDone()) {
                    this.OooO = remove;
                    if (!OooOOOO(remove)) {
                        this.OooO = null;
                        this.OooO0oo.addFirst(remove);
                        return;
                    }
                }
            }
        } else if (this.OooO == null && this.OooO0oo.size() > 0) {
            AbstractC1961vd.OooO0O0 remove2 = this.OooO0oo.remove();
            if (!remove2.isDone()) {
                this.OooO = remove2;
                if (!OooOOOO(remove2)) {
                    this.OooO = null;
                    this.OooO0oo.addFirst(remove2);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1961vd
    public void OooO(Runnable runnable) {
        synchronized (this) {
            if (this.OooO == runnable) {
                this.OooO = null;
            }
        }
        m955a();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1961vd
    public Future<Void> OooOO0O(Runnable runnable) {
        AbstractC1961vd.OooO0O0 oooO0O0;
        if (runnable instanceof AbstractC1961vd.OooO0O0) {
            oooO0O0 = (AbstractC1961vd.OooO0O0) runnable;
        } else {
            oooO0O0 = new OooO00o(this, this, this, runnable);
        }
        synchronized (this) {
            this.OooO0oo.add(oooO0O0);
            m955a();
        }
        return oooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1961vd
    public void OooOO0o(Runnable runnable) throws CancellationException {
        AbstractC1961vd.OooO0O0 oooO0O0 = new AbstractC1961vd.OooO0O0(this, this, AbstractC1961vd.OooO0oO);
        synchronized (this) {
            this.OooO0oo.add(oooO0O0);
            m955a();
        }
        if (this.OooO0o) {
            for (AbstractC1961vd vdVar = this.OooO0Oo; vdVar != null; vdVar = vdVar.OooO0Oo) {
                vdVar.OooOO0(oooO0O0);
            }
        }
        while (!oooO0O0.isDone()) {
            try {
                oooO0O0.get();
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
        if (!OooOOO(runnable)) {
            OooOOO0(runnable);
        }
        OooO(oooO0O0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1961vd
    public boolean OooOOO(Runnable runnable) {
        return false;
    }

    public boolean OooOOOO(AbstractC1961vd.OooO0O0 oooO0O0) {
        AbstractC1961vd vdVar = this.OooO0Oo;
        if (vdVar == null) {
            return true;
        }
        vdVar.OooOO0O(oooO0O0);
        return true;
    }
}
