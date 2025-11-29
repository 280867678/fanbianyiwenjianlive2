package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class zzapr extends zzaqa {
    private final zzaqo zzdss;

    public zzapr(zzaqc zzaqc, zzaqe zzaqe) {
        super(zzaqc);
        zzbq.checkNotNull(zzaqe);
        this.zzdss = new zzaqo(zzaqc, zzaqe);
    }

    /* access modifiers changed from: package-private */
    public final void onServiceConnected() {
        zzj.zzve();
        this.zzdss.onServiceConnected();
    }

    public final void setLocalDispatchPeriod(int i) {
        zzxf();
        zzb("setLocalDispatchPeriod (sec)", Integer.valueOf(i));
        zzwv().zzc(new zzaps(this, i));
    }

    public final void start() {
        this.zzdss.start();
    }

    public final long zza(zzaqf zzaqf) {
        zzxf();
        zzbq.checkNotNull(zzaqf);
        zzj.zzve();
        long zza = this.zzdss.zza(zzaqf, true);
        if (zza == 0) {
            this.zzdss.zzb(zzaqf);
        }
        return zza;
    }

    public final void zza(zzarj zzarj) {
        zzxf();
        zzwv().zzc(new zzapx(this, zzarj));
    }

    public final void zza(zzarq zzarq) {
        zzbq.checkNotNull(zzarq);
        zzxf();
        zzb("Hit delivery requested", zzarq);
        zzwv().zzc(new zzapv(this, zzarq));
    }

    public final void zza(String str, Runnable runnable) {
        zzbq.zzh(str, "campaign param can't be empty");
        zzwv().zzc(new zzapu(this, str, runnable));
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        this.zzdss.initialize();
    }

    public final void zzwm() {
        zzxf();
        zzwv().zzc(new zzapw(this));
    }

    public final void zzwn() {
        zzxf();
        Context context = getContext();
        if (!zzasc.zzbk(context) || !zzasd.zzbo(context)) {
            zza((zzarj) null);
            return;
        }
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
        context.startService(intent);
    }

    public final boolean zzwo() {
        zzxf();
        try {
            zzwv().zza(new zzapy(this)).get(4, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e) {
            zzd("syncDispatchLocalHits interrupted", e);
            return false;
        } catch (ExecutionException e2) {
            zze("syncDispatchLocalHits failed", e2);
            return false;
        } catch (TimeoutException e3) {
            zzd("syncDispatchLocalHits timed out", e3);
            return false;
        }
    }

    public final void zzwp() {
        zzxf();
        zzj.zzve();
        zzaqo zzaqo = this.zzdss;
        zzj.zzve();
        zzaqo.zzxf();
        zzaqo.zzdu("Service disconnected");
    }

    /* access modifiers changed from: package-private */
    public final void zzwq() {
        zzj.zzve();
        this.zzdss.zzwq();
    }
}
