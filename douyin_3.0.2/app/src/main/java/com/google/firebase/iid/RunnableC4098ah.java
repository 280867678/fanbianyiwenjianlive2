package com.google.firebase.iid;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.ah */
/* loaded from: classes.dex */
public final class RunnableC4098ah implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4097ag f23154a;

    /* renamed from: b */
    private final /* synthetic */ BinderC4099ai f23155b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4098ah(BinderC4099ai aiVar, C4097ag agVar) {
        this.f23155b = aiVar;
        this.f23154a = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc zzcVar;
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        zzcVar = this.f23155b.f23156a;
        zzcVar.m13891c(this.f23154a.f23150a);
        this.f23154a.m14008a();
    }
}
