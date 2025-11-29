package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbr extends zzfjm<zzbr> {
    public zzbq[] zzyh = zzbq.zzw();
    public zzbo zzyi = null;
    public String zzyj = "";

    public zzbr() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbr)) {
            return false;
        }
        zzbr zzbr = (zzbr) obj;
        if (!zzfjq.equals(this.zzyh, zzbr.zzyh)) {
            return false;
        }
        zzbo zzbo = this.zzyi;
        if (zzbo == null) {
            if (zzbr.zzyi != null) {
                return false;
            }
        } else if (!zzbo.equals(zzbr.zzyi)) {
            return false;
        }
        String str = this.zzyj;
        if (str == null) {
            if (zzbr.zzyj != null) {
                return false;
            }
        } else if (!str.equals(zzbr.zzyj)) {
            return false;
        }
        return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbr.zzpnc == null || zzbr.zzpnc.isEmpty() : this.zzpnc.equals(zzbr.zzpnc);
    }

    public final int hashCode() {
        int hashCode = ((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzyh);
        zzbo zzbo = this.zzyi;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (zzbo == null ? 0 : zzbo.hashCode())) * 31;
        String str = this.zzyj;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 10) {
                int zzb = zzfjv.zzb(zzfjj, 10);
                zzbq[] zzbqArr = this.zzyh;
                int length = zzbqArr == null ? 0 : zzbqArr.length;
                zzbq[] zzbqArr2 = new zzbq[(zzb + length)];
                if (length != 0) {
                    System.arraycopy(this.zzyh, 0, zzbqArr2, 0, length);
                }
                while (length < zzbqArr2.length - 1) {
                    zzbqArr2[length] = new zzbq();
                    zzfjj.zza(zzbqArr2[length]);
                    zzfjj.zzcvt();
                    length++;
                }
                zzbqArr2[length] = new zzbq();
                zzfjj.zza(zzbqArr2[length]);
                this.zzyh = zzbqArr2;
            } else if (zzcvt == 18) {
                if (this.zzyi == null) {
                    this.zzyi = new zzbo();
                }
                zzfjj.zza(this.zzyi);
            } else if (zzcvt == 26) {
                this.zzyj = zzfjj.readString();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        zzbq[] zzbqArr = this.zzyh;
        if (zzbqArr != null && zzbqArr.length > 0) {
            int i = 0;
            while (true) {
                zzbq[] zzbqArr2 = this.zzyh;
                if (i >= zzbqArr2.length) {
                    break;
                }
                zzbq zzbq = zzbqArr2[i];
                if (zzbq != null) {
                    zzfjk.zza(1, zzbq);
                }
                i++;
            }
        }
        zzbo zzbo = this.zzyi;
        if (zzbo != null) {
            zzfjk.zza(2, zzbo);
        }
        String str = this.zzyj;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(3, this.zzyj);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        zzbq[] zzbqArr = this.zzyh;
        if (zzbqArr != null && zzbqArr.length > 0) {
            int i = 0;
            while (true) {
                zzbq[] zzbqArr2 = this.zzyh;
                if (i >= zzbqArr2.length) {
                    break;
                }
                zzbq zzbq = zzbqArr2[i];
                if (zzbq != null) {
                    zzq += zzfjk.zzb(1, zzbq);
                }
                i++;
            }
        }
        zzbo zzbo = this.zzyi;
        if (zzbo != null) {
            zzq += zzfjk.zzb(2, zzbo);
        }
        String str = this.zzyj;
        return (str == null || str.equals("")) ? zzq : zzq + zzfjk.zzo(3, this.zzyj);
    }
}
