package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbm extends zzfjm<zzbm> {
    public zzbs[] zzwq = zzbs.zzx();
    public zzbs[] zzwr = zzbs.zzx();
    public zzbl[] zzws = zzbl.zzt();

    public zzbm() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbm)) {
            return false;
        }
        zzbm zzbm = (zzbm) obj;
        if (zzfjq.equals(this.zzwq, zzbm.zzwq) && zzfjq.equals(this.zzwr, zzbm.zzwr) && zzfjq.equals(this.zzws, zzbm.zzws)) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbm.zzpnc == null || zzbm.zzpnc.isEmpty() : this.zzpnc.equals(zzbm.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzwq)) * 31) + zzfjq.hashCode(this.zzwr)) * 31) + zzfjq.hashCode(this.zzws)) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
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
                zzbs[] zzbsArr = this.zzwq;
                int length = zzbsArr == null ? 0 : zzbsArr.length;
                zzbs[] zzbsArr2 = new zzbs[(zzb + length)];
                if (length != 0) {
                    System.arraycopy(this.zzwq, 0, zzbsArr2, 0, length);
                }
                while (length < zzbsArr2.length - 1) {
                    zzbsArr2[length] = new zzbs();
                    zzfjj.zza(zzbsArr2[length]);
                    zzfjj.zzcvt();
                    length++;
                }
                zzbsArr2[length] = new zzbs();
                zzfjj.zza(zzbsArr2[length]);
                this.zzwq = zzbsArr2;
            } else if (zzcvt == 18) {
                int zzb2 = zzfjv.zzb(zzfjj, 18);
                zzbs[] zzbsArr3 = this.zzwr;
                int length2 = zzbsArr3 == null ? 0 : zzbsArr3.length;
                zzbs[] zzbsArr4 = new zzbs[(zzb2 + length2)];
                if (length2 != 0) {
                    System.arraycopy(this.zzwr, 0, zzbsArr4, 0, length2);
                }
                while (length2 < zzbsArr4.length - 1) {
                    zzbsArr4[length2] = new zzbs();
                    zzfjj.zza(zzbsArr4[length2]);
                    zzfjj.zzcvt();
                    length2++;
                }
                zzbsArr4[length2] = new zzbs();
                zzfjj.zza(zzbsArr4[length2]);
                this.zzwr = zzbsArr4;
            } else if (zzcvt == 26) {
                int zzb3 = zzfjv.zzb(zzfjj, 26);
                zzbl[] zzblArr = this.zzws;
                int length3 = zzblArr == null ? 0 : zzblArr.length;
                zzbl[] zzblArr2 = new zzbl[(zzb3 + length3)];
                if (length3 != 0) {
                    System.arraycopy(this.zzws, 0, zzblArr2, 0, length3);
                }
                while (length3 < zzblArr2.length - 1) {
                    zzblArr2[length3] = new zzbl();
                    zzfjj.zza(zzblArr2[length3]);
                    zzfjj.zzcvt();
                    length3++;
                }
                zzblArr2[length3] = new zzbl();
                zzfjj.zza(zzblArr2[length3]);
                this.zzws = zzblArr2;
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        zzbs[] zzbsArr = this.zzwq;
        int i = 0;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i2 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzwq;
                if (i2 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i2];
                if (zzbs != null) {
                    zzfjk.zza(1, zzbs);
                }
                i2++;
            }
        }
        zzbs[] zzbsArr3 = this.zzwr;
        if (zzbsArr3 != null && zzbsArr3.length > 0) {
            int i3 = 0;
            while (true) {
                zzbs[] zzbsArr4 = this.zzwr;
                if (i3 >= zzbsArr4.length) {
                    break;
                }
                zzbs zzbs2 = zzbsArr4[i3];
                if (zzbs2 != null) {
                    zzfjk.zza(2, zzbs2);
                }
                i3++;
            }
        }
        zzbl[] zzblArr = this.zzws;
        if (zzblArr != null && zzblArr.length > 0) {
            while (true) {
                zzbl[] zzblArr2 = this.zzws;
                if (i >= zzblArr2.length) {
                    break;
                }
                zzbl zzbl = zzblArr2[i];
                if (zzbl != null) {
                    zzfjk.zza(3, zzbl);
                }
                i++;
            }
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        zzbs[] zzbsArr = this.zzwq;
        int i = 0;
        if (zzbsArr != null && zzbsArr.length > 0) {
            int i2 = zzq;
            int i3 = 0;
            while (true) {
                zzbs[] zzbsArr2 = this.zzwq;
                if (i3 >= zzbsArr2.length) {
                    break;
                }
                zzbs zzbs = zzbsArr2[i3];
                if (zzbs != null) {
                    i2 += zzfjk.zzb(1, zzbs);
                }
                i3++;
            }
            zzq = i2;
        }
        zzbs[] zzbsArr3 = this.zzwr;
        if (zzbsArr3 != null && zzbsArr3.length > 0) {
            int i4 = zzq;
            int i5 = 0;
            while (true) {
                zzbs[] zzbsArr4 = this.zzwr;
                if (i5 >= zzbsArr4.length) {
                    break;
                }
                zzbs zzbs2 = zzbsArr4[i5];
                if (zzbs2 != null) {
                    i4 += zzfjk.zzb(2, zzbs2);
                }
                i5++;
            }
            zzq = i4;
        }
        zzbl[] zzblArr = this.zzws;
        if (zzblArr != null && zzblArr.length > 0) {
            while (true) {
                zzbl[] zzblArr2 = this.zzws;
                if (i >= zzblArr2.length) {
                    break;
                }
                zzbl zzbl = zzblArr2[i];
                if (zzbl != null) {
                    zzq += zzfjk.zzb(3, zzbl);
                }
                i++;
            }
        }
        return zzq;
    }
}
