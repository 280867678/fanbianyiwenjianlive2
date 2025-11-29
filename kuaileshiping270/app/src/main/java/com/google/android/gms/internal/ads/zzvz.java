package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzvz {
    public final List<byte[]> zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final float zze;
    @Nullable
    public final String zzf;

    public zzvz(List<byte[]> list, int i, int i2, int i3, float f, @Nullable String str) {
        this.zza = list;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = f;
        this.zzf = str;
    }

    public static zzvz zza(zzfd zzfdVar) throws zzbj {
        String str;
        float f;
        int i;
        int i2;
        try {
            zzfdVar.zzG(4);
            int zzk = (zzfdVar.zzk() & 3) + 1;
            if (zzk != 3) {
                ArrayList arrayList = new ArrayList();
                int zzk2 = zzfdVar.zzk() & 31;
                for (int i3 = 0; i3 < zzk2; i3++) {
                    arrayList.add(zzb(zzfdVar));
                }
                int zzk3 = zzfdVar.zzk();
                for (int i4 = 0; i4 < zzk3; i4++) {
                    arrayList.add(zzb(zzfdVar));
                }
                if (zzk2 > 0) {
                    zzet zzd = zzeu.zzd((byte[]) arrayList.get(0), zzk + 1, ((byte[]) arrayList.get(0)).length);
                    i2 = zzd.zze;
                    i = zzd.zzf;
                    f = zzd.zzg;
                    str = zzea.zza(zzd.zza, zzd.zzb, zzd.zzc);
                } else {
                    str = null;
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new zzvz(arrayList, zzk, i2, i, f, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzbj.zza("Error parsing AVC config", e);
        }
    }

    public static byte[] zzb(zzfd zzfdVar) {
        int zzo = zzfdVar.zzo();
        int zzc = zzfdVar.zzc();
        zzfdVar.zzG(zzo);
        return zzea.zzc(zzfdVar.zzH(), zzc, zzo);
    }
}
