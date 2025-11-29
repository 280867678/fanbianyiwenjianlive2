package com.google.android.gms.internal;

import java.io.IOException;

public final class zzdiy extends zzfjm<zzdiy> {
    public long zzktn = 0;
    public zzbr zzkto = null;
    public zzbo zzyi = null;

    public zzdiy() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdiy)) {
            return false;
        }
        zzdiy zzdiy = (zzdiy) obj;
        if (this.zzktn != zzdiy.zzktn) {
            return false;
        }
        zzbo zzbo = this.zzyi;
        if (zzbo == null) {
            if (zzdiy.zzyi != null) {
                return false;
            }
        } else if (!zzbo.equals(zzdiy.zzyi)) {
            return false;
        }
        zzbr zzbr = this.zzkto;
        if (zzbr == null) {
            if (zzdiy.zzkto != null) {
                return false;
            }
        } else if (!zzbr.equals(zzdiy.zzkto)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzdiy.zzpnc == null || zzdiy.zzpnc.isEmpty() : this.zzpnc.equals(zzdiy.zzpnc);
    }

    public final int hashCode() {
        long j = this.zzktn;
        zzbo zzbo = this.zzyi;
        int i = 0;
        int hashCode = ((((getClass().getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (zzbo == null ? 0 : zzbo.hashCode());
        zzbr zzbr = this.zzkto;
        int hashCode2 = ((hashCode * 31) + (zzbr == null ? 0 : zzbr.hashCode())) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        zzfjs zzfjs;
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt != 8) {
                if (zzcvt == 18) {
                    if (this.zzyi == null) {
                        this.zzyi = new zzbo();
                    }
                    zzfjs = this.zzyi;
                } else if (zzcvt == 26) {
                    if (this.zzkto == null) {
                        this.zzkto = new zzbr();
                    }
                    zzfjs = this.zzkto;
                } else if (!super.zza(zzfjj, zzcvt)) {
                    return this;
                }
                zzfjj.zza(zzfjs);
            } else {
                this.zzktn = zzfjj.zzcwn();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        zzfjk.zzf(1, this.zzktn);
        zzbo zzbo = this.zzyi;
        if (zzbo != null) {
            zzfjk.zza(2, zzbo);
        }
        zzbr zzbr = this.zzkto;
        if (zzbr != null) {
            zzfjk.zza(3, zzbr);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq() + zzfjk.zzc(1, this.zzktn);
        zzbo zzbo = this.zzyi;
        if (zzbo != null) {
            zzq += zzfjk.zzb(2, zzbo);
        }
        zzbr zzbr = this.zzkto;
        return zzbr != null ? zzq + zzfjk.zzb(3, zzbr) : zzq;
    }
}
