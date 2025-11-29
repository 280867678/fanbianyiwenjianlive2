package com.google.android.gms.tagmanager;

final class zzed implements zzfx {
    private /* synthetic */ zzec zzkhh;

    zzed(zzec zzec) {
        this.zzkhh = zzec;
    }

    @Override // com.google.android.gms.tagmanager.zzfx
    public final void zza(zzbx zzbx) {
        zzec.zza(this.zzkhh, zzbx.zzbey());
    }

    @Override // com.google.android.gms.tagmanager.zzfx
    public final void zzb(zzbx zzbx) {
        zzec.zza(this.zzkhh, zzbx.zzbey());
        long zzbey = zzbx.zzbey();
        StringBuilder sb = new StringBuilder(57);
        sb.append("Permanent failure dispatching hitId: ");
        sb.append(zzbey);
        zzdj.v(sb.toString());
    }

    @Override // com.google.android.gms.tagmanager.zzfx
    public final void zzc(zzbx zzbx) {
        long zzbez = zzbx.zzbez();
        if (zzbez == 0) {
            zzec.zza(this.zzkhh, zzbx.zzbey(), zzec.zza(this.zzkhh).currentTimeMillis());
        } else if (zzbez + 14400000 < zzec.zza(this.zzkhh).currentTimeMillis()) {
            zzec.zza(this.zzkhh, zzbx.zzbey());
            long zzbey = zzbx.zzbey();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Giving up on failed hitId: ");
            sb.append(zzbey);
            zzdj.v(sb.toString());
        }
    }
}
