package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.stats.zza;

public final class zzaqi implements ServiceConnection {
    final /* synthetic */ zzaqg zzdub;
    private volatile zzarr zzduc;
    private volatile boolean zzdud;

    protected zzaqi(zzaqg zzaqg) {
        this.zzdub = zzaqg;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzbq.zzge("AnalyticsServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                try {
                    this.zzdub.zzdy("Service connected with null binder");
                } finally {
                    notifyAll();
                }
            } else {
                zzarr zzarr = null;
                try {
                    String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                    if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                        if (iBinder != null) {
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.analytics.internal.IAnalyticsService");
                            zzarr = queryLocalInterface instanceof zzarr ? (zzarr) queryLocalInterface : new zzars(iBinder);
                        }
                        this.zzdub.zzdu("Bound to IAnalyticsService interface");
                    } else {
                        this.zzdub.zze("Got binder with a wrong descriptor", interfaceDescriptor);
                    }
                } catch (RemoteException unused) {
                    this.zzdub.zzdy("Service connect failed to get IAnalyticsService");
                }
                if (zzarr == null) {
                    try {
                        zza.zzamc();
                        this.zzdub.getContext().unbindService(zzaqg.zza(this.zzdub));
                    } catch (IllegalArgumentException unused2) {
                    }
                } else if (!this.zzdud) {
                    this.zzdub.zzdx("onServiceConnected received after the timeout limit");
                    this.zzdub.zzwv().zzc(new zzaqj(this, zzarr));
                } else {
                    this.zzduc = zzarr;
                }
                notifyAll();
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzbq.zzge("AnalyticsServiceConnection.onServiceDisconnected");
        this.zzdub.zzwv().zzc(new zzaqk(this, componentName));
    }

    public final zzarr zzxt() {
        zzj.zzve();
        Intent intent = new Intent("com.google.android.gms.analytics.service.START");
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
        Context context = this.zzdub.getContext();
        intent.putExtra("app_package_name", context.getPackageName());
        zza zzamc = zza.zzamc();
        synchronized (this) {
            this.zzduc = null;
            this.zzdud = true;
            boolean zza = zzamc.zza(context, intent, zzaqg.zza(this.zzdub), 129);
            this.zzdub.zza("Bind to service requested", Boolean.valueOf(zza));
            if (!zza) {
                this.zzdud = false;
                return null;
            }
            try {
                wait(zzarl.zzdxh.get().longValue());
            } catch (InterruptedException unused) {
                this.zzdub.zzdx("Wait for service connect was interrupted");
            }
            this.zzdud = false;
            zzarr zzarr = this.zzduc;
            this.zzduc = null;
            if (zzarr == null) {
                this.zzdub.zzdy("Successfully bound to service but never got onServiceConnected callback");
            }
            return zzarr;
        }
    }
}
