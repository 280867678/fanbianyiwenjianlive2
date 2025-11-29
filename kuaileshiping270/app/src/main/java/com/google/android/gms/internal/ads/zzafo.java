package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzafo {
    @Nullable
    public static zzafm zza(zzwq zzwqVar) throws IOException {
        byte[] bArr;
        zzfd zzfdVar = new zzfd(16);
        if (zzafn.zza(zzwqVar, zzfdVar).zza != 1380533830) {
            return null;
        }
        zzwk zzwkVar = (zzwk) zzwqVar;
        zzwkVar.zzm(zzfdVar.zzH(), 0, 4, false);
        zzfdVar.zzF(0);
        int zze = zzfdVar.zze();
        if (zze != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(zze);
            sb.toString();
            return null;
        }
        zzafn zza = zzafn.zza(zzwqVar, zzfdVar);
        while (zza.zza != 1718449184) {
            zzwkVar.zzl((int) zza.zzb, false);
            zza = zzafn.zza(zzwqVar, zzfdVar);
        }
        zzdy.zzf(zza.zzb >= 16);
        zzwkVar.zzm(zzfdVar.zzH(), 0, 16, false);
        zzfdVar.zzF(0);
        int zzi = zzfdVar.zzi();
        int zzi2 = zzfdVar.zzi();
        int zzh = zzfdVar.zzh();
        int zzh2 = zzfdVar.zzh();
        int zzi3 = zzfdVar.zzi();
        int zzi4 = zzfdVar.zzi();
        int i = ((int) zza.zzb) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            zzwkVar.zzm(bArr2, 0, i, false);
            bArr = bArr2;
        } else {
            bArr = zzfn.zzf;
        }
        return new zzafm(zzi, zzi2, zzh, zzh2, zzi3, zzi4, bArr);
    }
}
