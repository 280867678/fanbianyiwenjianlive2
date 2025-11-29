package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.AbstractBinderC3213ex;
import com.google.android.gms.internal.measurement.AbstractC3128ca;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ep */
/* loaded from: classes.dex */
public final class ServiceConnectionC3609ep implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C3610eq f20873a;

    /* renamed from: b */
    private final String f20874b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC3609ep(C3610eq eqVar, String str) {
        this.f20873a = eqVar;
        this.f20874b = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f20873a.f20875a.mo15690D_().m16436e().m16429a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            AbstractC3128ca a = AbstractBinderC3213ex.m17932a(iBinder);
            if (a == null) {
                this.f20873a.f20875a.mo15690D_().m16436e().m16429a("Install Referrer Service implementation was not found");
                return;
            }
            this.f20873a.f20875a.mo15690D_().m16433v().m16429a("Install Referrer Service connected");
            this.f20873a.f20875a.mo15689E_().m16361a(new RunnableC3612es(this, a, this));
        } catch (Exception e) {
            this.f20873a.f20875a.mo15690D_().m16436e().m16428a("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f20873a.f20875a.mo15690D_().m16433v().m16429a("Install Referrer Service disconnected");
    }
}
