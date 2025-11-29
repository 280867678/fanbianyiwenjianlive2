package p063c.p120j.p189c.p192y.p193n;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p063c.p120j.p189c.AbstractC2819l;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2824q;
import p063c.p120j.p189c.C2827t;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.AbstractC2862f;
import p063c.p120j.p189c.p192y.AbstractC2872i;
import p063c.p120j.p189c.p192y.C2840b;
import p063c.p120j.p189c.p192y.C2844c;
import p063c.p120j.p189c.p192y.C2875l;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.g */
/* loaded from: classes.dex */
public final class C2894g implements AbstractC2833w {

    /* renamed from: a */
    private final C2844c f12367a;

    /* renamed from: b */
    final boolean f12368b;

    /* renamed from: c.j.c.y.n.g$a */
    /* loaded from: classes.dex */
    private final class C2895a<K, V> extends AbstractC2831v<Map<K, V>> {

        /* renamed from: a */
        private final AbstractC2831v<K> f12369a;

        /* renamed from: b */
        private final AbstractC2831v<V> f12370b;

        /* renamed from: c */
        private final AbstractC2872i<? extends Map<K, V>> f12371c;

        public C2895a(C2807f c2807f, Type type, AbstractC2831v<K> abstractC2831v, Type type2, AbstractC2831v<V> abstractC2831v2, AbstractC2872i<? extends Map<K, V>> abstractC2872i) {
            this.f12369a = new C2910m(c2807f, abstractC2831v, type);
            this.f12370b = new C2910m(c2807f, abstractC2831v2, type2);
            this.f12371c = abstractC2872i;
        }

        /* renamed from: g */
        private String m16873g(AbstractC2819l abstractC2819l) {
            if (!abstractC2819l.m17010h()) {
                if (!abstractC2819l.m17012f()) {
                    throw new AssertionError();
                }
                return "null";
            }
            C2824q m17014d = abstractC2819l.m17014d();
            if (m17014d.m16998r()) {
                return String.valueOf(m17014d.m17002n());
            }
            if (m17014d.m17000p()) {
                return Boolean.toString(m17014d.m17007i());
            }
            if (!m17014d.m16996t()) {
                throw new AssertionError();
            }
            return m17014d.m17001o();
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public Map<K, V> mo16794d(C2792a c2792a) {
            EnumC2794b mo16897X = c2792a.mo16897X();
            if (mo16897X == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            Map<K, V> mo16928a = this.f12371c.mo16928a();
            if (mo16897X == EnumC2794b.BEGIN_ARRAY) {
                c2792a.mo16896b();
                while (c2792a.mo16906J()) {
                    c2792a.mo16896b();
                    K mo16794d = this.f12369a.mo16794d(c2792a);
                    if (mo16928a.put(mo16794d, this.f12370b.mo16794d(c2792a)) != null) {
                        throw new C2827t("duplicate key: " + mo16794d);
                    }
                    c2792a.mo16909F();
                }
                c2792a.mo16909F();
            } else {
                c2792a.mo16895d();
                while (c2792a.mo16906J()) {
                    AbstractC2862f.f12311a.mo16944a(c2792a);
                    K mo16794d2 = this.f12369a.mo16794d(c2792a);
                    if (mo16928a.put(mo16794d2, this.f12370b.mo16794d(c2792a)) != null) {
                        throw new C2827t("duplicate key: " + mo16794d2);
                    }
                }
                c2792a.mo16908G();
            }
            return mo16928a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: i */
        public void mo16793f(C2795c c2795c, Map<K, V> map) {
            if (map == null) {
                c2795c.mo16884M();
            } else if (!C2894g.this.f12368b) {
                c2795c.mo16888D();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c2795c.mo16885K(String.valueOf(entry.getKey()));
                    this.f12370b.mo16793f(c2795c, entry.getValue());
                }
                c2795c.mo16886G();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    AbstractC2819l m16990e = this.f12369a.m16990e(entry2.getKey());
                    arrayList.add(m16990e);
                    arrayList2.add(entry2.getValue());
                    z |= m16990e.m17013e() || m16990e.m17011g();
                }
                if (!z) {
                    c2795c.mo16888D();
                    int size = arrayList.size();
                    while (i < size) {
                        c2795c.mo16885K(m16873g((AbstractC2819l) arrayList.get(i)));
                        this.f12370b.mo16793f(c2795c, arrayList2.get(i));
                        i++;
                    }
                    c2795c.mo16886G();
                    return;
                }
                c2795c.mo16875n();
                int size2 = arrayList.size();
                while (i < size2) {
                    c2795c.mo16875n();
                    C2875l.m16920b((AbstractC2819l) arrayList.get(i), c2795c);
                    this.f12370b.mo16793f(c2795c, arrayList2.get(i));
                    c2795c.mo16887F();
                    i++;
                }
                c2795c.mo16887F();
            }
        }
    }

    public C2894g(C2844c c2844c, boolean z) {
        this.f12367a = c2844c;
        this.f12368b = z;
    }

    /* renamed from: b */
    private AbstractC2831v<?> m16874b(C2807f c2807f, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C2911n.f12439f : c2807f.m17048k(C2954a.m16779b(type));
    }

    @Override // p063c.p120j.p189c.AbstractC2833w
    /* renamed from: a */
    public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
        Type m16776e = c2954a.m16776e();
        if (!Map.class.isAssignableFrom(c2954a.m16778c())) {
            return null;
        }
        Type[] m16978j = C2840b.m16978j(m16776e, C2840b.m16977k(m16776e));
        return new C2895a(c2807f, m16978j[0], m16874b(c2807f, m16978j[0]), m16978j[1], c2807f.m17048k(C2954a.m16779b(m16978j[1])), this.f12367a.m16966a(c2954a));
    }
}
