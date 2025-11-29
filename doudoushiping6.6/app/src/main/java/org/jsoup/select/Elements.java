package org.jsoup.select;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21234e;
import org.jsoup.nodes.C21237h;
import org.jsoup.nodes.C21243m;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21201c;

/* loaded from: classes.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    public Elements(int i) {
        super(i);
    }

    public Elements(Collection<Element> collection) {
        super(collection);
    }

    public Elements(List<Element> list) {
        super(list);
    }

    public Elements(Element... elementArr) {
        super(Arrays.asList(elementArr));
    }

    @Override // java.util.ArrayList
    public Elements clone() {
        Elements elements = new Elements(size());
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            elements.add(it2.next().mo2000e());
        }
        return elements;
    }

    public String attr(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.mo2001d(str)) {
                return next.mo1999e(str);
            }
        }
        return "";
    }

    public boolean hasAttr(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            if (it2.next().mo2001d(str)) {
                return true;
            }
        }
        return false;
    }

    public List<String> eachAttr(String str) {
        ArrayList arrayList = new ArrayList(size());
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.mo2001d(str)) {
                arrayList.add(next.mo1999e(str));
            }
        }
        return arrayList;
    }

    public Elements attr(String str, String str2) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo2008a(str, str2);
        }
        return this;
    }

    public Elements removeAttr(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo2003c(str);
        }
        return this;
    }

    public Elements addClass(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2260H(str);
        }
        return this;
    }

    public Elements removeClass(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2258I(str);
        }
        return this;
    }

    public Elements toggleClass(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2256J(str);
        }
        return this;
    }

    public boolean hasClass(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            if (it2.next().m2262G(str)) {
                return true;
            }
        }
        return false;
    }

    public String val() {
        return size() > 0 ? first().m2215ab() : "";
    }

    public Elements val(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2254K(str);
        }
        return this;
    }

    public String text() {
        StringBuilder a = C21201c.m2528a();
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (a.length() != 0) {
                a.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
            a.append(next.m2242U());
        }
        return C21201c.m2523a(a);
    }

    public boolean hasText() {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            if (it2.next().m2239X()) {
                return true;
            }
        }
        return false;
    }

    public List<String> eachText() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.m2239X()) {
                arrayList.add(next.m2242U());
            }
        }
        return arrayList;
    }

    public String html() {
        StringBuilder a = C21201c.m2528a();
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (a.length() != 0) {
                a.append("\n");
            }
            a.append(next.m2214ac());
        }
        return C21201c.m2523a(a);
    }

    public String outerHtml() {
        StringBuilder a = C21201c.m2528a();
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (a.length() != 0) {
                a.append("\n");
            }
            a.append(next.mo2029l());
        }
        return C21201c.m2523a(a);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return outerHtml();
    }

    public Elements tagName(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2186j(str);
        }
        return this;
    }

    public Elements html(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2252L(str);
        }
        return this;
    }

    public Elements prepend(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2176t(str);
        }
        return this;
    }

    public Elements append(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2177s(str);
        }
        return this;
    }

    public Elements before(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo2067P(str);
        }
        return this;
    }

    public Elements after(String str) {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo2068O(str);
        }
        return this;
    }

    public Elements wrap(String str) {
        C21220c.m2335a(str);
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo2069N(str);
        }
        return this;
    }

    public Elements unwrap() {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2047ar();
        }
        return this;
    }

    public Elements empty() {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().mo1998g();
        }
        return this;
    }

    public Elements remove() {
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            it2.next().m2048aq();
        }
        return this;
    }

    public Elements select(String str) {
        return Selector.m1693a(str, this);
    }

    public Elements not(String str) {
        return Selector.m1691a(this, Selector.m1693a(str, this));
    }

    /* renamed from: eq */
    public Elements m1695eq(int i) {
        return size() > i ? new Elements(get(i)) : new Elements();
    }

    /* renamed from: is */
    public boolean m1694is(String str) {
        AbstractC21363c a = C21403f.m1669a(str);
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            if (it2.next().m2198c(a)) {
                return true;
            }
        }
        return false;
    }

    public Elements next() {
        return m1696a(null, true, false);
    }

    public Elements next(String str) {
        return m1696a(str, true, false);
    }

    public Elements nextAll() {
        return m1696a(null, true, true);
    }

    public Elements nextAll(String str) {
        return m1696a(str, true, true);
    }

    public Elements prev() {
        return m1696a(null, false, false);
    }

    public Elements prev(String str) {
        return m1696a(str, false, false);
    }

    public Elements prevAll() {
        return m1696a(null, false, true);
    }

    public Elements prevAll(String str) {
        return m1696a(str, false, true);
    }

    /* renamed from: a */
    private Elements m1696a(String str, boolean z, boolean z2) {
        Elements elements = new Elements();
        AbstractC21363c a = str != null ? C21403f.m1669a(str) : null;
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            do {
                next = z ? next.m2251M() : next.m2248O();
                if (next != null) {
                    if (a == null) {
                        elements.add(next);
                        continue;
                    } else if (next.m2198c(a)) {
                        elements.add(next);
                        continue;
                    } else {
                        continue;
                    }
                }
            } while (z2);
        }
        return elements;
    }

    public Elements parents() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            linkedHashSet.addAll(it2.next().m2268D());
        }
        return new Elements(linkedHashSet);
    }

    public Element first() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public Element last() {
        if (isEmpty()) {
            return null;
        }
        return get(size() - 1);
    }

    public Elements traverse(AbstractC21402e eVar) {
        C21401d.m1674a(eVar, this);
        return this;
    }

    public Elements filter(NodeFilter nodeFilter) {
        C21401d.m1676a(nodeFilter, this);
        return this;
    }

    public List<C21237h> forms() {
        return m1697a(C21237h.class);
    }

    public List<C21233d> comments() {
        return m1697a(C21233d.class);
    }

    public List<C21243m> textNodes() {
        return m1697a(C21243m.class);
    }

    public List<C21234e> dataNodes() {
        return m1697a(C21234e.class);
    }

    /* renamed from: a */
    private <T extends AbstractC21239j> List<T> m1697a(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.getClass().isInstance(cls)) {
                arrayList.add(cls.cast(next));
            } else if (AbstractC21239j.class.isAssignableFrom(cls)) {
                for (int i = 0; i < next.mo1997h(); i++) {
                    AbstractC21239j e = next.m2037e(i);
                    if (cls.isInstance(e)) {
                        arrayList.add(cls.cast(e));
                    }
                }
            }
        }
        return arrayList;
    }
}
