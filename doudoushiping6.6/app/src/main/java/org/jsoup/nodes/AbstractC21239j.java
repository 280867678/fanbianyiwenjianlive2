package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;
import org.jsoup.select.AbstractC21402e;
import org.jsoup.select.C21401d;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;

/* renamed from: org.jsoup.nodes.j */
/* loaded from: classes.dex */
public abstract class AbstractC21239j implements Cloneable {

    /* renamed from: d */
    static final String f65949d = "";

    /* renamed from: e */
    AbstractC21239j f65950e;

    /* renamed from: f */
    int f65951f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public void mo2070G() {
    }

    /* renamed from: a */
    public abstract String mo2011a();

    /* renamed from: a */
    abstract void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException;

    /* renamed from: b */
    abstract void mo2006b(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException;

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: g */
    public abstract AbstractC21239j mo1998g();

    /* renamed from: h */
    public abstract int mo1997h();

    /* renamed from: i */
    public abstract String mo1996i();

    /* renamed from: i */
    protected abstract void mo2033i(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public abstract List<AbstractC21239j> mo2026t();

    /* renamed from: u */
    protected abstract boolean mo2025u();

    /* renamed from: v */
    public abstract C21227b mo2024v();

    /* renamed from: ak */
    public boolean m2054ak() {
        return this.f65950e != null;
    }

    /* renamed from: e */
    public String mo1999e(String str) {
        C21220c.m2337a((Object) str);
        if (!mo2025u()) {
            return "";
        }
        String d = mo2024v().m2115d(str);
        return d.length() > 0 ? d : str.startsWith("abs:") ? mo2005b(str.substring(4)) : "";
    }

    /* renamed from: a */
    public AbstractC21239j mo2008a(String str, String str2) {
        mo2024v().m2117c(C21241k.m2022b(this).m1794d().m1809b(str), str2);
        return this;
    }

    /* renamed from: d */
    public boolean mo2001d(String str) {
        C21220c.m2337a((Object) str);
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (mo2024v().m2108h(substring) && !mo2005b(substring).equals("")) {
                return true;
            }
        }
        return mo2024v().m2108h(str);
    }

    /* renamed from: c */
    public AbstractC21239j mo2003c(String str) {
        C21220c.m2337a((Object) str);
        mo2024v().m2111f(str);
        return this;
    }

    /* renamed from: aj */
    public AbstractC21239j mo2055aj() {
        Iterator<C21226a> it2 = mo2024v().iterator();
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
        return this;
    }

    /* renamed from: Q */
    public void m2066Q(String str) {
        C21220c.m2337a((Object) str);
        mo2033i(str);
    }

    /* renamed from: b */
    public String mo2005b(String str) {
        C21220c.m2335a(str);
        return !mo2001d(str) ? "" : C21201c.m2525a(mo1996i(), mo1999e(str));
    }

    /* renamed from: e */
    public AbstractC21239j m2037e(int i) {
        return mo2026t().get(i);
    }

    /* renamed from: al */
    public List<AbstractC21239j> m2053al() {
        return Collections.unmodifiableList(mo2026t());
    }

    /* renamed from: am */
    public List<AbstractC21239j> m2052am() {
        List<AbstractC21239j> t = mo2026t();
        ArrayList arrayList = new ArrayList(t.size());
        for (AbstractC21239j jVar : t) {
            arrayList.add(jVar.clone());
        }
        return arrayList;
    }

    /* renamed from: an */
    protected AbstractC21239j[] m2051an() {
        return (AbstractC21239j[]) mo2026t().toArray(new AbstractC21239j[0]);
    }

    /* renamed from: ai */
    public AbstractC21239j mo2056ai() {
        return this.f65950e;
    }

    /* renamed from: ao */
    public final AbstractC21239j m2050ao() {
        return this.f65950e;
    }

    /* renamed from: ah */
    public AbstractC21239j mo2057ah() {
        AbstractC21239j jVar = this;
        while (true) {
            AbstractC21239j jVar2 = jVar.f65950e;
            if (jVar2 == null) {
                return jVar;
            }
            jVar = jVar2;
        }
    }

    /* renamed from: ap */
    public Document m2049ap() {
        AbstractC21239j ah = mo2057ah();
        if (ah instanceof Document) {
            return (Document) ah;
        }
        return null;
    }

    /* renamed from: aq */
    public void m2048aq() {
        C21220c.m2337a(this.f65950e);
        this.f65950e.mo2031j(this);
    }

    /* renamed from: P */
    public AbstractC21239j mo2067P(String str) {
        m2064a(this.f65951f, str);
        return this;
    }

    /* renamed from: i */
    public AbstractC21239j mo2032i(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        C21220c.m2337a(this.f65950e);
        this.f65950e.m2042b(this.f65951f, jVar);
        return this;
    }

    /* renamed from: O */
    public AbstractC21239j mo2068O(String str) {
        m2064a(this.f65951f + 1, str);
        return this;
    }

    /* renamed from: h */
    public AbstractC21239j mo2034h(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        C21220c.m2337a(this.f65950e);
        this.f65950e.m2042b(this.f65951f + 1, jVar);
        return this;
    }

    /* renamed from: a */
    private void m2064a(int i, String str) {
        C21220c.m2337a((Object) str);
        C21220c.m2337a(this.f65950e);
        this.f65950e.m2042b(i, (AbstractC21239j[]) C21241k.m2022b(this).m1804a(str, mo2056ai() instanceof Element ? (Element) mo2056ai() : null, mo1996i()).toArray(new AbstractC21239j[0]));
    }

    /* renamed from: N */
    public AbstractC21239j mo2069N(String str) {
        C21220c.m2335a(str);
        List<AbstractC21239j> a = C21241k.m2022b(this).m1804a(str, mo2056ai() instanceof Element ? (Element) mo2056ai() : null, mo1996i());
        AbstractC21239j jVar = a.get(0);
        if (!(jVar instanceof Element)) {
            return null;
        }
        Element element = (Element) jVar;
        Element a2 = m2061a(element);
        this.f65950e.m2060a(this, element);
        a2.m2059a(this);
        if (a.size() > 0) {
            for (int i = 0; i < a.size(); i++) {
                AbstractC21239j jVar2 = a.get(i);
                jVar2.f65950e.mo2031j(jVar2);
                element.m2221a(jVar2);
            }
        }
        return this;
    }

    /* renamed from: ar */
    public AbstractC21239j m2047ar() {
        C21220c.m2337a(this.f65950e);
        List<AbstractC21239j> t = mo2026t();
        AbstractC21239j jVar = t.size() > 0 ? t.get(0) : null;
        this.f65950e.m2042b(this.f65951f, m2051an());
        m2048aq();
        return jVar;
    }

    /* renamed from: a */
    private Element m2061a(Element element) {
        Elements F = element.m2264F();
        return F.size() > 0 ? m2061a(F.get(0)) : element;
    }

    /* renamed from: k */
    public void m2030k(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        C21220c.m2337a(this.f65950e);
        this.f65950e.m2060a(this, jVar);
    }

    /* renamed from: l */
    protected void m2028l(AbstractC21239j jVar) {
        C21220c.m2337a(jVar);
        AbstractC21239j jVar2 = this.f65950e;
        if (jVar2 != null) {
            jVar2.mo2031j(this);
        }
        this.f65950e = jVar;
    }

    /* renamed from: a */
    protected void m2060a(AbstractC21239j jVar, AbstractC21239j jVar2) {
        C21220c.m2333a(jVar.f65950e == this);
        C21220c.m2337a(jVar2);
        AbstractC21239j jVar3 = jVar2.f65950e;
        if (jVar3 != null) {
            jVar3.mo2031j(jVar2);
        }
        int i = jVar.f65951f;
        mo2026t().set(i, jVar2);
        jVar2.f65950e = this;
        jVar2.m2036f(i);
        jVar.f65950e = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void mo2031j(AbstractC21239j jVar) {
        C21220c.m2333a(jVar.f65950e == this);
        int i = jVar.f65951f;
        mo2026t().remove(i);
        m2065a(i);
        jVar.f65950e = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m2059a(AbstractC21239j... jVarArr) {
        List<AbstractC21239j> t = mo2026t();
        for (AbstractC21239j jVar : jVarArr) {
            m2027m(jVar);
            t.add(jVar);
            jVar.m2036f(t.size() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m2042b(int i, AbstractC21239j... jVarArr) {
        C21220c.m2337a((Object) jVarArr);
        if (jVarArr.length != 0) {
            List<AbstractC21239j> t = mo2026t();
            AbstractC21239j ai = jVarArr[0].mo2056ai();
            if (ai == null || ai.mo1997h() != jVarArr.length) {
                C21220c.m2331a((Object[]) jVarArr);
                for (AbstractC21239j jVar : jVarArr) {
                    m2027m(jVar);
                }
                t.addAll(i, Arrays.asList(jVarArr));
                m2065a(i);
                return;
            }
            List<AbstractC21239j> al = ai.m2053al();
            int length = jVarArr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0 || jVarArr[i2] != al.get(i2)) {
                    break;
                }
                length = i2;
            }
            ai.mo1998g();
            t.addAll(i, Arrays.asList(jVarArr));
            int length2 = jVarArr.length;
            while (true) {
                int i3 = length2 - 1;
                if (length2 > 0) {
                    jVarArr[i3].f65950e = this;
                    length2 = i3;
                } else {
                    m2065a(i);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m2027m(AbstractC21239j jVar) {
        jVar.m2028l(this);
    }

    /* renamed from: a */
    private void m2065a(int i) {
        List<AbstractC21239j> t = mo2026t();
        while (i < t.size()) {
            t.get(i).m2036f(i);
            i++;
        }
    }

    /* renamed from: as */
    public List<AbstractC21239j> m2046as() {
        AbstractC21239j jVar = this.f65950e;
        if (jVar == null) {
            return Collections.emptyList();
        }
        List<AbstractC21239j> t = jVar.mo2026t();
        ArrayList arrayList = new ArrayList(t.size() - 1);
        for (AbstractC21239j jVar2 : t) {
            if (jVar2 != this) {
                arrayList.add(jVar2);
            }
        }
        return arrayList;
    }

    /* renamed from: at */
    public AbstractC21239j m2045at() {
        AbstractC21239j jVar = this.f65950e;
        if (jVar == null) {
            return null;
        }
        List<AbstractC21239j> t = jVar.mo2026t();
        int i = this.f65951f + 1;
        if (t.size() > i) {
            return t.get(i);
        }
        return null;
    }

    /* renamed from: au */
    public AbstractC21239j m2044au() {
        AbstractC21239j jVar = this.f65950e;
        if (jVar != null && this.f65951f > 0) {
            return jVar.mo2026t().get(this.f65951f - 1);
        }
        return null;
    }

    /* renamed from: av */
    public int m2043av() {
        return this.f65951f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m2036f(int i) {
        this.f65951f = i;
    }

    /* renamed from: b */
    public AbstractC21239j mo2039b(AbstractC21402e eVar) {
        C21220c.m2337a(eVar);
        C21401d.m1675a(eVar, this);
        return this;
    }

    /* renamed from: b */
    public AbstractC21239j mo2040b(NodeFilter nodeFilter) {
        C21220c.m2337a(nodeFilter);
        C21401d.m1677a(nodeFilter, this);
        return this;
    }

    /* renamed from: l */
    public String mo2029l() {
        StringBuilder a = C21201c.m2528a();
        m2041b(a);
        return C21201c.m2523a(a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m2041b(Appendable appendable) {
        C21401d.m1675a(new C21240a(appendable, C21241k.m2023a(this)), this);
    }

    /* renamed from: a */
    public <T extends Appendable> T mo2063a(T t) {
        m2041b(t);
        return t;
    }

    public String toString() {
        return mo2029l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m2038c(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        appendable.append('\n').append(C21201c.m2527a(i * outputSettings.m2276h()));
    }

    /* renamed from: a */
    public boolean m2062a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return mo2029l().equals(((AbstractC21239j) obj).mo2029l());
    }

    /* renamed from: e */
    public AbstractC21239j clone() {
        AbstractC21239j g = mo2035g(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(g);
        while (!linkedList.isEmpty()) {
            AbstractC21239j jVar = (AbstractC21239j) linkedList.remove();
            int h = jVar.mo1997h();
            for (int i = 0; i < h; i++) {
                List<AbstractC21239j> t = jVar.mo2026t();
                AbstractC21239j g2 = t.get(i).mo2035g(jVar);
                t.set(i, g2);
                linkedList.add(g2);
            }
        }
        return g;
    }

    /* renamed from: ag */
    public AbstractC21239j mo2058ag() {
        return mo2035g(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public AbstractC21239j mo2035g(AbstractC21239j jVar) {
        try {
            AbstractC21239j jVar2 = (AbstractC21239j) super.clone();
            jVar2.f65950e = jVar;
            jVar2.f65951f = jVar == null ? 0 : this.f65951f;
            return jVar2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.nodes.j$a */
    /* loaded from: classes.dex */
    public static class C21240a implements AbstractC21402e {

        /* renamed from: a */
        private Appendable f65952a;

        /* renamed from: b */
        private Document.OutputSettings f65953b;

        C21240a(Appendable appendable, Document.OutputSettings outputSettings) {
            this.f65952a = appendable;
            this.f65953b = outputSettings;
            outputSettings.m2281c();
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: a */
        public void mo1673a(AbstractC21239j jVar, int i) {
            try {
                jVar.mo2010a(this.f65952a, i, this.f65953b);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: b */
        public void mo1672b(AbstractC21239j jVar, int i) {
            if (!jVar.mo2011a().equals("#text")) {
                try {
                    jVar.mo2006b(this.f65952a, i, this.f65953b);
                } catch (IOException e) {
                    throw new SerializationException(e);
                }
            }
        }
    }
}
