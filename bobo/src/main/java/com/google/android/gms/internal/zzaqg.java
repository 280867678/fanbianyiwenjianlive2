package com.google.android.gms.internal;

import android.content.ComponentName;
import android.os.RemoteException;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.stats.zza;
import java.util.Collections;

public final class zzaqg extends zzaqa {
    private final zzaqi zzdtx = new zzaqi(this);
    private zzarr zzdty;
    private final zzarf zzdtz;
    private final zzash zzdua;

    protected zzaqg(zzaqc zzaqc) {
        super(zzaqc);
        this.zzdua = new zzash(zzaqc.zzws());
        this.zzdtz = new zzaqh(this, zzaqc);
    }

    /* access modifiers changed from: public */
    private final void onServiceDisconnected(ComponentName componentName) {
        zzj.zzve();
        if (this.zzdty != null) {
            this.zzdty = null;
            zza("Disconnected from device AnalyticsService", componentName);
            zzwx().zzwp();
        }
    }

    /* access modifiers changed from: public */
    private final void zza(zzarr zzarr) {
        zzj.zzve();
        this.zzdty = zzarr;
        zzxr();
        zzwx().onServiceConnected();
    }

    private final void zzxr() {
        this.zzdua.start();
        this.zzdtz.zzs(zzarl.zzdxg.get().longValue());
    }

    /* access modifiers changed from: public */
    private final void zzxs() {
        zzj.zzve();
        if (isConnected()) {
            zzdu("Inactivity, disconnecting from device AnalyticsService");
            disconnect();
        }
    }

    public final boolean connect() {
        zzj.zzve();
        zzxf();
        if (this.zzdty != null) {
            return true;
        }
        zzarr zzxt = this.zzdtx.zzxt();
        if (zzxt == null) {
            return false;
        }
        this.zzdty = zzxt;
        zzxr();
        return true;
    }

    public final void disconnect() {
        zzj.zzve();
        zzxf();
        try {
            zza.zzamc();
            getContext().unbindService(this.zzdtx);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        if (this.zzdty != null) {
            this.zzdty = null;
            zzwx().zzwp();
        }
    }

    public final boolean isConnected() {
        zzj.zzve();
        zzxf();
        return this.zzdty != null;
    }

    public final boolean zzb(zzarq zzarq) {
        zzbq.checkNotNull(zzarq);
        zzj.zzve();
        zzxf();
        zzarr zzarr = this.zzdty;
        if (zzarr == null) {
            return false;
        }
        try {
            zzarr.zza(zzarq.zzjh(), zzarq.zzzi(), zzarq.zzzk() ? zzard.zzyw() : zzard.zzyx(), Collections.emptyList());
            zzxr();
            return true;
        } catch (RemoteException unused) {
            zzdu("Failed to send hits to AnalyticsService");
            return false;
        }
    }

    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
    }

    public final boolean zzxq() {
        zzj.zzve();
        zzxf();
        zzarr zzarr = this.zzdty;
        if (zzarr == null) {
            return false;
        }
        try {
            zzarr.zzwm();
            zzxr();
            return true;
        } catch (RemoteException unused) {
            zzdu("Failed to clear hits from AnalyticsService");
            return false;
        }
    }
}
