package com.google.android.gms.tagmanager;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzbr;

/* access modifiers changed from: package-private */
public final class zzae implements zzdi<zzbr> {
    private /* synthetic */ zzy zzkee;

    private zzae(zzy zzy) {
        this.zzkee = zzy;
    }

    /* synthetic */ zzae(zzy zzy, zzz zzz) {
        this(zzy);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.google.android.gms.tagmanager.zzdi
    public final /* synthetic */ void onSuccess(zzbr zzbr) {
        zzbr zzbr2 = zzbr;
        this.zzkee.zzkdv.zzbeg();
        synchronized (this.zzkee) {
            if (zzbr2.zzyi == null) {
                if (this.zzkee.zzkea.zzyi == null) {
                    zzdj.e("Current resource is null; network resource is also null");
                    this.zzkee.zzbg(this.zzkee.zzkdv.zzbee());
                    return;
                }
                zzbr2.zzyi = this.zzkee.zzkea.zzyi;
            }
            this.zzkee.zza(zzbr2, this.zzkee.zzata.currentTimeMillis(), false);
            long j = this.zzkee.zzkdi;
            StringBuilder sb = new StringBuilder(58);
            sb.append("setting refresh time to current time: ");
            sb.append(j);
            zzdj.v(sb.toString());
            if (!(this.zzkee.zzbeb())) {
                this.zzkee.zza((zzy) zzbr2);
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzdi
    public final void zzei(int i) {
        zzy zzy;
        ContainerHolder zzam;
        if (i == zzda.zzkgr) {
            this.zzkee.zzkdv.zzbef();
        }
        synchronized (this.zzkee) {
            if (!this.zzkee.isReady()) {
                if (this.zzkee.zzkdy != null) {
                    zzy = this.zzkee;
                    zzam = this.zzkee.zzkdy;
                } else {
                    zzy = this.zzkee;
                    zzam = this.zzkee.zzb(Status.zzfnl);
                }
                zzy.setResult(zzam);
            }
        }
        this.zzkee.zzbg(this.zzkee.zzkdv.zzbee());
    }
}
