package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbo;
import com.google.android.gms.internal.zzbr;
import com.google.android.gms.internal.zzdiy;

/* access modifiers changed from: package-private */
public final class zzad implements zzdi<zzdiy> {
    private /* synthetic */ zzy zzkee;

    private zzad(zzy zzy) {
        this.zzkee = zzy;
    }

    /* synthetic */ zzad(zzy zzy, zzz zzz) {
        this(zzy);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.google.android.gms.tagmanager.zzdi
    public final /* synthetic */ void onSuccess(zzdiy zzdiy) {
        zzbr zzbr;
        zzdiy zzdiy2 = zzdiy;
        if (zzdiy2.zzkto != null) {
            zzbr = zzdiy2.zzkto;
        } else {
            zzbo zzbo = zzdiy2.zzyi;
            zzbr zzbr2 = new zzbr();
            zzbr2.zzyi = zzbo;
            zzbr2.zzyh = null;
            zzbr2.zzyj = zzbo.version;
            zzbr = zzbr2;
        }
        this.zzkee.zza(zzbr, zzdiy2.zzktn, true);
    }

    @Override // com.google.android.gms.tagmanager.zzdi
    public final void zzei(int i) {
        if (!(this.zzkee.zzkdz)) {
            this.zzkee.zzbg(0);
        }
    }
}
