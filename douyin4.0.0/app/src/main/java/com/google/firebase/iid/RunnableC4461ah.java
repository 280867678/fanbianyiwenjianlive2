package com.google.firebase.iid;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.ah */
/* loaded from: classes2.dex */
public final class RunnableC4461ah implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4460ag f25180a;

    /* renamed from: b */
    private final /* synthetic */ BinderC4462ai f25181b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4461ah(BinderC4462ai aiVar, C4460ag agVar) {
        this.f25181b = aiVar;
        this.f25180a = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc zzcVar;
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        zzcVar = this.f25181b.f25182a;
        zzcVar.m16476c(this.f25180a.f25176a);
        this.f25180a.m16593a();
    }
}
