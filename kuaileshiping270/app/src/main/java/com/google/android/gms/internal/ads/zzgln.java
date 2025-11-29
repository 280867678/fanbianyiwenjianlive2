package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzgln implements zzgmp {
    public static final zzglt zza = new zzgll();
    public final zzglt zzb;

    public zzgln() {
        zzglt zzgltVar;
        zzglt[] zzgltVarArr = new zzglt[2];
        zzgltVarArr[0] = zzgkg.zza();
        try {
            zzgltVar = (zzglt) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzgltVar = zza;
        }
        zzgltVarArr[1] = zzgltVar;
        zzglm zzglmVar = new zzglm(zzgltVarArr);
        zzgkv.zzf(zzglmVar, "messageInfoFactory");
        this.zzb = zzglmVar;
    }

    public static boolean zzb(zzgls zzglsVar) {
        return zzglsVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.ads.zzgmp
    public final <T> zzgmo<T> zza(Class<T> cls) {
        zzgmq.zzG(cls);
        zzgls zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            if (zzgkl.class.isAssignableFrom(cls)) {
                return zzglz.zzc(zzgmq.zzB(), zzgka.zzb(), zzb.zza());
            }
            return zzglz.zzc(zzgmq.zzz(), zzgka.zza(), zzb.zza());
        } else if (zzgkl.class.isAssignableFrom(cls)) {
            if (zzb(zzb)) {
                return zzgly.zzl(cls, zzb, zzgmb.zzb(), zzglj.zze(), zzgmq.zzB(), zzgka.zzb(), zzglr.zzb());
            }
            return zzgly.zzl(cls, zzb, zzgmb.zzb(), zzglj.zze(), zzgmq.zzB(), null, zzglr.zzb());
        } else if (zzb(zzb)) {
            return zzgly.zzl(cls, zzb, zzgmb.zza(), zzglj.zzd(), zzgmq.zzz(), zzgka.zza(), zzglr.zza());
        } else {
            return zzgly.zzl(cls, zzb, zzgmb.zza(), zzglj.zzd(), zzgmq.zzA(), null, zzglr.zza());
        }
    }
}
