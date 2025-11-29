package com.google.firebase.iid;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public final class j0 extends Binder {

    /* renamed from: c  reason: collision with root package name */
    private final zzc f7120c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(zzc zzcVar) {
        this.f7120c = zzcVar;
    }

    public final void a(h0 h0Var) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "service received new intent via bind strategy");
            }
            if (this.f7120c.b(h0Var.f7116a)) {
                h0Var.a();
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "intent being queued for bg execution");
            }
            this.f7120c.o0.execute(new i0(this, h0Var));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
