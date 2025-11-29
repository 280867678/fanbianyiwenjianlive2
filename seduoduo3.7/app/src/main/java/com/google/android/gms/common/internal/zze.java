package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class zze extends GmsClientSupervisor implements Handler.Callback {

    /* renamed from: d */
    public final Context f20016d;

    /* renamed from: e */
    public final Handler f20017e;

    /* renamed from: c */
    public final HashMap<GmsClientSupervisor.zza, zzf> f20015c = new HashMap<>();

    /* renamed from: f */
    public final ConnectionTracker f20018f = ConnectionTracker.m24775a();

    /* renamed from: g */
    public final long f20019g = 5000;

    /* renamed from: h */
    public final long f20020h = 300000;

    public zze(Context context) {
        this.f20016d = context.getApplicationContext();
        this.f20017e = new com.google.android.gms.internal.common.zze(context.getMainLooper(), this);
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    /* renamed from: a */
    public final boolean mo24804a(GmsClientSupervisor.zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean d;
        Preconditions.m24857a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f20015c) {
            zzf zzfVar = this.f20015c.get(zzaVar);
            if (zzfVar == null) {
                zzfVar = new zzf(this, zzaVar);
                zzfVar.m24795a(serviceConnection, str);
                zzfVar.m24794a(str);
                this.f20015c.put(zzaVar, zzfVar);
            } else {
                this.f20017e.removeMessages(0, zzaVar);
                if (!zzfVar.m24796a(serviceConnection)) {
                    zzfVar.m24795a(serviceConnection, str);
                    int c = zzfVar.m24790c();
                    if (c == 1) {
                        serviceConnection.onServiceConnected(zzfVar.m24793b(), zzfVar.m24797a());
                    } else if (c == 2) {
                        zzfVar.m24794a(str);
                    }
                } else {
                    String valueOf = String.valueOf(zzaVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
            }
            d = zzfVar.m24789d();
        }
        return d;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    /* renamed from: b */
    public final void mo24802b(GmsClientSupervisor.zza zzaVar, ServiceConnection serviceConnection, String str) {
        Preconditions.m24857a(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f20015c) {
            zzf zzfVar = this.f20015c.get(zzaVar);
            if (zzfVar == null) {
                String valueOf = String.valueOf(zzaVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (zzfVar.m24796a(serviceConnection)) {
                zzfVar.m24792b(serviceConnection, str);
                if (zzfVar.m24788e()) {
                    this.f20017e.sendMessageDelayed(this.f20017e.obtainMessage(0, zzaVar), this.f20019g);
                }
            } else {
                String valueOf2 = String.valueOf(zzaVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f20015c) {
                GmsClientSupervisor.zza zzaVar = (GmsClientSupervisor.zza) message.obj;
                zzf zzfVar = this.f20015c.get(zzaVar);
                if (zzfVar != null && zzfVar.m24788e()) {
                    if (zzfVar.m24789d()) {
                        zzfVar.m24791b("GmsClientSupervisor");
                    }
                    this.f20015c.remove(zzaVar);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.f20015c) {
                GmsClientSupervisor.zza zzaVar2 = (GmsClientSupervisor.zza) message.obj;
                zzf zzfVar2 = this.f20015c.get(zzaVar2);
                if (zzfVar2 != null && zzfVar2.m24790c() == 3) {
                    String valueOf = String.valueOf(zzaVar2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName b = zzfVar2.m24793b();
                    if (b == null) {
                        b = zzaVar2.m24874a();
                    }
                    if (b == null) {
                        b = new ComponentName(zzaVar2.m24872b(), IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN);
                    }
                    zzfVar2.onServiceDisconnected(b);
                }
            }
            return true;
        }
    }
}
