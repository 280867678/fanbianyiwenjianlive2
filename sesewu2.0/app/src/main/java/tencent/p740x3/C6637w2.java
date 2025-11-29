package tencent.p740x3;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6434h3;
import tencent.p740x3.AbstractC6494m3;
import tencent.p740x3.C6537p0;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.w2 */
/* loaded from: classes.dex */
public final class C6637w2 extends AbstractC6381d3 {

    /* renamed from: m */
    public List<AbstractC6434h3> f24793m;

    /* renamed from: n */
    public final Map<String, List<AbstractC6642w6>> f24794n = new HashMap();

    /* renamed from: o */
    public C6537p0.C6538a f24795o = new C6537p0.C6538a();

    /* renamed from: tencent.x3.w2$a */
    /* loaded from: classes.dex */
    public class C6638a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6642w6 f24796a;

        public C6638a(AbstractC6642w6 w6Var) {
            this.f24796a = w6Var;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            ArrayList<AbstractC6642w6> arrayList;
            boolean z;
            C6637w2 w2Var = C6637w2.this;
            AbstractC6642w6 w6Var = this.f24796a;
            if (w6Var.mo1464a().equals(EnumC6626v6.ANALYTICS_EVENT) && ((C6666y3) w6Var.mo1489f()).f24858g) {
                arrayList = new ArrayList();
                String str = ((C6666y3) w6Var.mo1489f()).f24853b;
                List<AbstractC6642w6> list = w2Var.f24794n.get(str);
                if (((C6666y3) w6Var.mo1489f()).f24859h) {
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    list.add(w6Var);
                    w2Var.f24794n.put(str, list);
                    arrayList.add(w6Var);
                } else if (list == null || list.isEmpty()) {
                    w2Var.m1496p(AbstractC6434h3.f24273f, w6Var);
                } else {
                    C6666y3 y3Var = (C6666y3) list.remove(0).mo1489f();
                    C6666y3 y3Var2 = (C6666y3) w6Var.mo1489f();
                    y3Var2.f24854c = y3Var.f24854c;
                    y3Var2.f24862k = y3Var2.f24860i - y3Var.f24860i;
                    Map<String, String> map = y3Var.f24856e;
                    Map<String, String> map2 = y3Var2.f24856e;
                    if (!(map == null || map2 == null)) {
                        Map<String, String> map3 = y3Var.f24857f;
                        Map<String, String> map4 = y3Var2.f24857f;
                        if (map3.get(C5708a.m2863w("fl.parameter.limit.exceeded")) != null) {
                            map4.putAll(map3);
                            map2.clear();
                        } else {
                            if (!map.isEmpty()) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    if (!map2.containsKey(entry.getKey())) {
                                        map2.put(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            if (map2.size() > 10) {
                                map4.put(C5708a.m2863w("fl.parameter.limit.exceeded.on.endevent"), C5708a.m2863w(String.valueOf(map2.size())));
                                map2.clear();
                                map2.putAll(map);
                            }
                        }
                    }
                    arrayList.add(w6Var);
                }
            } else if (C6637w2.m1495q(w6Var)) {
                Objects.requireNonNull(w2Var);
                arrayList = new ArrayList();
                for (Map.Entry<String, List<AbstractC6642w6>> entry2 : w2Var.f24794n.entrySet()) {
                    for (AbstractC6642w6 w6Var2 : entry2.getValue()) {
                        C6666y3 y3Var3 = (C6666y3) w6Var2.mo1489f();
                        String str2 = y3Var3.f24853b;
                        int i = y3Var3.f24854c;
                        long currentTimeMillis = System.currentTimeMillis();
                        long j = currentTimeMillis - y3Var3.f24860i;
                        Map<String, String> map5 = y3Var3.f24856e;
                        Map<String, String> map6 = y3Var3.f24857f;
                        AtomicInteger atomicInteger = C6649x3.f24817e;
                        arrayList.add(new C6649x3(new C6666y3(str2, i, C6666y3.EnumC6667a.CUSTOM, map5, map6, true, false, currentTimeMillis, SystemClock.elapsedRealtime(), j)));
                        synchronized (w2Var.f24795o) {
                        }
                    }
                }
                arrayList.add(w6Var);
            } else {
                arrayList = new ArrayList();
                arrayList.add(w6Var);
            }
            C6637w2 w2Var2 = C6637w2.this;
            for (AbstractC6642w6 w6Var3 : arrayList) {
                Iterator<AbstractC6434h3> it = w2Var2.f24793m.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    AbstractC6434h3.C6435a a = it.next().mo1575a(w6Var3);
                    if (!a.f24280a.equals(AbstractC6434h3.EnumC6436b.DO_NOT_DROP)) {
                        w2Var2.m1496p(a, w6Var3);
                        z = true;
                        break;
                    }
                    AbstractC6642w6 w6Var4 = a.f24281b;
                    if (w6Var4 != null) {
                        w2Var2.m1608o(w6Var4);
                    }
                }
                if (!z) {
                    w6Var3.mo1493b();
                    w2Var2.m1608o(w6Var3);
                } else {
                    String str3 = "Dropping Frame: " + w6Var3.mo1464a() + ": " + w6Var3.mo1493b();
                }
            }
            C6637w2 w2Var3 = C6637w2.this;
            if (C6637w2.m1495q(this.f24796a)) {
                for (AbstractC6434h3 h3Var : w2Var3.f24793m) {
                    h3Var.mo1576a();
                }
                w2Var3.f24794n.clear();
            }
        }
    }

    public C6637w2(AbstractC6664y2 y2Var) {
        super("DropModule", y2Var);
        ArrayList arrayList = new ArrayList();
        this.f24793m = arrayList;
        arrayList.add(new C6419g3());
        this.f24793m.add(new C6408f3());
        this.f24793m.add(new C6448i3());
        this.f24793m.add(new C6463j3());
        this.f24793m.add(new C6476k3());
    }

    /* renamed from: q */
    public static boolean m1495q(AbstractC6642w6 w6Var) {
        return w6Var.mo1464a().equals(EnumC6626v6.FLUSH_FRAME) && ((C6625v5) w6Var.mo1489f()).f24720c.equals(AbstractC6494m3.EnumC6495a.REASON_SESSION_FINALIZE.f24419j);
    }

    @Override // tencent.p740x3.AbstractC6381d3
    /* renamed from: k */
    public final void mo1486k(AbstractC6642w6 w6Var) {
        mo1542e(new C6638a(w6Var));
    }

    /* renamed from: p */
    public final void m1496p(AbstractC6434h3.C6435a aVar, AbstractC6642w6 w6Var) {
        C6537p0.C6538a aVar2 = this.f24795o;
        w6Var.mo1464a();
        synchronized (aVar2) {
        }
        if (!aVar.f24280a.equals(AbstractC6434h3.EnumC6436b.DROP_STANDARD_EVENTS_COUNT_EXCEEDED)) {
            HashMap hashMap = new HashMap();
            hashMap.put("fl.drop.reason", aVar.f24280a.f24296n);
            hashMap.put("fl.drop.frame.type", String.valueOf(w6Var.mo1464a()));
            C6537p0.m1545a();
        }
    }
}
