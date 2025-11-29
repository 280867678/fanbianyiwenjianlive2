package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cw */
/* loaded from: classes.dex */
final class C3151cw implements Comparator<zzdu> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzdu zzduVar, zzdu zzduVar2) {
        int b;
        int b2;
        zzdu zzduVar3 = zzduVar;
        zzdu zzduVar4 = zzduVar2;
        AbstractC3160de deVar = (AbstractC3160de) zzduVar3.iterator();
        AbstractC3160de deVar2 = (AbstractC3160de) zzduVar4.iterator();
        while (deVar.hasNext() && deVar2.hasNext()) {
            b = zzdu.m16694b(deVar.mo18091a());
            b2 = zzdu.m16694b(deVar2.mo18091a());
            int compare = Integer.compare(b, b2);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(zzduVar3.zza(), zzduVar4.zza());
    }
}
