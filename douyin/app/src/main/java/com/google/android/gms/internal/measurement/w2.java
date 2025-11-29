package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class w2 implements Comparator<zzdu> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzdu zzduVar, zzdu zzduVar2) {
        int b2;
        int b3;
        zzdu zzduVar3 = zzduVar;
        zzdu zzduVar4 = zzduVar2;
        e3 e3Var = (e3) zzduVar3.iterator();
        e3 e3Var2 = (e3) zzduVar4.iterator();
        while (e3Var.hasNext() && e3Var2.hasNext()) {
            b2 = zzdu.b(e3Var.zza());
            b3 = zzdu.b(e3Var2.zza());
            int compare = Integer.compare(b2, b3);
            if (compare != 0) {
                return compare;
            }
        }
        return Integer.compare(zzduVar3.zza(), zzduVar4.zza());
    }
}
