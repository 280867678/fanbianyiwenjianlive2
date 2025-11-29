package com.google.firebase.iid;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* renamed from: com.google.firebase.iid.ai */
/* loaded from: classes2.dex */
public final class BinderC4462ai extends Binder {

    /* renamed from: a */
    private final zzc f25182a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderC4462ai(zzc zzcVar) {
        this.f25182a = zzcVar;
    }

    /* renamed from: a */
    public final void m16592a(C4460ag agVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "service received new intent via bind strategy");
            }
            if (this.f25182a.m16477b(agVar.f25176a)) {
                agVar.m16593a();
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "intent being queued for bg execution");
            }
            this.f25182a.f25270a.execute(new RunnableC4461ah(this, agVar));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
