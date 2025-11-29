package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.Element;
import org.jsoup.select.NodeFilter;

/* renamed from: org.jsoup.select.d */
/* loaded from: classes.dex */
public class C21401d {
    /* renamed from: a */
    public static void m1675a(AbstractC21402e eVar, AbstractC21239j jVar) {
        AbstractC21239j jVar2 = jVar;
        int i = 0;
        while (jVar2 != null) {
            eVar.mo1673a(jVar2, i);
            if (jVar2.mo1997h() > 0) {
                jVar2 = jVar2.m2037e(0);
                i++;
            } else {
                while (jVar2.m2045at() == null && i > 0) {
                    eVar.mo1672b(jVar2, i);
                    jVar2 = jVar2.m2050ao();
                    i--;
                }
                eVar.mo1672b(jVar2, i);
                if (jVar2 != jVar) {
                    jVar2 = jVar2.m2045at();
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m1674a(AbstractC21402e eVar, Elements elements) {
        C21220c.m2337a(eVar);
        C21220c.m2337a(elements);
        Iterator<Element> it2 = elements.iterator();
        while (it2.hasNext()) {
            m1675a(eVar, it2.next());
        }
    }

    /* renamed from: a */
    public static NodeFilter.FilterResult m1677a(NodeFilter nodeFilter, AbstractC21239j jVar) {
        AbstractC21239j jVar2 = jVar;
        int i = 0;
        while (jVar2 != null) {
            NodeFilter.FilterResult a = nodeFilter.mo1686a(jVar2, i);
            if (a == NodeFilter.FilterResult.STOP) {
                return a;
            }
            if (a != NodeFilter.FilterResult.CONTINUE || jVar2.mo1997h() <= 0) {
                while (jVar2.m2045at() == null && i > 0) {
                    if ((a == NodeFilter.FilterResult.CONTINUE || a == NodeFilter.FilterResult.SKIP_CHILDREN) && (a = nodeFilter.mo1684b(jVar2, i)) == NodeFilter.FilterResult.STOP) {
                        return a;
                    }
                    AbstractC21239j ao = jVar2.m2050ao();
                    i--;
                    if (a == NodeFilter.FilterResult.REMOVE) {
                        jVar2.m2048aq();
                    }
                    a = NodeFilter.FilterResult.CONTINUE;
                    jVar2 = ao;
                }
                if ((a == NodeFilter.FilterResult.CONTINUE || a == NodeFilter.FilterResult.SKIP_CHILDREN) && (a = nodeFilter.mo1684b(jVar2, i)) == NodeFilter.FilterResult.STOP) {
                    return a;
                }
                if (jVar2 == jVar) {
                    return a;
                }
                AbstractC21239j at = jVar2.m2045at();
                if (a == NodeFilter.FilterResult.REMOVE) {
                    jVar2.m2048aq();
                }
                jVar2 = at;
            } else {
                jVar2 = jVar2.m2037e(0);
                i++;
            }
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    /* renamed from: a */
    public static void m1676a(NodeFilter nodeFilter, Elements elements) {
        C21220c.m2337a(nodeFilter);
        C21220c.m2337a(elements);
        Iterator<Element> it2 = elements.iterator();
        while (it2.hasNext() && m1677a(nodeFilter, it2.next()) != NodeFilter.FilterResult.STOP) {
        }
    }
}
