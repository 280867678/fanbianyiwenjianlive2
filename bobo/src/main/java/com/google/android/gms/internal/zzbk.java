package com.google.android.gms.internal;

import java.io.IOException;

public final class zzbk extends zzfjm<zzbk> {
    private static volatile zzbk[] zzwg;
    private int name = 0;
    public int[] zzwh = zzfjv.zzpnp;
    private int zzwi = 0;
    private boolean zzwj = false;
    private boolean zzwk = false;

    public zzbk() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    public static zzbk[] zzs() {
        if (zzwg == null) {
            synchronized (zzfjq.zzpnk) {
                if (zzwg == null) {
                    zzwg = new zzbk[0];
                }
            }
        }
        return zzwg;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbk)) {
            return false;
        }
        zzbk zzbk = (zzbk) obj;
        if (zzfjq.equals(this.zzwh, zzbk.zzwh) && this.zzwi == zzbk.zzwi && this.name == zzbk.name && this.zzwj == zzbk.zzwj && this.zzwk == zzbk.zzwk) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzbk.zzpnc == null || zzbk.zzpnc.isEmpty() : this.zzpnc.equals(zzbk.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        int i = 1231;
        int hashCode = (((((((((getClass().getName().hashCode() + 527) * 31) + zzfjq.hashCode(this.zzwh)) * 31) + this.zzwi) * 31) + this.name) * 31) + (this.zzwj ? 1231 : 1237)) * 31;
        if (!this.zzwk) {
            i = 1237;
        }
        return ((hashCode + i) * 31) + ((this.zzpnc == null || this.zzpnc.isEmpty()) ? 0 : this.zzpnc.hashCode());
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 8) {
                this.zzwk = zzfjj.zzcvz();
            } else if (zzcvt == 16) {
                this.zzwi = zzfjj.zzcwi();
            } else if (zzcvt == 24) {
                int zzb = zzfjv.zzb(zzfjj, 24);
                int[] iArr = this.zzwh;
                int length = iArr == null ? 0 : iArr.length;
                int[] iArr2 = new int[(zzb + length)];
                if (length != 0) {
                    System.arraycopy(this.zzwh, 0, iArr2, 0, length);
                }
                while (length < iArr2.length - 1) {
                    iArr2[length] = zzfjj.zzcwi();
                    zzfjj.zzcvt();
                    length++;
                }
                iArr2[length] = zzfjj.zzcwi();
                this.zzwh = iArr2;
            } else if (zzcvt == 26) {
                int zzks = zzfjj.zzks(zzfjj.zzcwi());
                int position = zzfjj.getPosition();
                int i = 0;
                while (zzfjj.zzcwk() > 0) {
                    zzfjj.zzcwi();
                    i++;
                }
                zzfjj.zzmg(position);
                int[] iArr3 = this.zzwh;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int[] iArr4 = new int[(i + length2)];
                if (length2 != 0) {
                    System.arraycopy(this.zzwh, 0, iArr4, 0, length2);
                }
                while (length2 < iArr4.length) {
                    iArr4[length2] = zzfjj.zzcwi();
                    length2++;
                }
                this.zzwh = iArr4;
                zzfjj.zzkt(zzks);
            } else if (zzcvt == 32) {
                this.name = zzfjj.zzcwi();
            } else if (zzcvt == 48) {
                this.zzwj = zzfjj.zzcvz();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        boolean z = this.zzwk;
        if (z) {
            zzfjk.zzl(1, z);
        }
        zzfjk.zzaa(2, this.zzwi);
        int[] iArr = this.zzwh;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.zzwh;
                if (i >= iArr2.length) {
                    break;
                }
                zzfjk.zzaa(3, iArr2[i]);
                i++;
            }
        }
        int i2 = this.name;
        if (i2 != 0) {
            zzfjk.zzaa(4, i2);
        }
        boolean z2 = this.zzwj;
        if (z2) {
            zzfjk.zzl(6, z2);
        }
        super.zza(zzfjk);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int[] iArr;
        int zzq = super.zzq();
        if (this.zzwk) {
            zzq += zzfjk.zzlg(1) + 1;
        }
        int zzad = zzq + zzfjk.zzad(2, this.zzwi);
        int[] iArr2 = this.zzwh;
        if (iArr2 != null && iArr2.length > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                iArr = this.zzwh;
                if (i >= iArr.length) {
                    break;
                }
                i2 += zzfjk.zzlh(iArr[i]);
                i++;
            }
            zzad = zzad + i2 + (iArr.length * 1);
        }
        int i3 = this.name;
        if (i3 != 0) {
            zzad += zzfjk.zzad(4, i3);
        }
        return this.zzwj ? zzad + zzfjk.zzlg(6) + 1 : zzad;
    }
}
