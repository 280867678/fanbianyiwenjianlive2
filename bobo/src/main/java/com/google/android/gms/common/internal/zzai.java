package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.stats.zza;
import java.util.HashMap;

/* access modifiers changed from: package-private */
public final class zzai extends zzag implements Handler.Callback {
    private final Context mApplicationContext;
    private final Handler mHandler;
    private final HashMap<zzah, zzaj> zzgam = new HashMap<>();
    private final zza zzgan;
    private final long zzgao;
    private final long zzgap;

    zzai(Context context) {
        this.mApplicationContext = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
        this.zzgan = zza.zzamc();
        this.zzgao = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.zzgap = 300000;
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.zzgam) {
                zzah zzah = (zzah) message.obj;
                zzaj zzaj = this.zzgam.get(zzah);
                if (zzaj != null && zzaj.zzalm()) {
                    if (zzaj.isBound()) {
                        zzaj.zzgj("GmsClientSupervisor");
                    }
                    this.zzgam.remove(zzah);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.zzgam) {
                zzah zzah2 = (zzah) message.obj;
                zzaj zzaj2 = this.zzgam.get(zzah2);
                if (zzaj2 != null && zzaj2.getState() == 3) {
                    String valueOf = String.valueOf(zzah2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.wtf("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = zzaj2.getComponentName();
                    if (componentName == null) {
                        componentName = zzah2.getComponentName();
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(zzah2.getPackage(), "unknown");
                    }
                    zzaj2.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zza(zzah zzah, ServiceConnection serviceConnection, String str) {
        boolean isBound;
        zzbq.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzgam) {
            zzaj zzaj = this.zzgam.get(zzah);
            if (zzaj == null) {
                zzaj = new zzaj(this, zzah);
                zzaj.zza(serviceConnection, str);
                zzaj.zzgi(str);
                this.zzgam.put(zzah, zzaj);
            } else {
                this.mHandler.removeMessages(0, zzah);
                if (!zzaj.zza(serviceConnection)) {
                    zzaj.zza(serviceConnection, str);
                    int state = zzaj.getState();
                    if (state == 1) {
                        serviceConnection.onServiceConnected(zzaj.getComponentName(), zzaj.getBinder());
                    } else if (state == 2) {
                        zzaj.zzgi(str);
                    }
                } else {
                    String valueOf = String.valueOf(zzah);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            isBound = zzaj.isBound();
        }
        return isBound;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzag
    public final void zzb(zzah zzah, ServiceConnection serviceConnection, String str) {
        zzbq.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzgam) {
            zzaj zzaj = this.zzgam.get(zzah);
            if (zzaj == null) {
                String valueOf = String.valueOf(zzah);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (zzaj.zza(serviceConnection)) {
                zzaj.zzb(serviceConnection, str);
                if (zzaj.zzalm()) {
                    this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzah), this.zzgao);
                }
            } else {
                String valueOf2 = String.valueOf(zzah);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
