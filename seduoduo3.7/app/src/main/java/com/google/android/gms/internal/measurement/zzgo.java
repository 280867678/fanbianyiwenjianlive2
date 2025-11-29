package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgo implements Comparator<zzgm> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgm zzgmVar, zzgm zzgmVar2) {
        int b;
        int b2;
        zzgm zzgmVar3 = zzgmVar;
        zzgm zzgmVar4 = zzgmVar2;
        zzgv zzgvVar = (zzgv) zzgmVar3.iterator();
        zzgv zzgvVar2 = (zzgv) zzgmVar4.iterator();
        while (zzgvVar.hasNext() && zzgvVar2.hasNext()) {
            b = zzgm.m23781b(zzgvVar.mo23774b());
            b2 = zzgm.m23781b(zzgvVar2.mo23774b());
            int compare = Integer.compare(b, b2);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(zzgmVar3.mo23767b(), zzgmVar4.mo23767b());
    }
}
