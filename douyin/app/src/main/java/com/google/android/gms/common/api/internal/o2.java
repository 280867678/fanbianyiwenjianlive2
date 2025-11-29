package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.s;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class o2 implements Runnable {
    private final /* synthetic */ p o0;
    private final /* synthetic */ n2 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o2(n2 n2Var, p pVar) {
        this.p0 = n2Var;
        this.o0 = pVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        p2 p2Var;
        p2 p2Var2;
        WeakReference weakReference;
        WeakReference weakReference2;
        s sVar;
        p2 p2Var3;
        p2 p2Var4;
        WeakReference weakReference3;
        try {
            try {
                BasePendingResult.p.set(true);
                sVar = this.p0.f5856a;
                k a2 = sVar.a((s) this.o0);
                p2Var3 = this.p0.h;
                p2Var4 = this.p0.h;
                p2Var3.sendMessage(p2Var4.obtainMessage(0, a2));
                BasePendingResult.p.set(false);
                n2 n2Var = this.p0;
                n2.b(this.o0);
                weakReference3 = this.p0.g;
                i iVar = (i) weakReference3.get();
                if (iVar != null) {
                    iVar.b(this.p0);
                }
            } catch (RuntimeException e) {
                p2Var = this.p0.h;
                p2Var2 = this.p0.h;
                p2Var.sendMessage(p2Var2.obtainMessage(1, e));
                BasePendingResult.p.set(false);
                n2 n2Var2 = this.p0;
                n2.b(this.o0);
                weakReference = this.p0.g;
                i iVar2 = (i) weakReference.get();
                if (iVar2 != null) {
                    iVar2.b(this.p0);
                }
            }
        } catch (Throwable th) {
            BasePendingResult.p.set(false);
            n2 n2Var3 = this.p0;
            n2.b(this.o0);
            weakReference2 = this.p0.g;
            i iVar3 = (i) weakReference2.get();
            if (iVar3 != null) {
                iVar3.b(this.p0);
            }
            throw th;
        }
    }
}
