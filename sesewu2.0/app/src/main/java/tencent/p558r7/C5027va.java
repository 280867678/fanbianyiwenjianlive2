package tencent.p558r7;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tencent.p465o7.C3911q4;
import tencent.p465o7.C3926r4;
import tencent.p465o7.C3933rb;
import tencent.p465o7.C3941s4;
import tencent.p465o7.C3956t4;
import tencent.p465o7.C4000w3;
import tencent.p465o7.C4015x3;
import tencent.p465o7.C4029y3;
import tencent.p465o7.C4043z3;
import tencent.p643u.ArrayMap;
import tencent.p643u.MapCollections;
import tencent.p643u.SimpleArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.va */
/* loaded from: classes.dex */
public final class C5027va {

    /* renamed from: a */
    public String f19490a;

    /* renamed from: b */
    public boolean f19491b;

    /* renamed from: c */
    public C3926r4 f19492c;

    /* renamed from: d */
    public BitSet f19493d;

    /* renamed from: e */
    public BitSet f19494e;

    /* renamed from: f */
    public Map f19495f;

    /* renamed from: g */
    public Map f19496g;

    /* renamed from: h */
    public final /* synthetic */ C4775ab f19497h;

    public /* synthetic */ C5027va(C4775ab abVar, String str) {
        this.f19497h = abVar;
        this.f19490a = str;
        this.f19491b = true;
        this.f19493d = new BitSet();
        this.f19494e = new BitSet();
        this.f19495f = new ArrayMap();
        this.f19496g = new ArrayMap();
    }

    /* renamed from: a */
    public final C4015x3 m3913a(int i) {
        ArrayList arrayList;
        List list;
        C4000w3 t = C4015x3.m5576t();
        if (t.f16030c) {
            t.m5787k();
            t.f16030c = false;
        }
        C4015x3.m5572x((C4015x3) t.f16029b, i);
        boolean z = this.f19491b;
        if (t.f16030c) {
            t.m5787k();
            t.f16030c = false;
        }
        C4015x3.m5582A((C4015x3) t.f16029b, z);
        C3926r4 r4Var = this.f19492c;
        if (r4Var != null) {
            if (t.f16030c) {
                t.m5787k();
                t.f16030c = false;
            }
            C4015x3.m5570z((C4015x3) t.f16029b, r4Var);
        }
        C3911q4 x = C3926r4.m5745x();
        List F = C4883ja.m4143F(this.f19493d);
        if (x.f16030c) {
            x.m5787k();
            x.f16030c = false;
        }
        C3926r4.m5756H((C3926r4) x.f16029b, F);
        List F2 = C4883ja.m4143F(this.f19494e);
        if (x.f16030c) {
            x.m5787k();
            x.f16030c = false;
        }
        C3926r4.m5758F((C3926r4) x.f16029b, F2);
        Map map = this.f19495f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f19495f.keySet()) {
                int intValue = num.intValue();
                Long l = (Long) this.f19495f.get(Integer.valueOf(intValue));
                if (l != null) {
                    C4029y3 u = C4043z3.m5494u();
                    if (u.f16030c) {
                        u.m5787k();
                        u.f16030c = false;
                    }
                    C4043z3.m5492w((C4043z3) u.f16029b, intValue);
                    long longValue = l.longValue();
                    if (u.f16030c) {
                        u.m5787k();
                        u.f16030c = false;
                    }
                    C4043z3.m5491x((C4043z3) u.f16029b, longValue);
                    arrayList2.add((C4043z3) u.m5789i());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            if (x.f16030c) {
                x.m5787k();
                x.f16030c = false;
            }
            C3926r4.m5754J((C3926r4) x.f16029b, arrayList);
        }
        Map map2 = this.f19496g;
        if (map2 == null) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f19496g.keySet()) {
                C3941s4 v = C3956t4.m5692v();
                int intValue2 = num2.intValue();
                if (v.f16030c) {
                    v.m5787k();
                    v.f16030c = false;
                }
                C3956t4.m5689y((C3956t4) v.f16029b, intValue2);
                List list2 = (List) this.f19496g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    if (v.f16030c) {
                        v.m5787k();
                        v.f16030c = false;
                    }
                    C3956t4.m5688z((C3956t4) v.f16029b, list2);
                }
                arrayList3.add((C3956t4) v.m5789i());
            }
            list = arrayList3;
        }
        if (x.f16030c) {
            x.m5787k();
            x.f16030c = false;
        }
        C3926r4.m5752L((C3926r4) x.f16029b, list);
        if (t.f16030c) {
            t.m5787k();
            t.f16030c = false;
        }
        C4015x3.m5571y((C4015x3) t.f16029b, (C3926r4) x.m5789i());
        return (C4015x3) t.m5789i();
    }

    /* renamed from: b */
    public final void m3912b(AbstractC5063ya yaVar) {
        int a = yaVar.mo3883a();
        Boolean bool = yaVar.f19567c;
        if (bool != null) {
            this.f19494e.set(a, bool.booleanValue());
        }
        Boolean bool2 = yaVar.f19568d;
        if (bool2 != null) {
            this.f19493d.set(a, bool2.booleanValue());
        }
        if (yaVar.f19569e != null) {
            Map map = this.f19495f;
            Integer valueOf = Integer.valueOf(a);
            Long l = (Long) map.get(valueOf);
            long longValue = yaVar.f19569e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f19495f.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (yaVar.f19570f != null) {
            Map map2 = this.f19496g;
            Integer valueOf2 = Integer.valueOf(a);
            List list = (List) map2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                this.f19496g.put(valueOf2, list);
            }
            if (yaVar.mo3881c()) {
                list.clear();
            }
            C3933rb.m5729b();
            C4836g gVar = this.f19497h.f18755a.f18955g;
            String str = this.f19490a;
            C4912m3 m3Var = C4924n3.f19156Y;
            if (gVar.m4241v(str, m3Var) && yaVar.mo3882b()) {
                list.clear();
            }
            C3933rb.m5729b();
            if (this.f19497h.f18755a.f18955g.m4241v(this.f19490a, m3Var)) {
                Long valueOf3 = Long.valueOf(yaVar.f19570f.longValue() / 1000);
                if (!list.contains(valueOf3)) {
                    list.add(valueOf3);
                    return;
                }
                return;
            }
            list.add(Long.valueOf(yaVar.f19570f.longValue() / 1000));
        }
    }

    public /* synthetic */ C5027va(C4775ab abVar, String str, C3926r4 r4Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2) {
        this.f19497h = abVar;
        this.f19490a = str;
        this.f19493d = bitSet;
        this.f19494e = bitSet2;
        this.f19495f = map;
        this.f19496g = new ArrayMap();
        Iterator it = ((MapCollections.C5541c) ((ArrayMap) map2).keySet()).iterator();
        while (true) {
            MapCollections.C5539a aVar = (MapCollections.C5539a) it;
            if (aVar.hasNext()) {
                Integer num = (Integer) aVar.next();
                ArrayList arrayList = new ArrayList();
                arrayList.add((Long) ((SimpleArrayMap) map2).get(num));
                this.f19496g.put(num, arrayList);
            } else {
                this.f19491b = false;
                this.f19492c = r4Var;
                return;
            }
        }
    }
}
