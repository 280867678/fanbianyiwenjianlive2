package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzij extends zzik {
    public zzij() {
        super(null);
    }

    public /* synthetic */ zzij(zzih zzihVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final void zza(Object obj, long j) {
        ((zzhy) zzkf.zzn(obj, j)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    @Override // com.google.android.gms.internal.measurement.zzik
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zzhy<E> zzhyVar = (zzhy) zzkf.zzn(obj, j);
        zzhy<E> zzhyVar2 = (zzhy) zzkf.zzn(obj2, j);
        int size = zzhyVar.size();
        int size2 = zzhyVar2.size();
        zzhy<E> zzhyVar3 = zzhyVar;
        zzhyVar3 = zzhyVar;
        if (size > 0 && size2 > 0) {
            boolean zza = zzhyVar.zza();
            zzhy<E> zzhyVar4 = zzhyVar;
            if (!zza) {
                zzhyVar4 = zzhyVar.zze(size2 + size);
            }
            zzhyVar4.addAll(zzhyVar2);
            zzhyVar3 = zzhyVar4;
        }
        if (size > 0) {
            zzhyVar2 = zzhyVar3;
        }
        zzkf.zzo(obj, j, zzhyVar2);
    }
}
