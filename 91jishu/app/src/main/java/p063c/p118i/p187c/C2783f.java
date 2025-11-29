package p063c.p118i.p187c;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.C2772d;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.C2820c;
import p063c.p118i.p187c.p190y.C2835d;
import p063c.p118i.p187c.p190y.C2850k;
import p063c.p118i.p187c.p190y.C2851l;
import p063c.p118i.p187c.p190y.p191n.C2859a;
import p063c.p118i.p187c.p190y.p191n.C2861b;
import p063c.p118i.p187c.p190y.p191n.C2863c;
import p063c.p118i.p187c.p190y.p191n.C2865d;
import p063c.p118i.p187c.p190y.p191n.C2870g;
import p063c.p118i.p187c.p190y.p191n.C2872h;
import p063c.p118i.p187c.p190y.p191n.C2875i;
import p063c.p118i.p187c.p190y.p191n.C2879j;
import p063c.p118i.p187c.p190y.p191n.C2881k;
import p063c.p118i.p187c.p190y.p191n.C2887n;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.f */
/* loaded from: classes.dex */
public final class C2783f {

    /* renamed from: a */
    private static final C2930a<?> f12188a = C2930a.m15773a(Object.class);

    /* renamed from: b */
    private final ThreadLocal<Map<C2930a<?>, C2789f<?>>> f12189b;

    /* renamed from: c */
    private final Map<C2930a<?>, AbstractC2807v<?>> f12190c;

    /* renamed from: d */
    private final C2820c f12191d;

    /* renamed from: e */
    private final C2865d f12192e;

    /* renamed from: f */
    final List<AbstractC2809w> f12193f;

    /* renamed from: g */
    final C2835d f12194g;

    /* renamed from: h */
    final AbstractC2782e f12195h;

    /* renamed from: i */
    final Map<Type, AbstractC2791h<?>> f12196i;

    /* renamed from: j */
    final boolean f12197j;

    /* renamed from: k */
    final boolean f12198k;

    /* renamed from: l */
    final boolean f12199l;

    /* renamed from: m */
    final boolean f12200m;

    /* renamed from: n */
    final boolean f12201n;

    /* renamed from: o */
    final boolean f12202o;

    /* renamed from: p */
    final boolean f12203p;

    /* renamed from: q */
    final String f12204q;

    /* renamed from: r */
    final int f12205r;

    /* renamed from: s */
    final int f12206s;

    /* renamed from: t */
    final EnumC2804u f12207t;

    /* renamed from: u */
    final List<AbstractC2809w> f12208u;

    /* renamed from: v */
    final List<AbstractC2809w> f12209v;

    /* renamed from: c.i.c.f$a */
    /* loaded from: classes.dex */
    public class C2784a extends AbstractC2807v<Number> {
        C2784a() {
            C2783f.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public Double mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            return Double.valueOf(c2768a.mo15896M());
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, Number number) {
            if (number == null) {
                c2771c.mo15877K();
                return;
            }
            C2783f.m16048d(number.doubleValue());
            c2771c.mo15874W(number);
        }
    }

    /* renamed from: c.i.c.f$b */
    /* loaded from: classes.dex */
    public class C2785b extends AbstractC2807v<Number> {
        C2785b() {
            C2783f.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public Float mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            return Float.valueOf((float) c2768a.mo15896M());
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, Number number) {
            if (number == null) {
                c2771c.mo15877K();
                return;
            }
            C2783f.m16048d(number.floatValue());
            c2771c.mo15874W(number);
        }
    }

    /* renamed from: c.i.c.f$c */
    /* loaded from: classes.dex */
    public static class C2786c extends AbstractC2807v<Number> {
        C2786c() {
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public Number mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            return Long.valueOf(c2768a.mo15894O());
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, Number number) {
            if (number == null) {
                c2771c.mo15877K();
            } else {
                c2771c.mo15873X(number.toString());
            }
        }
    }

    /* renamed from: c.i.c.f$d */
    /* loaded from: classes.dex */
    public static class C2787d extends AbstractC2807v<AtomicLong> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2807v f12212a;

        C2787d(AbstractC2807v abstractC2807v) {
            this.f12212a = abstractC2807v;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public AtomicLong mo15787d(C2768a c2768a) {
            return new AtomicLong(((Number) this.f12212a.mo15787d(c2768a)).longValue());
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, AtomicLong atomicLong) {
            this.f12212a.mo15786f(c2771c, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: c.i.c.f$e */
    /* loaded from: classes.dex */
    public static class C2788e extends AbstractC2807v<AtomicLongArray> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2807v f12213a;

        C2788e(AbstractC2807v abstractC2807v) {
            this.f12213a = abstractC2807v;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public AtomicLongArray mo15787d(C2768a c2768a) {
            ArrayList arrayList = new ArrayList();
            c2768a.mo15889b();
            while (c2768a.mo15899H()) {
                arrayList.add(Long.valueOf(((Number) this.f12213a.mo15787d(c2768a)).longValue()));
            }
            c2768a.mo15902D();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, AtomicLongArray atomicLongArray) {
            c2771c.mo15868l();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f12213a.mo15786f(c2771c, Long.valueOf(atomicLongArray.get(i)));
            }
            c2771c.mo15880D();
        }
    }

    /* renamed from: c.i.c.f$f */
    /* loaded from: classes.dex */
    public static class C2789f<T> extends AbstractC2807v<T> {

        /* renamed from: a */
        private AbstractC2807v<T> f12214a;

        C2789f() {
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: d */
        public T mo15787d(C2768a c2768a) {
            AbstractC2807v<T> abstractC2807v = this.f12214a;
            if (abstractC2807v != null) {
                return abstractC2807v.mo15787d(c2768a);
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: f */
        public void mo15786f(C2771c c2771c, T t) {
            AbstractC2807v<T> abstractC2807v = this.f12214a;
            if (abstractC2807v != null) {
                abstractC2807v.mo15786f(c2771c, t);
                return;
            }
            throw new IllegalStateException();
        }

        /* renamed from: g */
        public void m16018g(AbstractC2807v<T> abstractC2807v) {
            if (this.f12214a == null) {
                this.f12214a = abstractC2807v;
                return;
            }
            throw new AssertionError();
        }
    }

    public C2783f() {
        this(C2835d.f12269a, EnumC2775d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC2804u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public C2783f(C2835d c2835d, AbstractC2782e abstractC2782e, Map<Type, AbstractC2791h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, EnumC2804u enumC2804u, String str, int i, int i2, List<AbstractC2809w> list, List<AbstractC2809w> list2, List<AbstractC2809w> list3) {
        this.f12189b = new ThreadLocal<>();
        this.f12190c = new ConcurrentHashMap();
        this.f12194g = c2835d;
        this.f12195h = abstractC2782e;
        this.f12196i = map;
        C2820c c2820c = new C2820c(map);
        this.f12191d = c2820c;
        this.f12197j = z;
        this.f12198k = z2;
        this.f12199l = z3;
        this.f12200m = z4;
        this.f12201n = z5;
        this.f12202o = z6;
        this.f12203p = z7;
        this.f12207t = enumC2804u;
        this.f12204q = str;
        this.f12205r = i;
        this.f12206s = i2;
        this.f12208u = list;
        this.f12209v = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2887n.f12404Y);
        arrayList.add(C2872h.f12345a);
        arrayList.add(c2835d);
        arrayList.addAll(list3);
        arrayList.add(C2887n.f12383D);
        arrayList.add(C2887n.f12418m);
        arrayList.add(C2887n.f12412g);
        arrayList.add(C2887n.f12414i);
        arrayList.add(C2887n.f12416k);
        AbstractC2807v<Number> m16038n = m16038n(enumC2804u);
        arrayList.add(C2887n.m15848b(Long.TYPE, Long.class, m16038n));
        arrayList.add(C2887n.m15848b(Double.TYPE, Double.class, m16047e(z7)));
        arrayList.add(C2887n.m15848b(Float.TYPE, Float.class, m16046f(z7)));
        arrayList.add(C2887n.f12429x);
        arrayList.add(C2887n.f12420o);
        arrayList.add(C2887n.f12422q);
        arrayList.add(C2887n.m15849a(AtomicLong.class, m16050b(m16038n)));
        arrayList.add(C2887n.m15849a(AtomicLongArray.class, m16049c(m16038n)));
        arrayList.add(C2887n.f12424s);
        arrayList.add(C2887n.f12431z);
        arrayList.add(C2887n.f12385F);
        arrayList.add(C2887n.f12387H);
        arrayList.add(C2887n.m15849a(BigDecimal.class, C2887n.f12381B));
        arrayList.add(C2887n.m15849a(BigInteger.class, C2887n.f12382C));
        arrayList.add(C2887n.f12389J);
        arrayList.add(C2887n.f12391L);
        arrayList.add(C2887n.f12395P);
        arrayList.add(C2887n.f12397R);
        arrayList.add(C2887n.f12402W);
        arrayList.add(C2887n.f12393N);
        arrayList.add(C2887n.f12409d);
        arrayList.add(C2863c.f12325a);
        arrayList.add(C2887n.f12400U);
        arrayList.add(C2881k.f12367a);
        arrayList.add(C2879j.f12365a);
        arrayList.add(C2887n.f12398S);
        arrayList.add(C2859a.f12319a);
        arrayList.add(C2887n.f12407b);
        arrayList.add(new C2861b(c2820c));
        arrayList.add(new C2870g(c2820c, z2));
        C2865d c2865d = new C2865d(c2820c);
        this.f12192e = c2865d;
        arrayList.add(c2865d);
        arrayList.add(C2887n.f12405Z);
        arrayList.add(new C2875i(c2820c, abstractC2782e, c2835d, c2865d));
        this.f12193f = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m16051a(Object obj, C2768a c2768a) {
        if (obj != null) {
            try {
                if (c2768a.mo15890V() == EnumC2770b.END_DOCUMENT) {
                    return;
                }
                throw new C2796m("JSON document was not fully consumed.");
            } catch (C2772d e) {
                throw new C2803t(e);
            } catch (IOException e2) {
                throw new C2796m(e2);
            }
        }
    }

    /* renamed from: b */
    private static AbstractC2807v<AtomicLong> m16050b(AbstractC2807v<Number> abstractC2807v) {
        return new C2787d(abstractC2807v).m15984c();
    }

    /* renamed from: c */
    private static AbstractC2807v<AtomicLongArray> m16049c(AbstractC2807v<Number> abstractC2807v) {
        return new C2788e(abstractC2807v).m15984c();
    }

    /* renamed from: d */
    static void m16048d(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: e */
    private AbstractC2807v<Number> m16047e(boolean z) {
        return z ? C2887n.f12427v : new C2784a();
    }

    /* renamed from: f */
    private AbstractC2807v<Number> m16046f(boolean z) {
        return z ? C2887n.f12426u : new C2785b();
    }

    /* renamed from: n */
    private static AbstractC2807v<Number> m16038n(EnumC2804u enumC2804u) {
        return enumC2804u == EnumC2804u.DEFAULT ? C2887n.f12425t : new C2786c();
    }

    /* renamed from: g */
    public <T> T m16045g(C2768a c2768a, Type type) {
        boolean m16087I = c2768a.m16087I();
        boolean z = true;
        c2768a.m16077a0(true);
        try {
            try {
                try {
                    c2768a.mo15890V();
                    z = false;
                    T mo15787d = m16041k(C2930a.m15772b(type)).mo15787d(c2768a);
                    c2768a.m16077a0(m16087I);
                    return mo15787d;
                } catch (IOException e) {
                    throw new C2803t(e);
                } catch (IllegalStateException e2) {
                    throw new C2803t(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new C2803t(e3);
                }
                c2768a.m16077a0(m16087I);
                return null;
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            c2768a.m16077a0(m16087I);
            throw th;
        }
    }

    /* renamed from: h */
    public <T> T m16044h(Reader reader, Type type) {
        C2768a m16037o = m16037o(reader);
        T t = (T) m16045g(m16037o, type);
        m16051a(t, m16037o);
        return t;
    }

    /* renamed from: i */
    public <T> T m16043i(String str, Class<T> cls) {
        return (T) C2850k.m15915c(cls).cast(m16042j(str, cls));
    }

    /* renamed from: j */
    public <T> T m16042j(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) m16044h(new StringReader(str), type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public <T> AbstractC2807v<T> m16041k(C2930a<T> c2930a) {
        AbstractC2807v<T> abstractC2807v = (AbstractC2807v<T>) this.f12190c.get(c2930a == null ? f12188a : c2930a);
        if (abstractC2807v != null) {
            return abstractC2807v;
        }
        Map<C2930a<?>, C2789f<?>> map = this.f12189b.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f12189b.set(map);
            z = true;
        }
        C2789f<?> c2789f = map.get(c2930a);
        if (c2789f != null) {
            return c2789f;
        }
        try {
            C2789f<?> c2789f2 = new C2789f<>();
            map.put(c2930a, c2789f2);
            for (AbstractC2809w abstractC2809w : this.f12193f) {
                AbstractC2807v abstractC2807v2 = (AbstractC2807v<T>) abstractC2809w.mo15783a(this, c2930a);
                if (abstractC2807v2 != null) {
                    c2789f2.m16018g(abstractC2807v2);
                    this.f12190c.put(c2930a, abstractC2807v2);
                    return abstractC2807v2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + c2930a);
        } finally {
            map.remove(c2930a);
            if (z) {
                this.f12189b.remove();
            }
        }
    }

    /* renamed from: l */
    public <T> AbstractC2807v<T> m16040l(Class<T> cls) {
        return m16041k(C2930a.m15773a(cls));
    }

    /* renamed from: m */
    public <T> AbstractC2807v<T> m16039m(AbstractC2809w abstractC2809w, C2930a<T> c2930a) {
        if (!this.f12193f.contains(abstractC2809w)) {
            abstractC2809w = this.f12192e;
        }
        boolean z = false;
        for (AbstractC2809w abstractC2809w2 : this.f12193f) {
            if (z) {
                AbstractC2807v<T> mo15783a = abstractC2809w2.mo15783a(this, c2930a);
                if (mo15783a != null) {
                    return mo15783a;
                }
            } else if (abstractC2809w2 == abstractC2809w) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c2930a);
    }

    /* renamed from: o */
    public C2768a m16037o(Reader reader) {
        C2768a c2768a = new C2768a(reader);
        c2768a.m16077a0(this.f12202o);
        return c2768a;
    }

    /* renamed from: p */
    public C2771c m16036p(Writer writer) {
        if (this.f12199l) {
            writer.write(")]}'\n");
        }
        C2771c c2771c = new C2771c(writer);
        if (this.f12201n) {
            c2771c.m16060Q("  ");
        }
        c2771c.m16058S(this.f12197j);
        return c2771c;
    }

    /* renamed from: q */
    public String m16035q(AbstractC2795l abstractC2795l) {
        StringWriter stringWriter = new StringWriter();
        m16031u(abstractC2795l, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: r */
    public String m16034r(Object obj) {
        return obj == null ? m16035q(C2797n.f12232a) : m16033s(obj, obj.getClass());
    }

    /* renamed from: s */
    public String m16033s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m16029w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: t */
    public void m16032t(AbstractC2795l abstractC2795l, C2771c c2771c) {
        boolean m16067H = c2771c.m16067H();
        c2771c.m16059R(true);
        boolean m16068G = c2771c.m16068G();
        c2771c.m16061P(this.f12200m);
        boolean m16069F = c2771c.m16069F();
        c2771c.m16058S(this.f12197j);
        try {
            try {
                C2851l.m15913b(abstractC2795l, c2771c);
            } catch (IOException e) {
                throw new C2796m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2771c.m16059R(m16067H);
            c2771c.m16061P(m16068G);
            c2771c.m16058S(m16069F);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f12197j + ",factories:" + this.f12193f + ",instanceCreators:" + this.f12191d + "}";
    }

    /* renamed from: u */
    public void m16031u(AbstractC2795l abstractC2795l, Appendable appendable) {
        try {
            m16032t(abstractC2795l, m16036p(C2851l.m15912c(appendable)));
        } catch (IOException e) {
            throw new C2796m(e);
        }
    }

    /* renamed from: v */
    public void m16030v(Object obj, Type type, C2771c c2771c) {
        AbstractC2807v m16041k = m16041k(C2930a.m15772b(type));
        boolean m16067H = c2771c.m16067H();
        c2771c.m16059R(true);
        boolean m16068G = c2771c.m16068G();
        c2771c.m16061P(this.f12200m);
        boolean m16069F = c2771c.m16069F();
        c2771c.m16058S(this.f12197j);
        try {
            try {
                m16041k.mo15786f(c2771c, obj);
            } catch (IOException e) {
                throw new C2796m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2771c.m16059R(m16067H);
            c2771c.m16061P(m16068G);
            c2771c.m16058S(m16069F);
        }
    }

    /* renamed from: w */
    public void m16029w(Object obj, Type type, Appendable appendable) {
        try {
            m16030v(obj, type, m16036p(C2851l.m15912c(appendable)));
        } catch (IOException e) {
            throw new C2796m(e);
        }
    }
}
