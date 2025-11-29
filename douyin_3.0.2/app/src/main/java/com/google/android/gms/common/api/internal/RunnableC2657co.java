package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.AbstractC2739s;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.api.internal.co */
/* loaded from: classes.dex */
final class RunnableC2657co implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC2736p f19076a;

    /* renamed from: b */
    private final /* synthetic */ C2656cn f19077b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2657co(C2656cn cnVar, AbstractC2736p pVar) {
        this.f19077b = cnVar;
        this.f19076a = pVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        HandlerC2658cp cpVar;
        HandlerC2658cp cpVar2;
        WeakReference weakReference;
        WeakReference weakReference2;
        AbstractC2739s sVar;
        HandlerC2658cp cpVar3;
        HandlerC2658cp cpVar4;
        WeakReference weakReference3;
        try {
            try {
                BasePendingResult.f18899a.set(true);
                sVar = this.f19077b.f19067a;
                AbstractC2727k a = sVar.m19318a((AbstractC2739s) this.f19076a);
                cpVar3 = this.f19077b.f19074h;
                cpVar4 = this.f19077b.f19074h;
                cpVar3.sendMessage(cpVar4.obtainMessage(0, a));
                BasePendingResult.f18899a.set(false);
                C2656cn cnVar = this.f19077b;
                C2656cn.m19620a(this.f19076a);
                weakReference3 = this.f19077b.f19073g;
                AbstractC2581i iVar = (AbstractC2581i) weakReference3.get();
                if (iVar != null) {
                    iVar.mo19646b(this.f19077b);
                }
            } catch (RuntimeException e) {
                cpVar = this.f19077b.f19074h;
                cpVar2 = this.f19077b.f19074h;
                cpVar.sendMessage(cpVar2.obtainMessage(1, e));
                BasePendingResult.f18899a.set(false);
                C2656cn cnVar2 = this.f19077b;
                C2656cn.m19620a(this.f19076a);
                weakReference = this.f19077b.f19073g;
                AbstractC2581i iVar2 = (AbstractC2581i) weakReference.get();
                if (iVar2 != null) {
                    iVar2.mo19646b(this.f19077b);
                }
            }
        } catch (Throwable th) {
            BasePendingResult.f18899a.set(false);
            C2656cn cnVar3 = this.f19077b;
            C2656cn.m19620a(this.f19076a);
            weakReference2 = this.f19077b.f19073g;
            AbstractC2581i iVar3 = (AbstractC2581i) weakReference2.get();
            if (iVar3 != null) {
                iVar3.mo19646b(this.f19077b);
            }
            throw th;
        }
    }
}
