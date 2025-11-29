package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbj extends zzfjm<zzbj> {
    private int level = 1;
    private int zzwe = 0;
    private int zzwf = 0;

    public zzbj() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zze */
    public final zzbj zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 8) {
                try {
                    int zzcwi = zzfjj.zzcwi();
                    if (!(zzcwi == 1 || zzcwi == 2)) {
                        if (zzcwi != 3) {
                            StringBuilder sb = new StringBuilder(42);
                            sb.append(zzcwi);
                            sb.append(" is not a valid enum CacheLevel");
                            throw new IllegalArgumentException(sb.toString());
                        }
                    }
                    this.level = zzcwi;
                } catch (IllegalArgumentException unused) {
                    zzfjj.zzmg(zzfjj.getPosition());
                    zza(zzfjj, zzcvt);
                }
            } else if (zzcvt == 16) {
                this.zzwe = zzfjj.zzcwi();
            } else if (zzcvt == 24) {
                this.zzwf = zzfjj.zzcwi();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbj)) {
            return false;
        }
        zzbj zzbj = (zzbj) obj;
        if (this.level == zzbj.level && this.zzwe == zzbj.zzwe && this.zzwf == zzbj.zzwf) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbj.zzpnc == null || zzbj.zzpnc.isEmpty() : this.zzpnc.equals(zzbj.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.level) * 31) + this.zzwe) * 31) + this.zzwf) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        int i = this.level;
        if (i != 1) {
            zzfjk.zzaa(1, i);
        }
        int i2 = this.zzwe;
        if (i2 != 0) {
            zzfjk.zzaa(2, i2);
        }
        int i3 = this.zzwf;
        if (i3 != 0) {
            zzfjk.zzaa(3, i3);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        int i = this.level;
        if (i != 1) {
            zzq += zzfjk.zzad(1, i);
        }
        int i2 = this.zzwe;
        if (i2 != 0) {
            zzq += zzfjk.zzad(2, i2);
        }
        int i3 = this.zzwf;
        return i3 != 0 ? zzq + zzfjk.zzad(3, i3) : zzq;
    }
}
