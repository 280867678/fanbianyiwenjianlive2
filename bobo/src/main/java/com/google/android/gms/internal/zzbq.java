package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbq extends zzfjm<zzbq> {
    private static volatile zzbq[] zzye;
    public String name = "";
    private zzbs zzyf = null;
    public zzbm zzyg = null;

    public zzbq() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzbq[] zzw() {
        if (zzye == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzye == null) {
                    zzye = new zzbq[0];
                }
            }
        }
        return zzye;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbq)) {
            return false;
        }
        zzbq zzbq = (zzbq) obj;
        String str = this.name;
        if (str == null) {
            if (zzbq.name != null) {
                return false;
            }
        } else if (!str.equals(zzbq.name)) {
            return false;
        }
        zzbs zzbs = this.zzyf;
        if (zzbs == null) {
            if (zzbq.zzyf != null) {
                return false;
            }
        } else if (!zzbs.equals(zzbq.zzyf)) {
            return false;
        }
        zzbm zzbm = this.zzyg;
        if (zzbm == null) {
            if (zzbq.zzyg != null) {
                return false;
            }
        } else if (!zzbm.equals(zzbq.zzyg)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbq.zzpnc == null || zzbq.zzpnc.isEmpty() : this.zzpnc.equals(zzbq.zzpnc);
    }

    public final int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.name;
        int i = 0;
        int hashCode2 = hashCode + (str == null ? 0 : str.hashCode());
        zzbs zzbs = this.zzyf;
        int hashCode3 = (hashCode2 * 31) + (zzbs == null ? 0 : zzbs.hashCode());
        zzbm zzbm = this.zzyg;
        int hashCode4 = ((hashCode3 * 31) + (zzbm == null ? 0 : zzbm.hashCode())) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        zzfjs zzfjs;
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt != 10) {
                if (zzcvt == 18) {
                    if (this.zzyf == null) {
                        this.zzyf = new zzbs();
                    }
                    zzfjs = this.zzyf;
                } else if (zzcvt == 26) {
                    if (this.zzyg == null) {
                        this.zzyg = new zzbm();
                    }
                    zzfjs = this.zzyg;
                } else if (!super.zza(zzfjj, zzcvt)) {
                    return this;
                }
                zzfjj.zza(zzfjs);
            } else {
                this.name = zzfjj.readString();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        String str = this.name;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(1, this.name);
        }
        zzbs zzbs = this.zzyf;
        if (zzbs != null) {
            zzfjk.zza(2, zzbs);
        }
        zzbm zzbm = this.zzyg;
        if (zzbm != null) {
            zzfjk.zza(3, zzbm);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        String str = this.name;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(1, this.name);
        }
        zzbs zzbs = this.zzyf;
        if (zzbs != null) {
            zzq += zzfjk.zzb(2, zzbs);
        }
        zzbm zzbm = this.zzyg;
        return zzbm != null ? zzq + zzfjk.zzb(3, zzbm) : zzq;
    }
}
