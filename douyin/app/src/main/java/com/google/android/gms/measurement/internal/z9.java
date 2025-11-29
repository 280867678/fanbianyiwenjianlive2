package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import b.b.a;
import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.zzbr;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class z9 {

    /* renamed from: a  reason: collision with root package name */
    private String f6696a;

    /* renamed from: b  reason: collision with root package name */
    private zzbr.a f6697b;

    /* renamed from: c  reason: collision with root package name */
    private BitSet f6698c;

    /* renamed from: d  reason: collision with root package name */
    private BitSet f6699d;
    private Map<Integer, Long> e;
    private Map<Integer, List<Long>> f;
    private final /* synthetic */ x9 g;

    private z9(x9 x9Var, String str) {
        this.g = x9Var;
        this.f6696a = str;
        this.f6697b = (zzbr.a) zzbr.a.v().a(true).u();
        this.f6698c = new BitSet();
        this.f6699d = new BitSet();
        this.e = new a();
        this.f = new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(zzbr.h hVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map) {
        this.f6698c = bitSet;
        this.f6699d = bitSet2;
        this.e = map;
        zzbr.h.a a2 = zzbr.h.w().b(p9.a(bitSet)).a(p9.a(bitSet2));
        a2.c(a());
        this.f6697b = (zzbr.a) zzbr.a.v().a(false).a(hVar).a(a2).u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ z9(x9 x9Var, String str, aa aaVar) {
        this(x9Var, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(@NonNull ea eaVar) {
        int a2 = eaVar.a();
        Boolean bool = eaVar.f6477c;
        if (bool != null) {
            this.f6699d.set(a2, bool.booleanValue());
        }
        Boolean bool2 = eaVar.f6478d;
        if (bool2 != null) {
            this.f6698c.set(a2, bool2.booleanValue());
        }
        if (eaVar.e != null) {
            Long l = this.e.get(Integer.valueOf(a2));
            long longValue = eaVar.e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.e.put(Integer.valueOf(a2), Long.valueOf(longValue));
            }
        }
        if (eaVar.f != null) {
            List<Long> list = this.f.get(Integer.valueOf(a2));
            if (list == null) {
                list = new ArrayList<>();
                this.f.put(Integer.valueOf(a2), list);
            }
            list.add(Long.valueOf(eaVar.f.longValue() / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public final zzbr.a a(int i, boolean z, List<Integer> list) {
        zzbr.a.C0231a aVar;
        List<zzbr.i> list2;
        zzbr.a aVar2 = this.f6697b;
        if (aVar2 == null) {
            aVar = zzbr.a.v();
        } else {
            aVar = aVar2.j();
        }
        aVar.a(i);
        zzbr.h.a a2 = zzbr.h.w().b(p9.a(this.f6698c)).a(p9.a(this.f6699d));
        a2.c(a());
        Map<Integer, List<Long>> map = this.f;
        if (map == null) {
            list2 = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Integer num : this.f.keySet()) {
                zzbr.i.a a3 = zzbr.i.q().a(num.intValue());
                List<Long> list3 = this.f.get(num);
                if (list3 != null) {
                    Collections.sort(list3);
                    for (Long l : list3) {
                        a3.a(l.longValue());
                    }
                }
                arrayList.add((zzbr.i) a3.u());
            }
            list2 = arrayList;
        }
        if (aVar.zza() && (!db.a() || !this.g.m().d(this.f6696a, o.D0) || !z)) {
            list2 = a(aVar.k().s(), list2, list);
        }
        a2.d(list2);
        aVar.a(a2);
        return (zzbr.a) aVar.u();
    }

    private final List<zzbr.b> a() {
        Map<Integer, Long> map = this.e;
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Integer num : this.e.keySet()) {
            int intValue = num.intValue();
            arrayList.add((zzbr.b) zzbr.b.q().a(intValue).a(this.e.get(Integer.valueOf(intValue)).longValue()).u());
        }
        return arrayList;
    }

    private static List<zzbr.i> a(List<zzbr.i> list, List<zzbr.i> list2, List<Integer> list3) {
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2);
        a aVar = new a();
        for (zzbr.i iVar : list) {
            if (iVar.zza() && iVar.p() > 0) {
                aVar.put(Integer.valueOf(iVar.n()), Long.valueOf(iVar.b(iVar.p() - 1)));
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            zzbr.i iVar2 = (zzbr.i) arrayList.get(i);
            Long l = (Long) aVar.remove(iVar2.zza() ? Integer.valueOf(iVar2.n()) : null);
            if (l != null && (list3 == null || !list3.contains(Integer.valueOf(iVar2.n())))) {
                ArrayList arrayList2 = new ArrayList();
                if (l.longValue() < iVar2.b(0)) {
                    arrayList2.add(l);
                }
                arrayList2.addAll(iVar2.o());
                arrayList.set(i, (zzbr.i) iVar2.j().zza().a(arrayList2).u());
            }
        }
        for (Integer num : aVar.keySet()) {
            arrayList.add((zzbr.i) zzbr.i.q().a(num.intValue()).a(((Long) aVar.get(num)).longValue()).u());
        }
        return arrayList;
    }
}
