package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

public final class zzfkp extends zzfjm<zzfkp> implements Cloneable {
    private byte[] zzpqh = zzfjv.zzpnv;
    private String zzpqi = "";
    private byte[][] zzpqj = zzfjv.zzpnu;
    private boolean zzpqk = false;

    public zzfkp() {
        this.zzpnc = null;
        this.zzpfd = -1;
    }

    /* access modifiers changed from: private */
    /* renamed from: zzday */
    public zzfkp clone() {
        try {
            zzfkp zzfkp = (zzfkp) super.clone();
            byte[][] bArr = this.zzpqj;
            if (bArr != null && bArr.length > 0) {
                zzfkp.zzpqj = (byte[][]) bArr.clone();
            }
            return zzfkp;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfkp)) {
            return false;
        }
        zzfkp zzfkp = (zzfkp) obj;
        if (!Arrays.equals(this.zzpqh, zzfkp.zzpqh)) {
            return false;
        }
        String str = this.zzpqi;
        if (str == null) {
            if (zzfkp.zzpqi != null) {
                return false;
            }
        } else if (!str.equals(zzfkp.zzpqi)) {
            return false;
        }
        if (zzfjq.zza(this.zzpqj, zzfkp.zzpqj) && this.zzpqk == zzfkp.zzpqk) {
            return (this.zzpnc == null || this.zzpnc.isEmpty()) ? zzfkp.zzpnc == null || zzfkp.zzpnc.isEmpty() : this.zzpnc.equals(zzfkp.zzpnc);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + Arrays.hashCode(this.zzpqh)) * 31;
        String str = this.zzpqi;
        int i = 0;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + zzfjq.zzd(this.zzpqj)) * 31) + (this.zzpqk ? 1231 : 1237)) * 31;
        if (this.zzpnc != null && !this.zzpnc.isEmpty()) {
            i = this.zzpnc.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zza(zzfjj zzfjj) throws IOException {
        while (true) {
            int zzcvt = zzfjj.zzcvt();
            if (zzcvt == 0) {
                return this;
            }
            if (zzcvt == 10) {
                this.zzpqh = zzfjj.readBytes();
            } else if (zzcvt == 18) {
                int zzb = zzfjv.zzb(zzfjj, 18);
                byte[][] bArr = this.zzpqj;
                int length = bArr == null ? 0 : bArr.length;
                byte[][] bArr2 = new byte[(zzb + length)][];
                if (length != 0) {
                    System.arraycopy(this.zzpqj, 0, bArr2, 0, length);
                }
                while (length < bArr2.length - 1) {
                    bArr2[length] = zzfjj.readBytes();
                    zzfjj.zzcvt();
                    length++;
                }
                bArr2[length] = zzfjj.readBytes();
                this.zzpqj = bArr2;
            } else if (zzcvt == 24) {
                this.zzpqk = zzfjj.zzcvz();
            } else if (zzcvt == 34) {
                this.zzpqi = zzfjj.readString();
            } else if (!super.zza(zzfjj, zzcvt)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final void zza(zzfjk zzfjk) throws IOException {
        if (!Arrays.equals(this.zzpqh, zzfjv.zzpnv)) {
            zzfjk.zzc(1, this.zzpqh);
        }
        byte[][] bArr = this.zzpqj;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            while (true) {
                byte[][] bArr2 = this.zzpqj;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    zzfjk.zzc(2, bArr3);
                }
                i++;
            }
        }
        boolean z = this.zzpqk;
        if (z) {
            zzfjk.zzl(3, z);
        }
        String str = this.zzpqi;
        if (str != null && !str.equals("")) {
            zzfjk.zzn(4, this.zzpqi);
        }
        super.zza(zzfjk);
    }

    /* Return type fixed from 'com.google.android.gms.internal.zzfjm' to match base method */
    @Override // com.google.android.gms.internal.zzfjm
    public final /* synthetic */ zzfkp zzdaf() throws CloneNotSupportedException {
        return (zzfkp) clone();
    }

    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final /* synthetic */ zzfjs zzdag() throws CloneNotSupportedException {
        return (zzfkp) clone();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfjm, com.google.android.gms.internal.zzfjs
    public final int zzq() {
        int zzq = super.zzq();
        if (!Arrays.equals(this.zzpqh, zzfjv.zzpnv)) {
            zzq += zzfjk.zzd(1, this.zzpqh);
        }
        byte[][] bArr = this.zzpqj;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte[][] bArr2 = this.zzpqj;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i3++;
                    i2 += zzfjk.zzbg(bArr3);
                }
                i++;
            }
            zzq = zzq + i2 + (i3 * 1);
        }
        if (this.zzpqk) {
            zzq += zzfjk.zzlg(3) + 1;
        }
        String str = this.zzpqi;
        return (str == null || str.equals("")) ? zzq : zzq + zzfjk.zzo(4, this.zzpqi);
    }
}
