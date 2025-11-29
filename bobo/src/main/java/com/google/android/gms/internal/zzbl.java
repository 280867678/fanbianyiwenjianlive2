package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbl extends zzfjm<zzbl> {
    private static volatile zzbl[] zzwl;
    public String key = "";
    public long zzwm = 0;
    public long zzwn = 2147483647L;
    public boolean zzwo = false;
    public long zzwp = 0;

    public zzbl() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzbl[] zzt() {
        if (zzwl == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzwl == null) {
                    zzwl = new zzbl[0];
                }
            }
        }
        return zzwl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbl)) {
            return false;
        }
        zzbl zzbl = (zzbl) obj;
        String str = this.key;
        if (str == null) {
            if (zzbl.key != null) {
                return false;
            }
        } else if (!str.equals(zzbl.key)) {
            return false;
        }
        if (this.zzwm == zzbl.zzwm && this.zzwn == zzbl.zzwn && this.zzwo == zzbl.zzwo && this.zzwp == zzbl.zzwp) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbl.zzpnc == null || zzbl.zzpnc.isEmpty() : this.zzpnc.equals(zzbl.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.key;
        int i = 0;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.zzwm;
        long j2 = this.zzwn;
        int i2 = (((((hashCode + hashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        int i3 = this.zzwo ? 1231 : 1237;
        long j3 = this.zzwp;
        int i4 = (((i2 + i3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return i4 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 10) {
                this.key = zzfjj.readString();
            } else if (zzcvt == 16) {
                this.zzwm = zzfjj.zzcwn();
            } else if (zzcvt == 24) {
                this.zzwn = zzfjj.zzcwn();
            } else if (zzcvt == 32) {
                this.zzwo = zzfjj.zzcvz();
            } else if (zzcvt == 40) {
                this.zzwp = zzfjj.zzcwn();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        String str = this.key;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(1, this.key);
        }
        long j = this.zzwm;
        if (j != 0) {
            zzfjk.zzf(2, j);
        }
        long j2 = this.zzwn;
        if (j2 != 2147483647L) {
            zzfjk.zzf(3, j2);
        }
        boolean z = this.zzwo;
        if (z) {
            zzfjk.zzl(4, z);
        }
        long j3 = this.zzwp;
        if (j3 != 0) {
            zzfjk.zzf(5, j3);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        String str = this.key;
        if (str != null && !str.equals("")) {
            zzq += zzfjk.zzo(1, this.key);
        }
        long j = this.zzwm;
        if (j != 0) {
            zzq += zzfjk.zzc(2, j);
        }
        long j2 = this.zzwn;
        if (j2 != 2147483647L) {
            zzq += zzfjk.zzc(3, j2);
        }
        if (this.zzwo) {
            zzq += zzfjk.zzlg(4) + 1;
        }
        long j3 = this.zzwp;
        return j3 != 0 ? zzq + zzfjk.zzc(5, j3) : zzq;
    }
}
