package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzii extends zzik {
    public static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public zzii() {
        super(null);
    }

    public /* synthetic */ zzii(zzih zzihVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final void zza(Object obj, long j) {
        Object obj2;
        List list = (List) zzkf.zzn(obj, j);
        if (list instanceof zzig) {
            obj2 = ((zzig) list).zzi();
        } else if (!zza.isAssignableFrom(list.getClass())) {
            if (!(list instanceof zzjd) || !(list instanceof zzhy)) {
                obj2 = Collections.unmodifiableList(list);
            } else {
                zzhy zzhyVar = (zzhy) list;
                if (zzhyVar.zza()) {
                    zzhyVar.zzb();
                    return;
                }
                return;
            }
        } else {
            return;
        }
        zzkf.zzo(obj, j, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.zzik
    public final <E> void zzb(Object obj, Object obj2, long j) {
        ArrayList arrayList;
        List list = (List) zzkf.zzn(obj2, j);
        int size = list.size();
        List list2 = (List) zzkf.zzn(obj, j);
        if (list2.isEmpty()) {
            if (list2 instanceof zzig) {
                list2 = new zzif(size);
            } else if (!(list2 instanceof zzjd) || !(list2 instanceof zzhy)) {
                list2 = new ArrayList(size);
            } else {
                list2 = ((zzhy) list2).zze(size);
            }
            zzkf.zzo(obj, j, list2);
        } else {
            if (zza.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                zzkf.zzo(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof zzka) {
                zzif zzifVar = new zzif(list2.size() + size);
                zzifVar.addAll(zzifVar.size(), (zzka) list2);
                zzkf.zzo(obj, j, zzifVar);
                arrayList = zzifVar;
            } else if ((list2 instanceof zzjd) && (list2 instanceof zzhy)) {
                zzhy zzhyVar = (zzhy) list2;
                if (!zzhyVar.zza()) {
                    list2 = zzhyVar.zze(list2.size() + size);
                    zzkf.zzo(obj, j, list2);
                }
            }
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        zzkf.zzo(obj, j, list);
    }
}
