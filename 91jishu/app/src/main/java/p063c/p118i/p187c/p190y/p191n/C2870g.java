package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p187c.AbstractC2795l;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.C2800q;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.AbstractC2838f;
import p063c.p118i.p187c.p190y.AbstractC2848i;
import p063c.p118i.p187c.p190y.C2816b;
import p063c.p118i.p187c.p190y.C2820c;
import p063c.p118i.p187c.p190y.C2851l;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.g */
/* loaded from: classes.dex */
public final class C2870g implements AbstractC2809w {

    /* renamed from: a */
    private final C2820c f12339a;

    /* renamed from: b */
    final boolean f12340b;

    /* renamed from: c.i.c.y.n.g$a */
    /* loaded from: classes.dex */
    private final class C2871a<K, V> extends AbstractC2807v<Map<K, V>> {

        /* renamed from: a */
        private final AbstractC2807v<K> f12341a;

        /* renamed from: b */
        private final AbstractC2807v<V> f12342b;

        /* renamed from: c */
        private final AbstractC2848i<? extends Map<K, V>> f12343c;

        public C2871a(C2783f c2783f, Type type, AbstractC2807v<K> abstractC2807v, Type type2, AbstractC2807v<V> abstractC2807v2, AbstractC2848i<? extends Map<K, V>> abstractC2848i) {
            this.f12341a = new C2886m(c2783f, abstractC2807v, type);
            this.f12342b = new C2886m(c2783f, abstractC2807v2, type2);
            this.f12343c = abstractC2848i;
        }

        /* renamed from: g */
        private String m15866g(AbstractC2795l abstractC2795l) {
            if (!abstractC2795l.m16003h()) {
                if (!abstractC2795l.m16005f()) {
                    throw new AssertionError();
                }
                return "null";
            }
            C2800q m16007d = abstractC2795l.m16007d();
            if (m16007d.m15991r()) {
                return String.valueOf(m16007d.m15995n());
            }
            if (m16007d.m15993p()) {
                return Boolean.toString(m16007d.m16000i());
            }
            if (!m16007d.m15989t()) {
                throw new AssertionError();
            }
            return m16007d.m15994o();
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public Map<K, V> mo15787d(C2768a c2768a) {
            EnumC2770b mo15890V = c2768a.mo15890V();
            if (mo15890V == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            Map<K, V> mo15921a = this.f12343c.mo15921a();
            if (mo15890V == EnumC2770b.BEGIN_ARRAY) {
                c2768a.mo15889b();
                while (c2768a.mo15899H()) {
                    c2768a.mo15889b();
                    K mo15787d = this.f12341a.mo15787d(c2768a);
                    if (mo15921a.put(mo15787d, this.f12342b.mo15787d(c2768a)) != null) {
                        throw new C2803t("duplicate key: " + mo15787d);
                    }
                    c2768a.mo15902D();
                }
                c2768a.mo15902D();
            } else {
                c2768a.mo15888d();
                while (c2768a.mo15899H()) {
                    AbstractC2838f.f12283a.mo15937a(c2768a);
                    K mo15787d2 = this.f12341a.mo15787d(c2768a);
                    if (mo15921a.put(mo15787d2, this.f12342b.mo15787d(c2768a)) != null) {
                        throw new C2803t("duplicate key: " + mo15787d2);
                    }
                }
                c2768a.mo15901E();
            }
            return mo15921a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: i */
        public void mo15786f(C2771c c2771c, Map<K, V> map) {
            if (map == null) {
                c2771c.mo15877K();
            } else if (!C2870g.this.f12340b) {
                c2771c.mo15881B();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c2771c.mo15878I(String.valueOf(entry.getKey()));
                    this.f12342b.mo15786f(c2771c, entry.getValue());
                }
                c2771c.mo15879E();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    AbstractC2795l m15983e = this.f12341a.m15983e(entry2.getKey());
                    arrayList.add(m15983e);
                    arrayList2.add(entry2.getValue());
                    z |= m15983e.m16006e() || m15983e.m16004g();
                }
                if (!z) {
                    c2771c.mo15881B();
                    int size = arrayList.size();
                    while (i < size) {
                        c2771c.mo15878I(m15866g((AbstractC2795l) arrayList.get(i)));
                        this.f12342b.mo15786f(c2771c, arrayList2.get(i));
                        i++;
                    }
                    c2771c.mo15879E();
                    return;
                }
                c2771c.mo15868l();
                int size2 = arrayList.size();
                while (i < size2) {
                    c2771c.mo15868l();
                    C2851l.m15913b((AbstractC2795l) arrayList.get(i), c2771c);
                    this.f12342b.mo15786f(c2771c, arrayList2.get(i));
                    c2771c.mo15880D();
                    i++;
                }
                c2771c.mo15880D();
            }
        }
    }

    public C2870g(C2820c c2820c, boolean z) {
        this.f12339a = c2820c;
        this.f12340b = z;
    }

    /* renamed from: b */
    private AbstractC2807v<?> m15867b(C2783f c2783f, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C2887n.f12411f : c2783f.m16041k(C2930a.m15772b(type));
    }

    @Override // p063c.p118i.p187c.AbstractC2809w
    /* renamed from: a */
    public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
        Type m15769e = c2930a.m15769e();
        if (!Map.class.isAssignableFrom(c2930a.m15771c())) {
            return null;
        }
        Type[] m15971j = C2816b.m15971j(m15769e, C2816b.m15970k(m15769e));
        return new C2871a(c2783f, m15971j[0], m15867b(c2783f, m15971j[0]), m15971j[1], c2783f.m16041k(C2930a.m15772b(m15971j[1])), this.f12339a.m15959a(c2930a));
    }
}
