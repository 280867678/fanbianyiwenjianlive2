package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzaes {
    public final List<zzab> zza;
    public final zzxt[] zzb;

    public zzaes(List<zzab> list) {
        this.zza = list;
        this.zzb = new zzxt[list.size()];
    }

    public final void zza(long j, zzfd zzfdVar) {
        zzwh.zza(j, zzfdVar, this.zzb);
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
            String str2 = zzabVar.zzb;
            if (str2 == null) {
                str2 = zzafdVar.zzb();
            }
            zzz zzzVar = new zzz();
            zzzVar.zzH(str2);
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
