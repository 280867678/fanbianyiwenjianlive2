package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.C3386ld;
import com.google.android.gms.internal.measurement.zzbr;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jz */
/* loaded from: classes.dex */
public final class C3755jz {

    /* renamed from: a */
    private String f21347a;

    /* renamed from: b */
    private zzbr.C3448a f21348b;

    /* renamed from: c */
    private BitSet f21349c;

    /* renamed from: d */
    private BitSet f21350d;

    /* renamed from: e */
    private Map<Integer, Long> f21351e;

    /* renamed from: f */
    private Map<Integer, List<Long>> f21352f;

    /* renamed from: g */
    private final /* synthetic */ C3753jx f21353g;

    private C3755jz(C3753jx jxVar, String str) {
        this.f21353g = jxVar;
        this.f21347a = str;
        this.f21348b = (zzbr.C3448a) ((AbstractC3187ed) zzbr.C3448a.m17139h().m17133a(true).mo17899t());
        this.f21349c = new BitSet();
        this.f21350d = new BitSet();
        this.f21351e = new ArrayMap();
        this.f21352f = new ArrayMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15857a(zzbr.C3462h hVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map) {
        this.f21349c = bitSet;
        this.f21350d = bitSet2;
        this.f21351e = map;
        zzbr.C3462h.C3463a a = zzbr.C3462h.m16777i().m16765b(C3745jp.m15939a(bitSet)).m16768a(C3745jp.m15939a(bitSet2));
        a.m16764c(m15859a());
        this.f21348b = (zzbr.C3448a) ((AbstractC3187ed) zzbr.C3448a.m17139h().m17133a(false).m17134a(hVar).m17135a(a).mo17899t());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15855a(@NonNull AbstractC3761ke keVar) {
        int a = keVar.mo15845a();
        if (keVar.f21377c != null) {
            this.f21350d.set(a, keVar.f21377c.booleanValue());
        }
        if (keVar.f21378d != null) {
            this.f21349c.set(a, keVar.f21378d.booleanValue());
        }
        if (keVar.f21379e != null) {
            Long l = this.f21351e.get(Integer.valueOf(a));
            long longValue = keVar.f21379e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f21351e.put(Integer.valueOf(a), Long.valueOf(longValue));
            }
        }
        if (keVar.f21380f != null) {
            List<Long> list = this.f21352f.get(Integer.valueOf(a));
            if (list == null) {
                list = new ArrayList<>();
                this.f21352f.put(Integer.valueOf(a), list);
            }
            list.add(Long.valueOf(keVar.f21380f.longValue() / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public final zzbr.C3448a m15858a(int i, boolean z, List<Integer> list) {
        zzbr.C3448a.C3449a aVar;
        List<zzbr.C3464i> list2;
        zzbr.C3448a aVar2 = this.f21348b;
        if (aVar2 == null) {
            aVar = zzbr.C3448a.m17139h();
        } else {
            aVar = aVar2.m17988al();
        }
        aVar.m17136a(i);
        zzbr.C3462h.C3463a a = zzbr.C3462h.m16777i().m16765b(C3745jp.m15939a(this.f21349c)).m16768a(C3745jp.m15939a(this.f21350d));
        a.m16764c(m15859a());
        Map<Integer, List<Long>> map = this.f21352f;
        if (map == null) {
            list2 = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Integer num : this.f21352f.keySet()) {
                zzbr.C3464i.C3465a a2 = zzbr.C3464i.m16750e().m16745a(num.intValue());
                List<Long> list3 = this.f21352f.get(num);
                if (list3 != null) {
                    Collections.sort(list3);
                    for (Long l : list3) {
                        a2.m16744a(l.longValue());
                    }
                }
                arrayList.add((zzbr.C3464i) ((AbstractC3187ed) a2.mo17899t()));
            }
            list2 = arrayList;
        }
        if (aVar.m17137a() && (!C3386ld.m17353b() || !this.f21353g.mo15692B_().m15821d(this.f21347a, C3769o.f21469az) || !z)) {
            list2 = m15854a(aVar.m17132b().m16779g(), list2, list);
        }
        a.m16763d(list2);
        aVar.m17135a(a);
        return (zzbr.C3448a) ((AbstractC3187ed) aVar.mo17899t());
    }

    /* renamed from: a */
    private final List<zzbr.C3450b> m15859a() {
        Map<Integer, Long> map = this.f21351e;
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Integer num : this.f21351e.keySet()) {
            int intValue = num.intValue();
            arrayList.add((zzbr.C3450b) ((AbstractC3187ed) zzbr.C3450b.m17123e().m17121a(intValue).m17120a(this.f21351e.get(Integer.valueOf(intValue)).longValue()).mo17899t()));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static List<zzbr.C3464i> m15854a(List<zzbr.C3464i> list, List<zzbr.C3464i> list2, List<Integer> list3) {
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2);
        ArrayMap aVar = new ArrayMap();
        for (zzbr.C3464i iVar : list) {
            if (iVar.m16762a() && iVar.m16751d() > 0) {
                aVar.put(Integer.valueOf(iVar.m16754b()), Long.valueOf(iVar.m16761a(iVar.m16751d() - 1)));
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            zzbr.C3464i iVar2 = (zzbr.C3464i) arrayList.get(i);
            Long l = (Long) aVar.remove(iVar2.m16762a() ? Integer.valueOf(iVar2.m16754b()) : null);
            if (l != null && (list3 == null || !list3.contains(Integer.valueOf(iVar2.m16754b())))) {
                ArrayList arrayList2 = new ArrayList();
                if (l.longValue() < iVar2.m16761a(0)) {
                    arrayList2.add(l);
                }
                arrayList2.addAll(iVar2.m16752c());
                arrayList.set(i, (zzbr.C3464i) ((AbstractC3187ed) iVar2.m17988al().m16746a().m16743a(arrayList2).mo17899t()));
            }
        }
        for (Integer num : aVar.keySet()) {
            arrayList.add((zzbr.C3464i) ((AbstractC3187ed) zzbr.C3464i.m16750e().m16745a(num.intValue()).m16744a(((Long) aVar.get(num)).longValue()).mo17899t()));
        }
        return arrayList;
    }
}
