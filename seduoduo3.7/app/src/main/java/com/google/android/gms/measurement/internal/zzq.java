package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzms;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzq {

    /* renamed from: a */
    public String f21997a;

    /* renamed from: b */
    public boolean f21998b;

    /* renamed from: c */
    public zzcd.zzi f21999c;

    /* renamed from: d */
    public BitSet f22000d;

    /* renamed from: e */
    public BitSet f22001e;

    /* renamed from: f */
    public Map<Integer, Long> f22002f;

    /* renamed from: g */
    public Map<Integer, List<Long>> f22003g;

    /* renamed from: h */
    public final /* synthetic */ zzo f22004h;

    public zzq(zzo zzoVar, String str) {
        this.f22004h = zzoVar;
        this.f21997a = str;
        this.f21998b = true;
        this.f22000d = new BitSet();
        this.f22001e = new BitSet();
        this.f22002f = new ArrayMap();
        this.f22003g = new ArrayMap();
    }

    /* renamed from: a */
    public final void m21945a(@NonNull zzv zzvVar) {
        int a = zzvVar.mo21941a();
        Boolean bool = zzvVar.f22017c;
        if (bool != null) {
            this.f22001e.set(a, bool.booleanValue());
        }
        Boolean bool2 = zzvVar.f22018d;
        if (bool2 != null) {
            this.f22000d.set(a, bool2.booleanValue());
        }
        if (zzvVar.f22019e != null) {
            Long l = this.f22002f.get(Integer.valueOf(a));
            long longValue = zzvVar.f22019e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f22002f.put(Integer.valueOf(a), Long.valueOf(longValue));
            }
        }
        if (zzvVar.f22020f != null) {
            List<Long> list = this.f22003g.get(Integer.valueOf(a));
            if (list == null) {
                list = new ArrayList<>();
                this.f22003g.put(Integer.valueOf(a), list);
            }
            if (zzvVar.mo21933b()) {
                list.clear();
            }
            if (zzms.m22977a() && this.f22004h.m22337l().m21918d(this.f21997a, zzat.f21176ea) && zzvVar.mo21932c()) {
                list.clear();
            }
            if (!zzms.m22977a() || !this.f22004h.m22337l().m21918d(this.f21997a, zzat.f21176ea)) {
                list.add(Long.valueOf(zzvVar.f22020f.longValue() / 1000));
                return;
            }
            long longValue2 = zzvVar.f22020f.longValue() / 1000;
            if (!list.contains(Long.valueOf(longValue2))) {
                list.add(Long.valueOf(longValue2));
            }
        }
    }

    public zzq(zzo zzoVar, String str, zzcd.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.f22004h = zzoVar;
        this.f21997a = str;
        this.f22000d = bitSet;
        this.f22001e = bitSet2;
        this.f22002f = map;
        this.f22003g = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.f22003g.put(num, arrayList);
            }
        }
        this.f21998b = false;
        this.f21999c = zziVar;
    }

    public /* synthetic */ zzq(zzo zzoVar, String str, zzcd.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, zzr zzrVar) {
        this(zzoVar, str, zziVar, bitSet, bitSet2, map, map2);
    }

    public /* synthetic */ zzq(zzo zzoVar, String str, zzr zzrVar) {
        this(zzoVar, str);
    }

    @NonNull
    /* renamed from: a */
    public final zzcd.zza m21947a(int i) {
        ArrayList arrayList;
        List list;
        zzcd.zza.C5460zza u = zzcd.zza.m24426u();
        u.m24424a(i);
        u.m24421a(this.f21998b);
        zzcd.zzi zziVar = this.f21999c;
        if (zziVar != null) {
            u.m24422a(zziVar);
        }
        zzcd.zzi.zza a = zzcd.zzi.m24022v().m24014b(zzkt.m22044a(this.f22000d)).m24017a(zzkt.m22044a(this.f22001e));
        Map<Integer, Long> map = this.f22002f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f22002f.keySet()) {
                int intValue = num.intValue();
                arrayList2.add((zzcd.zzb) zzcd.zzb.m24412r().m24410a(intValue).m24409a(this.f22002f.get(Integer.valueOf(intValue)).longValue()).mo23467z());
            }
            arrayList = arrayList2;
        }
        a.m24013c(arrayList);
        Map<Integer, List<Long>> map2 = this.f22003g;
        if (map2 == null) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f22003g.keySet()) {
                zzcd.zzj.zza a2 = zzcd.zzj.m24001r().m23999a(num2.intValue());
                List<Long> list2 = this.f22003g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    a2.m23998a(list2);
                }
                arrayList3.add((zzcd.zzj) a2.mo23467z());
            }
            list = arrayList3;
        }
        a.m24012d(list);
        u.m24423a(a);
        return (zzcd.zza) u.mo23467z();
    }

    /* renamed from: a */
    public static /* synthetic */ BitSet m21946a(zzq zzqVar) {
        return zzqVar.f22000d;
    }
}
