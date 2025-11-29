package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class zzgk implements Comparator<zzgr> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzgr zzgrVar, zzgr zzgrVar2) {
        zzgr zzgrVar3 = zzgrVar;
        zzgr zzgrVar4 = zzgrVar2;
        zzgj zzgjVar = new zzgj(zzgrVar3);
        zzgj zzgjVar2 = new zzgj(zzgrVar4);
        while (zzgjVar.hasNext() && zzgjVar2.hasNext()) {
            int compare = Integer.compare(zzgjVar.zza() & 255, zzgjVar2.zza() & 255);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(zzgrVar3.zzc(), zzgrVar4.zzc());
    }
}
