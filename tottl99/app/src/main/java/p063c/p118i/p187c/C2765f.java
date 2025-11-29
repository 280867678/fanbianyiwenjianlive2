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
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.C2754d;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.C2802c;
import p063c.p118i.p187c.p190y.C2817d;
import p063c.p118i.p187c.p190y.C2832k;
import p063c.p118i.p187c.p190y.C2833l;
import p063c.p118i.p187c.p190y.p191n.C2841a;
import p063c.p118i.p187c.p190y.p191n.C2843b;
import p063c.p118i.p187c.p190y.p191n.C2845c;
import p063c.p118i.p187c.p190y.p191n.C2847d;
import p063c.p118i.p187c.p190y.p191n.C2852g;
import p063c.p118i.p187c.p190y.p191n.C2854h;
import p063c.p118i.p187c.p190y.p191n.C2857i;
import p063c.p118i.p187c.p190y.p191n.C2861j;
import p063c.p118i.p187c.p190y.p191n.C2863k;
import p063c.p118i.p187c.p190y.p191n.C2869n;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.f */
/* loaded from: classes.dex */
public final class C2765f {

    /* renamed from: a */
    private static final C2912a<?> f12182a = C2912a.m13933a(Object.class);

    /* renamed from: b */
    private final ThreadLocal<Map<C2912a<?>, C2771f<?>>> f12183b;

    /* renamed from: c */
    private final Map<C2912a<?>, AbstractC2789v<?>> f12184c;

    /* renamed from: d */
    private final C2802c f12185d;

    /* renamed from: e */
    private final C2847d f12186e;

    /* renamed from: f */
    final List<AbstractC2791w> f12187f;

    /* renamed from: g */
    final C2817d f12188g;

    /* renamed from: h */
    final AbstractC2764e f12189h;

    /* renamed from: i */
    final Map<Type, AbstractC2773h<?>> f12190i;

    /* renamed from: j */
    final boolean f12191j;

    /* renamed from: k */
    final boolean f12192k;

    /* renamed from: l */
    final boolean f12193l;

    /* renamed from: m */
    final boolean f12194m;

    /* renamed from: n */
    final boolean f12195n;

    /* renamed from: o */
    final boolean f12196o;

    /* renamed from: p */
    final boolean f12197p;

    /* renamed from: q */
    final String f12198q;

    /* renamed from: r */
    final int f12199r;

    /* renamed from: s */
    final int f12200s;

    /* renamed from: t */
    final EnumC2786u f12201t;

    /* renamed from: u */
    final List<AbstractC2791w> f12202u;

    /* renamed from: v */
    final List<AbstractC2791w> f12203v;

    /* renamed from: c.i.c.f$a */
    /* loaded from: classes.dex */
    public class C2766a extends AbstractC2789v<Number> {
        C2766a() {
            C2765f.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public Double mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            return Double.valueOf(c2750a.mo9829M());
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, Number number) {
            if (number == null) {
                c2753c.mo9850K();
                return;
            }
            C2765f.m13521d(number.doubleValue());
            c2753c.mo9857W(number);
        }
    }

    /* renamed from: c.i.c.f$b */
    /* loaded from: classes.dex */
    public class C2767b extends AbstractC2789v<Number> {
        C2767b() {
            C2765f.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public Float mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            return Float.valueOf((float) c2750a.mo9829M());
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, Number number) {
            if (number == null) {
                c2753c.mo9850K();
                return;
            }
            C2765f.m13521d(number.floatValue());
            c2753c.mo9857W(number);
        }
    }

    /* renamed from: c.i.c.f$c */
    /* loaded from: classes.dex */
    public static class C2768c extends AbstractC2789v<Number> {
        C2768c() {
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public Number mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            return Long.valueOf(c2750a.mo9831O());
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, Number number) {
            if (number == null) {
                c2753c.mo9850K();
            } else {
                c2753c.mo9858X(number.toString());
            }
        }
    }

    /* renamed from: c.i.c.f$d */
    /* loaded from: classes.dex */
    public static class C2769d extends AbstractC2789v<AtomicLong> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2789v f12206a;

        C2769d(AbstractC2789v abstractC2789v) {
            this.f12206a = abstractC2789v;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public AtomicLong mo9816d(C2750a c2750a) {
            return new AtomicLong(((Number) this.f12206a.mo9816d(c2750a)).longValue());
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, AtomicLong atomicLong) {
            this.f12206a.mo9817f(c2753c, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: c.i.c.f$e */
    /* loaded from: classes.dex */
    public static class C2770e extends AbstractC2789v<AtomicLongArray> {

        /* renamed from: a */
        final /* synthetic */ AbstractC2789v f12207a;

        C2770e(AbstractC2789v abstractC2789v) {
            this.f12207a = abstractC2789v;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public AtomicLongArray mo9816d(C2750a c2750a) {
            ArrayList arrayList = new ArrayList();
            c2750a.mo9837b();
            while (c2750a.mo9825H()) {
                arrayList.add(Long.valueOf(((Number) this.f12207a.mo9816d(c2750a)).longValue()));
            }
            c2750a.mo9822D();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, AtomicLongArray atomicLongArray) {
            c2753c.mo9862l();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f12207a.mo9817f(c2753c, Long.valueOf(atomicLongArray.get(i)));
            }
            c2753c.mo9844D();
        }
    }

    /* renamed from: c.i.c.f$f */
    /* loaded from: classes.dex */
    public static class C2771f<T> extends AbstractC2789v<T> {

        /* renamed from: a */
        private AbstractC2789v<T> f12208a;

        C2771f() {
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: d */
        public T mo9816d(C2750a c2750a) {
            AbstractC2789v<T> abstractC2789v = this.f12208a;
            if (abstractC2789v != null) {
                return abstractC2789v.mo9816d(c2750a);
            }
            throw new IllegalStateException();
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: f */
        public void mo9817f(C2753c c2753c, T t) {
            AbstractC2789v<T> abstractC2789v = this.f12208a;
            if (abstractC2789v != null) {
                abstractC2789v.mo9817f(c2753c, t);
                return;
            }
            throw new IllegalStateException();
        }

        /* renamed from: g */
        public void mo9893g(AbstractC2789v<T> abstractC2789v) {
            if (this.f12208a == null) {
                this.f12208a = abstractC2789v;
                return;
            }
            throw new AssertionError();
        }
    }

    public C2765f() {
        this(C2817d.f12263a, EnumC2757d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC2786u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public C2765f(C2817d c2817d, AbstractC2764e abstractC2764e, Map<Type, AbstractC2773h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, EnumC2786u enumC2786u, String str, int i, int i2, List<AbstractC2791w> list, List<AbstractC2791w> list2, List<AbstractC2791w> list3) {
        this.f12183b = new ThreadLocal<>();
        this.f12184c = new ConcurrentHashMap();
        this.f12188g = c2817d;
        this.f12189h = abstractC2764e;
        this.f12190i = map;
        C2802c c2802c = new C2802c(map);
        this.f12185d = c2802c;
        this.f12191j = z;
        this.f12192k = z2;
        this.f12193l = z3;
        this.f12194m = z4;
        this.f12195n = z5;
        this.f12196o = z6;
        this.f12197p = z7;
        this.f12201t = enumC2786u;
        this.f12198q = str;
        this.f12199r = i;
        this.f12200s = i2;
        this.f12202u = list;
        this.f12203v = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2869n.f12398Y);
        arrayList.add(C2854h.f12339a);
        arrayList.add(c2817d);
        arrayList.addAll(list3);
        arrayList.add(C2869n.f12377D);
        arrayList.add(C2869n.f12412m);
        arrayList.add(C2869n.f12406g);
        arrayList.add(C2869n.f12408i);
        arrayList.add(C2869n.f12410k);
        AbstractC2789v<Number> m13524n = m13524n(enumC2786u);
        arrayList.add(C2869n.m13791b(Long.TYPE, Long.class, m13524n));
        arrayList.add(C2869n.m13791b(Double.TYPE, Double.class, m13522e(z7)));
        arrayList.add(C2869n.m13791b(Float.TYPE, Float.class, m13523f(z7)));
        arrayList.add(C2869n.f12423x);
        arrayList.add(C2869n.f12414o);
        arrayList.add(C2869n.f12416q);
        arrayList.add(C2869n.m13790a(AtomicLong.class, m13519b(m13524n)));
        arrayList.add(C2869n.m13790a(AtomicLongArray.class, m13520c(m13524n)));
        arrayList.add(C2869n.f12418s);
        arrayList.add(C2869n.f12425z);
        arrayList.add(C2869n.f12379F);
        arrayList.add(C2869n.f12381H);
        arrayList.add(C2869n.m13790a(BigDecimal.class, C2869n.f12375B));
        arrayList.add(C2869n.m13790a(BigInteger.class, C2869n.f12376C));
        arrayList.add(C2869n.f12383J);
        arrayList.add(C2869n.f12385L);
        arrayList.add(C2869n.f12389P);
        arrayList.add(C2869n.f12391R);
        arrayList.add(C2869n.f12396W);
        arrayList.add(C2869n.f12387N);
        arrayList.add(C2869n.f12403d);
        arrayList.add(C2845c.f12319a);
        arrayList.add(C2869n.f12394U);
        arrayList.add(C2863k.f12361a);
        arrayList.add(C2861j.f12359a);
        arrayList.add(C2869n.f12392S);
        arrayList.add(C2841a.f12313a);
        arrayList.add(C2869n.f12401b);
        arrayList.add(new C2843b(c2802c));
        arrayList.add(new C2852g(c2802c, z2));
        C2847d c2847d = new C2847d(c2802c);
        this.f12186e = c2847d;
        arrayList.add(c2847d);
        arrayList.add(C2869n.f12399Z);
        arrayList.add(new C2857i(c2802c, abstractC2764e, c2817d, c2847d));
        this.f12187f = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    private static void m13518a(Object obj, C2750a c2750a) {
        if (obj != null) {
            try {
                if (c2750a.mo9835V() == EnumC2752b.END_DOCUMENT) {
                    return;
                }
                throw new C2778m("JSON document was not fully consumed.");
            } catch (C2754d e) {
                throw new C2785t(e);
            } catch (IOException e2) {
                throw new C2778m(e2);
            }
        }
    }

    /* renamed from: b */
    private static AbstractC2789v<AtomicLong> m13519b(AbstractC2789v<Number> abstractC2789v) {
        return new C2769d(abstractC2789v).mo9935c();
    }

    /* renamed from: c */
    private static AbstractC2789v<AtomicLongArray> m13520c(AbstractC2789v<Number> abstractC2789v) {
        return new C2770e(abstractC2789v).mo9935c();
    }

    /* renamed from: d */
    static void m13521d(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: e */
    private AbstractC2789v<Number> m13522e(boolean z) {
        return z ? C2869n.f12421v : new C2766a();
    }

    /* renamed from: f */
    private AbstractC2789v<Number> m13523f(boolean z) {
        return z ? C2869n.f12420u : new C2767b();
    }

    /* renamed from: n */
    private static AbstractC2789v<Number> m13524n(EnumC2786u enumC2786u) {
        return enumC2786u == EnumC2786u.DEFAULT ? C2869n.f12419t : new C2768c();
    }

    /* renamed from: g */
    public <T> T mo9866g(C2750a c2750a, Type type) {
        boolean mo9826I = c2750a.mo9826I();
        boolean z = true;
        c2750a.mo9836a0(true);
        try {
            try {
                try {
                    c2750a.mo9835V();
                    z = false;
                    T mo9816d = mo9870k(C2912a.m13934b(type)).mo9816d(c2750a);
                    c2750a.mo9836a0(mo9826I);
                    return mo9816d;
                } catch (IOException e) {
                    throw new C2785t(e);
                } catch (IllegalStateException e2) {
                    throw new C2785t(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new C2785t(e3);
                }
                c2750a.mo9836a0(mo9826I);
                return null;
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            c2750a.mo9836a0(mo9826I);
            throw th;
        }
    }

    /* renamed from: h */
    public <T> T mo9867h(Reader reader, Type type) {
        C2750a mo9873o = mo9873o(reader);
        T t = (T) mo9866g(mo9873o, type);
        m13518a(t, mo9873o);
        return t;
    }

    /* renamed from: i */
    public <T> T mo9868i(String str, Class<T> cls) {
        return (T) C2832k.m13688c(cls).cast(mo9869j(str, cls));
    }

    /* renamed from: j */
    public <T> T mo9869j(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) mo9867h(new StringReader(str), type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public <T> AbstractC2789v<T> mo9870k(C2912a<T> c2912a) {
        AbstractC2789v<T> abstractC2789v = (AbstractC2789v<T>) this.f12184c.get(c2912a == null ? f12182a : c2912a);
        if (abstractC2789v != null) {
            return abstractC2789v;
        }
        Map<C2912a<?>, C2771f<?>> map = this.f12183b.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f12183b.set(map);
            z = true;
        }
        C2771f<?> c2771f = map.get(c2912a);
        if (c2771f != null) {
            return c2771f;
        }
        try {
            C2771f<?> c2771f2 = new C2771f<>();
            map.put(c2912a, c2771f2);
            for (AbstractC2791w abstractC2791w : this.f12187f) {
                AbstractC2789v abstractC2789v2 = (AbstractC2789v<T>) abstractC2791w.mo9937a(this, c2912a);
                if (abstractC2789v2 != null) {
                    c2771f2.mo9893g(abstractC2789v2);
                    this.f12184c.put(c2912a, abstractC2789v2);
                    return abstractC2789v2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + c2912a);
        } finally {
            map.remove(c2912a);
            if (z) {
                this.f12183b.remove();
            }
        }
    }

    /* renamed from: l */
    public <T> AbstractC2789v<T> mo9871l(Class<T> cls) {
        return mo9870k(C2912a.m13933a(cls));
    }

    /* renamed from: m */
    public <T> AbstractC2789v<T> mo9872m(AbstractC2791w abstractC2791w, C2912a<T> c2912a) {
        if (!this.f12187f.contains(abstractC2791w)) {
            abstractC2791w = this.f12186e;
        }
        boolean z = false;
        for (AbstractC2791w abstractC2791w2 : this.f12187f) {
            if (z) {
                AbstractC2789v<T> mo9937a = abstractC2791w2.mo9937a(this, c2912a);
                if (mo9937a != null) {
                    return mo9937a;
                }
            } else if (abstractC2791w2 == abstractC2791w) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c2912a);
    }

    /* renamed from: o */
    public C2750a mo9873o(Reader reader) {
        C2750a c2750a = new C2750a(reader);
        c2750a.mo9836a0(this.f12196o);
        return c2750a;
    }

    /* renamed from: p */
    public C2753c mo9874p(Writer writer) {
        if (this.f12193l) {
            writer.write(")]}'\n");
        }
        C2753c c2753c = new C2753c(writer);
        if (this.f12195n) {
            c2753c.mo9852Q("  ");
        }
        c2753c.mo9854S(this.f12191j);
        return c2753c;
    }

    /* renamed from: q */
    public String mo9875q(AbstractC2777l abstractC2777l) {
        StringWriter stringWriter = new StringWriter();
        mo9880u(abstractC2777l, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: r */
    public String mo9876r(Object obj) {
        return obj == null ? mo9875q(C2779n.f12226a) : mo9877s(obj, obj.getClass());
    }

    /* renamed from: s */
    public String mo9877s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        mo9882w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: t */
    public void mo9878t(AbstractC2777l abstractC2777l, C2753c c2753c) {
        boolean mo9848H = c2753c.mo9848H();
        c2753c.mo9853R(true);
        boolean mo9847G = c2753c.mo9847G();
        c2753c.mo9851P(this.f12194m);
        boolean mo9846F = c2753c.mo9846F();
        c2753c.mo9854S(this.f12191j);
        try {
            try {
                C2833l.m13690b(abstractC2777l, c2753c);
            } catch (IOException e) {
                throw new C2778m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2753c.mo9853R(mo9848H);
            c2753c.mo9851P(mo9847G);
            c2753c.mo9854S(mo9846F);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f12191j + ",factories:" + this.f12187f + ",instanceCreators:" + this.f12185d + "}";
    }

    /* renamed from: u */
    public void mo9880u(AbstractC2777l abstractC2777l, Appendable appendable) {
        try {
            mo9878t(abstractC2777l, mo9874p(C2833l.m13691c(appendable)));
        } catch (IOException e) {
            throw new C2778m(e);
        }
    }

    /* renamed from: v */
    public void mo9881v(Object obj, Type type, C2753c c2753c) {
        AbstractC2789v mo9870k = mo9870k(C2912a.m13934b(type));
        boolean mo9848H = c2753c.mo9848H();
        c2753c.mo9853R(true);
        boolean mo9847G = c2753c.mo9847G();
        c2753c.mo9851P(this.f12194m);
        boolean mo9846F = c2753c.mo9846F();
        c2753c.mo9854S(this.f12191j);
        try {
            try {
                mo9870k.mo9817f(c2753c, obj);
            } catch (IOException e) {
                throw new C2778m(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            c2753c.mo9853R(mo9848H);
            c2753c.mo9851P(mo9847G);
            c2753c.mo9854S(mo9846F);
        }
    }

    /* renamed from: w */
    public void mo9882w(Object obj, Type type, Appendable appendable) {
        try {
            mo9881v(obj, type, mo9874p(C2833l.m13691c(appendable)));
        } catch (IOException e) {
            throw new C2778m(e);
        }
    }
}
