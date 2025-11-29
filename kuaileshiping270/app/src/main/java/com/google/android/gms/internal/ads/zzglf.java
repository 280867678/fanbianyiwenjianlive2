package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzglf extends zzglj {
    public static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public zzglf() {
        super(null);
    }

    public /* synthetic */ zzglf(zzgle zzgleVar) {
        super(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L> List<L> zzf(Object obj, long j, int i) {
        zzglc zzglcVar;
        List<L> list;
        List<L> list2 = (List) zzgnp.zzh(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zzgld) {
                list = new zzglc(i);
            } else if (!(list2 instanceof zzgmc) || !(list2 instanceof zzgku)) {
                list = new ArrayList<>(i);
            } else {
                list = ((zzgku) list2).zzd(i);
            }
            zzgnp.zzv(obj, j, list);
            return list;
        }
        if (zza.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i);
            arrayList.addAll(list2);
            zzgnp.zzv(obj, j, arrayList);
            zzglcVar = arrayList;
        } else if (list2 instanceof zzgnk) {
            zzglc zzglcVar2 = new zzglc(list2.size() + i);
            zzglcVar2.addAll(zzglcVar2.size(), (zzgnk) list2);
            zzgnp.zzv(obj, j, zzglcVar2);
            zzglcVar = zzglcVar2;
        } else if (!(list2 instanceof zzgmc) || !(list2 instanceof zzgku)) {
            return list2;
        } else {
            zzgku zzgkuVar = (zzgku) list2;
            if (zzgkuVar.zzc()) {
                return list2;
            }
            zzgku zzd = zzgkuVar.zzd(list2.size() + i);
            zzgnp.zzv(obj, j, zzd);
            return zzd;
        }
        return zzglcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final <L> List<L> zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final void zzb(Object obj, long j) {
        Object obj2;
        List list = (List) zzgnp.zzh(obj, j);
        if (list instanceof zzgld) {
            obj2 = ((zzgld) list).zze();
        } else if (!zza.isAssignableFrom(list.getClass())) {
            if (!(list instanceof zzgmc) || !(list instanceof zzgku)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                zzgku zzgkuVar = (zzgku) list;
                if (zzgkuVar.zzc()) {
                    zzgkuVar.zzb();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        zzgnp.zzv(obj, j, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzglj
    public final <E> void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzgnp.zzh(obj2, j);
        List zzf = zzf(obj, j, list.size());
        int size = zzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            zzf.addAll(list);
        }
        if (size > 0) {
            list = zzf;
        }
        zzgnp.zzv(obj, j, list);
    }
}
