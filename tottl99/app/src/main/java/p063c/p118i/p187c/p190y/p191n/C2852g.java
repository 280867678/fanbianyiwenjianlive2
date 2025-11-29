package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p187c.AbstractC2777l;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2782q;
import p063c.p118i.p187c.C2785t;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.AbstractC2820f;
import p063c.p118i.p187c.p190y.AbstractC2830i;
import p063c.p118i.p187c.p190y.C2798b;
import p063c.p118i.p187c.p190y.C2802c;
import p063c.p118i.p187c.p190y.C2833l;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.g */
/* loaded from: classes.dex */
public final class C2852g implements AbstractC2791w {

    /* renamed from: a */
    private final C2802c f12333a;

    /* renamed from: b */
    final boolean f12334b;

    /* renamed from: c.i.c.y.n.g$a */
    /* loaded from: classes.dex */
    private final class C2853a<K, V> extends AbstractC2789v<Map<K, V>> {

        /* renamed from: a */
        private final AbstractC2789v<K> f12335a;

        /* renamed from: b */
        private final AbstractC2789v<V> f12336b;

        /* renamed from: c */
        private final AbstractC2830i<? extends Map<K, V>> f12337c;

        public C2853a(C2765f c2765f, Type type, AbstractC2789v<K> abstractC2789v, Type type2, AbstractC2789v<V> abstractC2789v2, AbstractC2830i<? extends Map<K, V>> abstractC2830i) {
            this.f12335a = new C2868m(c2765f, abstractC2789v, type);
            this.f12336b = new C2868m(c2765f, abstractC2789v2, type2);
            this.f12337c = abstractC2830i;
        }

        /* renamed from: g */
        private String m13752g(AbstractC2777l abstractC2777l) {
            if (!abstractC2777l.mo9910h()) {
                if (!abstractC2777l.mo9908f()) {
                    throw new AssertionError();
                }
                return "null";
            }
            C2782q mo9906d = abstractC2777l.mo9906d();
            if (mo9906d.mo9928r()) {
                return String.valueOf(mo9906d.mo9925n());
            }
            if (mo9906d.mo9927p()) {
                return Boolean.toString(mo9906d.mo9920i());
            }
            if (!mo9906d.mo9929t()) {
                throw new AssertionError();
            }
            return mo9906d.mo9926o();
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public Map<K, V> mo9816d(C2750a c2750a) {
            EnumC2752b mo9835V = c2750a.mo9835V();
            if (mo9835V == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            Map<K, V> mo9963a = this.f12337c.mo9963a();
            if (mo9835V == EnumC2752b.BEGIN_ARRAY) {
                c2750a.mo9837b();
                while (c2750a.mo9825H()) {
                    c2750a.mo9837b();
                    K mo9816d = this.f12335a.mo9816d(c2750a);
                    if (mo9963a.put(mo9816d, this.f12336b.mo9816d(c2750a)) != null) {
                        throw new C2785t("duplicate key: " + mo9816d);
                    }
                    c2750a.mo9822D();
                }
                c2750a.mo9822D();
            } else {
                c2750a.mo9839d();
                while (c2750a.mo9825H()) {
                    AbstractC2820f.f12277a.mo9842a(c2750a);
                    K mo9816d2 = this.f12335a.mo9816d(c2750a);
                    if (mo9963a.put(mo9816d2, this.f12336b.mo9816d(c2750a)) != null) {
                        throw new C2785t("duplicate key: " + mo9816d2);
                    }
                }
                c2750a.mo9823E();
            }
            return mo9963a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: i */
        public void mo9817f(C2753c c2753c, Map<K, V> map) {
            if (map == null) {
                c2753c.mo9850K();
            } else if (!C2852g.this.f12334b) {
                c2753c.mo9843B();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c2753c.mo9849I(String.valueOf(entry.getKey()));
                    this.f12336b.mo9817f(c2753c, entry.getValue());
                }
                c2753c.mo9845E();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    AbstractC2777l mo9936e = this.f12335a.mo9936e(entry2.getKey());
                    arrayList.add(mo9936e);
                    arrayList2.add(entry2.getValue());
                    z |= mo9936e.mo9907e() || mo9936e.mo9909g();
                }
                if (!z) {
                    c2753c.mo9843B();
                    int size = arrayList.size();
                    while (i < size) {
                        c2753c.mo9849I(m13752g((AbstractC2777l) arrayList.get(i)));
                        this.f12336b.mo9817f(c2753c, arrayList2.get(i));
                        i++;
                    }
                    c2753c.mo9845E();
                    return;
                }
                c2753c.mo9862l();
                int size2 = arrayList.size();
                while (i < size2) {
                    c2753c.mo9862l();
                    C2833l.m13690b((AbstractC2777l) arrayList.get(i), c2753c);
                    this.f12336b.mo9817f(c2753c, arrayList2.get(i));
                    c2753c.mo9844D();
                    i++;
                }
                c2753c.mo9844D();
            }
        }
    }

    public C2852g(C2802c c2802c, boolean z) {
        this.f12333a = c2802c;
        this.f12334b = z;
    }

    /* renamed from: b */
    private AbstractC2789v<?> m13750b(C2765f c2765f, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C2869n.f12405f : c2765f.mo9870k(C2912a.m13934b(type));
    }

    @Override // p063c.p118i.p187c.AbstractC2791w
    /* renamed from: a */
    public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
        Type mo10111e = c2912a.mo10111e();
        if (!Map.class.isAssignableFrom(c2912a.mo10110c())) {
            return null;
        }
        Type[] m13615j = C2798b.m13615j(mo10111e, C2798b.m13616k(mo10111e));
        return new C2853a(c2765f, m13615j[0], m13750b(c2765f, m13615j[0]), m13615j[1], c2765f.mo9870k(C2912a.m13934b(m13615j[1])), this.f12333a.mo9961a(c2912a));
    }
}
