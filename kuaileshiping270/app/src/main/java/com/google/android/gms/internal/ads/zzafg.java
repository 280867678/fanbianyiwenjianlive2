package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzafg {
    public final List<zzab> zza;
    public final zzxt[] zzb;

    public zzafg(List<zzab> list) {
        this.zza = list;
        this.zzb = new zzxt[list.size()];
    }

    public final void zza(long j, zzfd zzfdVar) {
        if (zzfdVar.zza() >= 9) {
            int zze = zzfdVar.zze();
            int zze2 = zzfdVar.zze();
            int zzk = zzfdVar.zzk();
            if (zze == 434 && zze2 == 1195456820 && zzk == 3) {
                zzwh.zzb(j, zzfdVar, this.zzb);
            }
        }
    }

    public final void zzb(zzws zzwsVar, zzafd zzafdVar) {
        for (int i = 0; i < this.zzb.length; i++) {
            zzafdVar.zzc();
            zzxt zzv = zzwsVar.zzv(zzafdVar.zza(), 3);
            zzab zzabVar = this.zza.get(i);
            String str = zzabVar.zzm;
            boolean z = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z = false;
            }
            String valueOf = String.valueOf(str);
            zzdy.zze(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            zzz zzzVar = new zzz();
            zzzVar.zzH(zzafdVar.zzb());
            zzzVar.zzS(str);
            zzzVar.zzU(zzabVar.zze);
            zzzVar.zzK(zzabVar.zzd);
            zzzVar.zzu(zzabVar.zzE);
            zzzVar.zzI(zzabVar.zzo);
            zzv.zzk(zzzVar.zzY());
            this.zzb[i] = zzv;
        }
    }
}
