package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class zzakf extends zzakd<Integer, Object> {
    public String zza;
    public long zzb;
    public String zzc;
    public String zzd;
    public String zze;

    public zzakf() {
        this.zza = ExifInterface.LONGITUDE_EAST;
        this.zzb = -1L;
        this.zzc = ExifInterface.LONGITUDE_EAST;
        this.zzd = ExifInterface.LONGITUDE_EAST;
        this.zze = ExifInterface.LONGITUDE_EAST;
    }

    @Override // com.google.android.gms.internal.ads.zzakd
    public final HashMap<Integer, Object> zzb() {
        HashMap<Integer, Object> hashMap = new HashMap<>();
        hashMap.put(0, this.zza);
        hashMap.put(4, this.zze);
        hashMap.put(3, this.zzd);
        hashMap.put(2, this.zzc);
        hashMap.put(1, Long.valueOf(this.zzb));
        return hashMap;
    }

    public zzakf(String str) {
        String str2 = ExifInterface.LONGITUDE_EAST;
        this.zza = str2;
        long j = -1;
        this.zzb = -1L;
        this.zzc = str2;
        this.zzd = str2;
        this.zze = str2;
        HashMap zza = zzakd.zza(str);
        if (zza != null) {
            this.zza = zza.get(0) == null ? str2 : (String) zza.get(0);
            this.zzb = zza.get(1) != null ? ((Long) zza.get(1)).longValue() : j;
            this.zzc = zza.get(2) == null ? str2 : (String) zza.get(2);
            this.zzd = zza.get(3) == null ? str2 : (String) zza.get(3);
            this.zze = zza.get(4) != null ? (String) zza.get(4) : str2;
        }
    }
}
