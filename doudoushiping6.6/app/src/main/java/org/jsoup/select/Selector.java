package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Element;

/* loaded from: classes.dex */
public class Selector {
    private Selector() {
    }

    /* renamed from: a */
    public static Elements m1692a(String str, Element element) {
        C21220c.m2335a(str);
        return m1690a(C21403f.m1669a(str), element);
    }

    /* renamed from: a */
    public static Elements m1690a(AbstractC21363c cVar, Element element) {
        C21220c.m2337a(cVar);
        C21220c.m2337a(element);
        return C21357a.m1688a(cVar, element);
    }

    /* renamed from: a */
    public static Elements m1693a(String str, Iterable<Element> iterable) {
        C21220c.m2335a(str);
        C21220c.m2337a(iterable);
        AbstractC21363c a = C21403f.m1669a(str);
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        for (Element element : iterable) {
            Iterator<Element> it2 = m1690a(a, element).iterator();
            while (it2.hasNext()) {
                Element next = it2.next();
                if (!identityHashMap.containsKey(next)) {
                    arrayList.add(next);
                    identityHashMap.put(next, Boolean.TRUE);
                }
            }
        }
        return new Elements((List<Element>) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Elements m1691a(Collection<Element> collection, Collection<Element> collection2) {
        Elements elements = new Elements();
        for (Element element : collection) {
            boolean z = false;
            Iterator<Element> it2 = collection2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (element.equals(it2.next())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* renamed from: b */
    public static Element m1689b(String str, Element element) {
        C21220c.m2335a(str);
        return C21357a.m1687b(C21403f.m1669a(str), element);
    }

    /* loaded from: classes.dex */
    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }
}
