package cn.jiguang.p101bg;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import cn.jiguang.p102bh.C1093l;
import cn.jiguang.p104bj.C1116b;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.Callable;

/* renamed from: cn.jiguang.bg.i */
/* loaded from: classes.dex */
public class CallableC1067i implements Callable<C1071l> {

    /* renamed from: a */
    private LinkedHashSet<C1065g> f5678a = new LinkedHashSet<>();

    /* renamed from: b */
    private C1069k f5679b;

    public CallableC1067i(C1069k kVar) {
        this.f5679b = kVar;
    }

    /* renamed from: a */
    private LinkedHashSet<C1065g> m20178a(Context context) {
        LinkedHashSet<C1065g> b = C1065g.m20190b((String) C1193b.m19325a(context, C1192a.m19373R()));
        return (b == null || b.isEmpty()) ? C1065g.m20192a(C1055a.m20231b()) : b;
    }

    /* renamed from: a */
    private void m20176a(C1075p pVar, C1064f fVar) {
        LinkedHashSet<C1065g> a = C1065g.m20192a(C1055a.m20234a());
        a.removeAll(this.f5678a);
        LinkedList<C1065g> a2 = C1191i.m19395a(a);
        C1037c.m20344c("Sis", "main sis: sis host=" + a2);
        for (C1065g gVar : a2) {
            if (m20177a(gVar, pVar, fVar)) {
                return;
            }
        }
        C1065g a3 = C1065g.m20194a((String) C1193b.m19325a(this.f5679b.f5687a, C1192a.m19360b(true)));
        C1037c.m20344c("Sis", "main sis: last good sis v4 address=" + a3);
        if (!m20177a(a3, pVar, fVar)) {
            C1065g a4 = C1065g.m20194a((String) C1193b.m19325a(this.f5679b.f5687a, C1192a.m19360b(false)));
            C1037c.m20344c("Sis", "main sis: last good sis v6 address=" + a4);
            m20177a(a4, pVar, fVar);
        }
    }

    /* renamed from: a */
    private boolean m20177a(C1065g gVar, C1075p pVar, C1064f fVar) {
        InetAddress[] b;
        if (pVar.m20142a()) {
            return true;
        }
        if (!(gVar == null || !gVar.m20195a() || this.f5678a.contains(gVar) || (b = C1116b.m19873a().m19867b(this.f5679b.f5687a, gVar.f5672a, 3000L, this.f5679b.m20166a())) == null || b.length == 0)) {
            Iterator it2 = C1191i.m19395a(Arrays.asList(b)).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                InetAddress inetAddress = (InetAddress) it2.next();
                if (!pVar.m20142a()) {
                    C1065g gVar2 = new C1065g(inetAddress, gVar.f5673b);
                    if (!this.f5678a.contains(gVar2) && fVar.m20199a(gVar2)) {
                        this.f5678a.add(gVar2);
                        pVar.m20138a((Callable<?>) new CallableC1074o(this.f5679b, pVar, fVar));
                        break;
                    }
                } else {
                    return true;
                }
            }
            this.f5678a.add(gVar);
        }
        return false;
    }

    /* renamed from: b */
    private void m20175b(C1075p pVar, C1064f fVar) {
        LinkedHashSet<C1065g> a = m20178a(this.f5679b.f5687a);
        a.removeAll(this.f5678a);
        LinkedList<C1065g> a2 = C1191i.m19395a(a);
        C1037c.m20344c("Sis", "main sis: default sis" + a2);
        for (C1065g gVar : a2) {
            if (m20177a(gVar, pVar, fVar)) {
                return;
            }
        }
        LinkedHashSet<C1065g> a3 = C1093l.m20018a().m20015a(C1055a.m20229c(), 10000L);
        a2.clear();
        if (a3 != null) {
            a3.removeAll(this.f5678a);
            a2 = C1191i.m19395a(a3);
        }
        C1037c.m20344c("Sis", "main sis: sis srv" + a2);
        Iterator it2 = a2.iterator();
        while (it2.hasNext() && !m20177a((C1065g) it2.next(), pVar, fVar)) {
        }
    }

    /* renamed from: a */
    public C1071l call() {
        C1064f fVar = new C1064f();
        C1075p pVar = new C1075p(5, 2000, null, "ss");
        m20176a(pVar, fVar);
        C1037c.m20344c("Sis", "main sis: after host and last good, wait Result");
        Object a = pVar.m20141a(JConstants.MIN);
        if (a instanceof C1071l) {
            return (C1071l) a;
        }
        m20175b(pVar, fVar);
        C1037c.m20344c("Sis", "main sis: after default and srv, wait Result");
        Object a2 = pVar.m20141a(JConstants.MIN);
        pVar.m20137a(false);
        if (a2 instanceof C1071l) {
            return (C1071l) a2;
        }
        return null;
    }
}
