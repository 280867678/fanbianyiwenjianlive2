package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzio implements zzji {
    public static final zziu zzb = new zzim();
    public final zziu zza;

    public zzio() {
        zziu zziuVar;
        zziu[] zziuVarArr = new zziu[2];
        zziuVarArr[0] = zzhm.zza();
        try {
            zziuVar = (zziu) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zziuVar = zzb;
        }
        zziuVarArr[1] = zziuVar;
        zzin zzinVar = new zzin(zziuVarArr);
        zzhz.zzb(zzinVar, "messageInfoFactory");
        this.zza = zzinVar;
    }

    public static boolean zzb(zzit zzitVar) {
        return zzitVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzji
    public final <T> zzjh<T> zza(Class<T> cls) {
        zzjj.zza(cls);
        zzit zzc = this.zza.zzc(cls);
        if (zzc.zza()) {
            if (zzhr.class.isAssignableFrom(cls)) {
                return zzja.zzf(zzjj.zzC(), zzhg.zza(), zzc.zzb());
            }
            return zzja.zzf(zzjj.zzA(), zzhg.zzb(), zzc.zzb());
        } else if (zzhr.class.isAssignableFrom(cls)) {
            if (zzb(zzc)) {
                return zziz.zzk(cls, zzc, zzjc.zzb(), zzik.zzd(), zzjj.zzC(), zzhg.zza(), zzis.zzb());
            }
            return zziz.zzk(cls, zzc, zzjc.zzb(), zzik.zzd(), zzjj.zzC(), null, zzis.zzb());
        } else if (zzb(zzc)) {
            return zziz.zzk(cls, zzc, zzjc.zza(), zzik.zzc(), zzjj.zzA(), zzhg.zzb(), zzis.zza());
        } else {
            return zziz.zzk(cls, zzc, zzjc.zza(), zzik.zzc(), zzjj.zzB(), null, zzis.zza());
        }
    }
}
