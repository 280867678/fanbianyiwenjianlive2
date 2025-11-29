package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public class zzgjb extends zzgja {
    public final byte[] zza;

    public zzgjb(byte[] bArr) {
        if (bArr != null) {
            this.zza = bArr;
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgjf) || zzd() != ((zzgjf) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzgjb)) {
            return obj.equals(this);
        }
        zzgjb zzgjbVar = (zzgjb) obj;
        int zzr = zzr();
        int zzr2 = zzgjbVar.zzr();
        if (zzr == 0 || zzr2 == 0 || zzr == zzr2) {
            return zzg(zzgjbVar, 0, zzd());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgja
    public final boolean zzg(zzgjf zzgjfVar, int i, int i2) {
        if (i2 <= zzgjfVar.zzd()) {
            int i3 = i + i2;
            if (i3 > zzgjfVar.zzd()) {
                int zzd = zzgjfVar.zzd();
                StringBuilder sb = new StringBuilder(59);
                sb.append("Ran off end of other: ");
                sb.append(i);
                sb.append(", ");
                sb.append(i2);
                sb.append(", ");
                sb.append(zzd);
                throw new IllegalArgumentException(sb.toString());
            } else if (!(zzgjfVar instanceof zzgjb)) {
                return zzgjfVar.zzk(i, i3).equals(zzk(0, i2));
            } else {
                zzgjb zzgjbVar = (zzgjb) zzgjfVar;
                byte[] bArr = this.zza;
                byte[] bArr2 = zzgjbVar.zza;
                int zzc = zzc() + i2;
                int zzc2 = zzc();
                int zzc3 = zzgjbVar.zzc() + i;
                while (zzc2 < zzc) {
                    if (bArr[zzc2] != bArr2[zzc3]) {
                        return false;
                    }
                    zzc2++;
                    zzc3++;
                }
                return true;
            }
        } else {
            int zzd2 = zzd();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i2);
            sb2.append(zzd2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final int zzi(int i, int i2, int i3) {
        return zzgkv.zzd(i, this.zza, zzc() + i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final int zzj(int i, int i2, int i3) {
        int zzc = zzc() + i2;
        return zzgnu.zzf(i, this.zza, zzc, i3 + zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final zzgjf zzk(int i, int i2) {
        int zzq = zzgjf.zzq(i, i2, zzd());
        return zzq == 0 ? zzgjf.zzb : new zzgiy(this.zza, zzc() + i, zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final zzgjn zzl() {
        return zzgjn.zzH(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final String zzm(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final ByteBuffer zzn() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final void zzo(zzgit zzgitVar) throws IOException {
        ((zzgjp) zzgitVar).zzc(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzgjf
    public final boolean zzp() {
        int zzc = zzc();
        return zzgnu.zzj(this.zza, zzc, zzd() + zzc);
    }
}
