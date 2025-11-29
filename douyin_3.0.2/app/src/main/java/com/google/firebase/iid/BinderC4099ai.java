package com.google.firebase.iid;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* renamed from: com.google.firebase.iid.ai */
/* loaded from: classes.dex */
public final class BinderC4099ai extends Binder {

    /* renamed from: a */
    private final zzc f23156a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC4099ai(zzc zzcVar) {
        this.f23156a = zzcVar;
    }

    /* renamed from: a */
    public final void m14007a(C4097ag agVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "service received new intent via bind strategy");
            }
            if (this.f23156a.m13892b(agVar.f23150a)) {
                agVar.m14008a();
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "intent being queued for bg execution");
            }
            this.f23156a.f23244a.execute(new RunnableC4098ah(this, agVar));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
