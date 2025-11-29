package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes6.dex */
public final class zzglh extends zzglj {
    public zzglh() {
        super(null);
    }

    public /* synthetic */ zzglh(zzglg zzglgVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final <L> List<L> zza(Object obj, long j) {
        zzgku zzgkuVar = (zzgku) zzgnp.zzh(obj, j);
        if (zzgkuVar.zzc()) {
            return zzgkuVar;
        }
        int size = zzgkuVar.size();
        zzgku zzd = zzgkuVar.zzd(size == 0 ? 10 : size + size);
        zzgnp.zzv(obj, j, zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final void zzb(Object obj, long j) {
        ((zzgku) zzgnp.zzh(obj, j)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    @Override // com.google.android.gms.internal.ads.zzglj
    public final <E> void zzc(Object obj, Object obj2, long j) {
        zzgku<E> zzgkuVar = (zzgku) zzgnp.zzh(obj, j);
        zzgku<E> zzgkuVar2 = (zzgku) zzgnp.zzh(obj2, j);
        int size = zzgkuVar.size();
        int size2 = zzgkuVar2.size();
        zzgku<E> zzgkuVar3 = zzgkuVar;
        zzgkuVar3 = zzgkuVar;
        if (size > 0 && size2 > 0) {
            boolean zzc = zzgkuVar.zzc();
            zzgku<E> zzgkuVar4 = zzgkuVar;
            if (!zzc) {
                zzgkuVar4 = zzgkuVar.zzd(size2 + size);
            }
            zzgkuVar4.addAll(zzgkuVar2);
            zzgkuVar3 = zzgkuVar4;
        }
        if (size > 0) {
            zzgkuVar2 = zzgkuVar3;
        }
        zzgnp.zzv(obj, j, zzgkuVar2);
    }
}
