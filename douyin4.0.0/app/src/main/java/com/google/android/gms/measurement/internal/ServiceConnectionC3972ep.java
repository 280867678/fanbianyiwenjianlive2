package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.AbstractBinderC3576ex;
import com.google.android.gms.internal.measurement.AbstractC3491ca;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ep */
/* loaded from: classes.dex */
public final class ServiceConnectionC3972ep implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C3973eq f22899a;

    /* renamed from: b */
    private final String f22900b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC3972ep(C3973eq eqVar, String str) {
        this.f22899a = eqVar;
        this.f22900b = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f22899a.f22901a.mo18276C_().m19021e().m19014a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            AbstractC3491ca a = AbstractBinderC3576ex.m20517a(iBinder);
            if (a == null) {
                this.f22899a.f22901a.mo18276C_().m19021e().m19014a("Install Referrer Service implementation was not found");
                return;
            }
            this.f22899a.f22901a.mo18276C_().m19018v().m19014a("Install Referrer Service connected");
            this.f22899a.f22901a.mo18275D_().m18946a(new RunnableC3975es(this, a, this));
        } catch (Exception e) {
            this.f22899a.f22901a.mo18276C_().m19021e().m19013a("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f22899a.f22901a.mo18276C_().m19018v().m19014a("Install Referrer Service disconnected");
    }
}
