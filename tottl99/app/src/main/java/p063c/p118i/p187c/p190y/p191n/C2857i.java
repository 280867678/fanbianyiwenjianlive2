package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p187c.AbstractC2764e;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.C2785t;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p189x.AbstractC2793b;
import p063c.p118i.p187c.p189x.AbstractC2794c;
import p063c.p118i.p187c.p190y.AbstractC2830i;
import p063c.p118i.p187c.p190y.C2798b;
import p063c.p118i.p187c.p190y.C2802c;
import p063c.p118i.p187c.p190y.C2817d;
import p063c.p118i.p187c.p190y.C2832k;
import p063c.p118i.p187c.p190y.p193o.AbstractC2910b;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.i */
/* loaded from: classes.dex */
public final class C2857i implements AbstractC2791w {

    /* renamed from: a */
    private final C2802c f12342a;

    /* renamed from: b */
    private final AbstractC2764e f12343b;

    /* renamed from: c */
    private final C2817d f12344c;

    /* renamed from: d */
    private final C2847d f12345d;

    /* renamed from: e */
    private final AbstractC2910b f12346e = AbstractC2910b.m13927a();

    /* renamed from: c.i.c.y.n.i$a */
    /* loaded from: classes.dex */
    public class C2858a extends AbstractC2860c {

        /* renamed from: d */
        final /* synthetic */ Field f12347d;

        /* renamed from: e */
        final /* synthetic */ boolean f12348e;

        /* renamed from: f */
        final /* synthetic */ AbstractC2789v f12349f;

        /* renamed from: g */
        final /* synthetic */ C2765f f12350g;

        /* renamed from: h */
        final /* synthetic */ C2912a f12351h;

        /* renamed from: i */
        final /* synthetic */ boolean f12352i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2858a(String str, boolean z, boolean z2, Field field, boolean z3, AbstractC2789v abstractC2789v, C2765f c2765f, C2912a c2912a, boolean z4) {
            super(str, z, z2);
            C2857i.this = r1;
            this.f12347d = field;
            this.f12348e = z3;
            this.f12349f = abstractC2789v;
            this.f12350g = c2765f;
            this.f12351h = c2912a;
            this.f12352i = z4;
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2857i.AbstractC2860c
        /* renamed from: a */
        void mo10037a(C2750a c2750a, Object obj) {
            Object mo9816d = this.f12349f.mo9816d(c2750a);
            if (mo9816d != null || !this.f12352i) {
                this.f12347d.set(obj, mo9816d);
            }
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2857i.AbstractC2860c
        /* renamed from: b */
        void mo10038b(C2753c c2753c, Object obj) {
            (this.f12348e ? this.f12349f : new C2868m(this.f12350g, this.f12349f, this.f12351h.mo10111e())).mo9817f(c2753c, this.f12347d.get(obj));
        }

        @Override // p063c.p118i.p187c.p190y.p191n.C2857i.AbstractC2860c
        /* renamed from: c */
        public boolean mo10039c(Object obj) {
            return this.f12357b && this.f12347d.get(obj) != obj;
        }
    }

    /* renamed from: c.i.c.y.n.i$b */
    /* loaded from: classes.dex */
    public static final class C2859b<T> extends AbstractC2789v<T> {

        /* renamed from: a */
        private final AbstractC2830i<T> f12354a;

        /* renamed from: b */
        private final Map<String, AbstractC2860c> f12355b;

        C2859b(AbstractC2830i<T> abstractC2830i, Map<String, AbstractC2860c> map) {
            this.f12354a = abstractC2830i;
            this.f12355b = map;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: d */
        public T mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            T mo9963a = this.f12354a.mo9963a();
            try {
                c2750a.mo9839d();
                while (c2750a.mo9825H()) {
                    AbstractC2860c abstractC2860c = this.f12355b.get(c2750a.mo9832P());
                    if (abstractC2860c != null && abstractC2860c.f12358c) {
                        abstractC2860c.mo10037a(c2750a, mo9963a);
                    }
                    c2750a.mo9840f0();
                }
                c2750a.mo9823E();
                return mo9963a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new C2785t(e2);
            }
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: f */
        public void mo9817f(C2753c c2753c, T t) {
            if (t == null) {
                c2753c.mo9850K();
                return;
            }
            c2753c.mo9843B();
            try {
                for (AbstractC2860c abstractC2860c : this.f12355b.values()) {
                    if (abstractC2860c.mo10039c(t)) {
                        c2753c.mo9849I(abstractC2860c.f12356a);
                        abstractC2860c.mo10038b(c2753c, t);
                    }
                }
                c2753c.mo9845E();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* renamed from: c.i.c.y.n.i$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2860c {

        /* renamed from: a */
        final String f12356a;

        /* renamed from: b */
        final boolean f12357b;

        /* renamed from: c */
        final boolean f12358c;

        protected AbstractC2860c(String str, boolean z, boolean z2) {
            this.f12356a = str;
            this.f12357b = z;
            this.f12358c = z2;
        }

        /* renamed from: a */
        abstract void mo10037a(C2750a c2750a, Object obj);

        /* renamed from: b */
        abstract void mo10038b(C2753c c2753c, Object obj);

        /* renamed from: c */
        abstract boolean mo10039c(Object obj);
    }

    public C2857i(C2802c c2802c, AbstractC2764e abstractC2764e, C2817d c2817d, C2847d c2847d) {
        this.f12342a = c2802c;
        this.f12343b = abstractC2764e;
        this.f12344c = c2817d;
        this.f12345d = c2847d;
    }

    /* renamed from: b */
    private AbstractC2860c m13760b(C2765f c2765f, Field field, String str, C2912a<?> c2912a, boolean z, boolean z2) {
        boolean m13687b = C2832k.m13687b(c2912a.mo10110c());
        AbstractC2793b abstractC2793b = (AbstractC2793b) field.getAnnotation(AbstractC2793b.class);
        AbstractC2789v<?> mo10026b = abstractC2793b != null ? this.f12345d.mo10026b(this.f12342a, c2765f, c2912a, abstractC2793b) : null;
        boolean z3 = mo10026b != null;
        if (mo10026b == null) {
            mo10026b = c2765f.mo9870k(c2912a);
        }
        return new C2858a(str, z, z2, field, z3, mo10026b, c2765f, c2912a, m13687b);
    }

    /* renamed from: d */
    static boolean m13761d(Field field, boolean z, C2817d c2817d) {
        return !c2817d.mo9965c(field.getType(), z) && !c2817d.mo9967f(field, z);
    }

    /* renamed from: e */
    private Map<String, AbstractC2860c> m13762e(C2765f c2765f, C2912a<?> c2912a, Class<?> cls) {
        AbstractC2860c abstractC2860c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type mo10111e = c2912a.mo10111e();
        C2912a<?> c2912a2 = c2912a;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean mo10036c = mo10036c(field, true);
                boolean mo10036c2 = mo10036c(field, z);
                if (mo10036c || mo10036c2) {
                    this.f12346e.mo10108b(field);
                    Type m13621p = C2798b.m13621p(c2912a2.mo10111e(), cls2, field.getGenericType());
                    List<String> m13763f = m13763f(field);
                    int size = m13763f.size();
                    AbstractC2860c abstractC2860c2 = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = m13763f.get(i2);
                        boolean z2 = i2 != 0 ? false : mo10036c;
                        int i3 = i2;
                        AbstractC2860c abstractC2860c3 = abstractC2860c2;
                        int i4 = size;
                        List<String> list = m13763f;
                        Field field2 = field;
                        abstractC2860c2 = abstractC2860c3 == null ? (AbstractC2860c) linkedHashMap.put(str, m13760b(c2765f, field, str, C2912a.m13934b(m13621p), z2, mo10036c2)) : abstractC2860c3;
                        i2 = i3 + 1;
                        mo10036c = z2;
                        m13763f = list;
                        size = i4;
                        field = field2;
                    }
                    if (abstractC2860c2 != null) {
                        throw new IllegalArgumentException(mo10111e + " declares multiple JSON fields named " + abstractC2860c.f12356a);
                    }
                }
                i++;
                z = false;
            }
            c2912a2 = C2912a.m13934b(C2798b.m13621p(c2912a2.mo10111e(), cls2, cls2.getGenericSuperclass()));
            cls2 = c2912a2.mo10110c();
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    private List<String> m13763f(Field field) {
        AbstractC2794c abstractC2794c = (AbstractC2794c) field.getAnnotation(AbstractC2794c.class);
        if (abstractC2794c == null) {
            return Collections.singletonList(this.f12343b.translateName(field));
        }
        String value = abstractC2794c.value();
        String[] alternate = abstractC2794c.alternate();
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

    @Override // p063c.p118i.p187c.AbstractC2791w
    /* renamed from: a */
    public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
        Class<? super T> mo10110c = c2912a.mo10110c();
        if (!Object.class.isAssignableFrom(mo10110c)) {
            return null;
        }
        return new C2859b(this.f12342a.mo9961a(c2912a), m13762e(c2765f, c2912a, mo10110c));
    }

    /* renamed from: c */
    public boolean mo10036c(Field field, boolean z) {
        return m13761d(field, z, this.f12344c);
    }
}
