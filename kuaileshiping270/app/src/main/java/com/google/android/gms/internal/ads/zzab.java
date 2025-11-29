package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzab {
    public static final zzab zzG = new zzab(new zzz());
    public static final zzj<zzab> zza = zzx.zza;
    public final int zzA;
    public final int zzB;
    public final int zzC;
    public final int zzD;
    public final int zzE;
    public final int zzF;
    public int zzH;
    @Nullable
    public final String zzb;
    @Nullable
    public final String zzc;
    @Nullable
    public final String zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    @Nullable
    public final String zzj;
    @Nullable
    public final zzdd zzk;
    @Nullable
    public final String zzl;
    @Nullable
    public final String zzm;
    public final int zzn;
    public final List<byte[]> zzo;
    @Nullable
    public final zzs zzp;
    public final long zzq;
    public final int zzr;
    public final int zzs;
    public final float zzt;
    public final int zzu;
    public final float zzv;
    @Nullable
    public final byte[] zzw;
    public final int zzx;
    @Nullable
    public final zzm zzy;
    public final int zzz;

    public zzab(zzz zzzVar) {
        this.zzb = zzz.zzac(zzzVar);
        this.zzc = zzz.zzad(zzzVar);
        this.zzd = zzfn.zzK(zzz.zzae(zzzVar));
        this.zze = zzz.zzo(zzzVar);
        int i = 0;
        this.zzf = 0;
        this.zzg = zzz.zzd(zzzVar);
        int zzl = zzz.zzl(zzzVar);
        this.zzh = zzl;
        this.zzi = zzl == -1 ? this.zzg : zzl;
        this.zzj = zzz.zzaa(zzzVar);
        this.zzk = zzz.zzZ(zzzVar);
        this.zzl = zzz.zzab(zzzVar);
        this.zzm = zzz.zzaf(zzzVar);
        this.zzn = zzz.zzj(zzzVar);
        this.zzo = zzz.zzag(zzzVar) == null ? Collections.emptyList() : zzz.zzag(zzzVar);
        this.zzp = zzz.zzt(zzzVar);
        this.zzq = zzz.zzr(zzzVar);
        this.zzr = zzz.zzq(zzzVar);
        this.zzs = zzz.zzi(zzzVar);
        this.zzt = zzz.zza(zzzVar);
        this.zzu = zzz.zzm(zzzVar) == -1 ? 0 : zzz.zzm(zzzVar);
        this.zzv = zzz.zzb(zzzVar) == -1.0f ? 1.0f : zzz.zzb(zzzVar);
        this.zzw = zzz.zzah(zzzVar);
        this.zzx = zzz.zzp(zzzVar);
        this.zzy = zzz.zzs(zzzVar);
        this.zzz = zzz.zze(zzzVar);
        this.zzA = zzz.zzn(zzzVar);
        this.zzB = zzz.zzk(zzzVar);
        this.zzC = zzz.zzg(zzzVar) == -1 ? 0 : zzz.zzg(zzzVar);
        this.zzD = zzz.zzh(zzzVar) != -1 ? zzz.zzh(zzzVar) : i;
        this.zzE = zzz.zzc(zzzVar);
        this.zzF = (zzz.zzf(zzzVar) != 0 || this.zzp == null) ? zzz.zzf(zzzVar) : 1;
    }

    public final boolean equals(@Nullable Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && zzab.class == obj.getClass()) {
            zzab zzabVar = (zzab) obj;
            int i2 = this.zzH;
            if ((i2 == 0 || (i = zzabVar.zzH) == 0 || i2 == i) && this.zze == zzabVar.zze && this.zzg == zzabVar.zzg && this.zzh == zzabVar.zzh && this.zzn == zzabVar.zzn && this.zzq == zzabVar.zzq && this.zzr == zzabVar.zzr && this.zzs == zzabVar.zzs && this.zzu == zzabVar.zzu && this.zzx == zzabVar.zzx && this.zzz == zzabVar.zzz && this.zzA == zzabVar.zzA && this.zzB == zzabVar.zzB && this.zzC == zzabVar.zzC && this.zzD == zzabVar.zzD && this.zzE == zzabVar.zzE && this.zzF == zzabVar.zzF && Float.compare(this.zzt, zzabVar.zzt) == 0 && Float.compare(this.zzv, zzabVar.zzv) == 0 && zzfn.zzP(this.zzb, zzabVar.zzb) && zzfn.zzP(this.zzc, zzabVar.zzc) && zzfn.zzP(this.zzj, zzabVar.zzj) && zzfn.zzP(this.zzl, zzabVar.zzl) && zzfn.zzP(this.zzm, zzabVar.zzm) && zzfn.zzP(this.zzd, zzabVar.zzd) && Arrays.equals(this.zzw, zzabVar.zzw) && zzfn.zzP(this.zzk, zzabVar.zzk) && zzfn.zzP(this.zzy, zzabVar.zzy) && zzfn.zzP(this.zzp, zzabVar.zzp) && zzd(zzabVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzH;
        if (i != 0) {
            return i;
        }
        String str = this.zzb;
        int i2 = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 527) * 31;
        String str2 = this.zzc;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.zzd;
        int hashCode3 = (((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.zze) * 961) + this.zzg) * 31) + this.zzh) * 31;
        String str4 = this.zzj;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zzdd zzddVar = this.zzk;
        int hashCode5 = (hashCode4 + (zzddVar == null ? 0 : zzddVar.hashCode())) * 31;
        String str5 = this.zzl;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zzm;
        if (str6 != null) {
            i2 = str6.hashCode();
        }
        int floatToIntBits = ((((((((((((((((((((((((((((((hashCode6 + i2) * 31) + this.zzn) * 31) + ((int) this.zzq)) * 31) + this.zzr) * 31) + this.zzs) * 31) + Float.floatToIntBits(this.zzt)) * 31) + this.zzu) * 31) + Float.floatToIntBits(this.zzv)) * 31) + this.zzx) * 31) + this.zzz) * 31) + this.zzA) * 31) + this.zzB) * 31) + this.zzC) * 31) + this.zzD) * 31) + this.zzE) * 31) + this.zzF;
        this.zzH = floatToIntBits;
        return floatToIntBits;
    }

    public final String toString() {
        String str = this.zzb;
        String str2 = this.zzc;
        String str3 = this.zzl;
        String str4 = this.zzm;
        String str5 = this.zzj;
        int i = this.zzi;
        String str6 = this.zzd;
        int i2 = this.zzr;
        int i3 = this.zzs;
        float f = this.zzt;
        int i4 = this.zzz;
        int i5 = this.zzA;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        int length3 = String.valueOf(str3).length();
        int length4 = String.valueOf(str4).length();
        StringBuilder sb = new StringBuilder(length + 104 + length2 + length3 + length4 + String.valueOf(str5).length() + String.valueOf(str6).length());
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(f);
        sb.append("], [");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append("])");
        return sb.toString();
    }

    public final int zza() {
        int i;
        int i2 = this.zzr;
        if (i2 == -1 || (i = this.zzs) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final zzz zzb() {
        return new zzz(this, null);
    }

    public final zzab zzc(int i) {
        zzz zzzVar = new zzz(this, null);
        zzzVar.zzA(i);
        return new zzab(zzzVar);
    }

    public final boolean zzd(zzab zzabVar) {
        if (this.zzo.size() != zzabVar.zzo.size()) {
            return false;
        }
        for (int i = 0; i < this.zzo.size(); i++) {
            if (!Arrays.equals(this.zzo.get(i), zzabVar.zzo.get(i))) {
                return false;
            }
        }
        return true;
    }
}
