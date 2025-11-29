package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.AbstractC1889tc;
import com.google.android.exoplayer2.util.AbstractC2070yc;
import com.google.android.exoplayer2.util.C1921u9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.jc */
/* loaded from: classes6.dex */
public final class C1530jc extends AbstractC1781qc {
    public List<AbstractC1889tc> OooOOOo;
    public final Map<String, List<AbstractC1499ig>> OooOOo0 = new HashMap();
    public C1921u9.OooO00o OooOOo = new C1921u9.OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.jc$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        public OooO00o(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1530jc.OooOo(C1530jc.this, C1530jc.OooOo0o(C1530jc.this, this.OooO0o));
            C1530jc.OooOoOO(C1530jc.this, this.OooO0o);
        }
    }

    public C1530jc(AbstractC1601lc lcVar) {
        super("DropModule", lcVar);
        ArrayList arrayList = new ArrayList();
        this.OooOOOo = arrayList;
        arrayList.add(new C1852sc());
        this.OooOOOo.add(new C1816rc());
        this.OooOOOo.add(new C1924uc());
        this.OooOOOo.add(new C1960vc());
        this.OooOOOo.add(new C1997wc());
    }

    public static /* synthetic */ void OooOo(C1530jc jcVar, List list) {
        boolean z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1499ig igVar = (AbstractC1499ig) it.next();
            Iterator<AbstractC1889tc> it2 = jcVar.OooOOOo.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC1889tc.OooO00o OooO00o2 = it2.next().OooO00o(igVar);
                if (!OooO00o2.OooO00o.equals(AbstractC1889tc.OooO0O0.DO_NOT_DROP)) {
                    jcVar.OooOoO0(OooO00o2, igVar);
                    z = true;
                    break;
                }
                AbstractC1499ig igVar2 = OooO00o2.OooO0O0;
                if (igVar2 != null) {
                    jcVar.OooOo0(igVar2);
                }
            }
            if (!z) {
                C1779qa.OooO0OO(4, "DropModule", "Adding Frame:" + igVar.OooO0O0());
                jcVar.OooOo0(igVar);
            } else {
                C1779qa.OooO0OO(4, "DropModule", "Dropping Frame: " + igVar.mo938a() + ": " + igVar.OooO0O0());
            }
        }
    }

    public static /* synthetic */ List OooOo0o(C1530jc jcVar, AbstractC1499ig igVar) {
        if (igVar.mo938a().equals(EnumC1430gg.ANALYTICS_EVENT) && ((C1567kd) igVar.mo961f()).OooO0oO) {
            ArrayList arrayList = new ArrayList();
            String str = ((C1567kd) igVar.mo961f()).OooO0O0;
            List<AbstractC1499ig> list = jcVar.OooOOo0.get(str);
            if (((C1567kd) igVar.mo961f()).OooO0oo) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(igVar);
                jcVar.OooOOo0.put(str, list);
                arrayList.add(igVar);
                return arrayList;
            } else if (list == null || list.isEmpty()) {
                jcVar.OooOoO0(AbstractC1889tc.OooO0o, igVar);
                return arrayList;
            } else {
                OooOoO(list.remove(0), igVar);
                arrayList.add(igVar);
                return arrayList;
            }
        } else if (OooOoo(igVar)) {
            return jcVar.OooOoo0(igVar);
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(igVar);
            return arrayList2;
        }
    }

    public static void OooOoO(@NonNull AbstractC1499ig igVar, @NonNull AbstractC1499ig igVar2) {
        C1567kd kdVar = (C1567kd) igVar.mo961f();
        C1567kd kdVar2 = (C1567kd) igVar2.mo961f();
        kdVar2.OooO0OO = kdVar.OooO0OO;
        kdVar2.OooOO0O = kdVar2.OooO - kdVar.OooO;
        Map<String, String> map = kdVar.OooO0o0;
        Map<String, String> map2 = kdVar2.OooO0o0;
        if (!(map == null || map2 == null)) {
            Map<String, String> map3 = kdVar.OooO0o;
            Map<String, String> map4 = kdVar2.OooO0o;
            if (map3.get(C1780qb.OooO0oo("fl.parameter.limit.exceeded")) != null) {
                map4.putAll(map3);
                map2.clear();
                return;
            }
            if (!map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey())) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map2.size() > 10) {
                map4.put(C1780qb.OooO0oo("fl.parameter.limit.exceeded.on.endevent"), C1780qb.OooO0oo(String.valueOf(map2.size())));
                map2.clear();
                map2.putAll(map);
            }
        }
    }

    public static /* synthetic */ void OooOoOO(C1530jc jcVar, AbstractC1499ig igVar) {
        if (OooOoo(igVar)) {
            C1779qa.OooO0OO(4, "DropModule", "Resetting drop rules");
            for (AbstractC1889tc tcVar : jcVar.OooOOOo) {
                tcVar.mo945a();
            }
            C1779qa.OooO0OO(4, "DropModule", "Reset start timed event record");
            jcVar.OooOOo0.clear();
        }
    }

    public static boolean OooOoo(@NonNull AbstractC1499ig igVar) {
        return igVar.mo938a().equals(EnumC1430gg.FLUSH_FRAME) && ((C1464hf) igVar.mo961f()).OooO0OO.equals(AbstractC2070yc.OooO00o.REASON_SESSION_FINALIZE.OooO0Oo);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc
    public final void OooO00o(AbstractC1499ig igVar) {
        OooOO0O(new OooO00o(igVar));
    }

    public final C1921u9.OooO00o OooOo0O() {
        return this.OooOOo;
    }

    public final void OooOoO0(AbstractC1889tc.OooO00o oooO00o, AbstractC1499ig igVar) {
        this.OooOOo.OooO0O0(igVar.mo938a());
        if (!oooO00o.OooO00o.equals(AbstractC1889tc.OooO0O0.DROP_STANDARD_EVENTS_COUNT_EXCEEDED)) {
            HashMap hashMap = new HashMap();
            hashMap.put("fl.drop.reason", oooO00o.OooO00o.OooO0Oo);
            hashMap.put("fl.drop.frame.type", String.valueOf(igVar.mo938a()));
            C1921u9.OooO00o();
            C1921u9.OooO0Oo("Flurry.SDKReport.DropFrame", hashMap);
        }
    }

    public final List<AbstractC1499ig> OooOoo0(@NonNull AbstractC1499ig igVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<AbstractC1499ig>> entry : this.OooOOo0.entrySet()) {
            for (AbstractC1499ig igVar2 : entry.getValue()) {
                C1567kd kdVar = (C1567kd) igVar2.mo961f();
                String str = kdVar.OooO0O0;
                int i = kdVar.OooO0OO;
                long currentTimeMillis = System.currentTimeMillis();
                arrayList.add(C1531jd.OooO0o(str, i, kdVar.OooO0o0, kdVar.OooO0o, currentTimeMillis, currentTimeMillis - kdVar.OooO));
                this.OooOOo.OooO00o();
            }
        }
        arrayList.add(igVar);
        return arrayList;
    }
}
