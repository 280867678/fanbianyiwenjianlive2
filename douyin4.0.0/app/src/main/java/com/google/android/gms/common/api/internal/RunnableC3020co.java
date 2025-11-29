package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.AbstractC3102s;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.api.internal.co */
/* loaded from: classes.dex */
final class RunnableC3020co implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3099p f21102a;

    /* renamed from: b */
    private final /* synthetic */ C3019cn f21103b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3020co(C3019cn cnVar, AbstractC3099p pVar) {
        this.f21103b = cnVar;
        this.f21102a = pVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        HandlerC3021cp cpVar;
        HandlerC3021cp cpVar2;
        WeakReference weakReference;
        WeakReference weakReference2;
        AbstractC3102s sVar;
        HandlerC3021cp cpVar3;
        HandlerC3021cp cpVar4;
        WeakReference weakReference3;
        try {
            try {
                BasePendingResult.f20925a.set(true);
                sVar = this.f21103b.f21093a;
                AbstractC3090k a = sVar.m21903a((AbstractC3102s) this.f21102a);
                cpVar3 = this.f21103b.f21100h;
                cpVar4 = this.f21103b.f21100h;
                cpVar3.sendMessage(cpVar4.obtainMessage(0, a));
                BasePendingResult.f20925a.set(false);
                C3019cn cnVar = this.f21103b;
                C3019cn.m22205a(this.f21102a);
                weakReference3 = this.f21103b.f21099g;
                AbstractC2944i iVar = (AbstractC2944i) weakReference3.get();
                if (iVar != null) {
                    iVar.mo22231b(this.f21103b);
                }
            } catch (RuntimeException e) {
                cpVar = this.f21103b.f21100h;
                cpVar2 = this.f21103b.f21100h;
                cpVar.sendMessage(cpVar2.obtainMessage(1, e));
                BasePendingResult.f20925a.set(false);
                C3019cn cnVar2 = this.f21103b;
                C3019cn.m22205a(this.f21102a);
                weakReference = this.f21103b.f21099g;
                AbstractC2944i iVar2 = (AbstractC2944i) weakReference.get();
                if (iVar2 != null) {
                    iVar2.mo22231b(this.f21103b);
                }
            }
        } catch (Throwable th) {
            BasePendingResult.f20925a.set(false);
            C3019cn cnVar3 = this.f21103b;
            C3019cn.m22205a(this.f21102a);
            weakReference2 = this.f21103b.f21099g;
            AbstractC2944i iVar3 = (AbstractC2944i) weakReference2.get();
            if (iVar3 != null) {
                iVar3.mo22231b(this.f21103b);
            }
            throw th;
        }
    }
}
