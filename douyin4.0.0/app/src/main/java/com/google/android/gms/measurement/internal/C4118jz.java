package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.C3749ld;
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
public final class C4118jz {

    /* renamed from: a */
    private String f23373a;

    /* renamed from: b */
    private zzbr.C3811a f23374b;

    /* renamed from: c */
    private BitSet f23375c;

    /* renamed from: d */
    private BitSet f23376d;

    /* renamed from: e */
    private Map<Integer, Long> f23377e;

    /* renamed from: f */
    private Map<Integer, List<Long>> f23378f;

    /* renamed from: g */
    private final /* synthetic */ C4116jx f23379g;

    private C4118jz(C4116jx jxVar, String str) {
        this.f23379g = jxVar;
        this.f23373a = str;
        this.f23374b = (zzbr.C3811a) ((AbstractC3550ed) zzbr.C3811a.m19724h().m19718a(true).mo20484t());
        this.f23375c = new BitSet();
        this.f23376d = new BitSet();
        this.f23377e = new ArrayMap();
        this.f23378f = new ArrayMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18442a(zzbr.C3825h hVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map) {
        this.f23375c = bitSet;
        this.f23376d = bitSet2;
        this.f23377e = map;
        zzbr.C3825h.C3826a a = zzbr.C3825h.m19362i().m19350b(C4108jp.m18524a(bitSet)).m19353a(C4108jp.m18524a(bitSet2));
        a.m19349c(m18444a());
        this.f23374b = (zzbr.C3811a) ((AbstractC3550ed) zzbr.C3811a.m19724h().m19718a(false).m19719a(hVar).m19720a(a).mo20484t());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18440a(@NonNull AbstractC4124ke keVar) {
        int a = keVar.mo18430a();
        if (keVar.f23403c != null) {
            this.f23376d.set(a, keVar.f23403c.booleanValue());
        }
        if (keVar.f23404d != null) {
            this.f23375c.set(a, keVar.f23404d.booleanValue());
        }
        if (keVar.f23405e != null) {
            Long l = this.f23377e.get(Integer.valueOf(a));
            long longValue = keVar.f23405e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f23377e.put(Integer.valueOf(a), Long.valueOf(longValue));
            }
        }
        if (keVar.f23406f != null) {
            List<Long> list = this.f23378f.get(Integer.valueOf(a));
            if (list == null) {
                list = new ArrayList<>();
                this.f23378f.put(Integer.valueOf(a), list);
            }
            list.add(Long.valueOf(keVar.f23406f.longValue() / 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public final zzbr.C3811a m18443a(int i, boolean z, List<Integer> list) {
        zzbr.C3811a.C3812a aVar;
        List<zzbr.C3827i> list2;
        zzbr.C3811a aVar2 = this.f23374b;
        if (aVar2 == null) {
            aVar = zzbr.C3811a.m19724h();
        } else {
            aVar = aVar2.m20573al();
        }
        aVar.m19721a(i);
        zzbr.C3825h.C3826a a = zzbr.C3825h.m19362i().m19350b(C4108jp.m18524a(this.f23375c)).m19353a(C4108jp.m18524a(this.f23376d));
        a.m19349c(m18444a());
        Map<Integer, List<Long>> map = this.f23378f;
        if (map == null) {
            list2 = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Integer num : this.f23378f.keySet()) {
                zzbr.C3827i.C3828a a2 = zzbr.C3827i.m19335e().m19330a(num.intValue());
                List<Long> list3 = this.f23378f.get(num);
                if (list3 != null) {
                    Collections.sort(list3);
                    for (Long l : list3) {
                        a2.m19329a(l.longValue());
                    }
                }
                arrayList.add((zzbr.C3827i) ((AbstractC3550ed) a2.mo20484t()));
            }
            list2 = arrayList;
        }
        if (aVar.m19722a() && (!C3749ld.m19938b() || !this.f23379g.mo18278A_().m18406d(this.f23373a, C4132o.f23495az) || !z)) {
            list2 = m18439a(aVar.m19717b().m19364g(), list2, list);
        }
        a.m19348d(list2);
        aVar.m19720a(a);
        return (zzbr.C3811a) ((AbstractC3550ed) aVar.mo20484t());
    }

    /* renamed from: a */
    private final List<zzbr.C3813b> m18444a() {
        Map<Integer, Long> map = this.f23377e;
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Integer num : this.f23377e.keySet()) {
            int intValue = num.intValue();
            arrayList.add((zzbr.C3813b) ((AbstractC3550ed) zzbr.C3813b.m19708e().m19706a(intValue).m19705a(this.f23377e.get(Integer.valueOf(intValue)).longValue()).mo20484t()));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static List<zzbr.C3827i> m18439a(List<zzbr.C3827i> list, List<zzbr.C3827i> list2, List<Integer> list3) {
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2);
        ArrayMap aVar = new ArrayMap();
        for (zzbr.C3827i iVar : list) {
            if (iVar.m19347a() && iVar.m19336d() > 0) {
                aVar.put(Integer.valueOf(iVar.m19339b()), Long.valueOf(iVar.m19346a(iVar.m19336d() - 1)));
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            zzbr.C3827i iVar2 = (zzbr.C3827i) arrayList.get(i);
            Long l = (Long) aVar.remove(iVar2.m19347a() ? Integer.valueOf(iVar2.m19339b()) : null);
            if (l != null && (list3 == null || !list3.contains(Integer.valueOf(iVar2.m19339b())))) {
                ArrayList arrayList2 = new ArrayList();
                if (l.longValue() < iVar2.m19346a(0)) {
                    arrayList2.add(l);
                }
                arrayList2.addAll(iVar2.m19337c());
                arrayList.set(i, (zzbr.C3827i) ((AbstractC3550ed) iVar2.m20573al().m19331a().m19328a(arrayList2).mo20484t()));
            }
        }
        for (Integer num : aVar.keySet()) {
            arrayList.add((zzbr.C3827i) ((AbstractC3550ed) zzbr.C3827i.m19335e().m19330a(num.intValue()).m19329a(((Long) aVar.get(num)).longValue()).mo20484t()));
        }
        return arrayList;
    }
}
