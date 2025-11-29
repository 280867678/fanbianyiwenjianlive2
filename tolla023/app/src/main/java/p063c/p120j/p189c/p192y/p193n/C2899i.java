package p063c.p120j.p189c.p192y.p193n;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p189c.AbstractC2806e;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.C2827t;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p191x.AbstractC2835b;
import p063c.p120j.p189c.p191x.AbstractC2836c;
import p063c.p120j.p189c.p192y.AbstractC2872i;
import p063c.p120j.p189c.p192y.C2840b;
import p063c.p120j.p189c.p192y.C2844c;
import p063c.p120j.p189c.p192y.C2859d;
import p063c.p120j.p189c.p192y.C2874k;
import p063c.p120j.p189c.p192y.p195o.AbstractC2952b;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.i */
/* loaded from: classes.dex */
public final class C2899i implements AbstractC2833w {

    /* renamed from: a */
    private final C2844c f12376a;

    /* renamed from: b */
    private final AbstractC2806e f12377b;

    /* renamed from: c */
    private final C2859d f12378c;

    /* renamed from: d */
    private final C2889d f12379d;

    /* renamed from: e */
    private final AbstractC2952b f12380e = AbstractC2952b.m16785a();

    /* renamed from: c.j.c.y.n.i$a */
    /* loaded from: classes.dex */
    public class C2900a extends AbstractC2902c {

        /* renamed from: d */
        final /* synthetic */ Field f12381d;

        /* renamed from: e */
        final /* synthetic */ boolean f12382e;

        /* renamed from: f */
        final /* synthetic */ AbstractC2831v f12383f;

        /* renamed from: g */
        final /* synthetic */ C2807f f12384g;

        /* renamed from: h */
        final /* synthetic */ C2954a f12385h;

        /* renamed from: i */
        final /* synthetic */ boolean f12386i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2900a(String str, boolean z, boolean z2, Field field, boolean z3, AbstractC2831v abstractC2831v, C2807f c2807f, C2954a c2954a, boolean z4) {
            super(str, z, z2);
            C2899i.this = r1;
            this.f12381d = field;
            this.f12382e = z3;
            this.f12383f = abstractC2831v;
            this.f12384g = c2807f;
            this.f12385h = c2954a;
            this.f12386i = z4;
        }

        @Override // p063c.p120j.p189c.p192y.p193n.C2899i.AbstractC2902c
        /* renamed from: a */
        void mo16865a(C2792a c2792a, Object obj) {
            Object mo16794d = this.f12383f.mo16794d(c2792a);
            if (mo16794d != null || !this.f12386i) {
                this.f12381d.set(obj, mo16794d);
            }
        }

        @Override // p063c.p120j.p189c.p192y.p193n.C2899i.AbstractC2902c
        /* renamed from: b */
        void mo16864b(C2795c c2795c, Object obj) {
            (this.f12382e ? this.f12383f : new C2910m(this.f12384g, this.f12383f, this.f12385h.m16776e())).mo16793f(c2795c, this.f12381d.get(obj));
        }

        @Override // p063c.p120j.p189c.p192y.p193n.C2899i.AbstractC2902c
        /* renamed from: c */
        public boolean mo16863c(Object obj) {
            return this.f12391b && this.f12381d.get(obj) != obj;
        }
    }

    /* renamed from: c.j.c.y.n.i$b */
    /* loaded from: classes.dex */
    public static final class C2901b<T> extends AbstractC2831v<T> {

        /* renamed from: a */
        private final AbstractC2872i<T> f12388a;

        /* renamed from: b */
        private final Map<String, AbstractC2902c> f12389b;

        C2901b(AbstractC2872i<T> abstractC2872i, Map<String, AbstractC2902c> map) {
            this.f12388a = abstractC2872i;
            this.f12389b = map;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: d */
        public T mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            T mo16928a = this.f12388a.mo16928a();
            try {
                c2792a.mo16895d();
                while (c2792a.mo16906J()) {
                    AbstractC2902c abstractC2902c = this.f12389b.get(c2792a.mo16900R());
                    if (abstractC2902c != null && abstractC2902c.f12392c) {
                        abstractC2902c.mo16865a(c2792a, mo16928a);
                    }
                    c2792a.mo16894h0();
                }
                c2792a.mo16908G();
                return mo16928a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new C2827t(e2);
            }
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: f */
        public void mo16793f(C2795c c2795c, T t) {
            if (t == null) {
                c2795c.mo16884M();
                return;
            }
            c2795c.mo16888D();
            try {
                for (AbstractC2902c abstractC2902c : this.f12389b.values()) {
                    if (abstractC2902c.mo16863c(t)) {
                        c2795c.mo16885K(abstractC2902c.f12390a);
                        abstractC2902c.mo16864b(c2795c, t);
                    }
                }
                c2795c.mo16886G();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* renamed from: c.j.c.y.n.i$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2902c {

        /* renamed from: a */
        final String f12390a;

        /* renamed from: b */
        final boolean f12391b;

        /* renamed from: c */
        final boolean f12392c;

        protected AbstractC2902c(String str, boolean z, boolean z2) {
            this.f12390a = str;
            this.f12391b = z;
            this.f12392c = z2;
        }

        /* renamed from: a */
        abstract void mo16865a(C2792a c2792a, Object obj);

        /* renamed from: b */
        abstract void mo16864b(C2795c c2795c, Object obj);

        /* renamed from: c */
        abstract boolean mo16863c(Object obj);
    }

    public C2899i(C2844c c2844c, AbstractC2806e abstractC2806e, C2859d c2859d, C2889d c2889d) {
        this.f12376a = c2844c;
        this.f12377b = abstractC2806e;
        this.f12378c = c2859d;
        this.f12379d = c2889d;
    }

    /* renamed from: b */
    private AbstractC2902c m16870b(C2807f c2807f, Field field, String str, C2954a<?> c2954a, boolean z, boolean z2) {
        boolean m16923b = C2874k.m16923b(c2954a.m16778c());
        AbstractC2835b abstractC2835b = (AbstractC2835b) field.getAnnotation(AbstractC2835b.class);
        AbstractC2831v<?> m16910b = abstractC2835b != null ? this.f12379d.m16910b(this.f12376a, c2807f, c2954a, abstractC2835b) : null;
        boolean z3 = m16910b != null;
        if (m16910b == null) {
            m16910b = c2807f.m17048k(c2954a);
        }
        return new C2900a(str, z, z2, field, z3, m16910b, c2807f, c2954a, m16923b);
    }

    /* renamed from: d */
    static boolean m16868d(Field field, boolean z, C2859d c2859d) {
        return !c2859d.m16961c(field.getType(), z) && !c2859d.m16958f(field, z);
    }

    /* renamed from: e */
    private Map<String, AbstractC2902c> m16867e(C2807f c2807f, C2954a<?> c2954a, Class<?> cls) {
        AbstractC2902c abstractC2902c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type m16776e = c2954a.m16776e();
        C2954a<?> c2954a2 = c2954a;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean m16869c = m16869c(field, true);
                boolean m16869c2 = m16869c(field, z);
                if (m16869c || m16869c2) {
                    this.f12380e.mo16784b(field);
                    Type m16972p = C2840b.m16972p(c2954a2.m16776e(), cls2, field.getGenericType());
                    List<String> m16866f = m16866f(field);
                    int size = m16866f.size();
                    AbstractC2902c abstractC2902c2 = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = m16866f.get(i2);
                        boolean z2 = i2 != 0 ? false : m16869c;
                        int i3 = i2;
                        AbstractC2902c abstractC2902c3 = abstractC2902c2;
                        int i4 = size;
                        List<String> list = m16866f;
                        Field field2 = field;
                        abstractC2902c2 = abstractC2902c3 == null ? (AbstractC2902c) linkedHashMap.put(str, m16870b(c2807f, field, str, C2954a.m16779b(m16972p), z2, m16869c2)) : abstractC2902c3;
                        i2 = i3 + 1;
                        m16869c = z2;
                        m16866f = list;
                        size = i4;
                        field = field2;
                    }
                    if (abstractC2902c2 != null) {
                        throw new IllegalArgumentException(m16776e + " declares multiple JSON fields named " + abstractC2902c.f12390a);
                    }
                }
                i++;
                z = false;
            }
            c2954a2 = C2954a.m16779b(C2840b.m16972p(c2954a2.m16776e(), cls2, cls2.getGenericSuperclass()));
            cls2 = c2954a2.m16778c();
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    private List<String> m16866f(Field field) {
        AbstractC2836c abstractC2836c = (AbstractC2836c) field.getAnnotation(AbstractC2836c.class);
        if (abstractC2836c == null) {
            return Collections.singletonList(this.f12377b.translateName(field));
        }
        String value = abstractC2836c.value();
        String[] alternate = abstractC2836c.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // p063c.p120j.p189c.AbstractC2833w
    /* renamed from: a */
    public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
        Class<? super T> m16778c = c2954a.m16778c();
        if (!Object.class.isAssignableFrom(m16778c)) {
            return null;
        }
        return new C2901b(this.f12376a.m16966a(c2954a), m16867e(c2807f, c2954a, m16778c));
    }

    /* renamed from: c */
    public boolean m16869c(Field field, boolean z) {
        return m16868d(field, z, this.f12378c);
    }
}
