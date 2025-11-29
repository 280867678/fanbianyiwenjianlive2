package p063c.p120j.p189c;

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
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.C2796d;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.C2844c;
import p063c.p120j.p189c.p192y.C2859d;
import p063c.p120j.p189c.p192y.C2874k;
import p063c.p120j.p189c.p192y.C2875l;
import p063c.p120j.p189c.p192y.p193n.C2883a;
import p063c.p120j.p189c.p192y.p193n.C2885b;
import p063c.p120j.p189c.p192y.p193n.C2887c;
import p063c.p120j.p189c.p192y.p193n.C2889d;
import p063c.p120j.p189c.p192y.p193n.C2894g;
import p063c.p120j.p189c.p192y.p193n.C2896h;
import p063c.p120j.p189c.p192y.p193n.C2899i;
import p063c.p120j.p189c.p192y.p193n.C2903j;
import p063c.p120j.p189c.p192y.p193n.C2905k;
import p063c.p120j.p189c.p192y.p193n.C2911n;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.f */
/* loaded from: classes.dex */
public final class C2807f {

    /* renamed from: a */
    private static final C2954a<?> f12216a = C2954a.m16780a(Object.class);

    /* renamed from: b */
    private final ThreadLocal<Map<C2954a<?>, C2813f<?>>> f12217b;

    /* renamed from: c */
    private final Map<C2954a<?>, AbstractC2831v<?>> f12218c;

    /* renamed from: d */
    private final C2844c f12219d;

    /* renamed from: e */
    private final C2889d f12220e;

    /* renamed from: f */
    final List<AbstractC2833w> f12221f;

    /* renamed from: g */
    final C2859d f12222g;

    /* renamed from: h */
    final AbstractC2806e f12223h;

    /* renamed from: i */
    final Map<Type, AbstractC2815h<?>> f12224i;

    /* renamed from: j */
    final boolean f12225j;

    /* renamed from: k */
    final boolean f12226k;

    /* renamed from: l */
    final boolean f12227l;

    /* renamed from: m */
    final boolean f12228m;

    /* renamed from: n */
    final boolean f12229n;

    /* renamed from: o */
    final boolean f12230o;

    /* renamed from: p */
    final boolean f12231p;

    /* renamed from: q */
    final String f12232q;

    /* renamed from: r */
    final int f12233r;

    /* renamed from: s */
    final int f12234s;

    /* renamed from: t */
    final EnumC2828u f12235t;

    /* renamed from: u */
    final List<AbstractC2833w> f12236u;

    /* renamed from: v */
    final List<AbstractC2833w> f12237v;

    /* renamed from: c.j.c.f$a */
    /* loaded from: classes.dex */
    public class C2808a extends AbstractC2831v<Number> {
        C2808a() {
            C2807f.this = r1;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public Double mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            return Double.valueOf(c2792a.mo16903O());
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, Number number) {
            if (number == null) {
                c2795c.mo16884M();
                return;
            }
            C2807f.m17055d(number.doubleValue());
            c2795c.mo16881Y(number);
        }
    }

    /* renamed from: c.j.c.f$b */
    /* loaded from: classes.dex */
    public class C2809b extends AbstractC2831v<Number> {
        C2809b() {
            C2807f.this = r1;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public Float mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            return Float.valueOf((float) c2792a.mo16903O());
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, Number number) {
            if (number == null) {
                c2795c.mo16884M();
                return;
            }
            C2807f.m17055d(number.floatValue());
            c2795c.mo16881Y(number);
        }
    }

    /* renamed from: c.j.c.f$c */
    /* loaded from: classes.dex */
    public static class C2810c extends AbstractC2831v<Number> {
        C2810c() {
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public Number mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            return Long.valueOf(c2792a.mo16901Q());
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, Number number) {
            if (number == null) {
                c2795c.mo16884M();
            } else {
                c2795c.mo16880Z(number.toString());
            }
        }
    }

    /* renamed from: c.j.c.f$d */
    /* loaded from: classes.dex */
    public static class C2811d extends AbstractC2831v<AtomicLong> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2831v f12240a;

        C2811d(AbstractC2831v abstractC2831v) {
            this.f12240a = abstractC2831v;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public AtomicLong mo16794d(C2792a c2792a) {
            return new AtomicLong(((Number) this.f12240a.mo16794d(c2792a)).longValue());
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, AtomicLong atomicLong) {
            this.f12240a.mo16793f(c2795c, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: c.j.c.f$e */
    /* loaded from: classes.dex */
    public static class C2812e extends AbstractC2831v<AtomicLongArray> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2831v f12241a;

        C2812e(AbstractC2831v abstractC2831v) {
            this.f12241a = abstractC2831v;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public AtomicLongArray mo16794d(C2792a c2792a) {
            ArrayList arrayList = new ArrayList();
            c2792a.mo16896b();
            while (c2792a.mo16906J()) {
                arrayList.add(Long.valueOf(((Number) this.f12241a.mo16794d(c2792a)).longValue()));
            }
            c2792a.mo16909F();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, AtomicLongArray atomicLongArray) {
            c2795c.mo16875n();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f12241a.mo16793f(c2795c, Long.valueOf(atomicLongArray.get(i)));
            }
            c2795c.mo16887F();
        }
    }

    /* renamed from: c.j.c.f$f */
    /* loaded from: classes.dex */
    public static class C2813f<T> extends AbstractC2831v<T> {

        /* renamed from: a */
        private AbstractC2831v<T> f12242a;

        C2813f() {
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: d */
        public T mo16794d(C2792a c2792a) {
            AbstractC2831v<T> abstractC2831v = this.f12242a;
            if (abstractC2831v != null) {
                return abstractC2831v.mo16794d(c2792a);
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: f */
        public void mo16793f(C2795c c2795c, T t) {
            AbstractC2831v<T> abstractC2831v = this.f12242a;
            if (abstractC2831v != null) {
                abstractC2831v.mo16793f(c2795c, t);
                return;
            }
            throw new IllegalStateException();
        }

        /* renamed from: g */
        public void m17025g(AbstractC2831v<T> abstractC2831v) {
            if (this.f12242a == null) {
                this.f12242a = abstractC2831v;
                return;
            }
            throw new AssertionError();
        }
    }

    public C2807f() {
        this(C2859d.f12297a, EnumC2799d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC2828u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public C2807f(C2859d c2859d, AbstractC2806e abstractC2806e, Map<Type, AbstractC2815h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, EnumC2828u enumC2828u, String str, int i, int i2, List<AbstractC2833w> list, List<AbstractC2833w> list2, List<AbstractC2833w> list3) {
        this.f12217b = new ThreadLocal<>();
        this.f12218c = new ConcurrentHashMap();
        this.f12222g = c2859d;
        this.f12223h = abstractC2806e;
        this.f12224i = map;
        C2844c c2844c = new C2844c(map);
        this.f12219d = c2844c;
        this.f12225j = z;
        this.f12226k = z2;
        this.f12227l = z3;
        this.f12228m = z4;
        this.f12229n = z5;
        this.f12230o = z6;
        this.f12231p = z7;
        this.f12235t = enumC2828u;
        this.f12232q = str;
        this.f12233r = i;
        this.f12234s = i2;
        this.f12236u = list;
        this.f12237v = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2911n.f12432Y);
        arrayList.add(C2896h.f12373a);
        arrayList.add(c2859d);
        arrayList.addAll(list3);
        arrayList.add(C2911n.f12411D);
        arrayList.add(C2911n.f12446m);
        arrayList.add(C2911n.f12440g);
        arrayList.add(C2911n.f12442i);
        arrayList.add(C2911n.f12444k);
        AbstractC2831v<Number> m17045n = m17045n(enumC2828u);
        arrayList.add(C2911n.m16855b(Long.TYPE, Long.class, m17045n));
        arrayList.add(C2911n.m16855b(Double.TYPE, Double.class, m17054e(z7)));
        arrayList.add(C2911n.m16855b(Float.TYPE, Float.class, m17053f(z7)));
        arrayList.add(C2911n.f12457x);
        arrayList.add(C2911n.f12448o);
        arrayList.add(C2911n.f12450q);
        arrayList.add(C2911n.m16856a(AtomicLong.class, m17057b(m17045n)));
        arrayList.add(C2911n.m16856a(AtomicLongArray.class, m17056c(m17045n)));
        arrayList.add(C2911n.f12452s);
        arrayList.add(C2911n.f12459z);
        arrayList.add(C2911n.f12413F);
        arrayList.add(C2911n.f12415H);
        arrayList.add(C2911n.m16856a(BigDecimal.class, C2911n.f12409B));
        arrayList.add(C2911n.m16856a(BigInteger.class, C2911n.f12410C));
        arrayList.add(C2911n.f12417J);
        arrayList.add(C2911n.f12419L);
        arrayList.add(C2911n.f12423P);
        arrayList.add(C2911n.f12425R);
        arrayList.add(C2911n.f12430W);
        arrayList.add(C2911n.f12421N);
        arrayList.add(C2911n.f12437d);
        arrayList.add(C2887c.f12353a);
        arrayList.add(C2911n.f12428U);
        arrayList.add(C2905k.f12395a);
        arrayList.add(C2903j.f12393a);
        arrayList.add(C2911n.f12426S);
        arrayList.add(C2883a.f12347a);
        arrayList.add(C2911n.f12435b);
        arrayList.add(new C2885b(c2844c));
        arrayList.add(new C2894g(c2844c, z2));
        C2889d c2889d = new C2889d(c2844c);
        this.f12220e = c2889d;
        arrayList.add(c2889d);
        arrayList.add(C2911n.f12433Z);
        arrayList.add(new C2899i(c2844c, abstractC2806e, c2859d, c2889d));
        this.f12221f = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m17058a(Object obj, C2792a c2792a) {
        if (obj != null) {
            try {
                if (c2792a.mo16897X() == EnumC2794b.END_DOCUMENT) {
                    return;
                }
                throw new C2820m("JSON document was not fully consumed.");
            } catch (C2796d e) {
                throw new C2827t(e);
            } catch (IOException e2) {
                throw new C2820m(e2);
            }
        }
    }

    /* renamed from: b */
    private static AbstractC2831v<AtomicLong> m17057b(AbstractC2831v<Number> abstractC2831v) {
        return new C2811d(abstractC2831v).m16991c();
    }

    /* renamed from: c */
    private static AbstractC2831v<AtomicLongArray> m17056c(AbstractC2831v<Number> abstractC2831v) {
        return new C2812e(abstractC2831v).m16991c();
    }

    /* renamed from: d */
    static void m17055d(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: e */
    private AbstractC2831v<Number> m17054e(boolean z) {
        return z ? C2911n.f12455v : new C2808a();
    }

    /* renamed from: f */
    private AbstractC2831v<Number> m17053f(boolean z) {
        return z ? C2911n.f12454u : new C2809b();
    }

    /* renamed from: n */
    private static AbstractC2831v<Number> m17045n(EnumC2828u enumC2828u) {
        return enumC2828u == EnumC2828u.DEFAULT ? C2911n.f12453t : new C2810c();
    }

    /* renamed from: g */
    public <T> T m17052g(C2792a c2792a, Type type) {
        boolean m17094K = c2792a.m17094K();
        boolean z = true;
        c2792a.m17084c0(true);
        try {
            try {
                try {
                    c2792a.mo16897X();
                    z = false;
                    T mo16794d = m17048k(C2954a.m16779b(type)).mo16794d(c2792a);
                    c2792a.m17084c0(m17094K);
                    return mo16794d;
                } catch (IOException e) {
                    throw new C2827t(e);
                } catch (IllegalStateException e2) {
                    throw new C2827t(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new C2827t(e3);
                }
                c2792a.m17084c0(m17094K);
                return null;
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            c2792a.m17084c0(m17094K);
            throw th;
        }
    }

    /* renamed from: h */
    public <T> T m17051h(Reader reader, Type type) {
        C2792a m17044o = m17044o(reader);
        T t = (T) m17052g(m17044o, type);
        m17058a(t, m17044o);
        return t;
    }

    /* renamed from: i */
    public <T> T m17050i(String str, Class<T> cls) {
        return (T) C2874k.m16922c(cls).cast(m17049j(str, cls));
    }

    /* renamed from: j */
    public <T> T m17049j(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) m17051h(new StringReader(str), type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public <T> AbstractC2831v<T> m17048k(C2954a<T> c2954a) {
        AbstractC2831v<T> abstractC2831v = (AbstractC2831v<T>) this.f12218c.get(c2954a == null ? f12216a : c2954a);
        if (abstractC2831v != null) {
            return abstractC2831v;
        }
        Map<C2954a<?>, C2813f<?>> map = this.f12217b.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f12217b.set(map);
            z = true;
        }
        C2813f<?> c2813f = map.get(c2954a);
        if (c2813f != null) {
            return c2813f;
        }
        try {
            C2813f<?> c2813f2 = new C2813f<>();
            map.put(c2954a, c2813f2);
            for (AbstractC2833w abstractC2833w : this.f12221f) {
                AbstractC2831v abstractC2831v2 = (AbstractC2831v<T>) abstractC2833w.mo16790a(this, c2954a);
                if (abstractC2831v2 != null) {
                    c2813f2.m17025g(abstractC2831v2);
                    this.f12218c.put(c2954a, abstractC2831v2);
                    return abstractC2831v2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + c2954a);
        } finally {
            map.remove(c2954a);
            if (z) {
                this.f12217b.remove();
            }
        }
    }

    /* renamed from: l */
    public <T> AbstractC2831v<T> m17047l(Class<T> cls) {
        return m17048k(C2954a.m16780a(cls));
    }

    /* renamed from: m */
    public <T> AbstractC2831v<T> m17046m(AbstractC2833w abstractC2833w, C2954a<T> c2954a) {
        if (!this.f12221f.contains(abstractC2833w)) {
            abstractC2833w = this.f12220e;
        }
        boolean z = false;
        for (AbstractC2833w abstractC2833w2 : this.f12221f) {
            if (z) {
                AbstractC2831v<T> mo16790a = abstractC2833w2.mo16790a(this, c2954a);
                if (mo16790a != null) {
                    return mo16790a;
                }
            } else if (abstractC2833w2 == abstractC2833w) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c2954a);
    }

    /* renamed from: o */
    public C2792a m17044o(Reader reader) {
        C2792a c2792a = new C2792a(reader);
        c2792a.m17084c0(this.f12230o);
        return c2792a;
    }

    /* renamed from: p */
    public C2795c m17043p(Writer writer) {
        if (this.f12227l) {
            writer.write(")]}'\n");
        }
        C2795c c2795c = new C2795c(writer);
        if (this.f12229n) {
            c2795c.m17067S("  ");
        }
        c2795c.m17065U(this.f12225j);
        return c2795c;
    }

    /* renamed from: q */
    public String m17042q(AbstractC2819l abstractC2819l) {
        StringWriter stringWriter = new StringWriter();
        m17038u(abstractC2819l, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: r */
    public String m17041r(Object obj) {
        return obj == null ? m17042q(C2821n.f12260a) : m17040s(obj, obj.getClass());
    }

    /* renamed from: s */
    public String m17040s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m17036w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: t */
    public void m17039t(AbstractC2819l abstractC2819l, C2795c c2795c) {
        boolean m17074J = c2795c.m17074J();
        c2795c.m17066T(true);
        boolean m17075I = c2795c.m17075I();
        c2795c.m17068R(this.f12228m);
        boolean m17076H = c2795c.m17076H();
        c2795c.m17065U(this.f12225j);
        try {
            try {
                C2875l.m16920b(abstractC2819l, c2795c);
            } catch (IOException e) {
                throw new C2820m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2795c.m17066T(m17074J);
            c2795c.m17068R(m17075I);
            c2795c.m17065U(m17076H);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f12225j + ",factories:" + this.f12221f + ",instanceCreators:" + this.f12219d + "}";
    }

    /* renamed from: u */
    public void m17038u(AbstractC2819l abstractC2819l, Appendable appendable) {
        try {
            m17039t(abstractC2819l, m17043p(C2875l.m16919c(appendable)));
        } catch (IOException e) {
            throw new C2820m(e);
        }
    }

    /* renamed from: v */
    public void m17037v(Object obj, Type type, C2795c c2795c) {
        AbstractC2831v m17048k = m17048k(C2954a.m16779b(type));
        boolean m17074J = c2795c.m17074J();
        c2795c.m17066T(true);
        boolean m17075I = c2795c.m17075I();
        c2795c.m17068R(this.f12228m);
        boolean m17076H = c2795c.m17076H();
        c2795c.m17065U(this.f12225j);
        try {
            try {
                m17048k.mo16793f(c2795c, obj);
            } catch (IOException e) {
                throw new C2820m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2795c.m17066T(m17074J);
            c2795c.m17068R(m17075I);
            c2795c.m17065U(m17076H);
        }
    }

    /* renamed from: w */
    public void m17036w(Object obj, Type type, Appendable appendable) {
        try {
            m17037v(obj, type, m17043p(C2875l.m16919c(appendable)));
        } catch (IOException e) {
            throw new C2820m(e);
        }
    }
}
